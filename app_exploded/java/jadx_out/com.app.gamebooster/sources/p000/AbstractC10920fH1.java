package p000;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import p000.FragmentC11246hH1;

/* renamed from: fH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10920fH1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m29416a(Activity activity, EN0 en0) {
        AbstractC10379bz0.m10865q(en0, "event");
        if (activity instanceof XN0) {
            HN0 lifecycle = ((XN0) activity).getLifecycle();
            if (lifecycle instanceof ZN0) {
                ((ZN0) lifecycle).m8953e(en0);
            }
        }
    }

    /* renamed from: b */
    public static void m29417b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            FragmentC11246hH1.C6684a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new FragmentC11246hH1.C6684a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC11246hH1(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
