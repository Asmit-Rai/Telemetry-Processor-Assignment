import java.util.*;

class TelemetryProcessor {
    List<TelemetryPacket> packets = new ArrayList<>();

    // Receive and store the telemetry data.
    public void ingest(TelemetryPacket p) {
        packets.add(p);
    }
    //Getting Lastest Value
    public double getLatestValue(String sat, String param) {
        double value = 0;
        long time = 0;
        for (TelemetryPacket p : packets) {
            if (p.getSatelliteId().equals(sat) && p.getParameter().equals(param) && p.getTimestamp() > time) {
                value = p.getValue();
                time = p.getTimestamp();
            }
        }
        return value;
    }

    //Getting Average Value
    public double getAverage(String sat, String param, long from, long to) {
        double sum = 0;
        int count = 0;
        for (TelemetryPacket p : packets) {
            if (p.getSatelliteId().equals(sat) && p.getParameter().equals(param)
                && p.getTimestamp() >= from && p.getTimestamp() <= to) {
                sum += p.getValue();
                count++;
            }
        }
         if (count == 0) {
            return 0;
        } else {
            return sum / count;
        }
    }

    public List<TelemetryPacket> getAnomalies(String sat, String param, double min, double max) {
        List<TelemetryPacket> result = new ArrayList<>();
        for (TelemetryPacket p : packets) {
            if (p.getSatelliteId().equals(sat) && p.getParameter().equals(param)
                && (p.getValue() < min || p.getValue() > max)) {
                result.add(p);
            }
        }
        return result;
    }
}