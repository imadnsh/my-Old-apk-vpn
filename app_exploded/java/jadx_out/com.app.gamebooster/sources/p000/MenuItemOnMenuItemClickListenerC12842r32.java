package p000;

import android.view.MenuItem;
import java.lang.reflect.Method;

/* renamed from: r32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class MenuItemOnMenuItemClickListenerC12842r32 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public static final Class[] f55923d = {MenuItem.class};

    /* renamed from: a */
    public final /* synthetic */ int f55924a = 0;

    /* renamed from: b */
    public Object f55925b;

    /* renamed from: c */
    public Object f55926c;

    public /* synthetic */ MenuItemOnMenuItemClickListenerC12842r32() {
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        switch (this.f55924a) {
            case 0:
                Object obj = this.f55925b;
                Method method = (Method) this.f55926c;
                try {
                    if (method.getReturnType() == Boolean.TYPE) {
                        return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                    }
                    method.invoke(obj, menuItem);
                    return true;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            default:
                return ((MenuItem.OnMenuItemClickListener) this.f55925b).onMenuItemClick(((MenuItemC14216zZ0) this.f55926c).m3729g(menuItem));
        }
    }

    public MenuItemOnMenuItemClickListenerC12842r32(MenuItemC14216zZ0 menuItemC14216zZ0, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f55926c = menuItemC14216zZ0;
        this.f55925b = onMenuItemClickListener;
    }
}
