# Experiment 9: Container Orchestration and Scaling with Kubernetes

## 1. Aim

To deploy containerized applications onto a Kubernetes cluster using Deployment and Service manifests, and implement automatic scaling, load balancing, and high availability using Kubernetes Horizontal Pod Autoscaler (HPA).

## 2. Software Requirements

- Docker Desktop
- Minikube
- Kubernetes CLI (kubectl)
- Visual Studio Code
- Internet connection

## 3. Technologies Used

- Kubernetes
- Docker
- Minikube
- Nginx
- YAML
- Metrics Server

## 4. Project Structure

```text
Experiment-9-Kubernetes/
│
├── deployment.yaml
├── service.yaml
├── hpa.yaml
└── README.md
```

## 5. Step-by-Step Implementation

### Step 1: Start Kubernetes Cluster

Start Docker Desktop and execute:

```bash
minikube start --driver=docker
```

Verify the Kubernetes node:

```bash
kubectl get nodes
```

The node status should be `Ready`.

### Step 2: Enable Metrics Server

Enable Metrics Server to monitor CPU and memory utilization.

```bash
minikube addons enable metrics-server
```

Verify:

```bash
kubectl get pods -n kube-system
```

### Step 3: Create Deployment Manifest

Create `deployment.yaml`:

```yaml
apiVersion: apps/v1
kind: Deployment

metadata:
  name: myapp

spec:
  replicas: 1

  selector:
    matchLabels:
      app: myapp

  template:
    metadata:
      labels:
        app: myapp

    spec:
      containers:
        - name: nginx
          image: nginx:latest
          ports:
            - containerPort: 80

          resources:
            requests:
              cpu: 100m
              memory: 128Mi
            limits:
              cpu: 500m
              memory: 256Mi
```

Apply the Deployment:

```bash
kubectl apply -f deployment.yaml
```

Verify:

```bash
kubectl get deployments
kubectl get pods
```

### Step 4: Create Service Manifest

Create `service.yaml`:

```yaml
apiVersion: v1
kind: Service

metadata:
  name: myapp

spec:
  type: NodePort

  selector:
    app: myapp

  ports:
    - port: 80
      targetPort: 80
      protocol: TCP
```

Apply the Service:

```bash
kubectl apply -f service.yaml
```

Verify:

```bash
kubectl get services
```

Access the application:

```bash
minikube service myapp --url
```

Open the generated URL in a browser. The Nginx welcome page should appear.

### Step 5: Configure Automatic Scaling

Create `hpa.yaml`:

```yaml
apiVersion: autoscaling/v2
kind: HorizontalPodAutoscaler

metadata:
  name: myapp

spec:
  scaleTargetRef:
    apiVersion: apps/v1
    kind: Deployment
    name: myapp

  minReplicas: 1
  maxReplicas: 5

  metrics:
    - type: Resource
      resource:
        name: cpu
        target:
          type: Utilization
          averageUtilization: 50
```

Apply the HPA:

```bash
kubectl apply -f hpa.yaml
```

Verify:

```bash
kubectl get hpa
```

Configuration:

| Parameter | Value |
|---|---|
| Minimum replicas | 1 |
| Maximum replicas | 5 |
| CPU utilization target | 50% |

### Step 6: Generate Application Load

Open another terminal and execute:

```bash
kubectl run -it --rm load-generator --image=busybox:1.36 --restart=Never -- /bin/sh
```

Inside the container, execute:

```sh
while true; do wget -q -O- http://myapp; done
```

This continuously sends HTTP requests to the Nginx application through the Kubernetes Service.

### Step 7: Monitor Automatic Scaling

Open another terminal and execute:

Monitor pods:

```bash
kubectl get pods -w
```

Monitor CPU usage:

```bash
kubectl top pods
```

Monitor Horizontal Pod Autoscaler:

```bash
kubectl get hpa -w
```

Kubernetes can increase the number of application pods when CPU utilization exceeds the configured target.

The number of replicas can increase up to five.

Note: Nginx is lightweight. The generated HTTP requests may not create sufficient CPU load to trigger scaling. Actual scaling depends on measured CPU utilization.

### Step 8: Stop the Load Generator

Press `Ctrl + C` in the terminal running BusyBox.

Monitor the HPA:

```bash
kubectl get hpa
```

Kubernetes can gradually reduce the number of replicas when CPU utilization decreases.

### Step 9: Verify Kubernetes Resources

Execute:

```bash
kubectl get all
```

Check Deployment details:

```bash
kubectl describe deployment myapp
```

Check Service details:

```bash
kubectl describe service myapp
```

Check HPA details:

```bash
kubectl describe hpa myapp
```

### Step 10: Clean Up Resources

Delete the HPA:

```bash
kubectl delete hpa myapp
```

Delete the Service:

```bash
kubectl delete service myapp
```

Delete the Deployment:

```bash
kubectl delete deployment myapp
```

Verify cleanup:

```bash
kubectl get all
```

Stop Minikube:

```bash
minikube stop
```

## 6. Important Kubernetes Concepts

**Deployment:** Manages application pods and maintains the desired number of replicas.

**Service:** Provides a stable network endpoint and distributes traffic among matching pods.

**Metrics Server:** Collects resource utilization metrics from Kubernetes nodes and pods.

**Horizontal Pod Autoscaler:** Automatically adjusts the number of application replicas based on resource utilization.

**Minikube:** Runs a local Kubernetes cluster for development and testing.

## 7. Result

Successfully deployed an Nginx containerized application on a Minikube Kubernetes cluster using Deployment and Service manifests.

Configured Horizontal Pod Autoscaler with a CPU utilization target of 50% and a replica range of 1 to 5. Verified the application deployment, service accessibility, resource monitoring, and automatic scaling configuration.