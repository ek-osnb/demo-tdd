package ek.osnb.demotdd.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubnetInfoTests {

    @Test
    void calculates_subnet_mask_from_cidr() {
        SubnetInfo info = SubnetInfo.from("10.43.134.10/11");

        assertEquals(info.getSubnetMask(),"255.224.0.0", "Subnet mask should be correct");
    }

    @Test
    void calculates_subnet_mask_from_cidr_2() {
        SubnetInfo info = SubnetInfo.from("192.168.0.123/24");

        assertEquals(info.getSubnetMask(),"255.255.255.0", "Subnet mask should be correct");
    }

    @Test
    void calculates_network_address_from_cidr() {
        SubnetInfo info = SubnetInfo.from("10.43.134.10/11");

        assertEquals(info.getNetworkAddress(),"10.32.0.0", "Network address should be correct");
    }

    @Test
    void calculates_broadcast_address_from_cidr() {
        SubnetInfo info = SubnetInfo.from("10.43.134.10/11");

        assertEquals(info.getBroadcastAddress(),"10.63.255.255", "Broadcast address should be correct");
    }

    @Test
    void calculates_first_host_address() {
        SubnetInfo info = SubnetInfo.from("10.43.134.10/11");

        assertEquals(info.getFirstHostAddress(),"10.32.0.1", "First host address should be correct");
    }

    @Test
    void calculates_last_host_address() {
        SubnetInfo info = SubnetInfo.from("10.43.134.10/11");

        assertEquals(info.getLastHostAddress(),"10.63.255.254", "Last host address should be correct");
    }

    @Test
    void calculates_total_hosts() {
        SubnetInfo info = SubnetInfo.from("10.43.134.10/11");

        assertEquals(info.getTotalHosts(),2_097_152L);
    }

    @Test
    void calculates_usable_hosts() {
        SubnetInfo info = SubnetInfo.from("10.43.134.10/11");

        assertEquals(info.getUsableHosts(),2_097_150L);
    }


//    @Test
    void bitLeftShifting() {
//        int a = 0xF;
//        int b = 0b0011;
//        int c = b << 4L; // 0011 -> 0110
//
//
//        System.out.println(c);
//
//        int d = ~b & 0xF;
//        System.out.println(d);

        int a = 0b1100;
        int b = 0b0001;


        int c = a | b;
        System.out.println(c);


    }
}
