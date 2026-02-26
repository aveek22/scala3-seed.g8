# scala3-seed.g8

An opinionated Scala 3 Giter8 template for modern Scala applications with batteries included for developing streaming applications with Apache Kafka and Kafka Streams.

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

> **Note**: 
> 1. Ensure you have Docker installed and running to use the `docker-build` command.
> 2. The docker image will be tagged as `your-project:latest`.

## Testing

The template includes comprehensive test examples:

### Unit Tests
- **MainApplicationTest**: Basic application testing

### Integration Tests
- **MainApplicationItTest**: Basic application testing


## Customizing Dependencies

The template comes with a comprehensive set of dependencies. Edit `build.sbt` to:
- Comment out unused libraries
- Add new dependencies
- Update versions

Check latest versions at:
- [Maven Repository](https://mvnrepository.com/)
- [Maven Central](https://search.maven.org/)

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

