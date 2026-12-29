package p000;

import android.content.res.Configuration;
import android.view.WindowInsets;

/* renamed from: lG0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C11895lG0 extends TC1 {

    /* renamed from: a */
    public final S92 f51447a;

    public C11895lG0(S92 s92) {
        super(s92);
        this.f51447a = s92;
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        super.setBackgroundColor(JV1.m3804a(this.f51447a));
        WindowInsets onApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
        AbstractC10379bz0.m10864p(onApplyWindowInsets, "onApplyWindowInsets(...)");
        return onApplyWindowInsets;
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        super.setBackgroundColor(JV1.m3804a(this.f51447a));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        super.setBackgroundColor(JV1.m3804a(this.f51447a));
    }

    @Override // p000.TC1, android.view.View
    public void setBackgroundColor(int i) {
    }
}
