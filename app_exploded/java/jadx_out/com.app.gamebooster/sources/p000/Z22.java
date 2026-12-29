package p000;

import android.util.SparseArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z22 implements InterfaceC12846r50 {

    /* renamed from: a */
    public final InterfaceC12846r50 f18965a;

    /* renamed from: b */
    public final C1162RP f18966b;

    /* renamed from: c */
    public final SparseArray f18967c = new SparseArray();

    public Z22(InterfaceC12846r50 interfaceC12846r50, C1162RP c1162rp) {
        this.f18965a = interfaceC12846r50;
        this.f18966b = c1162rp;
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: h */
    public final void mo4487h(VO1 vo1) {
        this.f18965a.mo4487h(vo1);
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: k */
    public final void mo4489k() {
        this.f18965a.mo4489k();
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: n */
    public final Yc2 mo4490n(int i, int i2) {
        InterfaceC12846r50 interfaceC12846r50 = this.f18965a;
        if (i2 != 3) {
            return interfaceC12846r50.mo4490n(i, i2);
        }
        SparseArray sparseArray = this.f18967c;
        C10067a32 c10067a32 = (C10067a32) sparseArray.get(i);
        if (c10067a32 != null) {
            return c10067a32;
        }
        C10067a32 c10067a322 = new C10067a32(interfaceC12846r50.mo4490n(i, i2), this.f18966b);
        sparseArray.put(i, c10067a322);
        return c10067a322;
    }
}
