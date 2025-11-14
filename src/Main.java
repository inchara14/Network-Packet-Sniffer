import org.pcap4j.core.PcapNetworkInterface;
import org.pcap4j.core.Pcaps;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            List<PcapNetworkInterface> interfaces = Pcaps.findAllDevs();
            if (interfaces == null || interfaces.isEmpty()) {
                System.out.println("No network interfaces found!");
                return;
            }

            // If called with "list", just print interfaces and exit
            if (args.length > 0 && args[0].equals("list")) {
                System.out.println("Available Network Interfaces:");
                int index = 0;
                for (PcapNetworkInterface device : interfaces) {
                    System.out.println(index++ + ": " + device.getDescription());
                }
                return;
            }

            // If interface number passed via args
            if (args.length > 0) {
                int chosenIndex = Integer.parseInt(args[0]);
                if (chosenIndex < 0 || chosenIndex >= interfaces.size()) {
                    System.out.println("Invalid interface index!");
                    return;
                }
                PcapNetworkInterface nif = interfaces.get(chosenIndex);
                System.out.println("Capturing on interface: " + nif.getName());
                PacketSniffer sniffer = new PacketSniffer(nif);
                sniffer.startCapture();
                return;
            }

            // Fallback: interactive mode
            System.out.println("Available Network Interfaces:");
            int index = 0;
            for (PcapNetworkInterface device : interfaces) {
                System.out.println(index++ + ": " + device.getDescription());
            }
            System.out.print("\nEnter the interface number to capture: ");
            Scanner sc = new Scanner(System.in);
            int chosenIndex = sc.nextInt();
            sc.close();

            if (chosenIndex < 0 || chosenIndex >= interfaces.size()) {
                System.out.println("Invalid interface number!");
                return;
            }

            PcapNetworkInterface nif = interfaces.get(chosenIndex);
            System.out.println("\nCapturing on interface: " + nif.getName());
            PacketSniffer sniffer = new PacketSniffer(nif);
            sniffer.startCapture();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
