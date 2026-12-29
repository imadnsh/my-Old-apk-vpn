package com.facebook.imagepipeline.memory;

import io.sentry.android.core.AbstractC6925S;
import java.io.Closeable;
import java.nio.ByteBuffer;
import p000.AbstractC10075a61;
import p000.AbstractC8978Ga2;
import p000.InterfaceC11118gZ0;
import p000.InterfaceC7679mV;
import p000.QF0;

@InterfaceC7679mV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class NativeMemoryChunk implements InterfaceC11118gZ0, Closeable {

    /* renamed from: a */
    public final long f26733a;

    /* renamed from: b */
    public final int f26734b;

    /* renamed from: c */
    public boolean f26735c;

    static {
        AbstractC10075a61.m9192o0("imagepipeline");
    }

    public NativeMemoryChunk(int i) {
        if (!(i > 0)) {
            throw new IllegalArgumentException();
        }
        this.f26734b = i;
        this.f26733a = nativeAllocate(i);
        this.f26735c = false;
    }

    @InterfaceC7679mV
    private static native long nativeAllocate(int i);

    @InterfaceC7679mV
    private static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    @InterfaceC7679mV
    private static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    @InterfaceC7679mV
    private static native void nativeFree(long j);

    @InterfaceC7679mV
    private static native void nativeMemcpy(long j, long j2, int i);

    @InterfaceC7679mV
    private static native byte nativeReadByte(long j);

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: A */
    public final long mo10736A() {
        return this.f26733a;
    }

    /* renamed from: C */
    public final void m16112C(InterfaceC11118gZ0 interfaceC11118gZ0, int i) {
        if (!(interfaceC11118gZ0 instanceof NativeMemoryChunk)) {
            throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
        }
        AbstractC8978Ga2.m2710o(!isClosed());
        NativeMemoryChunk nativeMemoryChunk = (NativeMemoryChunk) interfaceC11118gZ0;
        AbstractC8978Ga2.m2710o(!nativeMemoryChunk.isClosed());
        QF0.m5985q(0, nativeMemoryChunk.f26734b, 0, i, this.f26734b);
        long j = 0;
        nativeMemcpy(nativeMemoryChunk.f26733a + j, this.f26733a + j, i);
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: c */
    public final long mo10738c() {
        return this.f26733a;
    }

    @Override // p000.InterfaceC11118gZ0, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (!this.f26735c) {
            this.f26735c = true;
            nativeFree(this.f26733a);
        }
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: e */
    public final synchronized int mo10739e(int i, byte[] bArr, int i2, int i3) {
        int m5978j;
        AbstractC8978Ga2.m2710o(!isClosed());
        m5978j = QF0.m5978j(i, i3, this.f26734b);
        QF0.m5985q(i, bArr.length, i2, m5978j, this.f26734b);
        nativeCopyFromByteArray(this.f26733a + i, bArr, i2, m5978j);
        return m5978j;
    }

    public final void finalize() {
        if (isClosed()) {
            return;
        }
        AbstractC6925S.m30769z("NativeMemoryChunk", "finalize: Chunk " + Integer.toHexString(System.identityHashCode(this)) + " still active. ");
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: g */
    public final synchronized int mo10740g(int i, byte[] bArr, int i2, int i3) {
        int m5978j;
        AbstractC8978Ga2.m2710o(!isClosed());
        m5978j = QF0.m5978j(i, i3, this.f26734b);
        QF0.m5985q(i, bArr.length, i2, m5978j, this.f26734b);
        nativeCopyToByteArray(this.f26733a + i, bArr, i2, m5978j);
        return m5978j;
    }

    @Override // p000.InterfaceC11118gZ0
    public final int getSize() {
        return this.f26734b;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: h */
    public final ByteBuffer mo10741h() {
        return null;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: i */
    public final void mo10742i(InterfaceC11118gZ0 interfaceC11118gZ0, int i) {
        if (interfaceC11118gZ0.mo10738c() == this.f26733a) {
            AbstractC6925S.m30769z("NativeMemoryChunk", "Copying from NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(this)) + " to NativeMemoryChunk " + Integer.toHexString(System.identityHashCode(interfaceC11118gZ0)) + " which share the same address " + Long.toHexString(this.f26733a));
            AbstractC8978Ga2.m2702k(Boolean.FALSE);
        }
        if (interfaceC11118gZ0.mo10738c() < this.f26733a) {
            synchronized (interfaceC11118gZ0) {
                synchronized (this) {
                    m16112C(interfaceC11118gZ0, i);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC11118gZ0) {
                    m16112C(interfaceC11118gZ0, i);
                }
            }
        }
    }

    @Override // p000.InterfaceC11118gZ0
    public final synchronized boolean isClosed() {
        return this.f26735c;
    }

    @Override // p000.InterfaceC11118gZ0
    /* renamed from: p */
    public final synchronized byte mo10743p(int i) {
        boolean z = true;
        AbstractC8978Ga2.m2710o(!isClosed());
        if (!(i >= 0)) {
            throw new IllegalArgumentException();
        }
        if (i >= this.f26734b) {
            z = false;
        }
        if (!z) {
            throw new IllegalArgumentException();
        }
        return nativeReadByte(this.f26733a + i);
    }

    public NativeMemoryChunk() {
        this.f26734b = 0;
        this.f26733a = 0L;
        this.f26735c = true;
    }
}
