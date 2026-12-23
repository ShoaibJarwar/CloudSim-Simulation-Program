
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

        // 2. Create CPU cores for Host
        List<Pe> peList = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            peList.add(new PeSimple(1000));
        }

        // 3. Create physical Host
        Host host = new HostSimple(
                8192,
                10000,
                1000000,
                peList
        );

        // 4. Create Datacenter
        Datacenter datacenter = new DatacenterSimple(
                simulation,
                List.of(host)
        );

        // 5. Create Broker
        DatacenterBrokerSimple broker =
                new DatacenterBrokerSimple(simulation);

        // 6. Create VM 1
        Vm vm1 = new VmSimple(1000, 2);
        vm1.setRam(2048);
        vm1.setBw(1000);
        vm1.setSize(10000);

        // 7. Create VM 2
        Vm vm2 = new VmSimple(1000, 2);
        vm2.setRam(2048);
        vm2.setBw(1000);
        vm2.setSize(10000);

        // 8. Submit VMs to Broker
        List<Vm> vmList = new ArrayList<>();
        vmList.add(vm1);
        vmList.add(vm2);

        broker.submitVmList(vmList);

        // 9. Create four Cloudlets
        List<Cloudlet> cloudletList = new ArrayList<>();

        long[] lengths = {10000, 20000, 30000, 40000};

        for (long length : lengths) {
            Cloudlet cloudlet = new CloudletSimple(length, 1);
            cloudletList.add(cloudlet);
        }

        // 10. Submit Cloudlets to Broker
        broker.submitCloudletList(cloudletList);

        // 11. Start simulation
        simulation.start();

        // 12. Display results
        List<Cloudlet> finishedCloudlets =
                broker.getCloudletFinishedList();

        System.out.println("\n========== SIMULATION RESULTS ==========");
        System.out.println("VMs created: "
                + broker.getVmCreatedList().size());

        System.out.println("Cloudlets submitted: "
                + cloudletList.size());

        System.out.println("Cloudlets completed: "
                + finishedCloudlets.size());

        for (Cloudlet cloudlet : finishedCloudlets) {
            System.out.println(
                    "Cloudlet ID: " + cloudlet.getId()
                    + " | VM ID: " + cloudlet.getVm().getId()
                    + " | Length: " + cloudlet.getLength()
                    + " MI"
            );
        }

        System.out.println("========================================");
    }
}
