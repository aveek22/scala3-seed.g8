# $name$

$description$

## Overview

This project is built with Scala 3 and includes a modern stack for building production-ready applications.

## Prerequisites

- Java 24+ (or compatible JDK)
- SBT $sbt_version$
- Docker (optional, for containerization)

## Project Structure

```
$name$/
├── build.sbt                 # Build configuration
├── Dockerfile                # Docker image definition
├── Makefile                  # Development tasks
├── src/
│   ├── main/
│   │   ├── scala/            # Application code
│   │   └── resources/        # Configuration files
│   └── test/
│       └── scala/            # Unit tests
├── it/                       # Integration tests module
│   └── src/test/scala/
└── docs/                     # Documentation & diagrams
```

## Getting Started

### Using Makefile

The project includes a Makefile for common tasks:

```sh
# Show available commands
make info

# Format and lint code
make lint

# Compile project
make compile

# Run unit tests
make test

# Run integration tests
make int-test

# Build fat JAR
make build

# Build Docker image
make docker-build
```

> **Note**:
> 1. Ensure you have Docker installed and running to use the `docker-build` command.
> 2. The docker image will be tagged as `your-project:latest`.

Generated from [scala3-seed.g8](https://github.com/aveek22/scala3-seed.g8)

