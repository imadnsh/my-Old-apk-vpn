package p000;

import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: hR0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11265hR0 extends C6513eh {

    /* renamed from: a */
    public final /* synthetic */ C10449cR0 f46293a;

    public C11265hR0(C10449cR0 c10449cR0) {
        this.f46293a = c10449cR0;
    }

    @Override // p000.C6513eh, p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        if (z) {
            return;
        }
        C10449cR0 c10449cR0 = this.f46293a;
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10449cR0.f22499b).f38465b.m2068e(this);
        AndroidUtils androidUtils = AndroidUtils.f38450a;
        String str = c10449cR0.f22502e;
        InterfaceC9864Wl0 interfaceC9864Wl0 = c10449cR0.f22499b;
        androidUtils.getClass();
        boolean m24983e = AndroidUtils.m24983e(str, true, interfaceC9864Wl0);
        c10449cR0.f22500c.m7429a(Boolean.valueOf(m24983e));
        c10449cR0.f22501d.m2065a(new C11102gR0(m24983e));
    }
}
