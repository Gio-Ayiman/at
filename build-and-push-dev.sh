#!/bin/bash

DOCKERFILE_PATH="."
DOCKER_IMAGE_NAME="api-transaction"
DOCKER_IMAGE_TAG="dev"
DOCKER_REGISTRY="registry.gitlab.com/my-pvit-v2"

DOCKER_IMAGE="$DOCKER_REGISTRY/$DOCKER_IMAGE_NAME:$DOCKER_IMAGE_TAG"

echo "Building Docker image..."
docker build -t "$DOCKER_IMAGE" "$DOCKERFILE_PATH"

echo "Pushing Docker image to registry $DOCKER_IMAGE ..."
docker push "$DOCKER_IMAGE"