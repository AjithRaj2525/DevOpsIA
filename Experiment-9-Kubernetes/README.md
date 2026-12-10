# Container Orchestration and Scaling with Kubernetes

Deploy containerized applications onto a Kubernetes cluster using Deployment and Service manifests to manage automated scaling, load balancing, and high availability.

---

## Step 1: Start Kubernetes

Open VS Code terminal or Command Prompt and start Minikube:

```bash
minikube start
```

Check whether Kubernetes is running:

```bash
kubectl get nodes
```

> The node status should be `Ready`.

---

## Step 2: Enable Metrics Server

Metrics Server is required for Kubernetes to monitor CPU usage.

```bash
minikube addons enable metrics-server
```

Verify that the Metrics Server pod is running:

```bash
kubectl get pods -n kube-system
```

---

## Step 3: Deploy a Docker Image

Use an image that has already been pushed to Docker Hub. Replace the placeholder with your Docker Hub image name:

```bash
kubectl create deployment myapp --image=YOUR_DOCKERHUB_USERNAME/YOUR_IMAGE:TAG
```

**Example using Nginx:**

```bash
kubectl create deployment myapp --image=nginx:latest
```

Check the pod status and wait until it becomes `Running`:

```bash
kubectl get pods
```

---

## Step 4: Set CPU Resources

Kubernetes requires CPU resource requests to calculate CPU utilization for automatic scaling.

```bash
kubectl set resources deployment myapp --requests=cpu=100m,memory=128Mi --limits=cpu=500m,memory=256Mi
```

---

## Step 5: Create a Service for Load Balancing

Expose the application through a Kubernetes Service to distribute incoming requests among available pods:

```bash
kubectl expose deployment myapp --type=NodePort --port=80 --target-port=80
```

Check the Service:

```bash
kubectl get services
```

> **Note:** This example assumes the Docker image runs a web application on port `80`. If your image uses another port, replace both port values accordingly.

---

## Step 6: Configure Automatic Scaling

Create a Horizontal Pod Autoscaler (HPA) for the deployment:

```bash
kubectl autoscale deployment myapp --cpu-percent=50 --min=1 --max=5
```

**Configuration Breakdown:**
* **Minimum pods:** `1`
* **Maximum pods:** `5`
* **CPU target:** `50%`
* When average CPU utilization exceeds the target, Kubernetes scales up the number of pods.
* When the load decreases, Kubernetes scales down the number of pods.

Check the autoscaler status:

```bash
kubectl get hpa
```

---

## Step 7: Generate Load

Open another terminal and start a temporary load-generator pod:

```bash
kubectl run -it --rm load-generator --image=busybox:1.36 --restart=Never -- /bin/sh
```

Inside the container shell, run an infinite loop to send continuous requests to the application through the Service:

```sh
while true; do wget -q -O- http://myapp; done
```

---

## Step 8: Observe Automatic Pod Creation

Open a separate terminal to monitor scaling in real time:

* **Monitor pods:**
  ```bash
  kubectl get pods -w
  ```

* **Monitor CPU utilization:**
  ```bash
  kubectl top pods
  ```

* **Monitor automatic scaling:**
  ```bash
  kubectl get hpa -w
  ```

---

## Step 9: Stop the Load

In the load-generator terminal, press `Ctrl + C` to stop sending traffic.

---

## Step 10: Clean Up Resources

Delete the Service, Deployment, and Horizontal Pod Autoscaler:

```bash
kubectl delete service myapp
kubectl delete deployment myapp
kubectl delete hpa myapp
```
