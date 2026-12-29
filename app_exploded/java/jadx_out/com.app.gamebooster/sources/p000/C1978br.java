package p000;

import io.sentry.android.core.AbstractC6925S;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* renamed from: br */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1978br implements InterfaceC11118gZ0, Closeable {

    /* renamed from: a */
    public ByteBuffer f22053a;

    /* renamed from: b */
    public final int f22054b;

    /* renamed from: c */
    public final long f22055c = System.identityHashCode(this);

    public C1978br(int i) {
        this.f22053a = ByteBuffer.allocateDirect(i);
        this.f22054b = i;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: A */
    public final long mo10736A() {
        throw new UnsupportedOperationException("Cannot get the pointer of a BufferMemoryChunk");
    }

    /* renamed from: C */
    public final void m10737C(InterfaceC11118gZ0 interfaceC11118gZ0, int i) {
        if (!(interfaceC11118gZ0 instanceof C1978br)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC8978Ga2.m2710o(!isClosed());
        C1978br c1978br = (C1978br) interfaceC11118gZ0;
        AbstractC8978Ga2.m2710o(!c1978br.isClosed());
        this.f22053a.getClass();
        QF0.m5985q(0, c1978br.f22054b, 0, i, this.f22054b);
        this.f22053a.position(0);
        ByteBuffer mo10741h = c1978br.mo10741h();
        mo10741h.getClass();
        mo10741h.position(0);
        byte[] bArr = new byte[i];
        this.f22053a.get(bArr, 0, i);
        mo10741h.put(bArr, 0, i);
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: c */
    public final long mo10738c() {
        return this.f22055c;
    }

    @Override // p000.InterfaceC11118gZ0, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.f22053a = null;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: e */
    public final synchronized int mo10739e(int i, byte[] bArr, int i2, int i3) {
        int m5978j;
        AbstractC8978Ga2.m2710o(!isClosed());
        this.f22053a.getClass();
        m5978j = QF0.m5978j(i, i3, this.f22054b);
        QF0.m5985q(i, bArr.length, i2, m5978j, this.f22054b);
        this.f22053a.position(i);
        this.f22053a.put(bArr, i2, m5978j);
        return m5978j;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: g */
    public final synchronized int mo10740g(int i, byte[] bArr, int i2, int i3) {
        int m5978j;
        AbstractC8978Ga2.m2710o(!isClosed());
        this.f22053a.getClass();
        m5978j = QF0.m5978j(i, i3, this.f22054b);
        QF0.m5985q(i, bArr.length, i2, m5978j, this.f22054b);
        this.f22053a.position(i);
        this.f22053a.get(bArr, i2, m5978j);
        return m5978j;
    }

    @Override // p000.InterfaceC11118gZ0
    public final int getSize() {
        return this.f22054b;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: h */
    public final synchronized ByteBuffer mo10741h() {
        return this.f22053a;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: i */
    public final void mo10742i(InterfaceC11118gZ0 interfaceC11118gZ0, int i) {
        if (interfaceC11118gZ0.mo10738c() == this.f22055c) {
            AbstractC6925S.m30769z("BufferMemoryChunk", "Copying from BufferMemoryChunk " + Long.toHexString(this.f22055c) + " to BufferMemoryChunk " + Long.toHexString(interfaceC11118gZ0.mo10738c()) + " which are the same ");
            AbstractC8978Ga2.m2702k(Boolean.FALSE);
        }
        if (interfaceC11118gZ0.mo10738c() < this.f22055c) {
            synchronized (interfaceC11118gZ0) {
                synchronized (this) {
                    m10737C(interfaceC11118gZ0, i);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC11118gZ0) {
                    m10737C(interfaceC11118gZ0, i);
                }
            }
        }
    }

    @Override // p000.InterfaceC11118gZ0
    public final synchronized boolean isClosed() {
        return this.f22053a == null;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: p */
    public final synchronized byte mo10743p(int i) {
        boolean z = true;
        AbstractC8978Ga2.m2710o(!isClosed());
        AbstractC8978Ga2.m2702k(Boolean.valueOf(i >= 0));
        if (i >= this.f22054b) {
            z = false;
        }
        AbstractC8978Ga2.m2702k(Boolean.valueOf(z));
        this.f22053a.getClass();
        return this.f22053a.get(i);
    }
}
