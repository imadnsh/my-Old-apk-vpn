package com.speedchecker.android.sdk.Public;

import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Public.PacketLossTwamp;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import p000.Ry2;
import p000.Sw2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PacketLossTwamp {
    public static Result lastResult;

    public static class Result {
        public int jitter;
        public int outOfOrder;
        public double packetDiscard;
        public double packetLoss;
        public int ping;
        public List<Long> pingSamples;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runTest$0(Integer num, int i, InetAddress inetAddress, Integer num2, DatagramSocket datagramSocket, AtomicInteger atomicInteger, Long l) {
        for (int i2 = 0; i2 < num.intValue(); i2++) {
            byte[] bytes = ("TWAMPv1|" + String.format("%03d", Integer.valueOf(i2)) + C5626m.f40461ad + System.currentTimeMillis() + C5626m.f40461ad + Ry2.m6555d(i - 26)).getBytes();
            try {
                datagramSocket.send(new DatagramPacket(bytes, bytes.length, inetAddress, num2.intValue()));
                atomicInteger.getAndIncrement();
                Sw2.m6848m(l.longValue());
            } catch (Exception e) {
                EDebug.m27040l(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$runTest$1(long j, long j2, DatagramSocket datagramSocket, AtomicInteger atomicInteger, List list, List list2) {
        while (System.currentTimeMillis() - j < j2) {
            try {
                byte[] bArr = new byte[2048];
                DatagramPacket datagramPacket = new DatagramPacket(bArr, 2048);
                try {
                    datagramSocket.receive(datagramPacket);
                    String[] split = new String(bArr, 0, datagramPacket.getLength()).split("\\|");
                    long currentTimeMillis = System.currentTimeMillis() - Long.parseLong(split[2]);
                    if (currentTimeMillis > 0 && currentTimeMillis < 10000) {
                        atomicInteger.getAndIncrement();
                        list.add(Integer.valueOf(Integer.parseInt(split[1])));
                        list2.add(Long.valueOf(currentTimeMillis));
                    }
                } catch (Exception unused) {
                }
            } catch (Exception unused2) {
                return;
            }
        }
    }

    public static String runTest(String str) {
        try {
            String str2 = "";
            int i = 10;
            int i2 = 2112;
            long j = 50;
            for (String str3 : str.split(Pattern.quote(C5626m.f40461ad))) {
                if (str3.startsWith("host=")) {
                    str2 = str3.substring(5);
                } else if (str3.startsWith("port=")) {
                    i2 = Integer.parseInt(str3.substring(5));
                } else if (str3.startsWith("packetCount=")) {
                    i = Integer.parseInt(str3.substring(12));
                } else if (str3.startsWith("interval=")) {
                    j = Long.parseLong(str3.substring(9));
                }
            }
            return runTest(str2, Integer.valueOf(i), Integer.valueOf(i2), Long.valueOf(j), 44);
        } catch (Exception unused) {
            return "|ERROR";
        }
    }

    public static String runTest(String str, final Integer num, final Integer num2, final Long l, final int i) {
        String str2 = "";
        try {
            lastResult = null;
            final long currentTimeMillis = System.currentTimeMillis();
            final long intValue = 1000 + (num.intValue() * l.longValue());
            final AtomicInteger atomicInteger = new AtomicInteger();
            final AtomicInteger atomicInteger2 = new AtomicInteger();
            final ArrayList arrayList = new ArrayList();
            final ArrayList arrayList2 = new ArrayList();
            final InetAddress byName = InetAddress.getByName(str);
            final DatagramSocket datagramSocket = new DatagramSocket();
            try {
                new Thread(new Runnable() { // from class: jk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PacketLossTwamp.lambda$runTest$0(num, i, byName, num2, datagramSocket, atomicInteger, l);
                    }
                }).start();
                new Thread(new Runnable() { // from class: kk1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PacketLossTwamp.lambda$runTest$1(currentTimeMillis, intValue, datagramSocket, atomicInteger2, arrayList, arrayList2);
                    }
                }).start();
                Thread.sleep(intValue);
                if (atomicInteger2.get() > 0) {
                    str2 = "|PacketsSend=" + atomicInteger.get();
                    try {
                        double min = Math.min((Math.abs(atomicInteger.get() - atomicInteger2.get()) * 100.0d) / atomicInteger.get(), 100.0d);
                        int abs = Math.abs(atomicInteger.get() - atomicInteger2.get());
                        String str3 = (str2 + "|PacketLoss=" + min) + "|PacketLossCount=" + abs;
                        Iterator it = arrayList2.iterator();
                        String str4 = "";
                        while (it.hasNext()) {
                            str4 = str4 + ((Long) it.next()) + ":";
                        }
                        int m6859x = Sw2.m6859x(arrayList2);
                        String str5 = (str3 + "|RTT=" + str4) + "|Jitter=" + m6859x;
                        Iterator it2 = arrayList.iterator();
                        int i2 = 0;
                        int i3 = 0;
                        int i4 = 0;
                        int i5 = 0;
                        int i6 = 0;
                        while (it2.hasNext()) {
                            Integer num3 = (Integer) it2.next();
                            if (num3.intValue() != i6) {
                                i5++;
                                if (i3 > 1) {
                                    if (i4 != 0) {
                                        i3 = Math.min(i3, i4);
                                    }
                                    i4 = i3;
                                }
                                i6 = num3.intValue();
                                i3 = 1;
                            } else {
                                i3++;
                            }
                            i6++;
                            i2 = Math.max(i3, i2);
                        }
                        if (i3 > 1) {
                            if (i4 != 0) {
                                i3 = Math.min(i3, i4);
                            }
                            i4 = i3;
                        }
                        int i7 = i5 - abs;
                        if (i7 < 0) {
                            i7 = 0;
                        }
                        String str6 = ((str5 + "|OutOfOrderCount=" + i7) + "|MinSequential=" + i4) + "|MaxSequential=" + i2;
                        long longValue = ((Long) arrayList2.get(0)).longValue();
                        long longValue2 = ((Long) arrayList2.get(0)).longValue();
                        Iterator it3 = arrayList2.iterator();
                        long j = 0;
                        while (it3.hasNext()) {
                            Long l2 = (Long) it3.next();
                            j += l2.longValue();
                            if (l2.longValue() < longValue) {
                                longValue = l2.longValue();
                            }
                            if (l2.longValue() > longValue2) {
                                longValue2 = l2.longValue();
                            }
                        }
                        String str7 = (str6 + "|min=" + longValue) + "|max=" + longValue2;
                        String str8 = str7 + "|avg=" + Sw2.m6840e(j / arrayList2.size());
                        double d = ((i7 + abs) * 100.0d) / atomicInteger.get();
                        str2 = str8 + "|PacketDiscard=" + d;
                        Result result = new Result();
                        lastResult = result;
                        result.jitter = m6859x;
                        result.packetLoss = min;
                        result.packetDiscard = d;
                        result.outOfOrder = i5;
                        result.ping = (int) longValue;
                        result.pingSamples = new ArrayList();
                        lastResult.pingSamples.addAll(arrayList2);
                    } catch (Exception e) {
                        e = e;
                        EDebug.m27038l(e.toString());
                        return str2;
                    }
                } else {
                    str2 = "|ERROR";
                }
                datagramSocket.close();
                return str2;
            } catch (Exception e2) {
                e = e2;
                str2 = "";
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
