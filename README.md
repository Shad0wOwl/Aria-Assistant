# Aria Studio

Aria Studio is a hybrid AI-powered content production
platform designed to automate the creation, editing,
and publishing of short-form videos.

## Project Goals

- Automated AI script generation
- AI-generated visual and audio assets
- Automated video editing and rendering
- Multi-channel content management
- Scheduled social media publishing
- Performance analytics
- Hybrid local and cloud processing
- Production cost optimization

## Architecture

- aria-backend — Java / Spring Boot REST API
- aria-worker — Python production worker
- aria-brain — Experimental AI model
- aria-dashboard — Planned web interface
- infrastructure — Planned deployment configuration

## Technology Stack

- Java 21
- Spring Boot 4
- Python 3.12
- FFmpeg
- REST API
- React and TypeScript (planned)
- PostgreSQL (planned)
- Redis (planned)
- Docker (planned)

## Current Progress

- [x] Development environment
- [x] Spring Boot backend
- [x] Production job model
- [x] In-memory job repository
- [x] Production job service
- [x] REST API
- [x] Python worker
- [x] Backend-worker communication
- [x] Production workflow simulation
- [ ] AI script generation
- [ ] Scene generation
- [ ] Image generation
- [ ] Voice generation
- [ ] Subtitle synchronization
- [ ] Video rendering
- [ ] Web dashboard
- [ ] Persistent database
- [ ] Secure worker job assignment
- [ ] YouTube integration
- [ ] Instagram integration
- [ ] TikTok integration
- [ ] Analytics
- [ ] Cloud deployment

## Running Locally

### Backend

    cd aria-backend
    .\mvnw.cmd spring-boot:run

### Worker

    cd aria-worker
    py -3.12 -m venv .venv
    .\.venv\Scripts\Activate.ps1
    pip install -r requirements.txt
    Copy-Item .env.example .env
    python -m src.main

## Development Status

Early development / MVP.

The current production workflow is a simulation.
Actual AI content generation and video rendering
are not implemented yet.

The API is intended for local development only.
Production jobs are currently stored in memory.

## Author

ShadowOwl
