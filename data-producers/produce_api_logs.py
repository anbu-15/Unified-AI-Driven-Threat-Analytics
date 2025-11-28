import time
import json
import random
import os
from kafka import KafkaProducer

# SMART CONFIGURATION:
# If running in Docker, it uses the env variable 'KAFKA_SERVER'.
# If running on Laptop, it defaults to 'localhost:9092'.
KAFKA_SERVER = os.getenv('KAFKA_SERVER', 'localhost:9092')
TOPIC_NAME = 'api_logs'

print(f"🔥 Connecting to Kafka at: {KAFKA_SERVER}...")

try:
    producer = KafkaProducer(
        bootstrap_servers=KAFKA_SERVER,
        value_serializer=lambda v: json.dumps(v).encode('utf-8')
    )
except Exception as e:
    print(f"❌ Connection Failed! Is Kafka running? Error: {e}")
    exit(1)

print(f"🚀 Starting API Traffic Generator -> Topic: {TOPIC_NAME}")
print("Press Ctrl+C to stop.")

# Simulation Data
endpoints = ['/login', '/home', '/user/profile', '/pay/transfer', '/admin/delete', '/dashboard', '/api/v1/data']
methods = ['GET', 'POST', 'PUT', 'DELETE']

try:
    while True:
        # 1. Randomly select data
        endpoint = random.choice(endpoints)
        method = random.choice(methods)
        latency = random.randint(10, 600) # Latency in ms (random speed)

        # 2. Attack Simulation Logic
        # Make attacks happen occasionally so you can see the difference
        if endpoint == '/admin/delete':
            method = 'POST' # Force dangerous method for admin
        
        # 3. Construct the JSON Log
        log = {
            "timestamp": str(time.time()),
            "endpoint": endpoint,
            "method": method,
            "responseCode": 200,
            "sourceIp": f"192.168.1.{random.randint(1, 255)}",
            "latency": latency
        }

        # 4. Send to Kafka
        producer.send(TOPIC_NAME, log)
        
        # 5. Print to console so you know it's working
        status = "🔴 ATTACK" if endpoint == '/admin/delete' or latency > 400 else "🟢 Normal"
        print(f"[{status}] Sent: {method} {endpoint} ({latency}ms)")
        
        # 6. Wait a bit (Control the speed)
        time.sleep(2) 

except KeyboardInterrupt:
    print("\n🛑 Stopped API Generator.")
    producer.close()