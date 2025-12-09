package echo;

import java.util.HashMap;

public class SafeTable {
    private HashMap<String, String> table;

    public SafeTable() {
        table = new HashMap<>();
    }

    public synchronized String get(String request) {
        return table.get(request);
    }

    public synchronized void put(String request, String response) {
        table.put(request, response);
    }

}