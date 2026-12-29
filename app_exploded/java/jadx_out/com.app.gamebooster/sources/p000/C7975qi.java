package p000;

import android.os.SharedMemory;
import android.system.ErrnoException;
import io.sentry.android.core.AbstractC6925S;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* renamed from: qi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7975qi implements InterfaceC11118gZ0, Closeable {

    /* renamed from: a */
    public SharedMemory f55717a;

    /* renamed from: b */
    public ByteBuffer f55718b;

    /* renamed from: c */
    public final long f55719c;

    public C7975qi(int i) {
        AbstractC8978Ga2.m2702k(Boolean.valueOf(i > 0));
        try {
            SharedMemory create = SharedMemory.create("AshmemMemoryChunk", i);
            this.f55717a = create;
            this.f55718b = create.mapReadWrite();
            this.f55719c = System.identityHashCode(this);
        } catch (ErrnoException e) {
            throw new RuntimeException("Fail to create AshmemMemory", e);
        }
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: A */
    public final long mo10736A() {
        throw new UnsupportedOperationException("Cannot get the pointer of an  AshmemMemoryChunk");
    }

    /* renamed from: C */
    public final void m33669C(InterfaceC11118gZ0 interfaceC11118gZ0, int i) {
        if (!(interfaceC11118gZ0 instanceof C7975qi)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC8978Ga2.m2710o(!isClosed());
        C7975qi c7975qi = (C7975qi) interfaceC11118gZ0;
        AbstractC8978Ga2.m2710o(!c7975qi.isClosed());
        this.f55718b.getClass();
        c7975qi.f55718b.getClass();
        QF0.m5985q(0, c7975qi.getSize(), 0, i, getSize());
        this.f55718b.position(0);
        c7975qi.f55718b.position(0);
        byte[] bArr = new byte[i];
        this.f55718b.get(bArr, 0, i);
        c7975qi.f55718b.put(bArr, 0, i);
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: c */
    public final long mo10738c() {
        return this.f55719c;
    }

    @Override // p000.InterfaceC11118gZ0, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!isClosed()) {
                SharedMemory sharedMemory = this.f55717a;
                if (sharedMemory != null) {
                    sharedMemory.close();
                }
                ByteBuffer byteBuffer = this.f55718b;
                if (byteBuffer != null) {
                    SharedMemory.unmap(byteBuffer);
                }
                this.f55718b = null;
                this.f55717a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: e */
    public final synchronized int mo10739e(int i, byte[] bArr, int i2, int i3) {
        int m5978j;
        this.f55718b.getClass();
        m5978j = QF0.m5978j(i, i3, getSize());
        QF0.m5985q(i, bArr.length, i2, m5978j, getSize());
        this.f55718b.position(i);
        this.f55718b.put(bArr, i2, m5978j);
        return m5978j;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: g */
    public final synchronized int mo10740g(int i, byte[] bArr, int i2, int i3) {
        int m5978j;
        this.f55718b.getClass();
        m5978j = QF0.m5978j(i, i3, getSize());
        QF0.m5985q(i, bArr.length, i2, m5978j, getSize());
        this.f55718b.position(i);
        this.f55718b.get(bArr, i2, m5978j);
        return m5978j;
    }

    @Override // p000.InterfaceC11118gZ0
    public final int getSize() {
        this.f55717a.getClass();
        return this.f55717a.getSize();
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: h */
    public final ByteBuffer mo10741h() {
        return this.f55718b;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: i */
    public final void mo10742i(InterfaceC11118gZ0 interfaceC11118gZ0, int i) {
        if (interfaceC11118gZ0.mo10738c() == this.f55719c) {
            AbstractC6925S.m30769z("AshmemMemoryChunk", "Copying from AshmemMemoryChunk " + Long.toHexString(this.f55719c) + " to AshmemMemoryChunk " + Long.toHexString(interfaceC11118gZ0.mo10738c()) + " which are the same ");
            AbstractC8978Ga2.m2702k(Boolean.FALSE);
        }
        if (interfaceC11118gZ0.mo10738c() < this.f55719c) {
            synchronized (interfaceC11118gZ0) {
                synchronized (this) {
                    m33669C(interfaceC11118gZ0, i);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC11118gZ0) {
                    m33669C(interfaceC11118gZ0, i);
                }
            }
        }
    }

    @Override // p000.InterfaceC11118gZ0
    public final synchronized boolean isClosed() {
        boolean z;
        if (this.f55718b != null) {
            z = this.f55717a == null;
        }
        return z;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: p */
    public final synchronized byte mo10743p(int i) {
        boolean z = true;
        AbstractC8978Ga2.m2710o(!isClosed());
        AbstractC8978Ga2.m2702k(Boolean.valueOf(i >= 0));
        if (i >= getSize()) {
            z = false;
        }
        AbstractC8978Ga2.m2702k(Boolean.valueOf(z));
        this.f55718b.getClass();
        return this.f55718b.get(i);
    }
}
