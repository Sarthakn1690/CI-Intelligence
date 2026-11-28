import pandas as pd
from collections import Counter

FILE = "data/raw/ci_repair_dataset.parquet"

df = pd.read_parquet(FILE)


def flatten(values):
    result = []

    for value in values:
        if value is None:
            continue

        if hasattr(value, "tolist"):
            value = value.tolist()

        if isinstance(value, list):
            result.extend(value)
        else:
            result.append(value)

    return result


print("=" * 70)
print("DATASET")
print("=" * 70)

print("Rows:", len(df))
print("Columns:", len(df.columns))


# -------------------------------------------------------
# ERROR TYPE
# -------------------------------------------------------

print("\n" + "=" * 70)
print("ERROR TYPE DISTRIBUTION")
print("=" * 70)

values = flatten(df["error_type"])

for label, count in Counter(values).most_common():
    print(f"{label}: {count}")


# -------------------------------------------------------
# FAILURE TYPES
# -------------------------------------------------------

print("\n" + "=" * 70)
print("FAILURE TYPE DISTRIBUTION")
print("=" * 70)

values = flatten(df["failure_types"])

for label, count in Counter(values).most_common():
    print(f"{label}: {count}")


# -------------------------------------------------------
# FAILURE SUBTYPES
# -------------------------------------------------------

print("\n" + "=" * 70)
print("FAILURE SUBTYPE STATISTICS")
print("=" * 70)

values = flatten(df["failure_subtypes"])

counter = Counter(values)

print("Total subtype occurrences:", len(values))
print("Unique subtypes:", len(counter))
print("Subtypes occurring once:", sum(1 for x in counter.values() if x == 1))
print("Subtypes occurring >= 5 times:", sum(1 for x in counter.values() if x >= 5))

print("\nTop 30 subtypes:")

for label, count in counter.most_common(30):
    print(f"{label}: {count}")


# -------------------------------------------------------
# CHANGED FILES
# -------------------------------------------------------

print("\n" + "=" * 70)
print("CHANGED FILE STATISTICS")
print("=" * 70)

files = flatten(df["changed_files"])

counter = Counter(files)

print("Total changed-file entries:", len(files))
print("Unique changed files:", len(counter))

print("\nTop 20 changed files:")

for label, count in counter.most_common(20):
    print(f"{label}: {count}")


# -------------------------------------------------------
# MULTI-LABEL STATISTICS
# -------------------------------------------------------

print("\n" + "=" * 70)
print("MULTI-LABEL STATISTICS")
print("=" * 70)

failure_counts = []

for value in df["failure_types"]:
    if hasattr(value, "tolist"):
        value = value.tolist()

    if isinstance(value, list):
        failure_counts.append(len(value))
    else:
        failure_counts.append(1)

print("Average failure types per CI run:",
      sum(failure_counts) / len(failure_counts))

print("Runs with multiple failure types:",
      sum(x > 1 for x in failure_counts))

print("Runs with one failure type:",
      sum(x == 1 for x in failure_counts))