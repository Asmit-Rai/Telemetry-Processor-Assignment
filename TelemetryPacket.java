class TelemetryPacket {
    String satelliteId;
    long timestamp;
    String parameter;
    double value;

    public TelemetryPacket(String satelliteId, long timestamp, String parameter, double value) {
        this.satelliteId = satelliteId;
        this.timestamp = timestamp;
        this.parameter = parameter;
        this.value = value;
    }
    public String getSatelliteId(){ 
        return satelliteId; 
    }
    public long getTimestamp(){ 
        return timestamp; 
    }
    public String getParameter()  { 
        return parameter; 
    }
    public double getValue(){ 
        return value; 
    }

    @Override
    public String toString() {
        return satelliteId + " " + parameter + " " + timestamp + " " + value;
    }
}
