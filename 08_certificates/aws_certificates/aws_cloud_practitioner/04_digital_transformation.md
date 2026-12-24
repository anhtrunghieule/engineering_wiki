# AWS Certified Cloud Practitioner (CLF-C02) — Digital Transformation & Computing Power

## 1. Innovation Waves (Kondratiev / K-Waves)
* **Definition:** Hypothesized cycle-like phenomena in the global economy that are closely connected with technology life cycles. Each wave irreversibly changes society on a global scale.
* **Historical Technology Waves:** Steam engine & cotton → Railway & steel → Electrical engineering & chemistry → Petrochemicals & automobiles → Information Technology (IT).
* **Current & Emerging Wave:** **Cloud technology** represents the latest major wave (with Web 3, Machine Learning, and AI either forming part of this same wave or emerging as separate waves).
* **Wave Pattern (PRDE):** Waves generally follow a common pattern reflecting shifts in supply and demand — **P**rosperity *(noted as "perspective" in transcript)*, **R**ecession, **D**epression, and **I**mprovement — which helps identify whether an economy is in a wave and where it sits within that cycle.

---

## 2. Burning Platform
* **Definition:** A term describing when a company abandons old technology for new technology despite uncertainty of success, often driven by the fear that the organization's future survival depends on **digital transformation**.
* **Visual Metaphor:** Imagine standing on a literal burning oil platform—you must jump from it to force a change and survive.
* **Examples:**
  * Moving away from **on-premises** infrastructure to adopt the **cloud**.
  * Transitioning from **cloud** to **Web 3**.

---

## 3. Digital Transformation Checklist & Cloud Adoption Readiness
* *(Note: In the course sequence, the Digital Transformation Checklist is immediately followed by the **AWS Cloud Adoption Framework (CAF)** and the **AWS Cloud Adoption Readiness Tool (CART)**; the individual checklist line items were not detailed in the retrieved transcript text.)*
* **AWS Cloud Adoption Framework (CAF):** A high-level whitepaper to help organizations plan their migration from on-premises to AWS across **6 Perspectives**: *Business, People, Governance, Platform, Security, and Operations*.
* **AWS Cloud Adoption Readiness Tool (CART):** A free companion survey tool that generates an assessment report (including a **heat map** and **radar chart**) to help convince teams and stakeholders why cloud adoption is needed.

---

## 4. Evolution of Computing Power
* **Definition:** **Computing power** is the throughput (rate) at which a computer completes computational tasks. Newer tiers do not eliminate General Computing; instead, they add specialized layers of compute.

| Tier | Description & Speed | Primary Use Cases | AWS Service / Hardware Examples |
| :--- | :--- | :--- | :--- |
| **1. General Computing** | Traditional CPUs (e.g., **Intel Xeon** scalable processors, ~4–16 cores optimized for serial tasks). | Standard web workloads, enterprise and server applications. | **Amazon EC2** (general-purpose and standard instance types). |
| **2. GPU / Tensor Computing** | **~50x faster** than traditional CPUs *(metric referenced from Google Cloud's Tensor Computing / TPU)*. GPUs have thousands of cores for highly parallel operations. | **Machine Learning (ML), AI**, deep learning, graphics rendering, scientific computation. | **AWS Inferentia** chip (competes with GCP's TPU; supports any ML framework, not just TensorFlow) & **EC2 GPU instances** (e.g., P3, G3, G4, P4 with Nvidia GPUs/CUDA). |
| **3. Quantum Computing** | **~100 million times faster** (e.g., **Rigetti 16Q Aspen-4**). Super cutting-edge and still largely experimental. | Research and experimentation (practical real-world applications remain extremely limited). | **Amazon Braket** (quantum computing as a service). |

---

## 5. Amazon Braket (Quantum Computing as a Service)
* **Overview:** AWS's managed **quantum computing-as-a-service** offering, allowing users to explore and experiment with quantum computing.
* **Partnership:** Rather than manufacturing all quantum hardware in-house, AWS partners with **Caltech** (California Institute of Technology) and quantum hardware providers to make quantum devices accessible on AWS.
* **Console & Key Features:**
  * Accessible in the AWS Management Console by searching **Braket** or **quantum computing** (users may need to accept terms on first access).
  * **Quantum Devices & Qubits:** Access to multiple quantum devices with varying numbers of **qubits**.
  * **Algorithm Library & Notebooks:** Includes a built-in algorithm library and allows launching pre-configured **notebooks** already connected to quantum devices.
  * **Quantum Tasks:** Execute workloads (referred to as **Quantum Tasks**, formerly "tasks") and connect with expert support resources.
* **Pricing Model:** Billed **per shot** (each run) and **per task**, with rates varying by qubit family/device.
* **Practicality:** Intended primarily for **research and experimentation**, as real-world commercial applications are still very limited.
