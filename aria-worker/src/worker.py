import time
import requests

from .api_client import AriaApiClient
from .config import POLL_INTERVAL, WORKER_NAME


class AriaWorker:

    def __init__(self):
        self.client = AriaApiClient()
        self.name = WORKER_NAME

    def start(self):
        print(f"[ARIA] Worker {self.name} is running")

        while True:
            try:
                jobs = self.client.get_pending_jobs()

                if jobs:
                    self.process_job(jobs[0])
                else:
                    print("[ARIA] Waiting for jobs...")

            except requests.RequestException as error:
                print(f"[ERROR] API connection: {error}")

            time.sleep(POLL_INTERVAL)

    def process_job(self, job):
        job_id = job["id"]

        print(f"[JOB] Starting: {job['topic']}")

        try:
            self.client.update_job(
                job_id, "GENERATING_SCRIPT", 10
            )
            print("[JOB] Generating script...")
            time.sleep(3)

            self.client.update_job(
                job_id, "GENERATING_ASSETS", 35
            )
            print("[JOB] Generating assets...")
            time.sleep(3)

            self.client.update_job(
                job_id, "RENDERING", 75
            )
            print("[JOB] Rendering video...")
            time.sleep(3)

            self.client.update_job(
                job_id, "READY", 100
            )
            print("[JOB] Production simulation completed!")

        except Exception as error:
            print(f"[ERROR] Job failed: {error}")

            try:
                self.client.update_job(
                    job_id, "FAILED", 0
                )
            except requests.RequestException as api_error:
                print(f"[ERROR] Cannot update job: {api_error}")
