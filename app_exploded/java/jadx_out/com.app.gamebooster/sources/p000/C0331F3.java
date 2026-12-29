package p000;

import android.content.Context;
import android.view.View;

/* renamed from: F3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0331F3 extends CZ0 {

    /* renamed from: m */
    public final /* synthetic */ int f3931m = 0;

    /* renamed from: n */
    public final /* synthetic */ C0672K3 f3932n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0331F3(C0672K3 c0672k3, Context context, MenuC12588pZ0 menuC12588pZ0, View view) {
        super(2130968610, 0, menuC12588pZ0, context, view, true);
        this.f3932n = c0672k3;
        this.f2037g = 8388613;
        T41 t41 = c0672k3.f7591x;
        this.f2039i = t41;
        AZ0 az0 = this.f2040j;
        if (az0 != null) {
            az0.mo1912f(t41);
        }
    }

    @Override // p000.CZ0
    /* renamed from: c */
    public final void mo1255c() {
        switch (this.f3931m) {
            case 0:
                C0672K3 c0672k3 = this.f3932n;
                c0672k3.f7588u = null;
                c0672k3.f7592y = 0;
                super.mo1255c();
                break;
            default:
                C0672K3 c0672k32 = this.f3932n;
                MenuC12588pZ0 menuC12588pZ0 = c0672k32.f7570c;
                if (menuC12588pZ0 != null) {
                    menuC12588pZ0.m33300c(true);
                }
                c0672k32.f7587t = null;
                super.mo1255c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0331F3(C0672K3 c0672k3, Context context, T12 t12, View view) {
        super(2130968610, 0, t12, context, view, false);
        this.f3932n = c0672k3;
        if ((t12.f14325A.f59138x & 32) != 32) {
            View view2 = c0672k3.f7577j;
            this.f2036f = view2 == null ? (View) c0672k3.f7575h : view2;
        }
        T41 t41 = c0672k3.f7591x;
        this.f2039i = t41;
        AZ0 az0 = this.f2040j;
        if (az0 != null) {
            az0.mo1912f(t41);
        }
    }
}
