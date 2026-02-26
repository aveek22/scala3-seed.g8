PROJECT_NAME := $name$
COMMIT_HASH := $(shell git rev-parse --short HEAD)

.PHONY: info lint compile test int-test build docker-build

info:
	@echo "Available targets:"
	@echo "  lint:         Run linter"
	@echo "  compile:      Compile the project"
	@echo "  test:         Run tests"
	@echo "  int-test:     Run integration tests"
	@echo "  build:        Build the project"
	@echo "  docker-build: Build the docker image"

lint-tf:
	@echo "Linting Terraform files"
	@terraform fmt -recursive terraform/
	@if [ -n "\$(CODEBUILD_CI)" ] &&  [ -n "\$\$(git diff-index --name-only HEAD -- terraform/)" ]; then echo "Terraform files not linted! \n \$\$(git diff-index --name-only HEAD --)"; exit 1 ; fi

lint:
	@if [ -z "\$(CODEBUILD_CI)" ]; then sbt scalafixAll && sbt scalafmtAll scalafmtSbt ; else sbt "scalafixAll --check" && sbt scalafmtCheckAll scalafmtSbtCheck; fi

compile: lint
	@sbt "clean;compile"

test:
	@sbt clean test

int-test:
	@sbt integration/test

build: compile
	@sbt assembly

docker-build: build
	@echo "Building Docker image..."
	@DOCKER_BUILDKIT=1 docker buildx build --no-cache \
				--tag $(PROJECT_NAME):$(COMMIT_HASH) \
				--platform linux/arm64 .