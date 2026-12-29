package p000;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* renamed from: kY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnLayoutChangeListenerC11769kY1 implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ C11569jG0 f50976a;

    /* renamed from: b */
    public final /* synthetic */ QU1 f50977b;

    public ViewOnLayoutChangeListenerC11769kY1(C11569jG0 c11569jG0, QU1 qu1) {
        this.f50976a = c11569jG0;
        this.f50977b = qu1;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (view.isAttachedToWindow()) {
            view.removeOnLayoutChangeListener(this);
            C11569jG0 c11569jG0 = this.f50976a;
            C12742qU1 c12742qU1 = (C12742qU1) c11569jG0.f49901f;
            if (c12742qU1 == null) {
                return;
            }
            c11569jG0.f49901f = null;
            QU1 qu1 = this.f50977b;
            ((C11250hJ1) qu1.f12499a).mo30029i().postOnAnimation(new QI1(10, qu1, c12742qU1));
        }
    }
}
