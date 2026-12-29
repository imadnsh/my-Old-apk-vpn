package p000;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Constructor;

/* renamed from: s32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13005s32 {

    /* renamed from: A */
    public CharSequence f56653A;

    /* renamed from: B */
    public CharSequence f56654B;

    /* renamed from: E */
    public final /* synthetic */ C13168t32 f56657E;

    /* renamed from: a */
    public final Menu f56658a;

    /* renamed from: h */
    public boolean f56665h;

    /* renamed from: i */
    public int f56666i;

    /* renamed from: j */
    public int f56667j;

    /* renamed from: k */
    public CharSequence f56668k;

    /* renamed from: l */
    public CharSequence f56669l;

    /* renamed from: m */
    public int f56670m;

    /* renamed from: n */
    public char f56671n;

    /* renamed from: o */
    public int f56672o;

    /* renamed from: p */
    public char f56673p;

    /* renamed from: q */
    public int f56674q;

    /* renamed from: r */
    public int f56675r;

    /* renamed from: s */
    public boolean f56676s;

    /* renamed from: t */
    public boolean f56677t;

    /* renamed from: u */
    public boolean f56678u;

    /* renamed from: v */
    public int f56679v;

    /* renamed from: w */
    public int f56680w;

    /* renamed from: x */
    public String f56681x;

    /* renamed from: y */
    public String f56682y;

    /* renamed from: z */
    public ActionProviderVisibilityListenerC13729wZ0 f56683z;

    /* renamed from: C */
    public ColorStateList f56655C = null;

    /* renamed from: D */
    public PorterDuff.Mode f56656D = null;

    /* renamed from: b */
    public int f56659b = 0;

    /* renamed from: c */
    public int f56660c = 0;

    /* renamed from: d */
    public int f56661d = 0;

    /* renamed from: e */
    public int f56662e = 0;

    /* renamed from: f */
    public boolean f56663f = true;

    /* renamed from: g */
    public boolean f56664g = true;

    public C13005s32(C13168t32 c13168t32, Menu menu) {
        this.f56657E = c13168t32;
        this.f56658a = menu;
    }

    /* renamed from: a */
    public final Object m34046a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f56657E.f57529c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            AbstractC6925S.m30742A("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    /* renamed from: b */
    public final void m34047b(MenuItem menuItem) {
        boolean z = false;
        menuItem.setChecked(this.f56676s).setVisible(this.f56677t).setEnabled(this.f56678u).setCheckable(this.f56675r >= 1).setTitleCondensed(this.f56669l).setIcon(this.f56670m);
        int i = this.f56679v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.f56682y;
        C13168t32 c13168t32 = this.f56657E;
        if (str != null) {
            if (c13168t32.f57529c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (c13168t32.f57530d == null) {
                c13168t32.f57530d = C13168t32.m34551a(c13168t32.f57529c);
            }
            Object obj = c13168t32.f57530d;
            String str2 = this.f56682y;
            MenuItemOnMenuItemClickListenerC12842r32 menuItemOnMenuItemClickListenerC12842r32 = new MenuItemOnMenuItemClickListenerC12842r32();
            menuItemOnMenuItemClickListenerC12842r32.f55925b = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC12842r32.f55926c = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC12842r32.f55923d);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC12842r32);
            } catch (Exception e) {
                StringBuilder m4597n = AbstractC0804Lz.m4597n("Couldn't resolve menu item onClick handler ", str2, " in class ");
                m4597n.append(cls.getName());
                InflateException inflateException = new InflateException(m4597n.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.f56675r >= 2) {
            if (menuItem instanceof C13566vZ0) {
                C13566vZ0 c13566vZ0 = (C13566vZ0) menuItem;
                c13566vZ0.f59138x = (c13566vZ0.f59138x & (-5)) | 4;
            } else if (menuItem instanceof MenuItemC14216zZ0) {
                MenuItemC14216zZ0 menuItemC14216zZ0 = (MenuItemC14216zZ0) menuItem;
                InterfaceMenuItemC13331u32 interfaceMenuItemC13331u32 = menuItemC14216zZ0.f61871c;
                try {
                    if (menuItemC14216zZ0.f61872d == null) {
                        menuItemC14216zZ0.f61872d = interfaceMenuItemC13331u32.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC14216zZ0.f61872d.invoke(interfaceMenuItemC13331u32, Boolean.TRUE);
                } catch (Exception e2) {
                    AbstractC6925S.m30742A("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str3 = this.f56681x;
        if (str3 != null) {
            menuItem.setActionView((View) m34046a(str3, C13168t32.f57525e, c13168t32.f57527a));
            z = true;
        }
        int i2 = this.f56680w;
        if (i2 > 0) {
            if (z) {
                AbstractC6925S.m30769z("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        ActionProviderVisibilityListenerC13729wZ0 actionProviderVisibilityListenerC13729wZ0 = this.f56683z;
        if (actionProviderVisibilityListenerC13729wZ0 != null) {
            if (menuItem instanceof InterfaceMenuItemC13331u32) {
                ((InterfaceMenuItemC13331u32) menuItem).mo1000a(actionProviderVisibilityListenerC13729wZ0);
            } else {
                AbstractC6925S.m30769z("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f56653A;
        boolean z2 = menuItem instanceof InterfaceMenuItemC13331u32;
        if (z2) {
            ((InterfaceMenuItemC13331u32) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f56654B;
        if (z2) {
            ((InterfaceMenuItemC13331u32) menuItem).setTooltipText(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c = this.f56671n;
        int i3 = this.f56672o;
        if (z2) {
            ((InterfaceMenuItemC13331u32) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            menuItem.setAlphabeticShortcut(c, i3);
        }
        char c2 = this.f56673p;
        int i4 = this.f56674q;
        if (z2) {
            ((InterfaceMenuItemC13331u32) menuItem).setNumericShortcut(c2, i4);
        } else {
            menuItem.setNumericShortcut(c2, i4);
        }
        PorterDuff.Mode mode = this.f56656D;
        if (mode != null) {
            if (z2) {
                ((InterfaceMenuItemC13331u32) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.f56655C;
        if (colorStateList != null) {
            if (z2) {
                ((InterfaceMenuItemC13331u32) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }
}
