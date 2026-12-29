package p000;

import com.safedk.android.analytics.brandsafety.C5626m;
import com.speedchecker.android.sdk.Public.EDebug;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.UUID;

/* renamed from: jy2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC11683jy2 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f50505a;

    /* renamed from: b */
    public final /* synthetic */ long f50506b;

    /* renamed from: c */
    public final /* synthetic */ DatagramSocket f50507c;

    /* renamed from: d */
    public final /* synthetic */ InetAddress f50508d;

    /* renamed from: e */
    public final /* synthetic */ C12273ne0 f50509e;

    public RunnableC11683jy2(C12273ne0 c12273ne0, int i, long j, DatagramSocket datagramSocket, InetAddress inetAddress) {
        this.f50509e = c12273ne0;
        this.f50505a = i;
        this.f50506b = j;
        this.f50507c = datagramSocket;
        this.f50508d = inetAddress;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DatagramSocket datagramSocket;
        String str;
        int i;
        long j;
        String[] split;
        long parseLong;
        long parseLong2;
        RunnableC11683jy2 runnableC11683jy2 = this;
        C12273ne0 c12273ne0 = runnableC11683jy2.f50509e;
        DatagramSocket datagramSocket2 = runnableC11683jy2.f50507c;
        String uuid = UUID.randomUUID().toString();
        int i2 = runnableC11683jy2.f50505a - 1;
        long currentTimeMillis = System.currentTimeMillis() + runnableC11683jy2.f50506b;
        long j2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (!c12273ne0.f53350a && System.currentTimeMillis() < currentTimeMillis) {
            try {
                if (System.currentTimeMillis() - j2 >= 1000) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("VOIP_RTT|");
                    sb.append(uuid);
                    sb.append(C5626m.f40461ad);
                    int i5 = i4 + 1;
                    sb.append(i5);
                    sb.append(C5626m.f40461ad);
                    sb.append(System.nanoTime());
                    byte[] bArr = new byte[1024];
                    byte[] bytes = sb.toString().getBytes();
                    System.arraycopy(bytes, i3, bArr, i3, bytes.length);
                    datagramSocket2.send(!datagramSocket2.isConnected() ? new DatagramPacket(bArr, 1024, runnableC11683jy2.f50508d, i2) : new DatagramPacket(bArr, 1024));
                    long currentTimeMillis2 = System.currentTimeMillis();
                    try {
                        datagramSocket2.receive(new DatagramPacket(bArr, 1024));
                        long nanoTime = System.nanoTime();
                        String trim = new String(bArr).trim();
                        if (trim.contains("VOIP_RTT")) {
                            try {
                                split = trim.split("\\|");
                                parseLong = Long.parseLong(split[3]);
                                datagramSocket = datagramSocket2;
                                str = uuid;
                            } catch (Exception e) {
                                e = e;
                                datagramSocket = datagramSocket2;
                                str = uuid;
                            }
                            try {
                                parseLong2 = Long.parseLong(split[4]);
                                i = i2;
                                j = currentTimeMillis;
                            } catch (Exception e2) {
                                e = e2;
                                i = i2;
                                j = currentTimeMillis;
                                try {
                                    EDebug.m27040l(e);
                                } catch (Exception e3) {
                                    e = e3;
                                    EDebug.m27040l(e);
                                    i4 = i5;
                                    j2 = currentTimeMillis2;
                                    Thread.sleep(50L);
                                    runnableC11683jy2 = this;
                                    datagramSocket2 = datagramSocket;
                                    uuid = str;
                                    i2 = i;
                                    currentTimeMillis = j;
                                    i3 = 0;
                                }
                                i4 = i5;
                                j2 = currentTimeMillis2;
                                Thread.sleep(50L);
                                runnableC11683jy2 = this;
                                datagramSocket2 = datagramSocket;
                                uuid = str;
                                i2 = i;
                                currentTimeMillis = j;
                                i3 = 0;
                            }
                            try {
                                float m6837b = Sw2.m6837b((((nanoTime - parseLong) - parseLong2) / 1000.0f) / 1000.0f, 2);
                                EDebug.m27038l("startRtcpWorker(): packet received -> VOIP_RTT:: r:" + nanoTime + " | s:" + parseLong + " | d:" + parseLong2 + " | rtt:" + m6837b);
                                ((ArrayList) c12273ne0.f53353d).add(Float.valueOf(m6837b));
                            } catch (Exception e4) {
                                e = e4;
                                EDebug.m27040l(e);
                                i4 = i5;
                                j2 = currentTimeMillis2;
                                Thread.sleep(50L);
                                runnableC11683jy2 = this;
                                datagramSocket2 = datagramSocket;
                                uuid = str;
                                i2 = i;
                                currentTimeMillis = j;
                                i3 = 0;
                            }
                        } else {
                            datagramSocket = datagramSocket2;
                            str = uuid;
                            i = i2;
                            j = currentTimeMillis;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        datagramSocket = datagramSocket2;
                        str = uuid;
                        i = i2;
                        j = currentTimeMillis;
                    }
                    i4 = i5;
                    j2 = currentTimeMillis2;
                } else {
                    datagramSocket = datagramSocket2;
                    str = uuid;
                    i = i2;
                    j = currentTimeMillis;
                }
                Thread.sleep(50L);
                runnableC11683jy2 = this;
                datagramSocket2 = datagramSocket;
                uuid = str;
                i2 = i;
                currentTimeMillis = j;
                i3 = 0;
            } catch (Exception e6) {
                EDebug.m27040l(e6);
                return;
            }
        }
    }
}
