import java.util.*;
public class HashTablesFundamental {
    class Entry {
        String ip;
        long expiry;
        Entry(String ip, long ttl) {
            this.ip = ip;
            this.expiry = System.currentTimeMillis() + ttl;
        }
    }
    HashMap<String, Entry> cache = new HashMap<>();
    int hits = 0;
    int misses = 0;
    public String resolve(String domain) {
        Entry e = cache.get(domain);
        if (e != null && System.currentTimeMillis() < e.expiry) {
            hits++;
            return "Cache HIT -> " + e.ip;
        }
        misses++;
        String ip = "192.168." + new Random().nextInt(255);
        cache.put(domain, new Entry(ip, 5000));
        return "Cache MISS -> " + ip;
    }
    public void stats() {
        int total = hits + misses;
        double rate = (total == 0) ? 0 : (hits * 100.0 / total);

        System.out.println("Hit Rate: " + rate + "%");
    }
    public static void main(String[] args) {
        HashTablesFundamental dns = new HashTablesFundamental();
        System.out.println(dns.resolve("google.com"));
        System.out.println(dns.resolve("google.com"));

        dns.stats();
    }
}