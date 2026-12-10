Container Orchestration and Scaling with Kubernetes
Deploy containerized applications onto a Kubernetes cluster using Deployment and 
Service manifests to manage automated scaling, load balancing, and high availability.
Step 1: Start Kubernetes
Open VS Code terminal or Command Prompt.
minikube start
Check whether Kubernetes is running:
kubectl get nodes
The status should be Ready.
Step 2: Enable Metrics Server
Metrics Server is required for Kubernetes to monitor CPU usage.
minikube addons enable metrics-server
Check:
kubectl get pods -n kube-system
Step 3: Deploy any Docker image
Use an image that has already been pushed to Docker Hub.
For example, replace the image below with the image name pushed by the student.
kubectl create deployment myapp-image=YOUR_DOCKERHUB_USERNAME/YOUR_IMAGE:TAG
Example:
kubectl create deployment myapp --image=nginx:latest
Check the pod:
kubectl get pods
Wait until the pod status becomes Running.
Step 4: Set CPU resources
Kubernetes needs CPU resource requests to calculate CPU utilization for automatic scaling.
kubectl set resources deployment myapp --requests=cpu=100m,memory=128Mi --
limits=cpu=500m,memory=256Mi
Step 5: Create a Service for load balancing
Expose the application through a Kubernetes Service.
kubectl expose deployment myapp --type=NodePort --port=80 --target-port=80
Check the Service:
kubectl get services
The Service distributes incoming requests among the available pods.
Note: This example assumes the Docker image runs a web application on port 80. If the image 
uses another port, replace both port values accordingly.
Step 6: Configure automatic scaling
Execute:
kubectl autoscale deployment myapp --cpu-percent=50 --min=1 --max=5
Meaning:
- Minimum pods = 1
- Maximum pods = 5
- CPU target = 50%
- When average CPU utilization exceeds the target, Kubernetes can increase the number of 
pods.
- When the load decreases, Kubernetes can reduce the number of pods.
Check the autoscaler:
kubectl get hpa
Step 7: Generate load
Open another terminal and execute:
kubectl run -it --rm load-generator --image=busybox:1.36 --restart=Never -- /bin/sh
Inside the container, execute:
while true; do wget -q -O- http://myapp; done
This sends continuous requests to the application through the Service.
Step 8: Observe automatic pod creation
Open another terminal.
To monitor pods:
kubectl get pods -w
To monitor CPU utilization:
kubectl top pods
To monitor automatic scaling:
kubectl get hpa -w
Step 9: Stop the load
Press: Ctrl + C
Stop the load generator.
Step 10: Delete all resources
kubectl delete service myapp
kubectl delete deployment myapp
kubectl delete hpa myapp
