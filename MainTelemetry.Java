import java.util.*;
public class MainTelemetry {
    public static void main(String[] args) {
        TelemetryProcessor processor = new TelemetryProcessor();

        // Producer thread for Sat1
        Thread producer1 = new Thread(() -> {
            while (true) {
                String param;
                double rand = Math.random(); 
                if (rand < 0.5) {
                     param = "temperature";
                    } else {
                        param = "voltage";
                    }
                double value = Math.random() * 100;
                TelemetryPacket packet = new TelemetryPacket("Sat1", System.currentTimeMillis(), param, value);
                processor.ingest(packet);
                try { 
                    Thread.sleep(1000); 
                } catch (InterruptedException e) {

                }
            }
        });

        // Producer thread for Sat2
        Thread producer2 = new Thread(() -> {
        while (true) {
        String param;
        double rand = Math.random(); 

        if (rand < 0.5) {
            param = "temperature";
        } else {
            param = "voltage";
        }

        double value = Math.random() * 100;
        TelemetryPacket packet = new TelemetryPacket("Sat2", System.currentTimeMillis(), param, value);
        processor.ingest(packet);

        try { 
            Thread.sleep(1200); 
        } catch (InterruptedException e) { }
    }
});
 
        producer1.start();
        producer2.start();

       while (true) {
    try { 
        Thread.sleep(5000); 
    } catch (InterruptedException e) {}

    long now = System.currentTimeMillis();

    double latestTemp1 = processor.getLatestValue("Sat1", "temperature");
    double latestTemp2 = processor.getLatestValue("Sat2", "temperature");

    double avgVolt1 = processor.getAverage("Sat1", "voltage", now - 10000, now);
    double avgVolt2 = processor.getAverage("Sat2", "voltage", now - 10000, now);

    List<TelemetryPacket> anomalies1 = processor.getAnomalies("Sat1", "temperature", 0, 80);
    List<TelemetryPacket> anomalies2 = processor.getAnomalies("Sat2", "temperature", 0, 80);

    System.out.println("Sat1 latest temperature: " + latestTemp1);
    System.out.println("Sat2 latest temperature: " + latestTemp2);
    System.out.println("Sat1 average voltage: " + avgVolt1);
    System.out.println("Sat2 average voltage: " + avgVolt2);
    System.out.println("Sat1 temperature anomalies: " + anomalies1);
    System.out.println("Sat2 temperature anomalies: " + anomalies2);
    System.out.println("                                      ");
}
    }
}
