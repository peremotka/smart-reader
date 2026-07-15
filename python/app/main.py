from fastapi import FastAPI
import requests
import os
from dotenv import load_dotenv
from app.schemas import AnalysisRequest, AnalysisResponse, Analysis
from app import preprocessor

load_dotenv()
JAVA_URL = os.getenv("JAVA_SERVICE_URL", "http://localhost:8080")

app = FastAPI()

@app.post("/analyze", response_model=AnalysisResponse)
def analyze_text(request: AnalysisRequest):
    return AnalysisResponse(
        analytics=Analysis(
            total_characters=1245,
            total_words_count=184,
            complex_words_count=3
        ),
        words_to_learn=[
            {"word": "pipeline", "count": 5, "level": "B1"},
            {"word": "obsolete", "count": 2, "level": "C1"}
        ]
    )

@app.get("/trigger-ping")
def ping():
    response = requests.post(f"{JAVA_URL}/ping", data="Hello from Python")
    return {"java_response": response.text}