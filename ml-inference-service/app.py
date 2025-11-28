from flask import Flask, request, jsonify
import random

app = Flask(__name__)

@app.route('/predict', methods=['POST'])
def predict():
    try:
        data = request.json
        log_data = data.get('data', {})
        log_type = data.get('type', 'unknown')

        # DEFAULT: Slightly risky baseline (for demo / UI)
        anomaly_score = random.uniform(0.15, 0.35)

        # API LOGIC
        if log_type == 'api':
            endpoint = log_data.get('endpoint', '')
            latency = log_data.get('latency', 0)

            if 'admin' in endpoint or latency > 350:
                anomaly_score = random.uniform(0.85, 0.99)
            elif 'pay' in endpoint:
                anomaly_score = random.uniform(0.55, 0.75)

        # USER LOGIC
        elif log_type == 'user':
            action = log_data.get('action', '')

            if action in ['MASS_DELETE', 'DB_DUMP']:
                anomaly_score = random.uniform(0.90, 0.99)
            elif action == 'LOGIN_FAIL':
                anomaly_score = random.uniform(0.60, 0.80)

        return jsonify({"score": anomaly_score})

    except Exception as e:
        print("ERROR:", e)
        return jsonify({"score": 0.0})

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)
