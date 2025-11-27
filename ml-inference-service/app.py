from flask import Flask, request, jsonify
import random
import time

app = Flask(__name__)

print("🤖 Initializing AI Models (Isolation Forest & K-Means)...")
# In a real scenario, you would load models here:
# model = joblib.load('models/api_model.pkl')

@app.route('/predict', methods=['POST'])
def predict():
    try:
        data = request.json
        log_data = data.get('data', {})
        log_type = data.get('type', 'unknown')

        # --- SIMULATION LOGIC FOR DEMO ---
        # We simulate scores because training models takes time.
        
        anomaly_score = 0.1  # Default: Safe (Low score)

        # 1. API THREAT LOGIC (Simulating Isolation Forest)
        if log_type == 'api':
            endpoint = log_data.get('endpoint', '')
            latency = log_data.get('latency', 0)
            
            # Attack Scenario: High Latency or Sensitive Endpoint
            if '/admin/delete' in endpoint or latency > 400:
                anomaly_score = 0.95  # CRITICAL THREAT
            elif '/pay/transfer' in endpoint:
                anomaly_score = 0.6   # MEDIUM RISK
            else:
                anomaly_score = random.uniform(0.0, 0.3) # Normal traffic

        # 2. USER THREAT LOGIC (Simulating K-Means)
        elif log_type == 'user':
            action = log_data.get('action', '')
            
            # Attack Scenario: Suspicious Action
            if action == 'MASS_DELETE' or action == 'DB_DUMP':
                anomaly_score = 0.98  # CRITICAL THREAT
            elif action == 'LOGIN_FAIL':
                anomaly_score = 0.75  # HIGH RISK
            else:
                anomaly_score = random.uniform(0.0, 0.2) # Normal

        response = {
            "score": anomaly_score,
            "status": "ANOMALY" if anomaly_score > 0.7 else "NORMAL"
        }
        
        print(f"[{log_type.upper()}] Processed. Score: {anomaly_score:.2f}")
        return jsonify(response)

    except Exception as e:
        print(f"Error: {e}")
        return jsonify({"score": 0.0, "error": str(e)})
if __name__ == '__main__':
    print("🚀 ML Service Running on http://0.0.0.0:5000")
    app.run(host='0.0.0.0', port=5000)