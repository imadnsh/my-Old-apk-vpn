package p000;

/* renamed from: Ma2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9302Ma2 implements InterfaceC12397oL1 {

    /* renamed from: a */
    public final InterfaceC12397oL1 f9408a;

    /* renamed from: b */
    public final long f9409b;

    public C9302Ma2(InterfaceC12397oL1 interfaceC12397oL1, long j) {
        this.f9408a = interfaceC12397oL1;
        this.f9409b = j;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: a */
    public final void mo3312a() {
        this.f9408a.mo3312a();
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: b */
    public final int mo3313b(C11197gz2 c11197gz2, C0616JM c0616jm, int i) {
        int mo3313b = this.f9408a.mo3313b(c11197gz2, c0616jm, i);
        if (mo3313b == -4) {
            c0616jm.f7067g += this.f9409b;
        }
        return mo3313b;
    }

    @Override // p000.InterfaceC12397oL1
    /* renamed from: c */
    public final int mo3314c(long j) {
        return this.f9408a.mo3314c(j - this.f9409b);
    }

    @Override // p000.InterfaceC12397oL1
    public final boolean isReady() {
        return this.f9408a.isReady();
    }
}
