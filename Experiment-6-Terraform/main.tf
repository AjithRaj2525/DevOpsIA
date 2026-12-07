
terraform {
  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 3.0"
    }
  }
}

provider "docker" {
  host = "unix:///Users/ajithrajp/.docker/run/docker.sock"
}

resource "docker_image" "nginx_image" {
  name         = "nginx:latest"
  keep_locally = false
}

resource "docker_container" "webserver" {
  name  = "terraform-webserver"
  image = docker_image.nginx_image.image_id

  ports {
    internal = 80
    external = 8084
  }
}