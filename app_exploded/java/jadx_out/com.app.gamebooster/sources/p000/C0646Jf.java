package p000;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

/* renamed from: Jf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0646Jf implements PopupWindow.OnDismissListener {

    /* renamed from: a */
    public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0306Ef f7322a;

    /* renamed from: b */
    public final /* synthetic */ C0717Kf f7323b;

    public C0646Jf(C0717Kf c0717Kf, ViewTreeObserverOnGlobalLayoutListenerC0306Ef viewTreeObserverOnGlobalLayoutListenerC0306Ef) {
        this.f7323b = c0717Kf;
        this.f7322a = viewTreeObserverOnGlobalLayoutListenerC0306Ef;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f7323b.f8097G.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f7322a);
        }
    }
}
