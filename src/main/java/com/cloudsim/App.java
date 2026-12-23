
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
        host1.enableUtilizationStats();
        host2.enableUtilizationStats();

        Datacenter datacenter = new DatacenterSimple(
                simulation, hostList
        );
        // Set scheduling interval for resource utilization monitoring
        datacenter.setSchedulingInterval(1.0);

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

        // Display Host CPU Utilization Statistics
        System.out.println("\n========== HOST CPU UTILIZATION ==========");

        System.out.printf(
                "Host 1 CPU Utilization: %.2f%%%n",
                host1.getCpuUtilizationStats().getMean() * 100
        );

        System.out.printf(
                "Host 2 CPU Utilization: %.2f%%%n",
                host2.getCpuUtilizationStats().getMean() * 100
        );

        System.out.println("==========================================");

        // Display Host CPU Statistics Sample Counts
        System.out.println("\n========== HOST CPU STATISTICS SAMPLES ==========");

        System.out.println(
                "Host 1 Samples: " + host1.getCpuUtilizationStats().count()
        );

        System.out.println(
                "Host 2 Samples: " + host2.getCpuUtilizationStats().count()
        );

        System.out.println("=================================================");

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


        // Display VM CPU Statistics Sample Counts
        System.out.println("\n========== VM CPU STATISTICS SAMPLES ==========");

        for (Vm vm : vmList) {
            System.out.println(
                    "VM " + vm.getId() + " Samples: "
                    + vm.getCpuUtilizationStats().count()
            );
        }

        System.out.println("===============================================");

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
