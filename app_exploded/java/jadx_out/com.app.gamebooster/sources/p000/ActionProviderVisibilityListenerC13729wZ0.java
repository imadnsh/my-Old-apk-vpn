package p000;

import android.view.ActionProvider;

/* renamed from: wZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ActionProviderVisibilityListenerC13729wZ0 implements ActionProvider.VisibilityListener {

    /* renamed from: a */
    public C0941O5 f59775a;

    /* renamed from: b */
    public final ActionProvider f59776b;

    public ActionProviderVisibilityListenerC13729wZ0(MenuItemC14216zZ0 menuItemC14216zZ0, ActionProvider actionProvider) {
        this.f59776b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        C0941O5 c0941o5 = this.f59775a;
        if (c0941o5 != null) {
            MenuC12588pZ0 menuC12588pZ0 = ((C13566vZ0) c0941o5.f10640b).f59128n;
            menuC12588pZ0.f54893h = true;
            menuC12588pZ0.m33305p(true);
        }
    }
}
