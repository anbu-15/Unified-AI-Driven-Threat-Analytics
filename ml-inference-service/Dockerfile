# Use Python 3.11 (Stable)
FROM python:3.11-slim

WORKDIR /app

# Copy requirements and install dependencies
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copy the app code
COPY app.py .

# Expose the Flask port
EXPOSE 5000

# Run the app
CMD ["python", "app.py"]