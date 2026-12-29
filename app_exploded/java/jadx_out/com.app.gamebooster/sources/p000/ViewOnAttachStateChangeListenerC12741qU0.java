package p000;

import android.view.View;

/* renamed from: qU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnAttachStateChangeListenerC12741qU0 implements View.OnAttachStateChangeListener {

    /* renamed from: a */
    public final /* synthetic */ boolean f55616a;

    /* renamed from: b */
    public final /* synthetic */ C11923lU0 f55617b;

    public ViewOnAttachStateChangeListenerC12741qU0(C11923lU0 c11923lU0, boolean z) {
        this.f55616a = z;
        this.f55617b = c11923lU0;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AbstractC10379bz0.m10865q(view, "v");
        C11923lU0 c11923lU0 = (C11923lU0) view;
        boolean z = this.f55616a;
        C11923lU0 c11923lU02 = this.f55617b;
        if (z) {
            c11923lU02.m32226e();
        } else {
            c11923lU02.f51603n.add(EnumC11597jU0.f50028f);
            c11923lU02.f51597h.m3571o();
        }
        c11923lU0.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AbstractC10379bz0.m10865q(view, "v");
        ((C11923lU0) view).removeOnAttachStateChangeListener(this);
    }
}
