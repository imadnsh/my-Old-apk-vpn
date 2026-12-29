package p000;

import androidx.compose.p003ui.node.LayoutNode;

/* renamed from: ol */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7835ol extends AbstractC11039g11 {

    /* renamed from: a */
    public C12263na2 f54254a;

    /* renamed from: b */
    public final /* synthetic */ C7911pl f54255b;

    public C7835ol(C7911pl c7911pl) {
        this.f54255b = c7911pl;
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        C7911pl c7911pl = this.f54255b;
        c7911pl.f55049a = this;
        if (c7911pl.f55050b != null) {
            m33079r0();
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        C7911pl c7911pl = this.f54255b;
        if (c7911pl.f55049a == this) {
            c7911pl.f55049a = null;
        }
        C12263na2 c12263na2 = this.f54254a;
        if (c12263na2 != null) {
            c12263na2.m32763b();
        }
        this.f54254a = null;
    }

    /* renamed from: r0 */
    public final void m33079r0() {
        C1201S c1201s = new C1201S(1, this, this.f54255b);
        LayoutNode m3494s0 = IK1.m3494s0(this);
        int i = m3494s0.f20664b;
        C11729kE1 rectManager = AbstractC13860xJ0.m35710a(m3494s0).getRectManager();
        C12428oa2 c12428oa2 = rectManager.f50701b;
        c12428oa2.getClass();
        C12515p31 c12515p31 = c12428oa2.f54070a;
        C12263na2 c12263na2 = new C12263na2(c12428oa2, i, this, c1201s);
        Object m35548b = c12515p31.m35548b(i);
        if (m35548b == null) {
            c12515p31.m33137i(i, c12263na2);
            m35548b = c12263na2;
        }
        C12263na2 c12263na22 = (C12263na2) m35548b;
        if (c12263na22 != c12263na2) {
            while (true) {
                C12263na2 c12263na23 = c12263na22.f53328d;
                if (c12263na23 == null) {
                    break;
                } else {
                    c12263na22 = c12263na23;
                }
            }
            c12263na22.f53328d = c12263na2;
        }
        if (IK1.m3494s0(getNode()).f20670h) {
            rectManager.f50700a.m3004w(i, true);
        }
        rectManager.f50703d = true;
        rectManager.m31899i();
        this.f54254a = c12263na2;
    }
}
