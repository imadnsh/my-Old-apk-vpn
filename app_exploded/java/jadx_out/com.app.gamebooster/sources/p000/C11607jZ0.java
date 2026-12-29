package p000;

import java.io.Closeable;
import java.nio.ByteBuffer;

/* renamed from: jZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11607jZ0 implements Closeable {

    /* renamed from: a */
    public final int f50109a;

    /* renamed from: b */
    public C0025AN f50110b;

    public C11607jZ0(int i, C0025AN c0025an) {
        c0025an.getClass();
        if (!(i >= 0 && i <= ((InterfaceC11118gZ0) c0025an.m169p()).getSize())) {
            throw new IllegalArgumentException();
        }
        this.f50110b = c0025an.clone();
        this.f50109a = i;
    }

    /* renamed from: c */
    public final synchronized void m31619c() {
        synchronized (this) {
        }
        if (!C0025AN.m160C(this.f50110b)) {
            throw new RuntimeException() { // from class: com.facebook.common.memory.PooledByteBuffer$ClosedException
            };
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        C0025AN.m164h(this.f50110b);
        this.f50110b = null;
    }

    /* renamed from: e */
    public final synchronized ByteBuffer m31620e() {
        this.f50110b.getClass();
        return ((InterfaceC11118gZ0) this.f50110b.m169p()).mo10741h();
    }

    /* renamed from: g */
    public final synchronized long m31621g() {
        m31619c();
        this.f50110b.getClass();
        return ((InterfaceC11118gZ0) this.f50110b.m169p()).mo10736A();
    }

    /* renamed from: h */
    public final synchronized byte m31622h(int i) {
        m31619c();
        if (!(i >= 0)) {
            throw new IllegalArgumentException();
        }
        if (!(i < this.f50109a)) {
            throw new IllegalArgumentException();
        }
        this.f50110b.getClass();
        return ((InterfaceC11118gZ0) this.f50110b.m169p()).mo10743p(i);
    }

    /* renamed from: i */
    public final synchronized void m31623i(int i, byte[] bArr, int i2, int i3) {
        m31619c();
        if (!(i + i3 <= this.f50109a)) {
            throw new IllegalArgumentException();
        }
        this.f50110b.getClass();
        ((InterfaceC11118gZ0) this.f50110b.m169p()).mo10740g(i, bArr, i2, i3);
    }

    /* renamed from: p */
    public final synchronized int m31624p() {
        m31619c();
        return this.f50109a;
    }
}
