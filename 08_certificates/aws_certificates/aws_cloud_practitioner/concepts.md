# AWS Certified Cloud Practitioner (CLF-C02) — Cloud Concepts

## 1. What Is Cloud Computing? (Cloud Computing & On-Premises)
* **Definition:** **Cloud Computing** is the use of a network of remote servers hosted on the Internet to store, manage, and process data, rather than using a local server or a personal computer.
* **On-Premises vs. Cloud Provider:**
  * **On-Premises:** The organization owns the servers, hires the IT staff, pays for or rents the data center real estate, and assumes all operational risk.
  * **Cloud Provider:** The provider owns the servers, hires the IT staff, and manages the physical data center/infrastructure. Customers are only responsible for configuring cloud services and managing their code.

---

## 2. Evolution of Cloud Hosting
1. **Dedicated Server (~1995):** A single physical server dedicated to one business, running a single project or application. Very expensive (purchasing hardware, colocation, network connectivity, and maintenance staff) but offers strong security.
2. **Virtual Private Server (VPS):** Still uses a single physical server, but divides it into multiple virtual sub-machines using virtualization. Provides better resource utilization and isolation, though still costly because it is tied to a dedicated physical server.
3. **Shared Hosting (mid-2000s, e.g., GoDaddy, HostGator):** Hundreds of businesses share a single physical server (separated by folders and permissions). Very inexpensive, but limited in functionality and weak in isolation (one overloaded user can crash all other websites on the same server).
4. **Cloud Hosting:** Multiple physical servers working together as a unified system (**Distributed Computing**), abstracted into a suite of cloud services. Combines the strengths of previous models: flexible, scalable, secure via virtualized isolation, low-cost (shared across thousands of businesses), and highly customizable.

---

## 3. Evolution of Computing
Cloud service providers offer a spectrum of compute options centered around **space utilization** and **operational trade-offs**:

1. **Dedicated (Single-Tenant / Bare Metal):**
   * A physical server wholly utilized by a single customer (**single-tenant**), such as single-node clusters or bare metal machines where you control virtualization and can install any hypervisor.
   * **Trade-offs:** Requires guessing capacity upfront and leaving headroom (leading to overpaying for underutilized servers); difficult to vertically scale (requires manual migration) or replace; limited by the non-virtualized host OS; running multiple apps risks resource-sharing conflicts; security/privacy guarantees depend on your own security skills rather than the CSP.
   * **Use case:** High-Performance Computing (HPC) requiring tightly co-located hardware or custom virtualization.
2. **Virtual Machines (VMs):**
   * Runs a "machine within a machine" via a **hypervisor** software layer. **Multi-tenant**: costs are shared across customers, and you pay for a fraction of the server.
   * **Trade-offs:** Still prone to paying for underutilized headroom (must pre-select vCPUs and memory); limited by the guest OS, though virtualization makes image export/import, migration, and vertical/horizontal scaling much easier; running multiple apps on a single VM can still cause resource-sharing conflicts. Remains the most common and popular compute offering.
3. **Containers:**
   * Runs isolated containers on a VM via a container software layer (e.g., **Docker daemon**).
   * **Benefits:** Maximizes capacity utilization (easily add or resize containers to use remaining space); containers share the underlying OS and are more efficient than multiple VMs; allows multiple apps with different OS dependencies to run side-by-side without resource-sharing conflicts.
   * **Trade-off:** Requires more effort to maintain.
4. **Functions (Serverless Compute):**
   * The CSP manages the underlying containers and OS; you only select a **runtime** (e.g., Python, Node.js), upload your code, and configure timeout and memory.
   * **Benefits:** You are only responsible for your **code and data**; highly cost-effective because you only pay while code executes (VMs spin up only on demand).
   * **Trade-off:** Subject to **cold starts** (latency when an underlying VM must spin up for a request).

---

## 4. Cloud Service Providers (CSPs) & Core Services

### CSP vs. Cloud Platform
* **Cloud Service Provider (CSP):** Offers a complete ecosystem of foundational cloud services (e.g., **AWS, Microsoft Azure, Google Cloud Platform**).
* **Cloud Platform:** Offers multiple cloud services under a unified interface without meeting all the core infrastructure criteria of a full CSP (e.g., **Twilio, HashiCorp, Databricks**).

### 4 Tiers of CSPs
* **Top Tier:** AWS, Microsoft Azure, Google Cloud Platform (GCP), Alibaba Cloud. *(In Gartner's Magic Quadrant, AWS sits in the Leaders quadrant).*
* **Mid Tier:** Oracle Cloud, Huawei Cloud, Tencent Cloud.
* **Light Tier** *(originating from VPS providers)*: Vultr, DigitalOcean, Akamai Connected Cloud (formerly Linode) — simpler and lightweight, suited for smaller organizations, with fewer advanced features than Top Tier providers.
* **Private Tier:** Software deployed directly on hardware in a company's own data center to deliver a cloud-like experience, including **OpenStack, Apache CloudStack** (open-source), and **VMware vSphere**.

### The Four Core Services & the AWS Ecosystem
Any CSP offering IaaS provides four core service categories (AWS offers 200+ services across many categories such as Analytics, Containers, ML/AI, Security, IoT, etc.):
* **Compute:** Virtual computers to run applications and code (e.g., **Amazon EC2**).
* **Networking:** Virtual networks, Internet connectivity, and network isolation (e.g., **Amazon VPC**).
* **Storage:** Virtual hard drives for storing files (e.g., **Amazon EBS**).
* **Databases:** Virtual databases (e.g., **Amazon RDS**).
* *Terminology note:* In the industry, the term "Cloud Computing" is commonly used to refer to all cloud service categories collectively, not just the Compute category.

---

## 5. Cloud Service Models
Often represented as a stacked pyramid (from top to bottom) and tied directly to the **Shared Responsibility** split:

1. **SaaS (Software as a Service):**
   * A complete product operated and fully managed by the CSP; users simply consume it.
   * Target audience: **End Users / Customers**.
   * Examples: Salesforce (which coined the term), Gmail, Office 365.
2. **PaaS (Platform as a Service):**
   * Focuses on application deployment and management; users do not need to configure hardware or operating systems.
   * Target audience: **Developers**.
   * Examples: AWS Elastic Beanstalk, Heroku, Google App Engine.
3. **IaaS (Infrastructure as a Service):**
   * Provides the foundational building blocks of IT infrastructure (networking, compute, storage); users do not manage IT staff, data centers, or physical hardware.
   * Target audience: **System Administrators**.
   * Examples: AWS, Microsoft Azure, Oracle Cloud.

*(Additionally, by level of compute abstraction: from **Virtual Machines** → **Containers** (e.g., ECS, EKS, Fargate) → **Serverless / Functions as a Service** (e.g., AWS Lambda), where users only manage their code and data).*

---

## 6. Cloud Deployment Models

1. **Public Cloud (Cloud-Native / Cloud-First):**
   * **Overview:** All workloads, projects, and code are built entirely on a cloud service provider (e.g., EC2 + RDS on AWS).
   * **Use Cases:** Ideal for companies starting out today, businesses small enough to leap from a VPS to a CSP, startups, SaaS offerings, and new greenfield projects.
   * **Examples:** Basecamp, Dropbox, Squarespace.

2. **Private Cloud (On-Premises):**
   * **Overview:** All infrastructure is hosted in the organization's own on-premises data center using virtualization and resource management tools (e.g., OpenStack).
   * **Use Cases:** Suited for organizations that cannot run on public cloud due to strict regulatory compliance, massive organizational scale, super-sensitive data, or internal politics/outdated perceptions of cloud security. Commonly seen in the public sector (government), hospitals, large heavily regulated enterprises, and insurance companies *(though many now adopt public-sector cloud offerings)*.
   * **Examples:** Hospitals, AIG, Government of Canada.

3. **Hybrid Cloud:**
   * **Overview:** Combines an on-premises data center (private cloud) with a Public Cloud via a secure connection (such as a VPN or Direct Connect).
   * **Use Cases:** Best for organizations that started with their own data centers and cannot fully migrate to the cloud due to migration effort, security, or compliance — including banks, fintech, investment management, large professional service providers, and legacy on-premises workloads.
   * **Examples:** CIBC (bank), Deloitte, CPP Investment Board.

4. **Cross-Cloud / Multi-Cloud:**
   * **Overview:** Using multiple different cloud providers simultaneously (e.g., **Azure Arc**, **Google Anthos**). *(Note: Distinct from Hybrid Cloud; AWS has traditionally focused less on Cross-Cloud than some competitors trying to capture market share).*
   * **Use Cases:** Extending a unified control plane to deploy and manage workloads (such as Kubernetes clusters across Azure, Amazon EKS, and GCP Kubernetes Engine) or running services across multiple CSPs at the same time.
