package p000;

import android.util.SparseArray;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y22 implements InterfaceC12354o50 {

    /* renamed from: a */
    public final InterfaceC12354o50 f18217a;

    /* renamed from: b */
    public final C1162RP f18218b;

    /* renamed from: c */
    public Z22 f18219c;

    public Y22(InterfaceC12354o50 interfaceC12354o50, C1162RP c1162rp) {
        this.f18217a = interfaceC12354o50;
        this.f18218b = c1162rp;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: a */
    public final int mo87a(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        return this.f18217a.mo87a(interfaceC12520p50, e80);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: b */
    public final boolean mo88b(InterfaceC12520p50 interfaceC12520p50) {
        return this.f18217a.mo88b(interfaceC12520p50);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: c */
    public final void mo89c(long j, long j2) {
        Z22 z22 = this.f18219c;
        if (z22 != null) {
            SparseArray sparseArray = z22.f18967c;
            for (int i = 0; i < sparseArray.size(); i++) {
                X22 x22 = ((C10067a32) sparseArray.valueAt(i)).f19795g;
                if (x22 != null) {
                    x22.reset();
                }
            }
        }
        this.f18217a.mo89c(j, j2);
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: e */
    public final InterfaceC12354o50 mo8383e() {
        return this.f18217a;
    }

    @Override // p000.InterfaceC12354o50
    /* renamed from: l */
    public final void mo90l(InterfaceC12846r50 interfaceC12846r50) {
        Z22 z22 = new Z22(interfaceC12846r50, this.f18218b);
        this.f18219c = z22;
        this.f18217a.mo90l(z22);
    }

    @Override // p000.InterfaceC12354o50
    public final void release() {
        this.f18217a.release();
    }
}
