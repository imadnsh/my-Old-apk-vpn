package p000;

import android.os.SystemClock;
import com.speedchecker.android.sdk.Public.EDebug;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Random;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Lw2 extends Thread {

    /* renamed from: a */
    public long f9030a = 0;

    /* renamed from: b */
    public boolean f9031b = false;

    /* renamed from: c */
    public final InetAddress f9032c;

    /* renamed from: d */
    public final int f9033d;

    /* renamed from: e */
    public final int f9034e;

    public Lw2(InetAddress inetAddress, int i, int i2) {
        this.f9034e = i2;
        this.f9033d = i;
        this.f9032c = inetAddress;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i = this.f9034e;
        try {
            byte[] bArr = new byte[i];
            new Random().nextBytes(bArr);
            DatagramSocket datagramSocket = new DatagramSocket();
            DatagramPacket datagramPacket = new DatagramPacket(bArr, i, this.f9032c, this.f9033d);
            SystemClock.elapsedRealtime();
            while (!this.f9031b) {
                new Random().nextBytes(bArr);
                datagramPacket.setData(bArr);
                datagramSocket.send(datagramPacket);
                this.f9030a += i;
            }
            SystemClock.elapsedRealtime();
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }
}
