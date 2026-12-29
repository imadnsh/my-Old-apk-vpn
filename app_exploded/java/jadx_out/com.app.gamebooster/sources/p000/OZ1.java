package p000;

import androidx.media3.common.util.Assertions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OZ1 implements InterfaceC12520p50 {

    /* renamed from: a */
    public final InterfaceC12520p50 f10970a;

    /* renamed from: b */
    public final long f10971b;

    public OZ1(InterfaceC12520p50 interfaceC12520p50, long j) {
        this.f10970a = interfaceC12520p50;
        Assertions.checkArgument(interfaceC12520p50.getPosition() >= j);
        this.f10971b = j;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: a */
    public final boolean mo5271a(byte[] bArr, int i, int i2, boolean z) {
        return this.f10970a.mo5271a(bArr, i, i2, z);
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: b */
    public final void mo5272b() {
        this.f10970a.mo5272b();
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: c */
    public final boolean mo5273c(byte[] bArr, int i, int i2, boolean z) {
        return this.f10970a.mo5273c(bArr, 0, i2, z);
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: d */
    public final void mo5274d(int i, byte[] bArr, int i2) {
        this.f10970a.mo5274d(i, bArr, i2);
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: e */
    public final long mo5275e() {
        return this.f10970a.mo5275e() - this.f10971b;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: f */
    public final void mo5276f(int i) {
        this.f10970a.mo5276f(i);
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: g */
    public final int mo5277g(int i, byte[] bArr, int i2) {
        return this.f10970a.mo5277g(i, bArr, i2);
    }

    @Override // p000.InterfaceC12520p50
    public final long getLength() {
        return this.f10970a.getLength() - this.f10971b;
    }

    @Override // p000.InterfaceC12520p50
    public final long getPosition() {
        return this.f10970a.getPosition() - this.f10971b;
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: h */
    public final int mo5278h(int i) {
        return this.f10970a.mo5278h(i);
    }

    @Override // p000.InterfaceC12520p50
    /* renamed from: i */
    public final void mo5279i(int i) {
        this.f10970a.mo5279i(i);
    }

    @Override // androidx.media3.common.DataReader
    public final int read(byte[] bArr, int i, int i2) {
        return this.f10970a.read(bArr, i, i2);
    }

    @Override // p000.InterfaceC12520p50
    public final void readFully(byte[] bArr, int i, int i2) {
        this.f10970a.readFully(bArr, i, i2);
    }
}
