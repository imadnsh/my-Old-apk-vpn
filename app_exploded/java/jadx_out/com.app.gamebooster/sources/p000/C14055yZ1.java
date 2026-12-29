package p000;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* renamed from: yZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14055yZ1 extends AbstractC0939O3 implements InterfaceC12259nZ0 {

    /* renamed from: d */
    public Context f61235d;

    /* renamed from: e */
    public ActionBarContextView f61236e;

    /* renamed from: f */
    public C10251bA2 f61237f;

    /* renamed from: g */
    public WeakReference f61238g;

    /* renamed from: h */
    public boolean f61239h;

    /* renamed from: i */
    public MenuC12588pZ0 f61240i;

    @Override // p000.AbstractC0939O3
    /* renamed from: b */
    public final void mo5114b() {
        if (this.f61239h) {
            return;
        }
        this.f61239h = true;
        this.f61237f.m10604P(this);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: c */
    public final View mo5115c() {
        WeakReference weakReference = this.f61238g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: e */
    public final MenuC12588pZ0 mo5116e() {
        return this.f61240i;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: f */
    public final MenuInflater mo5117f() {
        return new C13168t32(this.f61236e.getContext());
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: g */
    public final CharSequence mo5118g() {
        return this.f61236e.getSubtitle();
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: h */
    public final void mo1244h(MenuC12588pZ0 menuC12588pZ0) {
        mo5120k();
        C0672K3 c0672k3 = this.f61236e.f20428d;
        if (c0672k3 != null) {
            c0672k3.m3958n();
        }
    }

    @Override // p000.InterfaceC12259nZ0
    /* renamed from: i */
    public final boolean mo1245i(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        return ((RQ1) this.f61237f.f21691a).m6393p(this, menuItem);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: j */
    public final CharSequence mo5119j() {
        return this.f61236e.getTitle();
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: k */
    public final void mo5120k() {
        this.f61237f.m10605Q(this, this.f61240i);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: l */
    public final boolean mo5121l() {
        return this.f61236e.f20443s;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: n */
    public final void mo5123n(View view) {
        this.f61236e.setCustomView(view);
        this.f61238g = view != null ? new WeakReference(view) : null;
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: o */
    public final void mo5124o(int i) {
        mo5125p(this.f61235d.getString(i));
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: p */
    public final void mo5125p(CharSequence charSequence) {
        this.f61236e.setSubtitle(charSequence);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: q */
    public final void mo5126q(int i) {
        mo5127r(this.f61235d.getString(i));
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: r */
    public final void mo5127r(CharSequence charSequence) {
        this.f61236e.setTitle(charSequence);
    }

    @Override // p000.AbstractC0939O3
    /* renamed from: s */
    public final void mo5128s(boolean z) {
        this.f10610b = z;
        this.f61236e.setTitleOptional(z);
    }
}
