from fastapi import FastAPI
from pydantic import BaseModel
from src.model_predictor import MaintenancePredictor

app = FastAPI(title="Industrial Predictive Maintenance AI Engine")
predictor = MaintenancePredictor()

@app.on_event("startup")
def load_assets():
    predictor.load_model()

class TelemetryPayload(BaseModel):
    temperature: float
    vibration: float
    operationalHours: int

@app.post("/predict")
def predict_metrics(data: TelemetryPayload):
    result = predictor.predict_failure(data.temperature, data.vibration, data.operationalHours)
    return result