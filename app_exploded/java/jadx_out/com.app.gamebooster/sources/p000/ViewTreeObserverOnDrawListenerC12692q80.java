package p000;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: q80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ViewTreeObserverOnDrawListenerC12692q80 implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a */
    public final /* synthetic */ View f55325a;

    /* renamed from: b */
    public final /* synthetic */ C12855r80 f55326b;

    public ViewTreeObserverOnDrawListenerC12692q80(C12855r80 c12855r80, View view) {
        this.f55326b = c12855r80;
        this.f55325a = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        AbstractC10992fl2.m29628f().post(new RunnableC12529p80(0, this, this));
    }
}
