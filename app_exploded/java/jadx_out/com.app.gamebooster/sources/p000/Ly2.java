package p000;

import com.speedchecker.android.sdk.Public.EDebug;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Ly2 extends Thread {

    /* renamed from: a */
    public final /* synthetic */ int f9062a;

    /* renamed from: b */
    public final /* synthetic */ Qy2 f9063b;

    public /* synthetic */ Ly2(Qy2 qy2, int i) {
        this.f9062a = i;
        this.f9063b = qy2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long nanoTime;
        int i;
        short s;
        short s2;
        int i2 = 0;
        switch (this.f9062a) {
            case 0:
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(new byte[1024], 1024);
                    EDebug.m27038l("ReceiverThread working...");
                    while (this.f9063b.f12820d) {
                        try {
                            this.f9063b.f12819c.receive(datagramPacket);
                            nanoTime = System.nanoTime();
                            ByteBuffer wrap = ByteBuffer.wrap(datagramPacket.getData());
                            wrap.order(ByteOrder.LITTLE_ENDIAN);
                            i = wrap.getInt();
                            s = wrap.getShort();
                            s2 = wrap.getShort();
                        } catch (Exception e) {
                            EDebug.m27041l(e, "@ UDP Exception");
                            if (this.f9063b.f12820d) {
                                this.f9063b.f12831o++;
                            }
                        }
                        if (s == 16718) {
                            Qy2 qy2 = this.f9063b;
                            C12990ry2[] c12990ry2Arr = qy2.f12833q;
                            if (i < c12990ry2Arr.length) {
                                C12990ry2 c12990ry2 = c12990ry2Arr[i];
                                if (c12990ry2 != null) {
                                    c12990ry2.f56604d = s2;
                                    c12990ry2.f56602b = nanoTime;
                                    c12990ry2Arr[i] = c12990ry2;
                                    if (i2 > i) {
                                        qy2.f12830n++;
                                    } else {
                                        i2 = i;
                                    }
                                } else {
                                    qy2.f12829m++;
                                }
                            }
                        }
                        this.f9063b.f12829m++;
                    }
                    break;
                } catch (Exception e2) {
                    EDebug.m27040l(e2);
                    return;
                }
            default:
                EDebug.m27038l("SenderThread working...");
                Qy2 qy22 = this.f9063b;
                int i3 = qy22.f12821e + 8;
                try {
                    InetAddress byName = InetAddress.getByName(qy22.f12822f);
                    ByteBuffer allocate = ByteBuffer.allocate(i3);
                    allocate.order(ByteOrder.LITTLE_ENDIAN);
                    allocate.position(4);
                    allocate.put(new byte[]{78, 81});
                    allocate.position(6);
                    allocate.putShort(qy22.f12821e);
                    long currentTimeMillis = System.currentTimeMillis() + (qy22.f12824h * 1000);
                    int i4 = 0;
                    while (System.currentTimeMillis() < currentTimeMillis && (i4 = i4 + 1) < qy22.f12833q.length) {
                        allocate.position(0);
                        allocate.putInt(i4);
                        byte[] array = allocate.array();
                        DatagramPacket datagramPacket2 = new DatagramPacket(array, array.length, byName, qy22.f12823g);
                        C12990ry2 c12990ry22 = new C12990ry2();
                        c12990ry22.f56603c = System.currentTimeMillis();
                        c12990ry22.f56601a = System.nanoTime();
                        qy22.f12833q[i4] = c12990ry22;
                        try {
                            qy22.f12819c.send(datagramPacket2);
                        } catch (Exception e3) {
                            EDebug.m27041l(e3, "@ UDP Exception");
                            qy22.f12831o++;
                        }
                        Sw2.m6848m(qy22.f12825i);
                    }
                    Sw2.m6848m(qy22.f12826j);
                    break;
                } catch (Exception e4) {
                    EDebug.m27040l(e4);
                }
        }
    }
}
