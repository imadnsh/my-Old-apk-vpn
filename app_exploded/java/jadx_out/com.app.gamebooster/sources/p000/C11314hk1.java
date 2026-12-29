package p000;

import com.speedchecker.android.sdk.Public.PacketLossTest;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.ArrayList;

/* renamed from: hk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11314hk1 extends Thread {
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        DatagramSocket datagramSocket;
        ArrayList arrayList;
        while (!isInterrupted()) {
            byte[] bArr = new byte[2048];
            DatagramPacket datagramPacket = new DatagramPacket(bArr, 2048);
            try {
                datagramSocket = PacketLossTest.socket;
                datagramSocket.receive(datagramPacket);
                String[] split = new String(bArr, 0, datagramPacket.getLength()).split("\\|");
                int unused = PacketLossTest.packetServerReceivedCount = Integer.parseInt(split[3]);
                int unused2 = PacketLossTest.packetServerSendCount = Integer.parseInt(split[4]);
                arrayList = PacketLossTest.packetNumbers;
                arrayList.add(Integer.valueOf(Integer.parseInt(split[2])));
                PacketLossTest.access$1108();
            } catch (Exception unused3) {
            }
        }
    }
}
