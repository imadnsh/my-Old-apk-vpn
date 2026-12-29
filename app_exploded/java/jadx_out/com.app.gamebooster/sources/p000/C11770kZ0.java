package p000;

import com.facebook.imagepipeline.memory.MemoryPooledByteBufferOutputStream$InvalidStreamException;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: kZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11770kZ0 extends OutputStream {

    /* renamed from: a */
    public final AbstractC11281hZ0 f50987a;

    /* renamed from: b */
    public C0025AN f50988b;

    /* renamed from: c */
    public int f50989c;

    public C11770kZ0(AbstractC11281hZ0 abstractC11281hZ0, int i) {
        if (i <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        this.f50987a = abstractC11281hZ0;
        this.f50989c = 0;
        this.f50988b = C0025AN.m162G(abstractC11281hZ0.get(i), abstractC11281hZ0, C0025AN.f204f);
    }

    /* renamed from: c */
    public final void m32009c() {
        try {
            super.close();
        } catch (IOException e) {
            AbstractC1676ZI.m8914N(e);
            throw null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0025AN.m164h(this.f50988b);
        this.f50988b = null;
        this.f50989c = -1;
        m32009c();
    }

    /* renamed from: e */
    public final C11607jZ0 m32010e() {
        if (!C0025AN.m160C(this.f50988b)) {
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        C0025AN c0025an = this.f50988b;
        if (c0025an != null) {
            return new C11607jZ0(this.f50989c, c0025an);
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        write(new byte[]{(byte) i});
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        AbstractC10379bz0.m10865q(bArr, "buffer");
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            if (C0025AN.m160C(this.f50988b)) {
                int i3 = this.f50989c + i2;
                if (C0025AN.m160C(this.f50988b)) {
                    C0025AN c0025an = this.f50988b;
                    if (c0025an != null) {
                        if (i3 > ((InterfaceC11118gZ0) c0025an.m169p()).getSize()) {
                            AbstractC11281hZ0 abstractC11281hZ0 = this.f50987a;
                            Object obj = abstractC11281hZ0.get(i3);
                            AbstractC10379bz0.m10864p(obj, "get(...)");
                            InterfaceC11118gZ0 interfaceC11118gZ0 = (InterfaceC11118gZ0) obj;
                            C0025AN c0025an2 = this.f50988b;
                            if (c0025an2 != null) {
                                ((InterfaceC11118gZ0) c0025an2.m169p()).mo10742i(interfaceC11118gZ0, this.f50989c);
                                C0025AN c0025an3 = this.f50988b;
                                AbstractC10379bz0.m10862n(c0025an3);
                                c0025an3.close();
                                this.f50988b = C0025AN.m162G(interfaceC11118gZ0, abstractC11281hZ0, C0025AN.f204f);
                            } else {
                                throw new IllegalStateException("Required value was null.");
                            }
                        }
                        C0025AN c0025an4 = this.f50988b;
                        if (c0025an4 != null) {
                            ((InterfaceC11118gZ0) c0025an4.m169p()).mo10739e(this.f50989c, bArr, i, i2);
                            this.f50989c += i2;
                            return;
                        }
                        throw new IllegalStateException("Required value was null.");
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
            }
            throw new MemoryPooledByteBufferOutputStream$InvalidStreamException();
        }
        StringBuilder m2533o = GD0.m2533o(bArr.length, "length=", i, "; regionStart=", "; regionLength=");
        m2533o.append(i2);
        throw new ArrayIndexOutOfBoundsException(m2533o.toString());
    }
}
