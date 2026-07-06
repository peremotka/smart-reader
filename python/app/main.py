from fastapi import FastAPI
import requests
import os
import preprocessor
from app.preprocessor import generate_analytical_report
from app.dto import AnalysisRequest

load_dotenv()
JAVA_URL = os.getenv("JAVA_SERVICE_URL", "http://localhost:8080")

app = FastAPI()

@app.post("/analyze")
def analyze_text(request: ResponseDto):
    return {
        "analytics": {
            "total_characters": 1245,
            "total_words_count": 184,
            "complex_words_count": 3
        },
        "words_to_learn": [
            {
                "word": "pipeline",
                "count": 5,
                "level": "B1"
            },
            {
                "word": "obsolete",
                "count": 2,
                "level": "C1"
            },
            {
                "word": "mitigate",
                "count": 1,
                "level": "B2"
            }
        ]
    }

@app.get("/trigger-ping")
def ping():
    response = requests.post(f"{JAVA_URL}/ping", data="Hello from Python")
    return {"java_response": response.text}