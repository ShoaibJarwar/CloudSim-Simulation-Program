# Cloud Computing Resource Allocation and Task Scheduling Simulation

A Java-based cloud computing simulation project developed using **CloudSim Plus** and **Maven**. The project simulates a cloud data center, physical hosts, virtual machines (VMs), and cloudlet execution to demonstrate basic cloud resource allocation and task scheduling.

## Project Overview

The purpose of this project is to understand how cloud computing resources are organized and allocated to virtual machines, and how computational tasks are executed within a simulated cloud environment.

The simulation creates a data center containing two physical hosts, provisions four virtual machines, and submits eight cloudlets for execution through a cloud broker.

## Technologies Used

- **Programming Language:** Java 17
- **Cloud Simulation Framework:** CloudSim Plus 8.5.7
- **Build Automation:** Apache Maven
- **IDE:** Visual Studio Code

## System Architecture

The simulation follows this basic architecture:

```text
             CloudSim Plus
                   |
             Data Center
                   |
          -------------------
          |                 |
       Host 0            Host 1
          |                 |
      ---------         ---------
      |       |         |       |
     VM 0    VM 2      VM 1    VM 3
      |       |         |       |
    Tasks   Tasks     Tasks   Tasks
```

The Datacenter Broker manages VM and Cloudlet submissions and coordinates task execution.

## Simulation Configuration

### 1. Data Center

The simulation contains one data center.

### 2. Physical Hosts

Two physical hosts are configured with the following resources:

| Resource | Configuration |
|---|---:|
| Number of Hosts | 2 |
| CPU Processing Elements (PEs) per Host | 4 |
| MIPS per PE | 1,000 |
| RAM per Host | 8,192 MB |
| Bandwidth per Host | 10,000 Mbps |
| Storage per Host | 1,000,000 MB |

### 3. Virtual Machines

Four virtual machines are created.

| Resource | Configuration |
|---|---:|
| Number of VMs | 4 |
| MIPS per VM | 1,000 |
| CPU PEs per VM | 2 |
| RAM per VM | 2,048 MB |
| Bandwidth per VM | 1,000 Mbps |
| Storage per VM | 10,000 MB |

### 4. Cloudlets (Computational Tasks)

Eight cloudlets are submitted to the broker.

| Cloudlet ID | Length (MI) |
|---|---:|
| 0 | 10,000 |
| 1 | 20,000 |
| 2 | 30,000 |
| 3 | 40,000 |
| 4 | 15,000 |
| 5 | 25,000 |
| 6 | 35,000 |
| 7 | 45,000 |

Each cloudlet requires one processing element (PE).

## How the Simulation Works

1. Initialize the CloudSim Plus simulation engine.
2. Create two physical hosts with CPU, RAM, bandwidth, and storage resources.
3. Create a data center using the configured hosts.
4. Initialize a `DatacenterBrokerSimple` to manage resource requests.
5. Create four virtual machines and submit them to the broker.
6. Create eight cloudlets with different computational lengths.
7. Submit the cloudlets to the broker.
8. The broker requests VM allocation and distributes cloudlets among available VMs.
9. CloudSim Plus simulates cloudlet execution.
10. Display the simulation summary after execution.

## Current Simulation Results

The current implementation successfully completes all eight cloudlets.

| Metric | Result |
|---|---:|
| Data Centers | 1 |
| Physical Hosts | 2 |
| VMs Created | 4 |
| Cloudlets Submitted | 8 |
| Cloudlets Completed | 8 |
| Cloudlets Failed | 0 |

### VM Allocation

| Virtual Machine | Physical Host |
|---|---|
| VM 0 | Host 0 |
| VM 1 | Host 1 |
| VM 2 | Host 0 |
| VM 3 | Host 1 |

### Cloudlet Allocation

| VM | Assigned Cloudlets |
|---|---|
| VM 0 | Cloudlet 0, 4 |
| VM 1 | Cloudlet 1, 5 |
| VM 2 | Cloudlet 2, 6 |
| VM 3 | Cloudlet 3, 7 |

## Prerequisites

Before running the project, ensure that the following software is installed:

- Java Development Kit (JDK) 17 or later
- Apache Maven 3.9 or later
- Git
- Visual Studio Code or another Java-compatible IDE

Verify Java and Maven installations:

```bash
java -version
mvn -version
```

## Installation and Execution

### 1. Clone the Repository

```bash
git clone https://github.com/ShoaibJarwar/CloudSim-Simulation-Program.git
```

### 2. Navigate to the Project Directory

```bash
cd CloudSimSimulation
```

Use the directory containing `pom.xml` if the cloned repository has a different folder structure.

### 3. Compile the Project

```bash
mvn clean compile
```

### 4. Run the Simulation

```bash
mvn exec:java "-Dexec.mainClass=com.cloudsim.App"
```

Maven will resolve the required dependencies and execute the simulation.

## Project Structure

```text
CloudSimSimulation/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── cloudsim/
│                   └── App.java
│
├── pom.xml
└── README.md
```

## Learning Objectives

This project demonstrates fundamental cloud computing concepts:

- Cloud data center modeling
- Physical host resource configuration
- Virtual machine creation and allocation
- Cloudlet modeling and execution
- Cloud broker functionality
- Resource allocation in a simulated environment
- Task distribution across virtual machines

## Future Improvements

The project can be extended with additional simulation capabilities:

- Detailed cloudlet execution reports
- Makespan and throughput calculation
- CPU and RAM utilization analysis
- Cloud resource cost estimation
- Comparison of task scheduling strategies
- Performance evaluation under different workloads
- Comparison of different VM allocation policies

## Author

**Shoaib Akhter**

BS Information Technology Student

GitHub: [ShoaibJarwar](https://github.com/ShoaibJarwar)

## License

This project is developed for educational and academic purposes.