# Experiment 6 – Infrastructure Provisioning Using Terraform and Docker

## 1. Aim

To implement Infrastructure as Code (IaC) using Terraform to provision, manage, and destroy Docker resources. In this experiment, Terraform is used to download an Nginx Docker image and create a web server container.

## 2. Objectives

- Understand the concept of Infrastructure as Code.
- Install and configure Terraform.
- Configure Terraform to communicate with Docker.
- Download a Docker image using Terraform.
- Create and manage a Docker container.
- Verify the deployed web server.
- Destroy the infrastructure using Terraform.

## 3. Software Requirements

- Windows 10 or Windows 11
- Docker Desktop for Windows
- Terraform CLI
- Visual Studio Code (recommended)
- PowerShell
- Web browser

## 4. Project Structure

```text
Experiment-6-Terraform/
│
├── main.tf
├── terraform.lock.hcl
└── README.md
```

`main.tf` contains the Terraform configuration.

`terraform.lock.hcl` records the selected provider version and should be retained in the project.

## 5. Installation and Setup

### Step 1: Install Docker Desktop

1. Download Docker Desktop from https://www.docker.com/products/docker-desktop/
2. Install Docker Desktop.
3. Start Docker Desktop.
4. Wait until the Docker Engine is running.

Verify Docker installation using PowerShell:

```powershell
docker --version
docker version
docker info
```

### Step 2: Install Terraform

Download Terraform for Windows from:

https://developer.hashicorp.com/terraform/install

Install the Windows AMD64 version on most Intel/AMD Windows computers. Add Terraform to the system PATH if the installer does not do so automatically.

Verify installation:

```powershell
terraform --version
```

### Step 3: Create the project folder

```powershell
mkdir Experiment-6-Terraform
cd Experiment-6-Terraform
```

Open the folder in Visual Studio Code:

```powershell
code .
```

## 6. Terraform Configuration

Create a file named `main.tf` and enter the following configuration:


terraform {
  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 3.0"
    }
  }
}

provider "docker" {}
or
provider "docker" {
host = "pipe:////./pipe/docker_engine"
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


**Note:** On Windows, Docker Desktop normally exposes its Docker Engine through the configured Docker context. The empty provider block allows the Docker provider to use the default connection configuration. Do not copy the macOS Unix socket path into this Windows configuration.

### Explanation of the configuration

- `terraform`: Defines the Terraform configuration and required provider.
- `required_providers`: Specifies the Docker provider.
- `provider "docker"`: Configures communication with Docker.
- `docker_image`: Downloads the Nginx image.
- `docker_container`: Creates a Docker container named `terraform-webserver`.
- `internal = 80`: Specifies the container's web server port.
- `external = 8084`: Exposes the web server on port 8084 of the host machine.

## 7. Execution of the Experiment

Open PowerShell in the project directory.

### Step 1: Initialize Terraform

```powershell
terraform init
```

This downloads the required Docker provider and initializes the working directory.

### Step 2: Format the configuration

```powershell
terraform fmt
```

This formats the Terraform configuration file.

### Step 3: Validate the configuration

```powershell
terraform validate
```

Expected output:

```text
Success! The configuration is valid.
```

### Step 4: Generate the execution plan

```powershell
terraform plan
```

Terraform displays the resources that will be created.

Expected summary:

```text
Plan: 2 to add, 0 to change, 0 to destroy.
```

The two resources are:

1. Docker Nginx image.
2. Docker web server container.

### Step 5: Apply the configuration

```powershell
terraform apply
```

Terraform displays the execution plan and asks for confirmation.

Enter:

```text
yes
```

Expected result:

```text
Apply complete! Resources: 2 added, 0 changed, 0 destroyed.
```

### Step 6: Verify the Docker container

```powershell
docker ps
```

Check that the container named `terraform-webserver` is running and that port 8084 is mapped to port 80.

### Step 7: Verify the web server

Open a web browser and visit:

http://localhost:8084

The Nginx welcome page should appear.

This confirms that the Docker container has been successfully created and the web server is accessible.

### Step 8: Inspect Terraform-managed resources

```powershell
terraform show
```

This displays the infrastructure currently managed by Terraform.

To list the resources in the Terraform state:

```powershell
terraform state list
```

Expected resources:

```text
docker_container.webserver
docker_image.nginx_image
```

### Step 9: Destroy the infrastructure

```powershell
terraform destroy
```

Terraform displays the resources scheduled for deletion and asks for confirmation.

Enter:

```text
yes
```

Expected result:

```text
Destroy complete! Resources: 2 destroyed.
```

The Terraform-managed container and image are removed.

## 8. Troubleshooting and Useful Commands

The following commands are useful when Terraform or Docker does not work as expected.

### A. Check whether Docker is running

```powershell
docker --version
docker version
docker info
docker ps
```

If Docker commands cannot connect to the daemon:

1. Open Docker Desktop.
2. Wait for the Docker Engine to start.
3. Run `docker info` again.

### B. Check Docker containers

Show running containers:

```powershell
docker ps
```

Show all containers, including stopped ones:

```powershell
docker ps -a
```

View container logs:

```powershell
docker logs terraform-webserver
```

Check the container's status:

```powershell
docker inspect terraform-webserver
```

### C. Check Docker context

List available Docker contexts:

```powershell
docker context ls
```

Inspect the current context:

```powershell
docker context inspect
```

Display the Docker endpoint:

```powershell
docker context inspect --format '{{.Endpoints.docker.Host}}'
```

If Docker is using the wrong context, inspect the available contexts and select the appropriate Docker Desktop context:

```powershell
docker context use desktop-linux
```

Only use that context name if it appears in your `docker context ls` output.

### D. Check Terraform installation and configuration

```powershell
terraform --version
terraform fmt
terraform validate
terraform providers
terraform plan
```

If the provider installation is outdated or needs refreshing:

```powershell
terraform init -upgrade
```

### E. Check Terraform state

List resources:

```powershell
terraform state list
```

Inspect a particular resource:

```powershell
terraform state show docker_container.webserver
```

Display the complete state:

```powershell
terraform show
```

### F. Resolve port conflicts

If port 8084 is already in use, check which process is using it:

```powershell
netstat -ano | findstr :8084
```

The last column displays the process ID (PID).

Identify the process:

```powershell
tasklist /FI "PID eq <PID>"
```

Alternatively, change the external port in `main.tf` to another unused port, such as 8085:

```hcl
ports {
  internal = 80
  external = 8085
}
```

Then execute:

```powershell
terraform plan
terraform apply
```

Open:

http://localhost:8085

### G. Docker image download problems

Check whether the Nginx image exists locally:

```powershell
docker images
```

Try downloading it manually:

```powershell
docker pull nginx:latest
```

Check Docker connectivity and internet access if the image download fails.

### H. Terraform state lock problems

If Terraform reports that the state is locked:

- Check whether another Terraform process is running.
- Wait for an active operation to finish.
- Do not manually delete Terraform state or lock files.
- Use `terraform force-unlock` only when you have verified that no active Terraform operation owns the lock and you have the correct lock ID.

```powershell
terraform force-unlock <LOCK_ID>
```

This command should only be used when necessary.

## 9. Important Troubleshooting Note – macOS Socket Issue Encountered During This Experiment

During the original implementation on macOS, Terraform initially failed with:

```text
Error: failed to create Docker client:
Error pinging Docker server.

Cannot connect to the Docker daemon at
unix:///var/run/docker.sock.
```

Docker itself was running, but Terraform was attempting to connect through an incorrect socket path.

We used:

```bash
docker ps
```

Then checked the actual Docker socket:

```bash
docker context inspect --format '{{.Endpoints.docker.Host}}'
```

The output was:

```text
unix:///Users/ajithrajp/.docker/run/docker.sock
```

We updated the Docker provider configuration on macOS:

```hcl
provider "docker" {
  host = "unix:///Users/ajithrajp/.docker/run/docker.sock"
}
```

After saving the configuration, we ran:

```bash
terraform validate
terraform apply
```

The Docker image and container were successfully created.

**Important:** This is a macOS-specific fix. Do not use this Unix socket path on Windows. The Windows configuration in Section 6 uses Docker Desktop's configured connection.

## 10. Complete Command Reference

| Purpose | Command |
|---|---|
| Check Terraform | `terraform --version` |
| Check Docker | `docker --version` |
| Check Docker Engine | `docker info` |
| List containers | `docker ps` |
| List all containers | `docker ps -a` |
| List Docker contexts | `docker context ls` |
| Inspect Docker context | `docker context inspect` |
| Initialize Terraform | `terraform init` |
| Upgrade providers | `terraform init -upgrade` |
| Format configuration | `terraform fmt` |
| Validate configuration | `terraform validate` |
| Generate execution plan | `terraform plan` |
| Apply configuration | `terraform apply` |
| Show infrastructure | `terraform show` |
| List Terraform resources | `terraform state list` |
| Inspect a resource | `terraform state show docker_container.webserver` |
| Destroy infrastructure | `terraform destroy` |

## 11. Result

Successfully implemented Infrastructure as Code using Terraform and Docker. The Nginx Docker image was downloaded, a web server container named `terraform-webserver` was provisioned, and the web server was verified through a browser using port 8084. Finally, all Terraform-managed resources were successfully destroyed using `terraform destroy`.
