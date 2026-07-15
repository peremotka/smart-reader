from pydantic import BaseModel
from typing import List

class AnalysisRequest(BaseModel):
    text: str
    user_level: str

class WordToLearn(BaseModel):
    word: str
    count: int
    level: str

class Analysis(BaseModel):
    total_characters: int
    total_words_count: int
    complex_words_count: int

class AnalysisResponse(BaseModel):
    analytics: Analysis
    words_to_learn: List[WordToLearn]