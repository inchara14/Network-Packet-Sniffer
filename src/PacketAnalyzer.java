import org.pcap4j.packet.Packet;
import org.pcap4j.packet.IpV4Packet;
import org.pcap4j.packet.TcpPacket;
import org.pcap4j.packet.UdpPacket;

public class PacketAnalyzer {
    public static String analyze(Packet packet) {
        StringBuilder sb = new StringBuilder();

        sb.append("Captured Packet: ").append(packet.length()).append(" bytes");

        IpV4Packet ipV4Packet = packet.get(IpV4Packet.class);
        if (ipV4Packet != null) {
            IpV4Packet.IpV4Header header = ipV4Packet.getHeader();
            sb.append("\nSource IP: ").append(header.getSrcAddr())
              .append("\nDestination IP: ").append(header.getDstAddr());
        }

        TcpPacket tcpPacket = packet.get(TcpPacket.class);
        if (tcpPacket != null) {
            TcpPacket.TcpHeader header = tcpPacket.getHeader();
            sb.append("\nProtocol: TCP")
              .append("\nSource Port: ").append(header.getSrcPort())
              .append("\nDestination Port: ").append(header.getDstPort());
        }

        UdpPacket udpPacket = packet.get(UdpPacket.class);
        if (udpPacket != null) {
            UdpPacket.UdpHeader header = udpPacket.getHeader();
            sb.append("\nProtocol: UDP")
              .append("\nSource Port: ").append(header.getSrcPort())
              .append("\nDestination Port: ").append(header.getDstPort());
        }

        sb.append("\n-----------------------------------");
        return sb.toString();
    }
}
