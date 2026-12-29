package p000;

/* renamed from: nT1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12248nT1 implements InterfaceC1167RU {

    /* renamed from: a */
    public final C12577pT1 f53222a;

    /* renamed from: b */
    public final long f53223b;

    /* renamed from: c */
    public final Object f53224c;

    /* renamed from: d */
    public final C7770nu f53225d;

    public C12248nT1(C12577pT1 c12577pT1, long j, Object obj, C7770nu c7770nu) {
        this.f53222a = c12577pT1;
        this.f53223b = j;
        this.f53224c = obj;
        this.f53225d = c7770nu;
    }

    @Override // p000.InterfaceC1167RU
    public final void dispose() {
        C12577pT1 c12577pT1 = this.f53222a;
        synchronized (c12577pT1) {
            if (this.f53223b < c12577pT1.m33240o()) {
                return;
            }
            Object[] objArr = c12577pT1.f54836h;
            AbstractC10379bz0.m10862n(objArr);
            long j = this.f53223b;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            U51.m7251j(objArr, j, U51.f15183e);
            c12577pT1.m33236j();
        }
    }
}
