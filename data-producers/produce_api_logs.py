import time
import json
import random
from kafka import KafkaProducer

KAFKA_TOPIC = 'api_logs'
SERVER = 'localhost:9092'

print(f"🔥 Connecting to Kafka at {SERVER}...")
producer = KafkaProducer(
    bootstrap_servers=SERVER,
    value_serializer=lambda v: json.dumps(v).encode('utf-8')
)

endpoints = ['/login', '/home', '/user/profile', '/pay/transfer', '/admin/delete']
methods = ['GET', 'POST', 'PUT', 'DELETE']

print(f"🚀 Generating API Traffic -> Topic: {KAFKA_TOPIC}")

try:
    while True:
        # Create a Fake Log
        endpoint = random.choice(endpoints)
        log = {
            "timestamp": str(time.time()),
            "endpoint": endpoint,
            "method": random.choice(methods),
            "responseCode": 200,
            "sourceIp": f"192.168.1.{random.randint(1, 255)}",
            "latency": random.randint(20, 500)  # Random speed
        }

        producer.send(KAFKA_TOPIC, log)
        print(f"Sent API Log: {log['method']} {endpoint} (Lat: {log['latency']}ms)")
        
        time.sleep(2) # Wait 2 seconds

except KeyboardInterrupt:
    print("\n🛑 Stopped API Generator.")