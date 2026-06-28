import numpy as np
from sklearn.ensemble import RandomForestClassifier
import joblib
import os

class MaintenancePredictor:
    def __init__(self):
        self.model = RandomForestClassifier(n_estimators=100, random_state=42)
        
    def bootstrap_train(self):
        """Simulates historical training data for manufacturing equipment"""
        # Features: [Temperature (°C), Vibration Amplitude (mm/s), Operational Hours]
        normal_ops = np.random.normal(loc=[65, 2.5, 200], scale=[5, 0.5, 50], size=(500, 3))
        fail_ops = np.random.normal(loc=[92, 6.8, 850], scale=[8, 1.2, 120], size=(50, 3))
        
        X = np.vstack((normal_ops, fail_ops))
        y = np.hstack((np.zeros(500), np.ones(50))) # 0 = Safe, 1 = Risk of Failure
        
        self.model.fit(X, y)
        joblib.dump(self.model, "maintenance_model.joblib")

    def load_model(self):
        if not os.path.exists("maintenance_model.joblib"):
            self.bootstrap_train()
        self.model = joblib.load("maintenance_model.joblib")

    def predict_failure(self, temperature: float, vibration: float, hours: int) -> dict:
        features = np.array([[temperature, vibration, hours]])
        prediction = self.model.predict(features)[0]
        probability = self.model.predict_proba(features)[0][1]
        
        return {
            "failure_risk_detected": bool(prediction == 1),
            "failure_probability": round(float(probability), 4)
        }