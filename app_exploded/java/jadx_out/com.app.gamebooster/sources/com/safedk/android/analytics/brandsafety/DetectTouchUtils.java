package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.SafeDK;
import com.safedk.android.utils.C5666h;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.C5673o;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class DetectTouchUtils {

    /* renamed from: a */
    private static final String f38860a = "DetectTouchUtils";

    /* renamed from: b */
    private static final HashMap<String, C5636w> f38861b = new HashMap<>();

    /* renamed from: c */
    private static final HashMap<String, C5636w> f38862c = new HashMap<>();

    /* renamed from: d */
    private static ExecutorService f38863d = null;

    /* renamed from: a */
    public static void m25467a() {
        f38863d = Executors.newSingleThreadExecutor();
    }

    /* renamed from: a */
    public static C5636w m25465a(String str) {
        Logger.m26788d(f38860a, "getLastTouchEvent is latestTouchEventBySdkMap contains ", str, "? ", Boolean.valueOf(f38861b.containsKey(str)), ", map = ", f38861b);
        if (f38861b.containsKey(str) && f38861b.get(str) != null) {
            Logger.m26788d(f38860a, "getLastTouchEvent returns ", f38861b.get(str));
            return f38861b.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public static C5636w m25466a(String str, String str2) {
        return f38862c.get(str + "_" + str2);
    }

    public static void activityOnTouch(Activity activityObj, String sdkPackageName, MotionEvent me) {
        try {
            if (me.getAction() != 0) {
                return;
            }
            Logger.m26788d(f38860a, "activity on touch started, sdk: ", sdkPackageName, ", activity: ", activityObj, ", motion event: ", me, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            if ((0 != me.getEventTime()) && me.getActionMasked() != 2) {
                m25468a(activityObj != null ? BrandSafetyUtils.m25366a((Object) activityObj) : null, sdkPackageName, null);
            }
        } catch (Throwable th) {
            Logger.m26788d(f38860a, "error in activity on touch", th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0167 A[Catch: Throwable -> 0x0170, TryCatch #0 {Throwable -> 0x0170, blocks: (B:3:0x0003, B:7:0x000a, B:9:0x0031, B:11:0x0035, B:13:0x003f, B:15:0x0045, B:19:0x0167, B:20:0x016c, B:23:0x0068, B:24:0x0077, B:26:0x007b, B:27:0x0090, B:29:0x0094, B:30:0x00a9, B:32:0x00b1, B:34:0x00b7, B:36:0x00bf, B:38:0x00f1, B:40:0x011c, B:41:0x0123, B:43:0x00cf, B:45:0x00d7, B:47:0x00dd, B:49:0x013e, B:51:0x0158, B:52:0x015f), top: B:2:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void viewOnTouch(java.lang.String r11, android.view.View r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.DetectTouchUtils.viewOnTouch(java.lang.String, android.view.View, android.view.MotionEvent):void");
    }

    /* renamed from: a */
    public static void m25468a(final String str, final String str2, final String str3) {
        if (C5672n.m26997c() && f38863d != null) {
            f38863d.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.DetectTouchUtils.1
                @Override // java.lang.Runnable
                public void run() {
                    DetectTouchUtils.m25470c(str, str2, str3);
                }
            });
        } else {
            m25470c(str, str2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m25470c(String str, String str2, String str3) {
        C5636w c5636w = new C5636w(Long.valueOf(SystemClock.elapsedRealtime()), Long.valueOf(System.currentTimeMillis()), str, str3);
        f38861b.put(str2, c5636w);
        Logger.m26788d(f38860a, "Set latest touch event, setting sdk: ", str2, ", details: ", c5636w, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
        if (str != null) {
            String str4 = str2 + "_" + str;
            f38862c.put(str4, c5636w);
            Logger.m26788d(f38860a, "Set latest touch event, setting key: ", str4, ", details: ", c5636w);
            if (C5666h.f41176o.equals(str2)) {
                BannerFinder.m25265a(c5636w);
            }
        }
    }

    public static void viewChangedByExternalLib(ViewGroup viewGroup, View view) {
        try {
            Logger.m26788d(f38860a, "view on view group add view, started, viewGroup = ", viewGroup, ", view = ", view.getClass().getCanonicalName());
            Activity m27028a = C5673o.m27028a(viewGroup);
            if (m27028a != null) {
                Logger.m26788d(f38860a, "view on view group add view, started, activity = ", m27028a);
                if (BrandSafetyUtils.m25415d(m27028a.getClass()) && view.getClass().getCanonicalName().toLowerCase().contains("com.braze.ui.inappmessage")) {
                    if (SafeDK.getInstance() != null && SafeDK.getInstance().m25152z() != null) {
                        String m25365a = BrandSafetyUtils.m25365a((Class) m27028a.getClass());
                        Logger.m26788d(f38860a, "view on view group add view, activity = ", m27028a, " is an ad inter activity and the newly added view is of an external lib. requestNoSampling will be invoked for sdk ", m25365a);
                        SafeDK.getInstance().m25152z().m25593a(m25365a, (String) null, false);
                    }
                } else {
                    Logger.m26788d(f38860a, "view on view group add view, activity = ", m27028a, " is not an ad inter activity, skipping");
                }
            }
        } catch (Throwable th) {
            Logger.m26788d(f38860a, "error in on view group add view", th);
        }
    }
}
