# Cloud Computing Resource Allocation and Task Scheduling Simulation

A Java-based cloud computing simulation project developed using **CloudSim Plus** and **Apache Maven**. The project models a cloud data center, physical hosts, virtual machines (VMs), and computational tasks (Cloudlets) to demonstrate cloud resource allocation, task execution, resource monitoring, and cost estimation.

## Project Overview

The purpose of this project is to understand how cloud computing resources are organized and allocated to virtual machines, and how computational tasks are executed within a simulated cloud environment.

The simulation creates:

- 1 Cloud Data Center
- 2 Physical Hosts
- 4 Virtual Machines
- 8 Cloudlets (Computational Tasks)

It also calculates performance metrics, monitors VM CPU utilization, reports RAM allocation, and estimates resource costs using illustrative pricing configurations.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| CloudSim Plus 8.5.7 | Cloud simulation framework |
| Apache Maven | Dependency and build management |
| Visual Studio Code | Development environment |

## System Architecture

The simulation follows this architecture:

```text
                  CloudSim Plus
                        |
                   Data Center
                        |
               -------------------
               |                 |
             Host 0            Host 1
               |                 |
          -----------       -----------
          |         |       |         |
         VM 0      VM 2    VM 1      VM 3
          |         |       |         |
       Cloudlets Cloudlets Cloudlets Cloudlets
```

The Datacenter Broker manages VM and Cloudlet submissions and coordinates task execution.

## Simulation Configuration

### 1. Data Center

The simulation contains one data center configured with two physical hosts.

### 2. Physical Hosts

| Resource | Configuration |
|---|---:|
| Number of Hosts | 2 |
| CPU Processing Elements (PEs) per Host | 4 |
| MIPS per PE | 1,000 |
| RAM per Host | 8,192 MB |
| Bandwidth per Host | 10,000 Mbps |
| Storage per Host | 1,000,000 MB |

### 3. Virtual Machines

Four virtual machines are created and submitted to the Datacenter Broker.

| Resource | Configuration |
|---|---:|
| Number of VMs | 4 |
| MIPS per VM | 1,000 |
| CPU PEs per VM | 2 |
| RAM per VM | 2,048 MB |
| Bandwidth per VM | 1,000 Mbps |
| Storage per VM | 10,000 MB |

### 4. Cloudlets (Computational Tasks)

Eight Cloudlets are submitted for execution.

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

Each Cloudlet requires one processing element (PE).

## Implemented Features

The project currently implements the following features:

- Cloud data center creation and configuration.
- Physical host resource configuration.
- Virtual machine creation and allocation.
- Cloudlet creation and execution.
- Datacenter Broker for resource and task management.
- VM CPU utilization monitoring.
- RAM allocation analysis.
- Detailed Cloudlet execution results.
- Makespan calculation.
- Throughput calculation.
- Average Cloudlet turnaround time calculation.
- Total workload calculation.
- VM resource cost estimation.
- Simulation summary and completion statistics.
- Performance comparison under different workloads.

## How the Simulation Works

1. Initialize the CloudSim Plus simulation engine.
2. Create two physical hosts with CPU, RAM, bandwidth, and storage resources.
3. Create a data center using the configured hosts.
4. Configure illustrative resource pricing for the data center.
5. Initialize a `DatacenterBrokerSimple` to manage resource requests.
6. Create four virtual machines and submit them to the broker.
7. Create eight Cloudlets with different computational lengths.
8. Submit the Cloudlets to the broker.
9. The broker requests VM allocation and submits Cloudlets for execution.
10. CloudSim Plus simulates Cloudlet execution.
11. Calculate performance metrics and resource allocation statistics.
12. Estimate VM resource costs.
13. Display detailed execution results and the final simulation summary.

## Simulation Results

The baseline simulation successfully completes all eight Cloudlets.

### Overall Results

| Metric | Result |
|---|---:|
| Data Centers | 1 |
| Physical Hosts | 2 |
| VMs Created | 4 |
| Cloudlets Submitted | 8 |
| Cloudlets Completed | 8 |
| Cloudlets Failed | 0 |
| Total Workload | 220,000 MI |
| Makespan | 45.13 seconds |
| Throughput | 0.1773 Cloudlets/second |
| Average Cloudlet Turnaround Time | 27.55 seconds |
| RAM Allocation | 50.00% |
| Total Simulated Cost | $15.8590 |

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

### VM CPU Utilization

| Virtual Machine | CPU Utilization |
|---|---:|
| VM 0 | 20.00% |
| VM 1 | 40.00% |
| VM 2 | 64.00% |
| VM 3 | 93.33% |

### RAM Allocation Analysis

| Metric | Result |
|---|---:|
| Total Host RAM | 16,384 MB |
| Total VM RAM Allocated | 8,192 MB |
| RAM Allocation Percentage | 50.00% |

The RAM allocation percentage represents provisioned VM RAM relative to total host RAM, not measured physical RAM consumption.

### VM Cost Analysis

The simulation uses illustrative pricing configured in the data center.

| Resource | Simulated Cost per VM |
|---|---:|
| CPU | $0.9068 |
| RAM | $2.0480 |
| Storage | $1.0000 |
| Bandwidth | $0.0100 |
| **Total per VM** | **$3.9648** |

**Total Simulated Cost: $15.8590**

These prices are for educational simulation purposes only and do not represent actual commercial cloud provider pricing.

## Experimental Workload Comparison

To evaluate how workload size affects simulation performance, a second experiment was conducted by doubling the computational length of all eight Cloudlets while keeping the number and configuration of Hosts and VMs unchanged.

### Experiment Configurations

| Parameter | Experiment 1 | Experiment 2 |
|---|---:|---:|
| Number of Hosts | 2 | 2 |
| Number of VMs | 4 | 4 |
| Number of Cloudlets | 8 | 8 |
| Total Workload | 220,000 MI | 440,000 MI |
| Cloudlets Completed | 8 | 8 |

### Performance Comparison

| Metric | Experiment 1 | Experiment 2 |
|---|---:|---:|
| Makespan | 45.13 seconds | 90.13 seconds |
| Throughput | 0.1773 | 0.0888 |
| Average Turnaround Time | 27.55 seconds | 55.05 seconds |
| Total Simulated Cost | $15.8590 | $19.4593 |
| RAM Allocation | 50.00% | 50.00% |

### Experimental Observations

1. Doubling the total workload nearly doubled the simulation makespan.
2. Throughput decreased because each Cloudlet required more processing.
3. CPU processing costs increased with the longer simulation.
4. RAM allocation remained unchanged because the VM configuration was not modified.
5. All eight Cloudlets completed successfully in both experiments.

The experiment demonstrates how increasing computational workload affects execution time, throughput, and estimated resource costs in a simulated cloud environment.

## Prerequisites

Before running the project, ensure that the following software is installed:

- Java Development Kit (JDK) 17 or later.
- Apache Maven 3.9 or later.
- Git.
- Visual Studio Code or another Java-compatible IDE.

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
|
|-- src/
|   |-- main/
|       |-- java/
|           |-- com/
|               |-- cloudsim/
|                   |-- App.java
|
|-- pom.xml
|-- README.md
|-- .gitignore
```

## Learning Objectives

This project demonstrates fundamental cloud computing concepts:

- Cloud data center modeling.
- Physical host resource configuration.
- Virtual machine creation and allocation.
- Cloudlet modeling and execution.
- Cloud broker functionality.
- Resource allocation in a simulated environment.
- Task execution across virtual machines.
- CPU utilization and RAM allocation analysis.
- Cloud resource cost estimation.
- Performance evaluation under different workloads.

## Future Improvements

Potential extensions include:

- Comparing different Cloudlet scheduling algorithms.
- Comparing different VM allocation policies.
- Implementing dynamic resource allocation.
- Adding more physical hosts and virtual machines.
- Evaluating larger and more diverse workloads.
- Generating graphical performance reports.

## Author

**Shoaib Akhter**

BS Information Technology Student

GitHub: [ShoaibJarwar](https://github.com/ShoaibJarwar)

## License

This project was developed for educational and academic purposes.