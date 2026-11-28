from fastapi import FastAPI
from pydantic import BaseModel
from .predictor import predict
from .tcp_predictor import prioritize_tests

app = FastAPI(
    title="CI Intelligence ML Service",
    version="1.0.0"
)


class CIInput(BaseModel):
    logs_text: str = ""
    diff_text: str = ""
    changed_files_text: str = ""
    workflow_text: str = ""
    language: str = ""
    total_jobs: int = 0
    total_steps: int = 0
    total_failed_jobs: int = 0
    total_failed_steps: int = 0


@app.get("/health")
def health():
    return {"status": "healthy"}


@app.post("/predict")
def prediction(data: CIInput):
    return {
        "predictions": predict(data.model_dump())
    }


@app.post("/prioritize")
def prioritize(data: list[dict]):
    return {
        "results": prioritize_tests(data)
    }