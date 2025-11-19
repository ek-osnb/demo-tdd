package ek.osnb.demotdd.model;

public class SubnetInfo {

    private final String cidr;
    private final String subnetMask;
    private final String networkAddress;
    private final String firstHostAddress;
    private final String lastHostAddress;
    private final String broadcastAddress;
    private final Long totalHosts;
    private final Long usableHosts;

    private SubnetInfo(String cidr,
                       String subnetMask,
                       String networkAddress,
                       String firstHostAddress,
                       String lastHostAddress,
                       String broadcastAddress,
                       Long totalHosts,
                       Long usableHosts) {
        this.cidr = cidr;
        this.subnetMask = subnetMask;
        this.networkAddress = networkAddress;
        this.firstHostAddress = firstHostAddress;
        this.lastHostAddress = lastHostAddress;
        this.broadcastAddress = broadcastAddress;
        this.totalHosts = totalHosts;
        this.usableHosts = usableHosts;

    }

    // "10.43.134.10/11"
    public static SubnetInfo from(String cidr) {
        String[] parts = cidr.split("/");
        String ip = parts[0];
        int networkPart = Integer.parseInt(parts[1]);

        int mask = 0xFFFFFFFF << (32 - networkPart);

        String subnetMask = intToIpv4(mask);

        int ipInt = ipv4ToInt(ip);

        int networkAddressInt = ipInt & mask;

        String networkAddress = intToIpv4(networkAddressInt);

        // Broadcast
        int broadcastInt = networkAddressInt | ~mask;

        String broadcastIp = intToIpv4(broadcastInt);

        // First host
        int firstHostInt = networkAddressInt+1;
        String firstHostAddress = intToIpv4(firstHostInt);

        // Last host
        int lastHostInt = broadcastInt-1;
        String lastHostAddress = intToIpv4(lastHostInt);

        // total hosts
        long totalHosts = (long) Math.pow(2,32-networkPart);

        // total usable hosts
        long usableHosts = totalHosts -2;


        return new SubnetInfo(cidr,
                subnetMask,
                networkAddress,
                firstHostAddress,
                lastHostAddress,
                broadcastIp,
                totalHosts,
                usableHosts
        );
    }

    private static String intToIpv4(int ip) {
        int octet1Net = ip >>> 24L & 0xFF;
        int octet2Net = ip >>> 16L & 0xFF;
        int octet3Net = ip >>> 8L & 0xFF;
        int octet4Net = ip & 0xFF;
        return octet1Net+"."+octet2Net+"."+octet3Net+"."+octet4Net;
    }

    private static int ipv4ToInt(String ip) {
        String[] ipParts = ip.split("\\.");

        int result = 0;

        for (int i = 0; i < 4; i++) {
            int ipInt = Integer.parseInt(ipParts[i]);
            result = (result << 8 ) | ipInt;
        }
        return result;
    }

    public String getSubnetMask() {
        return this.subnetMask;
    }

    public String getNetworkAddress() {
        return this.networkAddress;
    }

    public String getBroadcastAddress() {
        return this.broadcastAddress;
    }

    public String getFirstHostAddress() {
        return this.firstHostAddress;
    }

    public String getLastHostAddress() {
        return this.lastHostAddress;
    }

    public long getTotalHosts() {
        return this.totalHosts;
    }

    public long getUsableHosts() {
        return this.usableHosts;
    }
}
