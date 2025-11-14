import org.pcap4j.core.*;
import org.pcap4j.packet.Packet;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PacketSniffer {

    private static final int SNAPLEN = 65536;
    private static final int TIMEOUT = 10;
    private static final String LOG_FILE = "packet_log.txt";

    private PcapNetworkInterface networkInterface;

    public PacketSniffer(PcapNetworkInterface nif) {
        this.networkInterface = nif;
    }

    public void startCapture() {
        try (PcapHandle handle = networkInterface.openLive(SNAPLEN, PcapNetworkInterface.PromiscuousMode.PROMISCUOUS, TIMEOUT)) {

            System.out.println("Started capturing packets... (Press Ctrl+C to stop)\n");

            FileWriter writer = new FileWriter(LOG_FILE, true);

            handle.loop(-1, (Packet packet) -> {
                String info = PacketAnalyzer.analyze(packet);
                System.out.println(info);
                try {
                    writer.write(info + "\n");
                    writer.flush();
                    } 
                    catch (IOException e) {
                        e.printStackTrace();
                        }
                        });

        } catch (InterruptedException e) {
            System.out.println("\nCapture stopped by user.");
        } catch (PcapNativeException | NotOpenException | IOException e) {
            e.printStackTrace();
        }
    }
}
