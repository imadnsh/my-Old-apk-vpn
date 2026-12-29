package p000;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: ts */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8200ts extends OutputStream {

    /* renamed from: f */
    public static final byte[] f58028f = new byte[0];

    /* renamed from: c */
    public int f58031c;

    /* renamed from: e */
    public int f58033e;

    /* renamed from: a */
    public final int f58029a = 128;

    /* renamed from: b */
    public final ArrayList f58030b = new ArrayList();

    /* renamed from: d */
    public byte[] f58032d = new byte[128];

    /* renamed from: c */
    public final void m34758c(int i) {
        this.f58030b.add(new OP0(this.f58032d));
        int length = this.f58031c + this.f58032d.length;
        this.f58031c = length;
        this.f58032d = new byte[Math.max(this.f58029a, Math.max(i, length >>> 1))];
        this.f58033e = 0;
    }

    /* renamed from: e */
    public final void m34759e() {
        int i = this.f58033e;
        byte[] bArr = this.f58032d;
        int length = bArr.length;
        ArrayList arrayList = this.f58030b;
        if (i >= length) {
            arrayList.add(new OP0(this.f58032d));
            this.f58032d = f58028f;
        } else if (i > 0) {
            byte[] bArr2 = new byte[i];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i));
            arrayList.add(new OP0(bArr2));
        }
        this.f58031c += this.f58033e;
        this.f58033e = 0;
    }

    /* renamed from: g */
    public final synchronized AbstractC8331vs m34760g() {
        ArrayList arrayList;
        m34759e();
        arrayList = this.f58030b;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add((AbstractC8331vs) it.next());
            }
            arrayList = arrayList2;
        }
        return arrayList.isEmpty() ? AbstractC8331vs.f59375a : AbstractC8331vs.m35226a(arrayList.iterator(), arrayList.size());
    }

    public final String toString() {
        int i;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i = this.f58031c + this.f58033e;
        }
        return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i));
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i) {
        try {
            if (this.f58033e == this.f58032d.length) {
                m34758c(1);
            }
            byte[] bArr = this.f58032d;
            int i2 = this.f58033e;
            this.f58033e = i2 + 1;
            bArr[i2] = (byte) i;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i, int i2) {
        try {
            byte[] bArr2 = this.f58032d;
            int length = bArr2.length;
            int i3 = this.f58033e;
            if (i2 <= length - i3) {
                System.arraycopy(bArr, i, bArr2, i3, i2);
                this.f58033e += i2;
            } else {
                int length2 = bArr2.length - i3;
                System.arraycopy(bArr, i, bArr2, i3, length2);
                int i4 = i2 - length2;
                m34758c(i4);
                System.arraycopy(bArr, i + length2, this.f58032d, 0, i4);
                this.f58033e = i4;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
