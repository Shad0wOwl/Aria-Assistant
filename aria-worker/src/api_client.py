import requests

from .config import API_URL


class AriaApiClient:

    def __init__(self):
        self.base_url = API_URL
        self.session = requests.Session()
        self.timeout = 10

    def health_check(self):
        response = self.session.get(
            f"{self.base_url}/health",
            timeout=self.timeout
        )
        response.raise_for_status()
        return response.json()

    def get_pending_jobs(self):
        response = self.session.get(
            f"{self.base_url}/jobs",
            params={"status": "PENDING"},
            timeout=self.timeout
        )
        response.raise_for_status()
        return response.json()

    def update_job(self, job_id, status, progress):
        response = self.session.patch(
            f"{self.base_url}/jobs/{job_id}",
            json={
                "status": status,
                "progress": progress
            },
            timeout=self.timeout
        )
        response.raise_for_status()
        return response.json()
