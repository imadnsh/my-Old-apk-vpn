package com.applovin.impl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* renamed from: com.applovin.impl.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2552d {

    /* renamed from: com.applovin.impl.d$a */
    public class a extends AbstractC2532b {

        /* renamed from: a */
        private WeakReference f23885a = new WeakReference(null);

        /* renamed from: b */
        final /* synthetic */ Class f23886b;

        /* renamed from: c */
        final /* synthetic */ b f23887c;

        /* renamed from: d */
        final /* synthetic */ C2542c f23888d;

        public a(Class cls, b bVar, C2542c c2542c) {
            this.f23886b = cls;
            this.f23887c = bVar;
            this.f23888d = c2542c;
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (this.f23886b.isInstance(activity) && this.f23885a.get() == null) {
                this.f23885a = new WeakReference(activity);
                this.f23887c.mo1803a(activity);
            }
        }

        @Override // com.applovin.impl.AbstractC2532b, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f23886b.isInstance(activity) && !activity.isChangingConfigurations() && this.f23885a.get() == activity) {
                this.f23888d.m11865b(this);
            }
        }
    }

    /* renamed from: com.applovin.impl.d$b */
    public interface b {
        /* renamed from: a */
        void mo1803a(Activity activity);
    }

    /* renamed from: a */
    public static void m12027a(Context context, Class cls, C2542c c2542c, b bVar) {
        c2542c.m11863a(new a(cls, bVar, c2542c));
        m12026a(context, cls);
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = r1.getWindow().getInsetsController();
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m12029b(android.app.Activity r1) {
        /*
            boolean r0 = com.applovin.impl.AbstractC2710p0.m13656b()
            if (r0 == 0) goto L1b
            android.view.Window r0 = r1.getWindow()
            android.view.WindowInsetsController r0 = p000.AbstractC13790wt2.m35526h(r0)
            if (r0 == 0) goto L1b
            p000.AbstractC13790wt2.m35532n(r0)
            int r1 = p000.AbstractC13790wt2.m35519a()
            p000.AbstractC13726wX1.m35437z(r0, r1)
            return
        L1b:
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            int r0 = r0.getSystemUiVisibility()
            r0 = r0 | 5380(0x1504, float:7.539E-42)
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            r1.setSystemUiVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.AbstractC2552d.m12029b(android.app.Activity):void");
    }

    /* renamed from: c */
    public static void m12030c(Activity activity) {
        WindowInsetsController insetsController;
        int systemBars;
        if (!AbstractC2710p0.m13656b()) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
            return;
        }
        insetsController = activity.getWindow().getInsetsController();
        if (insetsController == null) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
            return;
        }
        insetsController.setSystemBarsBehavior(2);
        systemBars = WindowInsets.Type.systemBars();
        insetsController.hide(systemBars);
    }

    /* renamed from: d */
    public static boolean m12031d(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isChangingConfigurations() || activity.isDestroyed();
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = r1.getWindow().getInsetsController();
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m12032e(android.app.Activity r1) {
        /*
            boolean r0 = com.applovin.impl.AbstractC2710p0.m13656b()
            if (r0 == 0) goto L18
            android.view.Window r0 = r1.getWindow()
            android.view.WindowInsetsController r0 = p000.AbstractC13790wt2.m35526h(r0)
            if (r0 == 0) goto L18
            int r1 = p000.AbstractC13790wt2.m35535q()
            p000.AbstractC13726wX1.m35431t(r0, r1)
            return
        L18:
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            int r0 = r0.getSystemUiVisibility()
            r0 = r0 & (-4611(0xffffffffffffedfd, float:NaN))
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            r1.setSystemUiVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.AbstractC2552d.m12032e(android.app.Activity):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = r1.getWindow().getInsetsController();
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m12033f(android.app.Activity r1) {
        /*
            boolean r0 = com.applovin.impl.AbstractC2710p0.m13656b()
            if (r0 == 0) goto L18
            android.view.Window r0 = r1.getWindow()
            android.view.WindowInsetsController r0 = p000.AbstractC13790wt2.m35526h(r0)
            if (r0 == 0) goto L18
            int r1 = p000.AbstractC13790wt2.m35519a()
            p000.AbstractC13726wX1.m35431t(r0, r1)
            return
        L18:
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            int r0 = r0.getSystemUiVisibility()
            r0 = r0 & (-5125(0xffffffffffffebfb, float:NaN))
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            r1.setSystemUiVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.AbstractC2552d.m12033f(android.app.Activity):void");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, C5666h.f41162a);
        p0.startActivity(p1);
    }

    /* renamed from: a */
    public static void m12026a(Context context, Class cls) {
        Intent intent = new Intent(context, (Class<?>) cls);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }

    /* renamed from: b */
    public static String m12028b(AppLovinFullscreenActivity appLovinFullscreenActivity) {
        try {
            return appLovinFullscreenActivity.getPackageManager().getActivityInfo(new ComponentName(appLovinFullscreenActivity, appLovinFullscreenActivity.getClass()), 0).taskAffinity;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        r0 = r1.getWindow().getInsetsController();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m12025a(android.app.Activity r1) {
        /*
            boolean r0 = com.applovin.impl.AbstractC2710p0.m13656b()
            if (r0 == 0) goto L1b
            android.view.Window r0 = r1.getWindow()
            android.view.WindowInsetsController r0 = p000.AbstractC13790wt2.m35526h(r0)
            if (r0 == 0) goto L1b
            p000.AbstractC13790wt2.m35532n(r0)
            int r1 = p000.AbstractC13790wt2.m35535q()
            p000.AbstractC13726wX1.m35437z(r0, r1)
            return
        L1b:
            android.view.Window r0 = r1.getWindow()
            android.view.View r0 = r0.getDecorView()
            int r0 = r0.getSystemUiVisibility()
            r0 = r0 | 4866(0x1302, float:6.819E-42)
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            r1.setSystemUiVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.AbstractC2552d.m12025a(android.app.Activity):void");
    }

    /* renamed from: a */
    public static Activity m12023a(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        r1 = r1.baseActivity;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m12024a(com.applovin.adview.AppLovinFullscreenActivity r4) {
        /*
            boolean r0 = com.applovin.impl.AbstractC2710p0.m13664f()
            if (r0 != 0) goto L7
            goto L5a
        L7:
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r4.getSystemService(r0)     // Catch: java.lang.Exception -> L5a
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: java.lang.Exception -> L5a
            java.util.List r0 = r0.getAppTasks()     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L5a
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Exception -> L5a
            if (r1 == 0) goto L1c
            goto L5a
        L1c:
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> L5a
        L20:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> L5a
            if (r1 == 0) goto L5a
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> L5a
            android.app.ActivityManager$AppTask r1 = (android.app.ActivityManager.AppTask) r1     // Catch: java.lang.Exception -> L5a
            android.app.ActivityManager$RecentTaskInfo r1 = r1.getTaskInfo()     // Catch: java.lang.Exception -> L5a
            android.content.ComponentName r2 = p000.AbstractC14277zt2.m36371c(r1)     // Catch: java.lang.Exception -> L5a
            java.lang.Class r3 = r4.getClass()     // Catch: java.lang.Exception -> L5a
            java.lang.String r3 = r3.getName()     // Catch: java.lang.Exception -> L5a
            if (r2 == 0) goto L20
            java.lang.String r2 = r2.getClassName()     // Catch: java.lang.Exception -> L5a
            boolean r2 = r2.equals(r3)     // Catch: java.lang.Exception -> L5a
            if (r2 == 0) goto L20
            android.content.ComponentName r1 = p000.AbstractC14277zt2.m36389u(r1)     // Catch: java.lang.Exception -> L5a
            if (r1 == 0) goto L20
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Exception -> L5a
            r0 = 0
            android.content.pm.ActivityInfo r4 = r4.getActivityInfo(r1, r0)     // Catch: java.lang.Exception -> L5a
            java.lang.String r4 = r4.taskAffinity     // Catch: java.lang.Exception -> L5a
            return r4
        L5a:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.AbstractC2552d.m12024a(com.applovin.adview.AppLovinFullscreenActivity):java.lang.String");
    }
}
