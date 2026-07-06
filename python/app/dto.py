from pydantic import BaseModel
from typing import List

class AnalysisRequest(BaseModel):
    text: str
    user_level: str
