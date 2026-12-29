package io.sentry.android.replay;

import android.view.View;
import android.view.ViewTreeObserver;
import io.sentry.config.AbstractC7152a;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;

/* renamed from: io.sentry.android.replay.C */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewTreeObserverOnPreDrawListenerC7043C implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    public final /* synthetic */ C7045E f48306a;

    /* renamed from: b */
    public final /* synthetic */ View f48307b;

    public ViewTreeObserverOnPreDrawListenerC7043C(C7045E c7045e, View view) {
        this.f48306a = c7045e;
        this.f48307b = view;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        C7045E c7045e = this.f48306a;
        WeakReference weakReference = (WeakReference) AbstractC8207tz.m34806b1(c7045e.f48316g);
        View view = weakReference != null ? (View) weakReference.get() : null;
        View view2 = this.f48307b;
        if (!AbstractC10379bz0.m10859k(view2, view)) {
            AbstractC7152a.m31026N(view2, this);
            return true;
        }
        AbstractC10379bz0.m10865q(view2, "<this>");
        if (view2.getWidth() > 0 && view2.getHeight() > 0) {
            AbstractC7152a.m31026N(view2, this);
            if (view2.getWidth() == c7045e.f48317h.x && view2.getHeight() == c7045e.f48317h.y) {
                return true;
            }
            c7045e.f48317h.set(view2.getWidth(), view2.getHeight());
            c7045e.f48312c.m30909i0(view2.getWidth(), view2.getHeight());
        }
        return true;
    }
}
