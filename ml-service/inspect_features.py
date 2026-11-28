import pandas as pd
import numpy as np
from collections import Counter

FILE = "data/raw/ci_repair_dataset.parquet"

df = pd.read_parquet(FILE)


# ---------------------------------------------------------
# Helper functions
# ---------------------------------------------------------

def to_list(value):
    """Convert ndarray/list-like values into a Python list."""
    if value is None:
        return []

    if hasattr(value, "tolist"):
        value = value.tolist()

    if isinstance(value, list):
        return value

    return [value]


def text_length(value):
    """Return character length of a text-like field."""
    if value is None:
        return 0

    if hasattr(value, "tolist"):
        value = value.tolist()

    if isinstance(value, list):
        return sum(len(str(x)) for x in value)

    return len(str(value))


# ---------------------------------------------------------
# Dataset overview
# ---------------------------------------------------------

print("=" * 75)
print("DATASET FEATURE INSPECTION")
print("=" * 75)

print("Rows:", len(df))
print("Columns:", len(df.columns))

print("\nColumns:")
for column in df.columns:
    print(f"  - {column}")


# ---------------------------------------------------------
# 1. Language distribution
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("1. LANGUAGE DISTRIBUTION")
print("=" * 75)

print(df["language"].value_counts(dropna=False))


# ---------------------------------------------------------
# 2. Repository statistics
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("2. REPOSITORY STATISTICS")
print("=" * 75)

repo_names = (
    df["repo_owner"].astype(str)
    + "/"
    + df["repo_name"].astype(str)
)

print("Unique repositories:", repo_names.nunique())

print("\nTop repositories:")
print(repo_names.value_counts().head(20))


# ---------------------------------------------------------
# 3. Workflow statistics
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("3. WORKFLOW STATISTICS")
print("=" * 75)

print("Unique workflows:", df["workflow_name"].nunique())

print("\nTop workflows:")
print(df["workflow_name"].value_counts().head(20))


# ---------------------------------------------------------
# 4. Log size
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("4. LOG SIZE")
print("=" * 75)

df["log_length"] = df["logs"].apply(text_length)

print(df["log_length"].describe())

print("\nAverage log characters:",
      round(df["log_length"].mean(), 2))

print("Median log characters:",
      round(df["log_length"].median(), 2))

print("Maximum log characters:",
      df["log_length"].max())


# ---------------------------------------------------------
# 5. Diff size
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("5. DIFF SIZE")
print("=" * 75)

df["diff_length"] = df["diff"].apply(text_length)

print(df["diff_length"].describe())

print("\nAverage diff characters:",
      round(df["diff_length"].mean(), 2))

print("Median diff characters:",
      round(df["diff_length"].median(), 2))

print("Maximum diff characters:",
      df["diff_length"].max())


# ---------------------------------------------------------
# 6. Changed files per CI run
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("6. CHANGED FILES PER CI RUN")
print("=" * 75)

df["changed_file_count"] = df["changed_files"].apply(
    lambda x: len(to_list(x))
)

print(df["changed_file_count"].describe())

print("\nAverage changed files:",
      round(df["changed_file_count"].mean(), 2))

print("Median changed files:",
      round(df["changed_file_count"].median(), 2))

print("Maximum changed files:",
      df["changed_file_count"].max())


# ---------------------------------------------------------
# 7. CI job statistics
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("7. CI JOB / STEP FEATURES")
print("=" * 75)

numeric_columns = [
    "overall_jobs",
    "failed_jobs",
    "total_jobs",
    "total_steps",
    "total_failed_jobs",
    "total_failed_steps",
    "num_failure_types",
]

for column in numeric_columns:
    if column in df.columns:
        print(f"\n{column}:")
        print(df[column].describe())


# ---------------------------------------------------------
# 8. Failure labels per run
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("8. FAILURE LABEL COUNT PER RUN")
print("=" * 75)

df["failure_type_count"] = df["failure_types"].apply(
    lambda x: len(to_list(x))
)

print(df["failure_type_count"].describe())

print("\nDistribution:")
print(df["failure_type_count"].value_counts().sort_index())


# ---------------------------------------------------------
# 9. Failure label co-occurrence
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("9. FAILURE LABEL CO-OCCURRENCE")
print("=" * 75)

pair_counter = Counter()

for value in df["failure_types"]:
    labels = list(set(to_list(value)))

    for i in range(len(labels)):
        for j in range(i + 1, len(labels)):
            pair = tuple(sorted([labels[i], labels[j]]))
            pair_counter[pair] += 1


print("Top 20 label pairs:")

for pair, count in pair_counter.most_common(20):
    print(f"{pair}: {count}")


# ---------------------------------------------------------
# 10. Commit date range
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("10. COMMIT DATE RANGE")
print("=" * 75)

dates = pd.to_datetime(
    df["commit_date"],
    errors="coerce"
)

print("Earliest:", dates.min())
print("Latest:", dates.max())
print("Invalid dates:", dates.isna().sum())


# ---------------------------------------------------------
# 11. Duplicate analysis
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("11. DUPLICATE ANALYSIS")
print("=" * 75)

# Use stable scalar identifiers instead of entire dataframe
if "id" in df.columns:
    print("Duplicate IDs:",
          df["id"].duplicated().sum())

if "sha_fail" in df.columns:
    print("Duplicate failed SHAs:",
          df["sha_fail"].duplicated().sum())

if "sha_success" in df.columns:
    print("Duplicate success SHAs:",
          df["sha_success"].duplicated().sum())

# Duplicate commit/workflow combinations
if "sha_fail" in df.columns and "workflow_name" in df.columns:
    duplicate_commit_workflow = df.duplicated(
        subset=["sha_fail", "workflow_name"]
    ).sum()

    print("Duplicate commit + workflow:",
          duplicate_commit_workflow)


# ---------------------------------------------------------
# 12. Feature correlation
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("12. NUMERIC FEATURE CORRELATION")
print("=" * 75)

correlation_columns = [
    "overall_jobs",
    "failed_jobs",
    "total_jobs",
    "total_steps",
    "total_failed_jobs",
    "total_failed_steps",
    "num_failure_types",
    "log_length",
    "diff_length",
    "changed_file_count",
    "failure_type_count",
]

available = [
    column for column in correlation_columns
    if column in df.columns
]

correlation = df[available].corr()

print(correlation.round(2).to_string())


# ---------------------------------------------------------
# 13. Potential ML features
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("13. POTENTIAL ML FEATURES")
print("=" * 75)

candidate_features = [
    "language",
    "workflow_name",
    "workflow_filename",
    "logs",
    "diff",
    "changed_files",
    "overall_jobs",
    "failed_jobs",
    "total_jobs",
    "total_steps",
    "total_failed_jobs",
    "total_failed_steps",
]

for feature in candidate_features:
    if feature in df.columns:
        print("[USE]", feature)


# ---------------------------------------------------------
# 14. Potential leakage / identifiers
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("14. FEATURES TO EXCLUDE / REVIEW")
print("=" * 75)

excluded_features = [
    "id",
    "repo_owner",
    "repo_name",
    "sha_fail",
    "sha_success",
    "commit_link",
]

for feature in excluded_features:
    if feature in df.columns:
        print("[REVIEW/EXCLUDE]", feature)


# ---------------------------------------------------------
# Final summary
# ---------------------------------------------------------

print("\n" + "=" * 75)
print("FEATURE INSPECTION COMPLETE")
print("=" * 75)

print("\nDerived features created:")
print("  log_length")
print("  diff_length")
print("  changed_file_count")
print("  failure_type_count")

print("\nNext step:")
print("Build preprocessing + multi-label training pipeline.")