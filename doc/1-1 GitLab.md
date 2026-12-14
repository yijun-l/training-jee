# Gitlab

In modern software development, speed and reliability are everything. To deliver code from a developer's laptop to production quickly and safely, teams rely on automated workflows known as **CI/CD (Continuous Integration and Continuous Deployment) pipelines**.

## **The Modern DevOps Toolchain**

A **DevOps toolchain** is a collection of specialized tools that work together to automate the software delivery lifecycle. A very popular setup for Java and Kubernetes projects combines **Github, Maven, GitHub Actions, Docker Hub, and ArgoCD**.

<img src="img/1-1-gitops.png" alt="gitops" width="800">

This architecture is divided into two main phases: **CI (building the software)** and **CD (deploying the software via GitOps)**.

### **1. Continuous Integration (CI): From Code to Container**

The goal of the CI phase is to automatically test the code and package it into a runnable container image.

* **Github (Source Control):** Developers write code and save it in a Git repository (along with the `Dockerfile`). Git acts as the **Single Source of Truth**.
* **Maven (Build & Dependency Management):** For Java projects, Maven (`mvn`) manages external libraries, compiles the source code, runs unit tests, and packages the application into a `.jar` or `.war` file.
* **GitHub Actions (CI Automation):** Whenever new code is pushed to Git, GitHub Actions triggers an automated workflow. It runs Maven to build the app, and then uses the `Dockerfile` to package the app into a **Docker Image**.
* **Docker Hub (Container Registry):** Once the Docker image is built, GitHub Actions uploads it to Docker Hub. Docker Hub acts as a storage warehouse for versioned container images.

### **2. Continuous Deployment (CD): GitOps with ArgoCD**

Once the image is stored in Docker Hub, the CD phase takes over to deploy it to a Kubernetes cluster.

* **ArgoCD (GitOps Continuous Deployment):** Instead of pushing updates manually to the server, ArgoCD uses a **GitOps** approach. It constantly watches a Git repository that contains Kubernetes configuration files (YAML).
* **Automated Sync:** When a new Docker image version is updated in the Git configuration, ArgoCD detects the change, pulls the new image from Docker Hub, and automatically updates the live Kubernetes cluster to match the desired state in Git.

## **GitLab - The All-in-One DevOps Platform**

The multi-tool approach is powerful, but connecting and maintaining five different platforms requires significant effort. **GitLab** simplifies this complexity by offering a **single application** for the entire DevOps lifecycle.

### **The Unified DevSecOps Platform**

GitLab is a complete **DevSecOps platform** that replaces the need for separate toolchains. Instead of integrating multiple tools from different vendors, GitLab provides all essential DevOps capabilities in one place.

| Toolchain Component    | Multi-Tool Setup | GitLab Equivalent                | 
|------------------------|------------------|----------------------------------|
| Code Hosting           | GitHub           | GitLab Repositories              |
| CI Automation          | GitHub Actions   | GitLab CI/CD (`.gitlab-ci.yml`)  |
| Package                | Maven Repo       | GitLab Package                   |
| Image Storage          | Docker Hub       | Container Registry               |
| Kubernetes Deployment  | ArgoCD           | GitLab Agent for Kubernetes      |