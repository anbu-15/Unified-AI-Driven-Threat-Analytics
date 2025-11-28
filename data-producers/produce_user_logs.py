import time
import json
import random
import os
from kafka import KafkaProducer

# SMART CONFIGURATION
KAFKA_SERVER = os.getenv('KAFKA_SERVER', 'localhost:9092')
TOPIC_NAME = 'user_logs'

print(f"🔥 Connecting to Kafka at: {KAFKA_SERVER}...")

try:
    producer = KafkaProducer(
        bootstrap_servers=KAFKA_SERVER,
        value_serializer=lambda v: json.dumps(v).encode('utf-8')
    )
except Exception as e:
    print(f"❌ Connection Failed! Is Kafka running? Error: {e}")
    exit(1)

print(f"🚀 Starting User Activity Generator -> Topic: {TOPIC_NAME}")

# Simulation Data
users = ['alice', 'bob', 'admin', 'hacker', 'charlie']
actions = ['LOGIN', 'LOGOUT', 'VIEW_FILE', 'DOWNLOAD', 'MASS_DELETE', 'DB_DUMP', 'LOGIN_FAIL']
locations = ['New York', 'London', 'Chennai', 'Mumbai', 'Tokyo']

try:
    while True:
        # 1. Randomly select data
        user = random.choice(users)
        action = random.choice(actions)
        
        # 2. Insider Threat Logic
        # Make 'hacker' or 'admin' do bad things more often
        if user == 'hacker':
            action = random.choice(['MASS_DELETE', 'DB_DUMP', 'LOGIN_FAIL'])

        # 3. Construct the JSON Log
        log = {
            "timestamp": str(time.time()),
            "username": user,
            "action": action,
            "deviceId": f"DEV-{random.randint(1000, 9999)}",
            "location": random.choice(locations)
        }

        # 4. Send to Kafka
        producer.send(TOPIC_NAME, log)
        
        # 5. Print to console
        status = "🔴 THREAT" if action in ['MASS_DELETE', 'DB_DUMP'] else "🟢 Normal"
        print(f"[{status}] User: {user} -> {action}")
        
        # 6. Wait a bit
        time.sleep(3) 

except KeyboardInterrupt:
    print("\n🛑 Stopped User Generator.")
    producer.close()