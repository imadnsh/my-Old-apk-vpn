package p000;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MZ0 extends AbstractC0595J2 implements Menu {

    /* renamed from: c */
    public final MenuC12588pZ0 f9397c;

    public MZ0(Context context, MenuC12588pZ0 menuC12588pZ0) {
        super(context);
        if (menuC12588pZ0 == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f9397c = menuC12588pZ0;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m3729g(this.f9397c.mo28999a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f9397c.addIntentOptions(i, i2, i3, componentName, intentArr, intent, i4, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i5 = 0; i5 < length; i5++) {
                menuItemArr[i5] = m3729g(menuItemArr2[i5]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f9397c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        C10456cU1 c10456cU1 = (C10456cU1) this.f6811b;
        if (c10456cU1 != null) {
            c10456cU1.clear();
        }
        this.f9397c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f9397c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i) {
        return m3729g(this.f9397c.findItem(i));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i) {
        return m3729g(this.f9397c.getItem(i));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f9397c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return this.f9397c.isShortcutKey(i, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i, int i2) {
        return this.f9397c.performIdentifierAction(i, i2);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        return this.f9397c.performShortcut(i, keyEvent, i2);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i) {
        if (((C10456cU1) this.f6811b) != null) {
            int i2 = 0;
            while (true) {
                C10456cU1 c10456cU1 = (C10456cU1) this.f6811b;
                if (i2 >= c10456cU1.f22544c) {
                    break;
                }
                if (((InterfaceMenuItemC13331u32) c10456cU1.m11054f(i2)).getGroupId() == i) {
                    ((C10456cU1) this.f6811b).mo7767h(i2);
                    i2--;
                }
                i2++;
            }
        }
        this.f9397c.removeGroup(i);
    }

    @Override // android.view.Menu
    public final void removeItem(int i) {
        if (((C10456cU1) this.f6811b) != null) {
            int i2 = 0;
            while (true) {
                C10456cU1 c10456cU1 = (C10456cU1) this.f6811b;
                if (i2 >= c10456cU1.f22544c) {
                    break;
                }
                if (((InterfaceMenuItemC13331u32) c10456cU1.m11054f(i2)).getItemId() == i) {
                    ((C10456cU1) this.f6811b).mo7767h(i2);
                    break;
                }
                i2++;
            }
        }
        this.f9397c.removeItem(i);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i, boolean z, boolean z2) {
        this.f9397c.setGroupCheckable(i, z, z2);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i, boolean z) {
        this.f9397c.setGroupEnabled(i, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i, boolean z) {
        this.f9397c.setGroupVisible(i, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f9397c.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f9397c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i) {
        return this.f9397c.addSubMenu(i);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i) {
        return m3729g(this.f9397c.add(i));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        return this.f9397c.addSubMenu(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return m3729g(this.f9397c.mo28999a(i, i2, i3, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return this.f9397c.addSubMenu(i, i2, i3, i4);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i, int i2, int i3, int i4) {
        return m3729g(this.f9397c.add(i, i2, i3, i4));
    }
}
