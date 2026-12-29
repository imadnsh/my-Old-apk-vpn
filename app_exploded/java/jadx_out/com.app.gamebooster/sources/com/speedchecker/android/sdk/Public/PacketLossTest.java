package com.speedchecker.android.sdk.Public;

import android.content.Context;
import com.speedchecker.android.sdk.Models.PacketLossResult;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import p000.C11314hk1;
import p000.C11477ik1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PacketLossTest {
    private static final String cloudFlareServerUrl = "loadingtest.com";
    private static int maxPacketsCount = 250;
    private static int packetClientReceivedCount;
    private static int packetClientSendCount;
    private static ArrayList<Integer> packetNumbers = new ArrayList<>();
    private static int packetServerReceivedCount;
    private static int packetServerSendCount;
    private static Integer port;
    private static C11314hk1 receiverThread;
    private static C11477ik1 senderThread;
    private static InetAddress serverAddress;
    private static DatagramSocket socket;
    private static String testServerUrl;
    private static String testUUID;

    public static /* synthetic */ int access$1108() {
        int i = packetClientReceivedCount;
        packetClientReceivedCount = i + 1;
        return i;
    }

    public static /* synthetic */ int access$708() {
        int i = packetClientSendCount;
        packetClientSendCount = i + 1;
        return i;
    }

    public static PacketLossResult getPacketLoss() {
        if (testServerUrl.contains(cloudFlareServerUrl)) {
            return null;
        }
        PacketLossResult packetLossResult = new PacketLossResult();
        packetLossResult.packetLossDL = getPacketLossDL();
        Double packetLossUL = getPacketLossUL();
        packetLossResult.packetLossUL = packetLossUL;
        Double d = packetLossResult.packetLossDL;
        if (d != null && packetLossUL != null) {
            packetLossResult.packetLoss = Double.valueOf((packetLossResult.packetLossUL.doubleValue() + d.doubleValue()) / 2.0d);
        }
        Iterator<Integer> it = packetNumbers.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            Integer next = it.next();
            if (next.intValue() != i2) {
                i++;
                if (i5 > 1 && (i5 < i4 || i4 == 0)) {
                    i4 = i5;
                }
                i2 = next.intValue();
                i5 = 0;
            } else {
                i5++;
            }
            i2++;
            i3 = Math.max(i5, i3);
        }
        int abs = i - Math.abs(packetClientSendCount - packetNumbers.size());
        packetLossResult.packetsOutOfOrder = Integer.valueOf(abs >= 0 ? abs : 0);
        packetLossResult.maxSequential = Integer.valueOf(i3);
        packetLossResult.minSequential = Integer.valueOf(i4);
        packetLossResult.packetDiscard = Double.valueOf(((r2 + r1) * 100.0d) / packetClientSendCount);
        return packetLossResult;
    }

    public static Double getPacketLossDL() {
        if (packetClientReceivedCount == 0) {
            return null;
        }
        double abs = (Math.abs(packetServerSendCount - r0) * 100.0d) / packetServerSendCount;
        if (abs > 100.0d) {
            return null;
        }
        return Double.valueOf(abs);
    }

    public static Double getPacketLossUL() {
        if (packetClientReceivedCount == 0) {
            return null;
        }
        double abs = (Math.abs(packetClientSendCount - packetServerReceivedCount) * 100.0d) / packetClientSendCount;
        if (abs > 100.0d) {
            return null;
        }
        return Double.valueOf(abs);
    }

    public static void startTest(Context context, String str, Integer num, Integer num2) {
        if (str == null) {
            return;
        }
        packetNumbers.clear();
        maxPacketsCount = num.intValue();
        testServerUrl = str;
        if (str.contains(cloudFlareServerUrl)) {
            return;
        }
        port = num2;
        testUUID = UUID.randomUUID().toString();
        packetClientReceivedCount = 0;
        packetServerReceivedCount = 0;
        packetServerSendCount = 0;
        packetClientSendCount = 0;
        DatagramSocket datagramSocket = socket;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
        C11477ik1 c11477ik1 = senderThread;
        if (c11477ik1 != null) {
            c11477ik1.interrupt();
        }
        C11314hk1 c11314hk1 = receiverThread;
        if (c11314hk1 != null) {
            c11314hk1.interrupt();
        }
        try {
            socket = new DatagramSocket();
            serverAddress = InetAddress.getByName(str);
            C11477ik1 c11477ik12 = new C11477ik1();
            senderThread = c11477ik12;
            c11477ik12.start();
            C11314hk1 c11314hk12 = new C11314hk1();
            receiverThread = c11314hk12;
            c11314hk12.start();
        } catch (Exception e) {
            EDebug.m27038l(e.toString());
        }
    }

    public static void stopTest() {
        C11477ik1 c11477ik1 = senderThread;
        if (c11477ik1 != null) {
            c11477ik1.interrupt();
            senderThread = null;
        }
        C11314hk1 c11314hk1 = receiverThread;
        if (c11314hk1 != null) {
            c11314hk1.interrupt();
            receiverThread = null;
        }
        DatagramSocket datagramSocket = socket;
        if (datagramSocket != null) {
            datagramSocket.close();
            socket = null;
        }
    }
}
