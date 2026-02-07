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

### Development

```sh
# Compile the project
sbt compile

# Run the application
sbt run

# Run tests
sbt test

# Run integration tests
sbt integration/test

# Build assembly JAR
sbt assembly
```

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

## Code Quality

### Formatting
Format code with Scalafmt:
```sh
sbt scalafmtAll          # Format all code
sbt scalafmtCheck        # Check formatting
```

### Linting
Run Scalafix rules:
```sh
sbt scalafixAll          # Apply fixes
sbt "scalafixAll --check" # Check only
```

### Running Both
```sh
make lint                # Format and lint (or check in CI)
```

## Testing

### Unit Tests
Located in `src/test/scala/`, includes:
- Basic application tests
- Mock-based testing examples

```sh
sbt test
```

### Integration Tests
Located in `it/src/test/scala/`, includes:
- Kafka integration tests with Testcontainers
- HTTP routes testing

```sh
sbt integration/test
```

## Building

### Create Fat JAR
```sh
sbt assembly
```
Output: `target/scala-$scala_version$/$name$-assembly.jar`

### Docker Image
```sh
# First build the assembly
sbt assembly

# Then build the image
docker build -t $name$:$version$ .

# Run the container
docker run -p 8080:8080 $name$:$version$
```

## Configuration

Application configuration is managed through:
- **PureConfig**: Type-safe configuration loading
- **application.conf**: Main configuration file (add to `src/main/resources/`)

## Dependencies

This project includes:

### Core Libraries
- **Kafka Streams**: Stream processing
- **Http4s**: Functional HTTP server
- **PureConfig**: Type-safe configuration
- **Jsoniter-scala**: High-performance JSON

### Observability
- **Logback**: Logging framework
- **Logstash encoder**: Structured logging
- **Prometheus client**: Metrics

### Testing
- **ScalaTest**: Testing framework
- **ScalaMock**: Mocking library
- **Testcontainers**: Integration testing with containers

### AWS Support
- **AWS SDK**: IMDS and Apache client

## Monitoring

The template includes Prometheus metrics support. Add metrics to your application:

```scala
import io.prometheus.client.Counter

val requestCounter = Counter.build()
    .name("requests_total")
    .help("Total requests")
    .register()

requestCounter.inc()
```

## Documentation

PlantUML diagrams can be added to `docs/diagrams/`. Example included:

![Sample Diagram](./docs/diagrams/01-sample-diagram.svg)

## License

[Specify your license]

## Contributing

[Add contribution guidelines]

---

Generated from [scala3-seed.g8](https://github.com/aveek22/scala3-seed.g8)

