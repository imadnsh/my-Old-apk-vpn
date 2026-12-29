package p000;

import com.speedchecker.android.sdk.Public.EDebug;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RW1 {

    /* renamed from: a */
    public int f13197a;

    /* renamed from: b */
    public int f13198b;

    /* renamed from: c */
    public Object f13199c;

    /* renamed from: d */
    public Object f13200d;

    /* renamed from: e */
    public Object f13201e;

    /* renamed from: a */
    public void m6423a() {
        StringBuilder sb = new StringBuilder("UdpStreamSender::UDP Stream: ");
        Xy2 xy2 = (Xy2) this.f13199c;
        sb.append(xy2);
        EDebug.m27038l(sb.toString());
        this.f13197a = 0;
        this.f13198b = 0;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f13201e;
        boolean z = true;
        atomicBoolean.set(true);
        new Thread(new K82(this, 11)).start();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long convert = timeUnit.convert(xy2.f18163b, timeUnit);
        long currentTimeMillis = System.currentTimeMillis();
        long convert2 = timeUnit.convert(xy2.f18166e, timeUnit);
        long j = 0;
        long j2 = convert2 > 0 ? convert2 + currentTimeMillis : 0L;
        long j3 = 0;
        while (atomicBoolean.get()) {
            if (Thread.interrupted()) {
                atomicBoolean.set(false);
                throw new InterruptedException();
            }
            if (j2 > j && j2 < System.currentTimeMillis()) {
                atomicBoolean.set(false);
                throw new TimeoutException();
            }
            boolean z2 = z;
            if (this.f13197a < xy2.f18162a) {
                byteArrayOutputStream.reset();
                long currentTimeMillis2 = System.currentTimeMillis() - j3;
                long j4 = currentTimeMillis2 > convert ? j : convert - currentTimeMillis2;
                if (j4 > j) {
                    while (System.currentTimeMillis() + (j4 - 1) >= System.currentTimeMillis()) {
                    }
                }
                try {
                    C13210tK0 c13210tK0 = (C13210tK0) this.f13200d;
                    if (c13210tK0 != null) {
                        c13210tK0.m34626a(dataOutputStream, this.f13197a);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        xy2.f18167f.send(!xy2.f18167f.isConnected() ? new DatagramPacket(byteArray, byteArray.length, xy2.f18164c, xy2.f18165d) : new DatagramPacket(byteArray, byteArray.length));
                        this.f13197a++;
                        j3 = System.currentTimeMillis();
                    }
                } catch (IOException e) {
                    EDebug.m27040l(e);
                    return;
                }
            }
            int i = this.f13197a;
            int i2 = xy2.f18162a;
            if (i >= i2 && this.f13198b >= i2) {
                atomicBoolean.set(false);
            }
            z = z2;
            j = 0;
        }
    }

    /* renamed from: b */
    public void m6424b(String str) {
        Xy2 xy2 = (Xy2) this.f13199c;
        EDebug.m27038l("UdpStreamSender:sendStr():request str -> " + str);
        try {
            byte[] bArr = new byte[1024];
            byte[] bytes = str.getBytes();
            System.arraycopy(bytes, 0, bArr, 0, bytes.length);
            xy2.f18167f.send(!xy2.f18167f.isConnected() ? new DatagramPacket(bArr, 1024, xy2.f18164c, xy2.f18165d) : new DatagramPacket(bArr, 1024));
        } catch (Exception e) {
            EDebug.m27040l(e);
        }
    }

    /* renamed from: c */
    public int m6425c(long j) {
        int i = this.f13197a + 1;
        long[] jArr = (long[]) this.f13199c;
        int length = jArr.length;
        if (i > length) {
            int i2 = length * 2;
            long[] jArr2 = new long[i2];
            int[] iArr = new int[i2];
            AbstractC7626li.m32290i0(jArr, jArr2, 0, 0, jArr.length);
            AbstractC7626li.m32292k0(0, 0, 14, (int[]) this.f13200d, iArr);
            this.f13199c = jArr2;
            this.f13200d = iArr;
        }
        int i3 = this.f13197a;
        this.f13197a = i3 + 1;
        int length2 = ((int[]) this.f13201e).length;
        if (this.f13198b >= length2) {
            int i4 = length2 * 2;
            int[] iArr2 = new int[i4];
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i5 + 1;
                iArr2[i5] = i6;
                i5 = i6;
            }
            AbstractC7626li.m32292k0(0, 0, 14, (int[]) this.f13201e, iArr2);
            this.f13201e = iArr2;
        }
        int i7 = this.f13198b;
        int[] iArr3 = (int[]) this.f13201e;
        this.f13198b = iArr3[i7];
        long[] jArr3 = (long[]) this.f13199c;
        jArr3[i3] = j;
        ((int[]) this.f13200d)[i3] = i7;
        iArr3[i7] = i3;
        while (i3 > 0) {
            int i8 = ((i3 + 1) >> 1) - 1;
            if (AbstractC10379bz0.m10870v(jArr3[i8], j) <= 0) {
                break;
            }
            m6426d(i8, i3);
            i3 = i8;
        }
        return i7;
    }

    /* renamed from: d */
    public void m6426d(int i, int i2) {
        long[] jArr = (long[]) this.f13199c;
        int[] iArr = (int[]) this.f13200d;
        int[] iArr2 = (int[]) this.f13201e;
        long j = jArr[i];
        jArr[i] = jArr[i2];
        jArr[i2] = j;
        int i3 = iArr[i];
        int i4 = iArr[i2];
        iArr[i] = i4;
        iArr[i2] = i3;
        iArr2[i4] = i;
        iArr2[i3] = i2;
    }
}
