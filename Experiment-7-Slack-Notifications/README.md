# Slack + Docker Container Stop Notifier

## 1. Aim

To develop a Docker-based notification system that monitors Docker container termination events and automatically sends notifications to a designated Slack channel using Slack Incoming Webhooks.

## 2. Requirements

- Docker Desktop
- Docker Compose
- Slack account
- Slack workspace
- Slack application with Incoming Webhooks enabled
- Windows PowerShell (or another terminal)

## 3. Project Structure

Create a folder named `Slack` and create the following files inside it:

```text
Slack/
│
├── Dockerfile
├── docker-compose.yml
├── .env
└── README.md
```

## 4. Slack Application Setup

### Step 1: Create a Slack channel

1. Open your Slack workspace.
2. Click the Add Channels option.
3. Create a new channel named `docker-alerts`.
4. Click Create.

### Step 2: Create a Slack application

1. Visit https://api.slack.com/apps
2. Click Create New App.
3. Select From an app manifest.
4. Select your workspace.
5. Choose the YAML tab.
6. Paste the following manifest:

```yaml
display_information:
  name: Docker Notifier

features:
  bot_user:
    display_name: Docker Notifier
    always_online: false

oauth_config:
  scopes:
    bot:
      - incoming-webhook

settings:
  org_deploy_enabled: false
  socket_mode_enabled: false
  token_rotation_enabled: false
```

7. Click Next and then Create.
8. Open App Settings.
9. Select Incoming Webhooks.
10. Enable Incoming Webhooks.
11. Click Add New Webhook to Workspace.
12. Select the `docker-alerts` channel.
13. Click Allow.
14. Copy the generated Webhook URL.

### Step 3: Test the Slack webhook

Open PowerShell and execute:

```powershell
curl.exe --json '{"text":"Slack webhook test successful"}' YOUR_WEBHOOK_URL
```

Replace `YOUR_WEBHOOK_URL` with the copied webhook URL.

If the response is `ok` and the message appears in Slack, the webhook is working.

## 5. Create the Docker Files

### File 1: Dockerfile

Create a file named `Dockerfile` and add:

```dockerfile
FROM docker:cli

RUN apk add --no-cache curl
```

Explanation:

- `FROM docker:cli` uses the Docker CLI image as the base image.
- `RUN apk add --no-cache curl` installs curl for sending HTTP requests to Slack.

### File 2: docker-compose.yml

Create a file named `docker-compose.yml` and add:

```yaml
services:
  notifier:
    build: .
    container_name: slack-notifier
    env_file:
      - .env
    volumes:
      - /var/run/docker.sock:/var/run/docker.sock
    restart: unless-stopped
    command: >
      sh -c 'docker events --filter event=die --format "{{.Actor.Attributes.name}} stopped" | while read m; do curl -sS --fail --json "{\"text\":\"$$m\"}" "$$SLACK_WEBHOOK_URL"; echo; done'
```

Explanation:

- `services` defines the services managed by Docker Compose.
- `notifier` is the name of our service.
- `build: .` builds the Docker image using the Dockerfile in the current directory.
- `container_name` assigns the name `slack-notifier`.
- `env_file` loads environment variables from the `.env` file.
- `volumes` mounts the Docker socket to allow communication with the host Docker daemon.
- `restart` automatically restarts the notifier if it exits unexpectedly.
- `command` listens for Docker container termination events and sends their names to Slack using curl.

### File 3: .env

Create a file named `.env` and add:

```env
SLACK_WEBHOOK_URL=https://hooks.slack.com/services/XXX/YYY/ZZZ
```

Replace the example URL with your actual Slack Incoming Webhook URL.

**Note:** Do not add quotes or spaces around the equals sign. Keep the webhook URL private.

## 6. Build and Run the Application

### Step 1: Open the project directory

Open PowerShell inside the project folder.

```powershell
cd Desktop\Slack
```

### Step 2: Verify the files

```powershell
dir
```

Ensure that Dockerfile, docker-compose.yml and .env are present.

### Step 3: Validate Docker Compose configuration

```powershell
docker compose config
```

This checks whether the Docker Compose YAML configuration is valid.

### Step 4: Build and start the notifier

```powershell
docker compose up --build
```

Docker builds the image, creates the notifier container and starts monitoring Docker events.

Keep this terminal running.

## 7. Test the Application

Open another PowerShell terminal.

### Test Case 1: Temporary container

Execute:

```powershell
docker run --rm --name test busybox echo hi
```

Expected Slack notification:

`test stopped`

### Test Case 2: Another temporary container

```powershell
docker run --rm --name hello busybox echo hi
```

Expected Slack notification:

`hello stopped`

### Test Case 3: Background container

Start a container:

```powershell
docker run -d --name myapp busybox sleep 300
```

Stop the container:

```powershell
docker stop myapp
```

Expected Slack notification:

`myapp stopped`

### Test Case 4: Custom Slack notification

Execute:

```powershell
curl.exe --json '{"text":"Lab demo successful"}' YOUR_WEBHOOK_URL
```

The custom message should appear in the `docker-alerts` Slack channel.

## 8. Stop the Application

1. Return to the terminal running Docker Compose.
2. Press `Ctrl + C`.
3. Execute:

```powershell
docker compose down
```

This stops and removes the notifier container.

If the `.env` file is modified, restart the notifier using:

```powershell
docker compose down
docker compose up --build
```

## 9. Result

Successfully implemented a Docker container monitoring system integrated with Slack using Incoming Webhooks.

Whenever a Docker container terminates, the Docker event listener detects the termination event, retrieves the container name and sends a notification to the configured Slack channel.

## 10. Conclusion

The experiment demonstrates the integration of Docker, Docker Compose, environment variables, shell commands and Slack Incoming Webhooks.

It provides a simple automated monitoring mechanism that helps developers receive immediate notifications about Docker container termination events without manually checking container status.

## 11. Viva Questions

**1. What is Docker?**

Docker is a platform used to develop, package and run applications inside containers.

**2. What is a Docker container?**

A container is a lightweight, isolated environment used to run an application and its dependencies.

**3. What is a Dockerfile?**

A Dockerfile contains instructions used to build a Docker image.

**4. What is Docker Compose?**

Docker Compose is a tool used to define and manage multi-container Docker applications using YAML files.

**5. What is a Docker image?**

A Docker image is a read-only template used to create containers.

**6. What is Slack Incoming Webhook?**

It is a URL that allows external applications to send messages to a Slack channel through HTTP requests.

**7. What is the purpose of the .env file?**

It stores environment variables such as the Slack Webhook URL.

**8. What is curl?**

Curl is a command-line tool used to transfer data using URLs and communicate with web services.

**9. What is the Docker socket?**

The Docker socket is a communication interface through which applications can interact with the Docker daemon.

**10. What does `docker events` do?**

It displays real-time events generated by the Docker daemon.

**11. What is the purpose of `--filter event=die`?**

It filters Docker events to display only container termination events.

**12. What is the purpose of `docker compose up --build`?**

It builds the required Docker image and starts the services defined in the Compose file.

**13. What is the purpose of `docker compose down`?**

It stops and removes the containers and networks created by Docker Compose.

**14. Why do we use `busybox`?**

BusyBox is a lightweight image containing common Unix utilities. We use it to create simple test containers.

**15. What is the purpose of `restart: unless-stopped`?**

It automatically restarts the container if it stops unexpectedly, unless it has been explicitly stopped by the user.

**16. What is the purpose of mounting `/var/run/docker.sock`?**

It allows the notifier container to communicate with the host Docker daemon and monitor Docker events.
