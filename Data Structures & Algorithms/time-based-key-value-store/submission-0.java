class TimestampValue {
    private int timestamp;
    private String value;

    public TimestampValue(int timestamp, String value) {
        this.timestamp = timestamp;
        this.value = value;
    }

    public int getTimestamp() {
        return timestamp;
    }

    public String getValue() {
        return value;
    }
}

class TimeMap {
    private Map<String, List<TimestampValue>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new TimestampValue(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if (!map.containsKey(key)) {
            return "";
        }

        List<TimestampValue> list = map.get(key);
        String prev = "";
        for (TimestampValue t : list) {
            if (t.getTimestamp() <= timestamp) {
                prev = t.getValue();
            }
        }
        return prev;
    }
}


/*
2

1 happy
3 sad

*/
