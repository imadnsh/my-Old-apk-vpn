package p000;

import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Pn2 implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f11887a;

    public /* synthetic */ Pn2(int i) {
        this.f11887a = i;
    }

    /* renamed from: a */
    private final void m5702a(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f11887a) {
            case 0:
                AbstractC10379bz0.m10865q(view, "v");
                view.removeOnAttachStateChangeListener(this);
                view.requestApplyInsets();
                break;
            default:
                view.removeOnAttachStateChangeListener(this);
                view.requestApplyInsets();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f11887a) {
            case 0:
                AbstractC10379bz0.m10865q(view, "v");
                break;
        }
    }
}
