package p000;

import android.app.Activity;
import android.view.Window;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.modules.statusbar.StatusBarModule;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J02 {

    /* renamed from: a */
    public final ReactApplicationContext f6798a;

    /* renamed from: b */
    public final O02 f6799b;

    /* renamed from: c */
    public Wt2 f6800c;

    /* renamed from: d */
    public WeakReference f6801d;

    public J02(ReactApplicationContext reactApplicationContext) {
        Object m34972o;
        Object m34972o2;
        this.f6798a = reactApplicationContext;
        Class cls = Boolean.TYPE;
        O02 o02 = new O02();
        try {
            o02.f10593a = StatusBarModule.class.getConstructor(ReactApplicationContext.class).newInstance(reactApplicationContext);
            StatusBarModule.class.getMethod("setHidden", cls);
            o02.f10596d = StatusBarModule.class.getMethod("setStyle", String.class);
            o02.f10597e = StatusBarModule.class.getMethod("getConstants", null);
            try {
                m34972o = StatusBarModule.class.getMethod("setColor", Double.TYPE, cls);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            o02.f10594b = (Method) (m34972o instanceof C11411iI1 ? null : m34972o);
            try {
                m34972o2 = StatusBarModule.class.getMethod("setTranslucent", cls);
            } catch (Throwable th2) {
                m34972o2 = AbstractC13426uh0.m34972o(th2);
            }
            o02.f10595c = (Method) (m34972o2 instanceof C11411iI1 ? null : m34972o2);
        } catch (Exception unused) {
            int i = P02.f11307a;
        }
        this.f6799b = o02;
        this.f6801d = new WeakReference(null);
    }

    /* renamed from: b */
    public static boolean m3717b() {
        WeakReference weakReference = FB1.f4076e;
        C2024cZ c2024cZ = weakReference != null ? (C2024cZ) weakReference.get() : null;
        if (c2024cZ != null) {
            return c2024cZ.getActive();
        }
        return false;
    }

    /* renamed from: a */
    public final Wt2 m3718a() {
        Activity currentActivity = this.f6798a.getCurrentActivity();
        if (this.f6800c == null || !AbstractC10379bz0.m10859k(currentActivity, this.f6801d.get())) {
            if (currentActivity == null) {
                int i = K02.f7555a;
                return this.f6800c;
            }
            Window window = currentActivity.getWindow();
            this.f6801d = new WeakReference(currentActivity);
            this.f6800c = new Wt2(window, window.getDecorView());
        }
        return this.f6800c;
    }
}
