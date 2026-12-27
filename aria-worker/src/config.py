import os
from pathlib import Path
from dotenv import load_dotenv

BASE_DIR = Path(__file__).resolve().parent.parent

load_dotenv(BASE_DIR / ".env")

API_URL = os.getenv(
    "ARIA_API_URL",
    "http://localhost:8080/api"
).rstrip("/")

WORKER_NAME = os.getenv(
    "ARIA_WORKER_NAME",
    "local-worker-01"
)

POLL_INTERVAL = int(
    os.getenv("ARIA_POLL_INTERVAL", "5")
)

OUTPUT_DIR = BASE_DIR / os.getenv(
    "ARIA_OUTPUT_DIR",
    "output"
)

OUTPUT_DIR.mkdir(parents=True, exist_ok=True)
