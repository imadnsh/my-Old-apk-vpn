package p000;

import android.os.Bundle;
import java.util.Map;

/* renamed from: wL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13702wL1 implements InterfaceC13213tL1, HL1 {

    /* renamed from: a */
    public final /* synthetic */ C13376uL1 f59668a;

    /* renamed from: b */
    public ZN0 f59669b;

    /* renamed from: c */
    public FL1 f59670c;

    public C13702wL1(C13376uL1 c13376uL1) {
        this.f59668a = c13376uL1;
        Object mo1168e = c13376uL1.mo1168e("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = mo1168e instanceof Bundle ? (Bundle) mo1168e : null;
        if (bundle != null && this.f59670c == null) {
            FL1 fl1 = new FL1(new GL1(this, new C6552fG(this, 29)));
            this.f59670c = fl1;
            fl1.m2255a(bundle);
        }
        c13376uL1.mo1164a("androidx.savedstate.SavedStateRegistry", new C6552fG(this, 27));
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: a */
    public final InterfaceC13050sL1 mo1164a(String str, InterfaceC13254te0 interfaceC13254te0) {
        return this.f59668a.mo1164a(str, interfaceC13254te0);
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: c */
    public final boolean mo1166c(Object obj) {
        return this.f59668a.mo1166c(obj);
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: d */
    public final Map mo1167d() {
        return this.f59668a.mo1167d();
    }

    @Override // p000.InterfaceC13213tL1
    /* renamed from: e */
    public final Object mo1168e(String str) {
        return this.f59668a.mo1168e(str);
    }

    @Override // p000.XN0
    public final HN0 getLifecycle() {
        ZN0 zn0 = this.f59669b;
        if (zn0 != null) {
            return zn0;
        }
        ZN0 zn02 = new ZN0(this, false);
        this.f59669b = zn02;
        return zn02;
    }

    @Override // p000.HL1
    public final EL1 getSavedStateRegistry() {
        FL1 fl1 = this.f59670c;
        if (fl1 == null) {
            FL1 fl12 = new FL1(new GL1(this, new C6552fG(this, 29)));
            this.f59670c = fl12;
            fl12.m2255a(null);
            fl1 = fl12;
        }
        return fl1.f4171b;
    }
}
