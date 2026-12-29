package p000;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.vungle.ads.internal.embeddedbrowser.EmbeddedBrowserActivity;

/* renamed from: yZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C8513yZ implements InterfaceC9255Ld1 {

    /* renamed from: a */
    public final /* synthetic */ int f61232a;

    public /* synthetic */ C8513yZ(int i) {
        this.f61232a = i;
    }

    @Override // p000.InterfaceC9255Ld1
    /* renamed from: j */
    public final Qt2 mo1405j(View view, Qt2 qt2) {
        switch (this.f61232a) {
            case 0:
                return EmbeddedBrowserActivity.m27681a(view, qt2);
            default:
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                C9670Sw0 mo2445g = qt2.f12764a.mo2445g(647);
                AbstractC10379bz0.m10864p(mo2445g, "getInsets(...)");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                AbstractC10379bz0.m10863o(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                ((FrameLayout.LayoutParams) layoutParams).setMargins(mo2445g.f14252a, mo2445g.f14253b, mo2445g.f14254c, mo2445g.f14255d);
                return Qt2.f12763b;
        }
    }
}
