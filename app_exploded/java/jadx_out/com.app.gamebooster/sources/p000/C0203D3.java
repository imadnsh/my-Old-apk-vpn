package p000;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* renamed from: D3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0203D3 extends AbstractViewOnTouchListenerC9036Hc0 {

    /* renamed from: j */
    public final /* synthetic */ int f2398j = 1;

    /* renamed from: k */
    public final /* synthetic */ View f2399k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0203D3(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f2399k = actionMenuItemView;
    }

    @Override // p000.AbstractViewOnTouchListenerC9036Hc0
    /* renamed from: b */
    public final UT1 mo1459b() {
        C0331F3 c0331f3;
        switch (this.f2398j) {
            case 0:
                AbstractC0267E3 abstractC0267E3 = ((ActionMenuItemView) this.f2399k).f20391m;
                if (abstractC0267E3 == null || (c0331f3 = ((C0396G3) abstractC0267E3).f4752a.f7588u) == null) {
                    return null;
                }
                return c0331f3.m1253a();
            default:
                C0331F3 c0331f32 = ((C0467H3) this.f2399k).f5442d.f7587t;
                if (c0331f32 == null) {
                    return null;
                }
                return c0331f32.m1253a();
        }
    }

    @Override // p000.AbstractViewOnTouchListenerC9036Hc0
    /* renamed from: c */
    public final boolean mo1460c() {
        UT1 mo1459b;
        switch (this.f2398j) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f2399k;
                InterfaceC12424oZ0 interfaceC12424oZ0 = actionMenuItemView.f20389k;
                return interfaceC12424oZ0 != null && interfaceC12424oZ0.mo9378c(actionMenuItemView.f20386h) && (mo1459b = mo1459b()) != null && mo1459b.mo1908a();
            default:
                ((C0467H3) this.f2399k).f5442d.m3958n();
                return true;
        }
    }

    @Override // p000.AbstractViewOnTouchListenerC9036Hc0
    /* renamed from: d */
    public boolean mo1461d() {
        switch (this.f2398j) {
            case 1:
                C0672K3 c0672k3 = ((C0467H3) this.f2399k).f5442d;
                if (c0672k3.f7589v != null) {
                    return false;
                }
                c0672k3.m3956l();
                return true;
            default:
                return super.mo1461d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0203D3(C0467H3 c0467h3, C0467H3 c0467h32) {
        super(c0467h32);
        this.f2399k = c0467h3;
    }
}
