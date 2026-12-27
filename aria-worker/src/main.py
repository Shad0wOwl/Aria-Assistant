from .worker import AriaWorker


def main():
    worker = AriaWorker()

    try:
        worker.start()
    except KeyboardInterrupt:
        print("\n[ARIA] Worker stopped")


if __name__ == "__main__":
    main()
