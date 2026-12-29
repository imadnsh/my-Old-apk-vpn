package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class T12 extends MenuC12588pZ0 implements SubMenu {

    /* renamed from: A */
    public final C13566vZ0 f14325A;

    /* renamed from: z */
    public final MenuC12588pZ0 f14326z;

    public T12(Context context, MenuC12588pZ0 menuC12588pZ0, C13566vZ0 c13566vZ0) {
        super(context);
        this.f14326z = menuC12588pZ0;
        this.f14325A = c13566vZ0;
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: d */
    public final boolean mo6896d(C13566vZ0 c13566vZ0) {
        return this.f14326z.mo6896d(c13566vZ0);
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: e */
    public final boolean mo6897e(MenuC12588pZ0 menuC12588pZ0, MenuItem menuItem) {
        return super.mo6897e(menuC12588pZ0, menuItem) || this.f14326z.mo6897e(menuC12588pZ0, menuItem);
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: f */
    public final boolean mo6898f(C13566vZ0 c13566vZ0) {
        return this.f14326z.mo6898f(c13566vZ0);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f14325A;
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: j */
    public final String mo6899j() {
        C13566vZ0 c13566vZ0 = this.f14325A;
        int i = c13566vZ0 != null ? c13566vZ0.f59115a : 0;
        if (i == 0) {
            return null;
        }
        return AbstractC9327Mm1.m4805l(i, "android:menu:actionviewstates:");
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: k */
    public final MenuC12588pZ0 mo6900k() {
        return this.f14326z.mo6900k();
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: m */
    public final boolean mo6901m() {
        return this.f14326z.mo6901m();
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: n */
    public final boolean mo6902n() {
        return this.f14326z.mo6902n();
    }

    @Override // p000.MenuC12588pZ0
    /* renamed from: o */
    public final boolean mo6903o() {
        return this.f14326z.mo6903o();
    }

    @Override // p000.MenuC12588pZ0, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.f14326z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m33310u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m33310u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m33310u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f14325A.setIcon(drawable);
        return this;
    }

    @Override // p000.MenuC12588pZ0, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f14326z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        m33310u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        m33310u(i, null, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.f14325A.setIcon(i);
        return this;
    }
}
