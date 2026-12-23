
package com.cloudsim;

import java.util.ArrayList;
import java.util.List;

import org.cloudsimplus.core.CloudSimPlus;
import org.cloudsimplus.resources.Pe;
import org.cloudsimplus.resources.PeSimple;
import org.cloudsimplus.hosts.Host;
import org.cloudsimplus.hosts.HostSimple;
import org.cloudsimplus.datacenters.Datacenter;
import org.cloudsimplus.datacenters.DatacenterSimple;
import org.cloudsimplus.brokers.DatacenterBrokerSimple;
import org.cloudsimplus.vms.Vm;
import org.cloudsimplus.vms.VmSimple;
import org.cloudsimplus.cloudlets.Cloudlet;
import org.cloudsimplus.cloudlets.CloudletSimple;
import org.cloudsimplus.datacenters.DatacenterCharacteristicsSimple;
import org.cloudsimplus.vms.VmCost;

public class App {

    public static void main(String[] args) {

        // 1. Initialize simulation
        CloudSimPlus simulation = new CloudSimPlus();

        // 2. Create Host 1
        List<Pe> peList1 = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            peList1.add(new PeSimple(1000));
        }

        Host host1 = new HostSimple(
                8192, 10000, 1000000, peList1
        );

        // 3. Create Host 2
        List<Pe> peList2 = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            peList2.add(new PeSimple(1000));
        }

        Host host2 = new HostSimple(
                8192, 10000, 1000000, peList2
        );

        // 4. Create Datacenter with two Hosts
        List<Host> hostList = List.of(host1, host2);
        // Enable CPU utilization monitoring for Hosts
        // host1.enableUtilizationStats();
        // host2.enableUtilizationStats();

        Datacenter datacenter = new DatacenterSimple(
                simulation, hostList
        );
        // Set scheduling interval for resource utilization monitoring
        datacenter.setSchedulingInterval(1.0);

        // Configure illustrative Datacenter pricing
        datacenter.setCharacteristics(
                new DatacenterCharacteristicsSimple(
                        0.01,     // CPU cost per second ($)
                        0.001,    // RAM cost per MB ($)
                        0.0001,   // Storage cost per MB ($)
                        0.00001   // Bandwidth cost per Mbps ($)
                )
        );

        // 5. Create Broker
        DatacenterBrokerSimple broker =
                new DatacenterBrokerSimple(simulation);

        // 6. Create four VMs
        List<Vm> vmList = new ArrayList<>();

        for (int i = 0; i < 4; i++) {

            Vm vm = new VmSimple(1000, 2);

            vm.setRam(2048);
            vm.setBw(1000);
            vm.setSize(10000);

            vm.enableUtilizationStats();
            vmList.add(vm);
        }

        // 7. Submit VMs to Broker
        broker.submitVmList(vmList);

        // 8. Create eight Cloudlets
        List<Cloudlet> cloudletList = new ArrayList<>();

        long[] lengths = {
            10000, 20000, 30000, 40000,
            15000, 25000, 35000, 45000
        };

        for (long length : lengths) {

            Cloudlet cloudlet = new CloudletSimple(length, 1);

            cloudletList.add(cloudlet);
        }

        // 9. Submit Cloudlets to Broker
        broker.submitCloudletList(cloudletList);

        // 10. Start simulation
        simulation.start();

        // Display VM Cost Analysis
        System.out.println("\n========== VM COST ANALYSIS ==========");

        double totalSimulationCost = 0;

        for (Vm vm : vmList) {

            VmCost vmCost = new VmCost(vm);

            System.out.printf(
                    "VM %d | CPU: $%.4f | RAM: $%.4f | Storage: $%.4f | Bandwidth: $%.4f | Total: $%.4f%n",
                    vm.getId(),
                    vmCost.getProcessingCost(),
                    vmCost.getMemoryCost(),
                    vmCost.getStorageCost(),
                    vmCost.getBwCost(),
                    vmCost.getTotalCost()
            );

            totalSimulationCost += vmCost.getTotalCost();
        }

        System.out.println("--------------------------------------");

        System.out.printf(
                "Total Simulation Cost: $%.4f%n",
                totalSimulationCost
        );

        System.out.println("======================================");




        // Display RAM Allocation Statistics
        System.out.println("\n========== RAM ALLOCATION ==========");

        long totalHostRam = hostList.size() * 8192L;
        long totalVmRam = vmList.size() * 2048L;

        double ramAllocationPercentage =
                (double) totalVmRam / totalHostRam * 100;

        System.out.println("Total Host RAM: " + totalHostRam + " MB");
        System.out.println("Total VM RAM Allocated: " + totalVmRam + " MB");

        System.out.printf(
                "RAM Allocation Percentage: %.2f%%%n",
                ramAllocationPercentage
        );

        System.out.println("====================================");
        

        // Display individual VM CPU Utilization Statistics
        System.out.println("\n========== VM CPU UTILIZATION ==========");

        for (Vm vm : vmList) {

            System.out.printf(
                    "VM %d CPU Utilization: %.2f%%%n",
                    vm.getId(),
                    vm.getCpuUtilizationStats().getMean() * 100
            );
        }

        System.out.println("=========================================");


       

        // 11. Display detailed Cloudlet results
        System.out.println("\n================ DETAILED CLOUDLET RESULTS ================");

        System.out.printf(
                "%-12s %-12s %-8s %-15s %-12s %-12s%n",
                "Cloudlet ID",
                "Status",
                "VM ID",
                "Length (MI)",
                "Start Time",
                "Finish Time"
        );

        System.out.println(
                "--------------------------------------------------------------------------"
        );

        for (Cloudlet cloudlet : broker.getCloudletFinishedList()) {

            System.out.printf(
                    "%-12d %-12s %-8d %-15d %-12.2f %-12.2f%n",
                    cloudlet.getId(),
                    cloudlet.getStatus(),
                    cloudlet.getVm().getId(),
                    cloudlet.getLength(),
                    cloudlet.getStartTime(),
                    cloudlet.getFinishTime()
            );
        }

        System.out.println(
                "================================================================"
        );

        // 12. Calculate Makespan
        double firstStartTime = broker.getCloudletFinishedList()
                .stream()
                .mapToDouble(Cloudlet::getStartTime)
                .min()
                .orElse(0.0);

        double lastFinishTime = broker.getCloudletFinishedList()
                .stream()
                .mapToDouble(Cloudlet::getFinishTime)
                .max()
                .orElse(0.0);

        double makespan = lastFinishTime - firstStartTime;

        System.out.printf(
                "\nMakespan: %.2f seconds%n",
                makespan
        );

        // 13. Calculate Throughput
        double throughput = broker.getCloudletFinishedList().size() / makespan;

        System.out.printf(
                "Throughput: %.4f Cloudlets/second%n",
                throughput
        );

        // 14. Calculate Average Execution Time
        double totalExecutionTime = broker.getCloudletFinishedList()
                .stream()
                .mapToDouble(cloudlet ->
                        cloudlet.getFinishTime() - cloudlet.getStartTime()
                )
                .sum();

        double averageExecutionTime = totalExecutionTime /
                broker.getCloudletFinishedList().size();

        System.out.printf(
                "Average Execution Time: %.2f seconds%n",
                averageExecutionTime
        );

        // 15. Calculate Total Workload
        double totalWorkload = broker.getCloudletFinishedList()
                .stream()
                .mapToDouble(Cloudlet::getLength)
                .sum();

        System.out.printf(
                "Total Workload: %.0f MI%n",
                totalWorkload
        );

        // Display results
        System.out.println("\n========== SIMULATION RESULTS ==========");

        System.out.println("Datacenters: 1");
        System.out.println("Physical Hosts: " + hostList.size());
        System.out.println("VMs created: " +
                broker.getVmCreatedList().size());

        System.out.println("Cloudlets submitted: " +
                cloudletList.size());

        System.out.println("Cloudlets completed: " +
                broker.getCloudletFinishedList().size());

        System.out.println("========================================");
    }
}
