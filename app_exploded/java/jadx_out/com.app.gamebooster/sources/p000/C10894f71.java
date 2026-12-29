package p000;

import android.view.MenuItem;
import android.view.SubMenu;
import java.util.ArrayList;

/* renamed from: f71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10894f71 {

    /* renamed from: a */
    public final MenuC12588pZ0 f44658a;

    /* renamed from: c */
    public int f44660c = 0;

    /* renamed from: d */
    public int f44661d = 0;

    /* renamed from: e */
    public int f44662e = 0;

    /* renamed from: b */
    public final ArrayList f44659b = new ArrayList();

    public C10894f71(MenuC12588pZ0 menuC12588pZ0) {
        this.f44658a = menuC12588pZ0;
        m29306b();
    }

    /* renamed from: a */
    public final MenuItem m29305a(int i) {
        return (MenuItem) this.f44659b.get(i);
    }

    /* renamed from: b */
    public final void m29306b() {
        ArrayList arrayList = this.f44659b;
        arrayList.clear();
        this.f44660c = 0;
        this.f44661d = 0;
        this.f44662e = 0;
        int i = 0;
        while (true) {
            MenuC12588pZ0 menuC12588pZ0 = this.f44658a;
            if (i >= menuC12588pZ0.f54891f.size()) {
                break;
            }
            MenuItem item = menuC12588pZ0.getItem(i);
            if (item.hasSubMenu()) {
                if (!arrayList.isEmpty() && !(AbstractC8323vk.m35196g(1, arrayList) instanceof MenuItemC1956bV) && item.isVisible()) {
                    arrayList.add(new MenuItemC1956bV());
                }
                arrayList.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i2 = 0; i2 < subMenu.size(); i2++) {
                    MenuItem item2 = subMenu.getItem(i2);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    arrayList.add(item2);
                    this.f44660c++;
                    if (item2.isVisible()) {
                        this.f44661d++;
                    }
                }
                arrayList.add(new MenuItemC1956bV());
            } else {
                arrayList.add(item);
                this.f44660c++;
                if (item.isVisible()) {
                    this.f44661d++;
                    this.f44662e++;
                }
            }
            i++;
        }
        if (arrayList.isEmpty() || !(AbstractC8323vk.m35196g(1, arrayList) instanceof MenuItemC1956bV)) {
            return;
        }
        arrayList.remove(arrayList.size() - 1);
    }
}
