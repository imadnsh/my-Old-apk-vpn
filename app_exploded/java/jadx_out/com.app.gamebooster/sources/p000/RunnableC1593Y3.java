package p000;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;

/* renamed from: Y3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC1593Y3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f18220a;

    /* renamed from: b */
    public final /* synthetic */ Activity f18221b;

    public /* synthetic */ RunnableC1593Y3(Activity activity, int i) {
        this.f18220a = i;
        this.f18221b = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        C0072B4 c0072b4;
        int i = this.f18220a;
        Application application = null;
        Activity activity = this.f18221b;
        switch (i) {
            case 0:
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = AbstractC0137C4.f1578g;
                Method method = AbstractC0137C4.f1577f;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 28) {
                    activity.recreate();
                    return;
                }
                if ((i2 != 27 || method != null) && (AbstractC0137C4.f1576e != null || AbstractC0137C4.f1575d != null)) {
                    try {
                        Object obj2 = AbstractC0137C4.f1574c.get(activity);
                        if (obj2 != null && (obj = AbstractC0137C4.f1573b.get(activity)) != null) {
                            Application application2 = activity.getApplication();
                            C0072B4 c0072b42 = new C0072B4(activity);
                            application2.registerActivityLifecycleCallbacks(c0072b42);
                            handler.post(new RunnableC12605pf0(15, c0072b42, obj2));
                            ?? r6 = i2 != 27 ? 0 : 1;
                            int i3 = 16;
                            try {
                                if (r6 != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        application = application2;
                                        r6 = c0072b42;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        application = application2;
                                        c0072b4 = c0072b42;
                                        handler.post(new RunnableC12605pf0(i3, application, c0072b4));
                                        throw th;
                                    }
                                } else {
                                    application = application2;
                                    r6 = c0072b42;
                                    activity.recreate();
                                }
                                handler.post(new RunnableC12605pf0(i3, application, (Object) r6));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                c0072b4 = r6;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                LinkedHashMap linkedHashMap = AbstractC1625YY.f18654a;
                Window window = activity.getWindow();
                AbstractC10379bz0.m10864p(window, "getWindow(...)");
                AbstractC1625YY.m8633a(window);
                return;
            case 2:
                LinkedHashMap linkedHashMap2 = AbstractC1625YY.f18654a;
                Window window2 = activity.getWindow();
                AbstractC10379bz0.m10864p(window2, "getWindow(...)");
                AbstractC1625YY.m8633a(window2);
                return;
            default:
                final Window window3 = activity.getWindow();
                LinkedHashMap linkedHashMap3 = AbstractC1625YY.f18654a;
                AbstractC10379bz0.m10862n(window3);
                Wt2 m8633a = AbstractC1625YY.m8633a(window3);
                AbstractC10853et2.m29216b(window3, false);
                window3.setStatusBarColor(0);
                int i4 = Build.VERSION.SDK_INT;
                if (i4 <= 27) {
                    window3.getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: XY
                        @Override // android.view.View.OnSystemUiVisibilityChangeListener
                        public final void onSystemUiVisibilityChange(int i5) {
                            AbstractC1625YY.m8633a(window3);
                        }
                    });
                }
                if (AbstractC1625YY.m8635c(activity, 2130969093)) {
                    boolean m8634b = AbstractC1625YY.m8634b(activity);
                    window3.setNavigationBarColor(i4 < 29 ? m8634b ? AbstractC1692ZY.f19400a : AbstractC1692ZY.f19401b : 0);
                    m8633a.f17239a.mo6491l(m8634b);
                    if (i4 >= 29) {
                        window3.setStatusBarContrastEnforced(false);
                        window3.setNavigationBarContrastEnforced(true);
                    }
                } else {
                    window3.setNavigationBarColor(0);
                    if (i4 >= 29) {
                        window3.setStatusBarContrastEnforced(false);
                        window3.setNavigationBarContrastEnforced(false);
                    }
                }
                if (i4 >= 28) {
                    window3.getAttributes().layoutInDisplayCutoutMode = i4 >= 30 ? 3 : 1;
                    return;
                }
                return;
        }
    }
}
