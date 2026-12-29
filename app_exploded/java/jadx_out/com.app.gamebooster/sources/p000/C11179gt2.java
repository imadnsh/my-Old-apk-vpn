package p000;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* renamed from: gt2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11179gt2 extends AbstractC0939O3 implements InterfaceC12259nZ0 {

    /* renamed from: d */
    public final Context f45893d;

    /* renamed from: e */
    public final MenuC12588pZ0 f45894e;

    /* renamed from: f */
    public C10251bA2 f45895f;

    /* renamed from: g */
    public WeakReference f45896g;

    /* renamed from: h */
    public final /* synthetic */ C11342ht2 f45897h;

    public C11179gt2(C11342ht2 c11342ht2, Context context, C10251bA2 c10251bA2) {
        this.f45897h = c11342ht2;
        this.f45893d = context;
        this.f45895f = c10251bA2;
        MenuC12588pZ0 menuC12588pZ0 = new MenuC12588pZ0(context);
        menuC12588pZ0.f54897l = 1;
        this.f45894e = menuC12588pZ0;
        menuC12588pZ0.f54890e = this;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: b */
    public final void mo5114b() {
        C11342ht2 c11342ht2 = this.f45897h;
        if (c11342ht2.f46660E != this) {
            return;
        }
        if (c11342ht2.f46667L) {
            c11342ht2.f46661F = this;
            c11342ht2.f46662G = this.f45895f;
        } else {
            this.f45895f.m10604P(this);
        }
        this.f45895f = null;
        c11342ht2.m30138G0(false);
        ActionBarContextView actionBarContextView = c11342ht2.f46657B;
        if (actionBarContextView.f20435k == null) {
            actionBarContextView.m9385e();
        }
        c11342ht2.f46678y.setHideOnContentScrollEnabled(c11342ht2.f46672Q);
        c11342ht2.f46660E = null;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: c */
    public final View mo5115c() {
        WeakReference weakReference = this.f45896g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: e */
    public final MenuC12588pZ0 mo5116e() {
        return this.f45894e;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: f */
    public final MenuInflater mo5117f() {
        return new C13168t32(this.f45893d);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: g */
    public final CharSequence mo5118g() {
        return this.f45897h.f46657B.getSubtitle();
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: h */
    public final void mo1244h(MenuC12588pZ0 menuC12588pZ0) {
        if (this.f45895f == null) {
            return;
        }
        mo5120k();
        C0672K3 c0672k3 = this.f45897h.f46657B.f20428d;
        if (c0672k3 != null) {
            c0672k3.m3958n();
        }
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: i */
    public final boolean mo1245i(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        C10251bA2 c10251bA2 = this.f45895f;
        if (c10251bA2 != null) {
            return ((RQ1) c10251bA2.f21691a).m6393p(this, menuItem);
        }
        return false;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: j */
    public final CharSequence mo5119j() {
        return this.f45897h.f46657B.getTitle();
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: k */
    public final void mo5120k() {
        if (this.f45897h.f46660E != this) {
            return;
        }
        MenuC12588pZ0 menuC12588pZ0 = this.f45894e;
        menuC12588pZ0.m33312w();
        try {
            this.f45895f.m10605Q(this, menuC12588pZ0);
        } finally {
            menuC12588pZ0.m33311v();
        }
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: l */
    public final boolean mo5121l() {
        return this.f45897h.f46657B.f20443s;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: n */
    public final void mo5123n(View view) {
        this.f45897h.f46657B.setCustomView(view);
        this.f45896g = new WeakReference(view);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: o */
    public final void mo5124o(int i) {
        mo5125p(this.f45897h.f46676w.getResources().getString(i));
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: p */
    public final void mo5125p(CharSequence charSequence) {
        this.f45897h.f46657B.setSubtitle(charSequence);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: q */
    public final void mo5126q(int i) {
        mo5127r(this.f45897h.f46676w.getResources().getString(i));
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: r */
    public final void mo5127r(CharSequence charSequence) {
        this.f45897h.f46657B.setTitle(charSequence);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: s */
    public final void mo5128s(boolean z) {
        this.f10610b = z;
        this.f45897h.f46657B.setTitleOptional(z);
    }
}
