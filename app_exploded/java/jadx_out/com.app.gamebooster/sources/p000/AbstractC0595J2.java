package p000;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.view.MenuItem;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;

/* renamed from: J2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0595J2 implements W01 {

    /* renamed from: a */
    public Object f6810a;

    /* renamed from: b */
    public Object f6811b;

    public /* synthetic */ AbstractC0595J2(Object obj, Object obj2) {
        this.f6810a = obj;
        this.f6811b = obj2;
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        Context context = (Context) this.f6810a;
        Class cls = (Class) this.f6811b;
        return new C9183Jv1(context, c1320Ts.m7115Q(File.class, cls), c1320Ts.m7115Q(Uri.class, cls), cls);
    }

    /* renamed from: c */
    public void m3725c() {
        C7623lf c7623lf = (C7623lf) this.f6810a;
        if (c7623lf != null) {
            try {
                ((LayoutInflaterFactory2C7823of) this.f6811b).f54164k.unregisterReceiver(c7623lf);
            } catch (IllegalArgumentException unused) {
            }
            this.f6810a = null;
        }
    }

    /* renamed from: d */
    public abstract IntentFilter mo3726d();

    /* renamed from: e */
    public abstract int[] mo3727e(int i);

    /* renamed from: f */
    public abstract int mo3728f();

    /* renamed from: g */
    public MenuItem m3729g(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC13331u32)) {
            return menuItem;
        }
        InterfaceMenuItemC13331u32 interfaceMenuItemC13331u32 = (InterfaceMenuItemC13331u32) menuItem;
        if (((C10456cU1) this.f6811b) == null) {
            this.f6811b = new C10456cU1(0);
        }
        MenuItem menuItem2 = (MenuItem) ((C10456cU1) this.f6811b).get(interfaceMenuItemC13331u32);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC14216zZ0 menuItemC14216zZ0 = new MenuItemC14216zZ0((Context) this.f6810a, interfaceMenuItemC13331u32);
        ((C10456cU1) this.f6811b).put(interfaceMenuItemC13331u32, menuItemC14216zZ0);
        return menuItemC14216zZ0;
    }

    /* renamed from: h */
    public int[] m3730h(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.f6811b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    /* renamed from: i */
    public String m3731i() {
        String str = (String) this.f6810a;
        if (str != null) {
            return str;
        }
        AbstractC10379bz0.m10851d0("text");
        throw null;
    }

    /* renamed from: j */
    public abstract void mo3732j();

    /* renamed from: k */
    public abstract int[] mo3733k(int i);

    /* renamed from: l */
    public void m3734l() {
        m3725c();
        IntentFilter mo3726d = mo3726d();
        if (mo3726d.countActions() == 0) {
            return;
        }
        if (((C7623lf) this.f6810a) == null) {
            this.f6810a = new C7623lf(this, 0);
        }
        ((LayoutInflaterFactory2C7823of) this.f6811b).f54164k.registerReceiver((C7623lf) this.f6810a, mo3726d);
    }

    public AbstractC0595J2(ReactApplicationContext reactApplicationContext, String str) {
        this.f6811b = reactApplicationContext;
        this.f6810a = new C13992y62(AbstractC8323vk.m35203n("Universal", str, "Module"));
    }

    public AbstractC0595J2(Context context) {
        this.f6810a = context;
    }

    public AbstractC0595J2() {
        this.f6811b = new int[2];
    }

    public AbstractC0595J2(LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of) {
        this.f6811b = layoutInflaterFactory2C7823of;
    }
}
