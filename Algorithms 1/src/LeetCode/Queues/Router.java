package LeetCode.Queues;

import java.util.*;

public class Router {

    class Packet{
        int source;
        int destination;
        int timestamp;

        public Packet(int source, int destination, int timestamp) {
            this.source = source;
            this.destination = destination;
            this.timestamp = timestamp;
        }
    }
    Queue<Packet> memory = new LinkedList<>();
    int size;
    Map<Long, Packet> visited = new HashMap<>();
    Map<Integer, List<Packet>> packetsByDestination = new HashMap<>();
    public Router(int memoryLimit) {
        this.size = memoryLimit;
    }

    public boolean addPacket(int source, int destination, int timestamp) {
        Packet packet = new Packet(source, destination, timestamp);
        long unique = ((long)packet.destination<<40) | ((long)packet.destination << 20) | ((long)packet.timestamp);

        if(visited.containsKey(unique)){
            return false;
        }
        if(memory.size() == size){
            Packet p = memory.poll();
            visited.remove(unique);
        }
        visited.put(unique,  packet);
        memory.offer(packet);
        packetsByDestination.putIfAbsent(destination, new ArrayList<>());
        packetsByDestination.get(destination).add(packet);
        return true;
    }
    private void addToTreeMap(Packet packet) {
        int dest = packet.destination;
        if (!packetsByDestination.containsKey(dest)) {
            packetsByDestination.put(dest, new LinkedList<>());
        }
        packetsByDestination.get(dest).add(packet);
    }

    private void removeFromTreeMap(Packet packet) {
        int dest = packet.destination;
        List<Packet> packets = packetsByDestination.get(dest);
        if (packets != null) {
            packets.remove(packet);
            if (packets.isEmpty()) {
                packetsByDestination.remove(dest);
            }
        }
    }

    public int[] forwardPacket() {
        if(memory.isEmpty()){
            return new int[] {};
        }
        Packet removed = memory.poll();
        long unique = ((long)removed.source<<40) | ((long)removed.source << 20) | ((long)removed.timestamp);
        visited.remove(unique);
        packetsByDestination.get(removed.destination).remove(removed);
        int[] packets = new int[3];

        packets[0] = removed.source;
        packets[1] = removed.destination;
        packets[2] = removed.timestamp;
        return packets;
    }

    public int getCount(int destination, int startTime, int endTime) {
        List<Packet> packetsToDestination = packetsByDestination.get(destination);
        if (packetsToDestination == null) {
            return 0;
        }
        int left = lowerBound(packetsToDestination, startTime, destination);
        int right =  upperBound(packetsToDestination, endTime, destination);
        return right - left;
    }
    private int lowerBound(final List<Packet> list, final int target, int destination) {
        int low = 0, high = list.size();

        while(low < high) {
            final int mid = (low + high) >>> 1;
            if(list.get(destination).timestamp < target) low = mid + 1;
            else high = mid;
        }

        return low;
    }

    private int upperBound(final List<Packet> list, final int target, int destination) {
        int low = 0, high = list.size();

        while(low < high) {
            final int mid = (low + high) >>> 1;

            if(list.get(destination).timestamp <= target)
                low = mid + 1;
            else
                high = mid;
        }

        return low;
    }
}
