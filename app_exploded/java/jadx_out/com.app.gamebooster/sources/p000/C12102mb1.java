package p000;

import com.onesignal.common.AndroidUtils;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;

/* renamed from: mb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12102mb1 extends C6513eh {

    /* renamed from: a */
    public final /* synthetic */ C10471cb1 f52596a;

    public C12102mb1(C10471cb1 c10471cb1) {
        this.f52596a = c10471cb1;
    }

    @Override // p000.C6513eh, p000.InterfaceC9810Vl0
    /* renamed from: p */
    public final void mo3150p(boolean z) {
        if (z) {
            return;
        }
        C10471cb1 c10471cb1 = this.f52596a;
        ((ViewTreeObserverOnGlobalLayoutListenerC5477a) c10471cb1.f22622c).f38465b.m2068e(this);
        AndroidUtils androidUtils = AndroidUtils.f38450a;
        InterfaceC9864Wl0 interfaceC9864Wl0 = c10471cb1.f22622c;
        androidUtils.getClass();
        c10471cb1.m11068f(AndroidUtils.m24983e("android.permission.POST_NOTIFICATIONS", true, interfaceC9864Wl0));
    }
}
