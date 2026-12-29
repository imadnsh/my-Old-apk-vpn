package p000;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import com.app.gamebooster.MainActivity;
import com.facebook.react.ReactActivity;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: Py1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9513Py1 extends C14291zy1 {

    /* renamed from: q */
    public static final /* synthetic */ int f12072q = 0;

    /* renamed from: f */
    public final MainActivity f12073f;

    /* renamed from: g */
    public C14291zy1 f12074g;

    /* renamed from: h */
    public final ArrayList f12075h;

    /* renamed from: i */
    public final ArrayList f12076i;

    /* renamed from: j */
    public final C1969bi f12077j;

    /* renamed from: k */
    public final C13497v42 f12078k;

    /* renamed from: l */
    public final C13497v42 f12079l;

    /* renamed from: m */
    public final C13497v42 f12080m;

    /* renamed from: n */
    public final C1079QA f12081n;

    /* renamed from: o */
    public final C11537j41 f12082o;

    /* renamed from: p */
    public final C13497v42 f12083p;

    static {
        IF1.f6249a.mo3768b(C14291zy1.class).mo8168i();
    }

    public C9513Py1(MainActivity mainActivity, C8234uP c8234uP) {
        super((ReactActivity) mainActivity, (String) null);
        this.f12073f = mainActivity;
        this.f12074g = c8234uP;
        C13497v42 c13497v42 = D40.f2413b;
        List m33290r = AbstractC12586pY0.m33290r();
        ArrayList arrayList = new ArrayList();
        Iterator it = m33290r.iterator();
        while (it.hasNext()) {
            List mo7085c = ((InterfaceC9699Tj1) it.next()).mo7085c();
            AbstractC10379bz0.m10864p(mo7085c, "createReactActivityLifecycleListeners(...)");
            AbstractC8539yz.m36252x0(mo7085c, arrayList);
        }
        this.f12075h = arrayList;
        C13497v42 c13497v422 = D40.f2413b;
        List m33290r2 = AbstractC12586pY0.m33290r();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = m33290r2.iterator();
        while (it2.hasNext()) {
            ((InterfaceC9699Tj1) it2.next()).mo7088f();
            List list = Collections.EMPTY_LIST;
            AbstractC10379bz0.m10864p(list, "createReactActivityHandlers(...)");
            AbstractC8539yz.m36252x0(list, arrayList2);
        }
        this.f12076i = arrayList2;
        final int i = 0;
        this.f12077j = new C1969bi(0);
        this.f12078k = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: Ay1

            /* renamed from: b */
            public final /* synthetic */ C9513Py1 f719b;

            {
                this.f719b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return (UA1) this.f719b.m5790c("getReactNativeHost");
                    case 1:
                        return this.f719b.f12074g.getReactHost();
                    default:
                        C9513Py1 c9513Py1 = this.f719b;
                        if (AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(c9513Py1.f12076i), new C11599jV0(c9513Py1, 18))) == null) {
                            return null;
                        }
                        throw new ClassCastException();
                }
            }
        });
        final int i2 = 1;
        this.f12079l = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: Ay1

            /* renamed from: b */
            public final /* synthetic */ C9513Py1 f719b;

            {
                this.f719b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return (UA1) this.f719b.m5790c("getReactNativeHost");
                    case 1:
                        return this.f719b.f12074g.getReactHost();
                    default:
                        C9513Py1 c9513Py1 = this.f719b;
                        if (AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(c9513Py1.f12076i), new C11599jV0(c9513Py1, 18))) == null) {
                            return null;
                        }
                        throw new ClassCastException();
                }
            }
        });
        final int i3 = 2;
        this.f12080m = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: Ay1

            /* renamed from: b */
            public final /* synthetic */ C9513Py1 f719b;

            {
                this.f719b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return (UA1) this.f719b.m5790c("getReactNativeHost");
                    case 1:
                        return this.f719b.f12074g.getReactHost();
                    default:
                        C9513Py1 c9513Py1 = this.f719b;
                        if (AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(c9513Py1.f12076i), new C11599jV0(c9513Py1, 18))) == null) {
                            return null;
                        }
                        throw new ClassCastException();
                }
            }
        });
        this.f12081n = C90.m1075a();
        this.f12082o = new C11537j41();
        this.f12083p = AbstractC13019s81.m34078U(new R71(7));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00e7 A[LOOP:0: B:11:0x00e1->B:13:0x00e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5787a(p000.C9513Py1 r8, java.lang.String r9, boolean r10, p000.AbstractC0017AF r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9513Py1.m5787a(Py1, java.lang.String, boolean, AF):java.lang.Object");
    }

    /* renamed from: f */
    public static /* synthetic */ void m5788f(C9513Py1 c9513Py1, Function2 function2) {
        c9513Py1.m5792e(EnumC1408VG.f16167a, function2);
    }

    /* renamed from: b */
    public final void m5789b() {
        if (this.f12080m.getValue() != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: c */
    public final Object m5790c(String str) {
        C1969bi c1969bi = this.f12077j;
        Method method = (Method) c1969bi.get(str);
        if (method == null) {
            method = C14291zy1.class.getDeclaredMethod(str, null);
            method.setAccessible(true);
            c1969bi.put(str, method);
        }
        return method.invoke(this.f12074g, null);
    }

    @Override // p000.C14291zy1
    public final Bundle composeLaunchOptions() {
        return (Bundle) m5790c("composeLaunchOptions");
    }

    @Override // p000.C14291zy1
    public final EB1 createRootView() {
        return (EB1) m5790c("createRootView");
    }

    /* renamed from: d */
    public final void m5791d(Class[] clsArr, Object[] objArr) {
        C1969bi c1969bi = this.f12077j;
        Method method = (Method) c1969bi.get("loadApp");
        if (method == null) {
            method = C14291zy1.class.getDeclaredMethod("loadApp", (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            method.setAccessible(true);
            c1969bi.put("loadApp", method);
        }
        method.invoke(this.f12074g, Arrays.copyOf(objArr, objArr.length));
    }

    /* renamed from: e */
    public final void m5792e(EnumC1408VG enumC1408VG, Function2 function2) {
        AbstractC13263th0.m34687G(C90.m1062N(this.f12073f), null, enumC1408VG, new C8757By1(this, function2, null), 1);
    }

    @Override // p000.C14291zy1
    public final Context getContext() {
        return (Context) m5790c("getContext");
    }

    @Override // p000.C14291zy1
    public final Bundle getLaunchOptions() {
        return (Bundle) m5790c("getLaunchOptions");
    }

    @Override // p000.C14291zy1
    public final String getMainComponentName() {
        return this.f12074g.getMainComponentName();
    }

    @Override // p000.C14291zy1
    public final Activity getPlainActivity() {
        return (Activity) m5790c("getPlainActivity");
    }

    @Override // p000.C14291zy1
    public final C11359hz1 getReactDelegate() {
        return (C11359hz1) m5790c("getReactDelegate");
    }

    @Override // p000.C14291zy1
    public final InterfaceC9029Gz1 getReactHost() {
        return (InterfaceC9029Gz1) this.f12079l.getValue();
    }

    @Override // p000.C14291zy1
    public final C12207nA1 getReactInstanceManager() {
        C12207nA1 reactInstanceManager = this.f12074g.getReactInstanceManager();
        AbstractC10379bz0.m10864p(reactInstanceManager, "getReactInstanceManager(...)");
        return reactInstanceManager;
    }

    @Override // p000.C14291zy1
    public final UA1 getReactNativeHost() {
        return (UA1) this.f12078k.getValue();
    }

    @Override // p000.C14291zy1
    public final boolean isFabricEnabled() {
        return ((Boolean) m5790c("isFabricEnabled")).booleanValue();
    }

    @Override // p000.C14291zy1
    public final boolean isWideColorGamutEnabled() {
        return ((Boolean) m5790c("isWideColorGamutEnabled")).booleanValue();
    }

    @Override // p000.C14291zy1
    public final void loadApp(String str) {
        m5792e(EnumC1408VG.f16170d, new C8811Cy1(this, str, null));
    }

    @Override // p000.C14291zy1
    public final void onActivityResult(int i, int i2, Intent intent) {
        m5788f(this, new C8973Fy1(this, i, i2, intent, null));
    }

    @Override // p000.C14291zy1
    public final boolean onBackPressed() {
        boolean z;
        if (this.f12081n.m32621R()) {
            ArrayList arrayList = this.f12075h;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC9567Qy1) it.next()).getClass();
                arrayList2.add(Boolean.FALSE);
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            boolean onBackPressed = this.f12074g.onBackPressed();
            if (z || onBackPressed) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.C14291zy1
    public final void onConfigurationChanged(Configuration configuration) {
        AbstractC10379bz0.m10865q(configuration, "newConfig");
        m5788f(this, new C9027Gy1(this, configuration, null));
    }

    @Override // p000.C14291zy1
    public final void onCreate(Bundle bundle) {
        C14291zy1 c14291zy1 = (C14291zy1) AbstractC13386uQ1.m34893j0(AbstractC13386uQ1.m34899p0(AbstractC8207tz.m34787I0(this.f12076i), new SB0(this, 24)));
        MainActivity mainActivity = this.f12073f;
        if (c14291zy1 == null || c14291zy1.equals(this)) {
            m5792e(EnumC1408VG.f16170d, new C9081Hy1(this, null));
        } else {
            Field declaredField = ReactActivity.class.getDeclaredField("c");
            declaredField.setAccessible(true);
            Field declaredField2 = Field.class.getDeclaredField("accessFlags");
            declaredField2.setAccessible(true);
            declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            declaredField.set(mainActivity, c14291zy1);
            this.f12074g = c14291zy1;
            c14291zy1.onCreate(bundle);
        }
        Iterator it = this.f12075h.iterator();
        while (it.hasNext()) {
            ((InterfaceC9567Qy1) it.next()).mo6125a(mainActivity);
        }
    }

    @Override // p000.C14291zy1
    public final void onDestroy() {
        AbstractC13263th0.m34687G((InterfaceC1218SG) this.f12083p.getValue(), null, null, new C9135Iy1(this, null), 3);
    }

    @Override // p000.C14291zy1
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC10379bz0.m10865q(keyEvent, "event");
        if (this.f12081n.m32621R()) {
            ArrayList arrayList = this.f12076i;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw GD0.m2522d(it);
            }
            Iterator it2 = arrayList2.iterator();
            loop0: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.f12074g.onKeyDown(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.C14291zy1
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC10379bz0.m10865q(keyEvent, "event");
        if (this.f12081n.m32621R()) {
            ArrayList arrayList = this.f12076i;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw GD0.m2522d(it);
            }
            Iterator it2 = arrayList2.iterator();
            loop0: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.f12074g.onKeyLongPress(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.C14291zy1
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        boolean z;
        AbstractC10379bz0.m10865q(keyEvent, "event");
        if (this.f12081n.m32621R()) {
            ArrayList arrayList = this.f12076i;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                throw GD0.m2522d(it);
            }
            Iterator it2 = arrayList2.iterator();
            loop0: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            if (z || this.f12074g.onKeyUp(i, keyEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.C14291zy1
    public final boolean onNewIntent(Intent intent) {
        boolean z;
        if (this.f12081n.m32621R()) {
            ArrayList arrayList = this.f12075h;
            ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Boolean.valueOf(((InterfaceC9567Qy1) it.next()).onNewIntent(intent)));
            }
            Iterator it2 = arrayList2.iterator();
            loop1: while (true) {
                z = false;
                while (it2.hasNext()) {
                    boolean booleanValue = ((Boolean) it2.next()).booleanValue();
                    if (z || booleanValue) {
                        z = true;
                    }
                }
            }
            boolean onNewIntent = this.f12074g.onNewIntent(intent);
            if (z || onNewIntent) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.C14291zy1
    public final void onPause() {
        m5788f(this, new C9189Jy1(this, null));
    }

    @Override // p000.C14291zy1
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        AbstractC10379bz0.m10865q(strArr, "permissions");
        AbstractC10379bz0.m10865q(iArr, "grantResults");
        m5788f(this, new C9243Ky1(this, i, strArr, iArr, null));
    }

    @Override // p000.C14291zy1
    public final void onResume() {
        m5788f(this, new C9297Ly1(this, null));
    }

    @Override // p000.C14291zy1
    public final void onUserLeaveHint() {
        m5788f(this, new C9351My1(this, null));
    }

    @Override // p000.C14291zy1
    public final void onWindowFocusChanged(boolean z) {
        m5788f(this, new C9405Ny1(this, z, null));
    }

    @Override // p000.C14291zy1
    public final void requestPermissions(String[] strArr, int i, InterfaceC10671dn1 interfaceC10671dn1) {
        AbstractC10379bz0.m10865q(strArr, "permissions");
        m5788f(this, new C9459Oy1(this, strArr, i, interfaceC10671dn1, null));
    }
}
