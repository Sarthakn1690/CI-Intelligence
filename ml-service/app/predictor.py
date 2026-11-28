import joblib
import pandas as pd
from pathlib import Path
from scipy.sparse import hstack

BASE_DIR = Path(__file__).resolve().parent.parent
MODEL_DIR = BASE_DIR / "models" / "ci_failure"

model = joblib.load(MODEL_DIR / "xgboost_model.pkl")
vectorizers = joblib.load(MODEL_DIR / "tfidf_vectorizers.pkl")

TEXT_COLS = [
    "logs_text",
    "diff_text",
    "changed_files_text",
    "workflow_text",
    "language"
]

NUM_COLS = [
    "total_jobs",
    "total_steps",
    "total_failed_jobs",
    "total_failed_steps"
]

LABELS = [
    "Assertion Error",
    "Code Formatting",
    "Configuration Error",
    "Dependency Issues",
    "Doc/Docstring",
    "Environment Error",
    "Linting",
    "Package Install Error",
    "Runtime Error",
    "Syntax Error",
    "Test Failure",
    "Type Checking"
]


def predict(data):
    df = pd.DataFrame([data])

    text_features = []

    for col in TEXT_COLS:
        text_features.append(
            vectorizers[col].transform(
                df[col].fillna("").astype(str)
            )
        )

    numeric_features = df[NUM_COLS].fillna(0).values

    features = hstack(text_features + [numeric_features])

    probabilities = model.predict_proba(features)[0]

    predictions = [
        {
            "label": LABELS[i],
            "probability": round(float(probabilities[i]), 4)
        }
        for i in range(len(LABELS))
        if probabilities[i] >= 0.2
    ]

    predictions.sort(
        key=lambda x: x["probability"],
        reverse=True
    )

    return predictions