package p000;

import android.view.MenuItem;

/* renamed from: yZ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MenuItemOnActionExpandListenerC14054yZ0 implements MenuItem.OnActionExpandListener {

    /* renamed from: a */
    public final MenuItem.OnActionExpandListener f61233a;

    /* renamed from: b */
    public final /* synthetic */ MenuItemC14216zZ0 f61234b;

    public MenuItemOnActionExpandListenerC14054yZ0(MenuItemC14216zZ0 menuItemC14216zZ0, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f61234b = menuItemC14216zZ0;
        this.f61233a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f61233a.onMenuItemActionCollapse(this.f61234b.m3729g(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f61233a.onMenuItemActionExpand(this.f61234b.m3729g(menuItem));
    }
}
