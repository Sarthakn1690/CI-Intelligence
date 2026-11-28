import joblib
import pandas as pd
from pathlib import Path


BASE_DIR = Path(__file__).resolve().parent.parent
MODEL_DIR = BASE_DIR / "models" / "tcp_ci"

MODEL = joblib.load(MODEL_DIR / "xgboost_model.pkl")
IMPUTER = joblib.load(MODEL_DIR / "imputer.pkl")
SCALER = joblib.load(MODEL_DIR / "scaler.pkl")


FEATURE_COLUMNS = [
    column
    for column in pd.read_csv(
        BASE_DIR / "data" / "raw" / "tcp_ci" / "dataset.csv",
        nrows=1
    ).columns
    if column not in {"Build", "Test", "Verdict", "Duration"}
]


def prioritize_tests(tests):

    df = pd.DataFrame(tests)

    if "Test" not in df.columns:
        raise ValueError("Test column is required")

    missing = [
        column
        for column in FEATURE_COLUMNS
        if column not in df.columns
    ]

    if missing:
        raise ValueError(
            f"Missing model features: {len(missing)}"
        )

    X = df[FEATURE_COLUMNS]

    X = IMPUTER.transform(X)
    X = SCALER.transform(X)

    probabilities = MODEL.predict_proba(X)

    failure_scores = probabilities[:, 1] + probabilities[:, 2]

    results = []

    for i, test_name in enumerate(df["Test"]):
        results.append({
            "test": str(test_name),
            "failure_score": round(
                float(failure_scores[i]), 4
            )
        })

    results.sort(
        key=lambda x: x["failure_score"],
        reverse=True
    )

    for priority, result in enumerate(results, start=1):
        result["priority"] = priority

    return results