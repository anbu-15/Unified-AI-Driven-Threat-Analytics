import time
import json
import random
from kafka import KafkaProducer

KAFKA_TOPIC = 'user_logs'
SERVER = 'localhost:9092'

print(f"🔥 Connecting to Kafka at {SERVER}...")
producer = KafkaProducer(
    bootstrap_servers=SERVER,
    value_serializer=lambda v: json.dumps(v).encode('utf-8')
)

users = ['alice', 'bob', 'admin', 'hacker']
actions = ['LOGIN', 'LOGOUT', 'VIEW_FILE', 'DOWNLOAD', 'MASS_DELETE', 'DB_DUMP']

print(f"🚀 Generating User Traffic -> Topic: {KAFKA_TOPIC}")

try:
    while True:
        # Create a Fake Log
        action = random.choice(actions)
        log = {
            "timestamp": str(time.time()),
            "username": random.choice(users),
            "action": action,
            "deviceId": f"DEV-{random.randint(100, 999)}",
            "location": "Chennai, IN"
        }

        producer.send(KAFKA_TOPIC, log)
        print(f"Sent User Log: {log['username']} -> {action}")
        
        time.sleep(3) # Wait 3 seconds

except KeyboardInterrupt:
    print("\n🛑 Stopped User Generator.")