package p000;

import android.view.ViewGroup;
import android.view.ViewParent;

/* renamed from: as2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10197as2 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C9253Lc1 f21555i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10197as2(C9253Lc1 c9253Lc1) {
        super(0);
        this.f21555i = c9253Lc1;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        C9253Lc1 c9253Lc1 = this.f21555i;
        try {
            ViewParent parent = c9253Lc1.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(c9253Lc1);
            }
            c9253Lc1.stopLoading();
            c9253Lc1.removeAllViews();
            c9253Lc1.destroy();
        } catch (RuntimeException e) {
            PS0.m5640g("Error destroying IAM WebView", e);
        }
        return Ti2.f14964a;
    }
}
