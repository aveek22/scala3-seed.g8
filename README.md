# scala3-seed.g8

An opinionated Scala 3 Giter8 template for modern Scala applications with batteries included.

## Features

✨ **Modern Scala Stack**
- Scala 3.8.1 with latest language features
- SBT 1.12.2 build tool
- Code formatting with Scalafmt
- Code quality with Scalafix

🔧 **Production Ready**
- Docker support with multi-stage builds
- Makefile for common development tasks
- Comprehensive test setup (unit & integration)
- Assembly plugin for fat JAR creation

📦 **Rich Library Ecosystem**
- **Streaming**: Apache Kafka, Kafka Streams
- **HTTP**: Http4s for functional HTTP
- **Configuration**: PureConfig for type-safe config
- **JSON**: Jsoniter-scala for high-performance JSON
- **Logging**: Logback with Logstash encoder
- **Metrics**: Prometheus client
- **Cloud**: AWS SDK support
- **Testing**: ScalaTest, ScalaMock, Testcontainers

## Quick Start

Run this command from your terminal to generate a new project:

```sh
sbt new aveek22/scala3-seed.g8
```

You'll be prompted for:
- **name**: Your project name (e.g., my-awesome-app)
- **organization**: Your organization (e.g., com.mycompany)
- **package**: Base package name (e.g., com.mycompany.app)
- **version**: Initial version (default: 0.1.0)
- **scala_version**: Scala version (default: 3.8.1)
- **sbt_version**: SBT version (default: 1.12.2)

### Creating from Specific Branch

To create a new project from a development branch:

```sh
sbt new aveek22/scala3-seed.g8 --branch your-development-branch
```

## Project Structure

```
your-project/
├── build.sbt                 # Build configuration
├── Dockerfile                # Docker image definition
├── Makefile                  # Development tasks
├── project/
│   ├── build.properties      # SBT version
│   └── plugins.sbt           # SBT plugins
├── src/
│   ├── main/
│   │   └── scala/            # Application code
│   └── test/
│       └── scala/            # Unit tests
└── it/
    └── src/test/scala/       # Integration tests
```

## Development Workflow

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

## Testing

The template includes comprehensive test examples:

### Unit Tests
- **MainApplicationSpec**: Basic application testing
- **GreetingControllerSpec**: Mock-based testing with ScalaMock

### Integration Tests
- **KafkaIntegrationSpec**: Kafka testing with Testcontainers
- **HttpRoutesIntegrationSpec**: HTTP4s route testing

Run tests:
```sh
# Unit tests
sbt test

# Integration tests
sbt integration/test

# All tests
make test && make int-test
```

## Code Quality

### Formatting
The template uses Scalafmt with Scala 3 dialect:
```sh
sbt scalafmtAll          # Format all code
sbt scalafmtCheck        # Check formatting
```

### Linting
Scalafix rules included:
- OrganizeImports
- RedundantSyntax
- NoValInForComprehension
- ExplicitResultTypes

```sh
sbt scalafixAll          # Apply fixes
sbt "scalafixAll --check" # Check only
```

## Docker Support

Build and run with Docker:
```sh
# Build the assembly JAR
sbt assembly

# Build Docker image
docker build -t your-app:latest .

# Run container
docker run -p 8080:8080 your-app:latest
```

## Customizing Dependencies

The template comes with a comprehensive set of dependencies. Edit `build.sbt` to:
- Comment out unused libraries
- Add new dependencies
- Update versions

Check latest versions at:
- [Maven Repository](https://mvnrepository.com/)
- [Maven Central](https://search.maven.org/)

## License

[Specify your license here]

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

