package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.TrafficStats;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｺ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC4875 {

    /* renamed from: く */
    public static volatile long f34421;

    /* renamed from: っ */
    public static volatile JSONObject f34422;

    /* renamed from: へ */
    public static JSONObject f34423;

    /* renamed from: ﾒ */
    public static final String f34450 = StringFog.decrypt("L8IAlDaZW4wCywU=\n", "a6d2/VX8Dvg=\n");

    /* renamed from: ﾇ */
    public static final String f34449 = StringFog.decrypt("C+zkxA==\n", "ZZuXtFtQMXU=\n");

    /* renamed from: ｋ */
    public static final String f34448 = StringFog.decrypt("SQXgeg==\n", "J3KSAlmMZmc=\n");

    /* renamed from: ﻛ */
    public static final String f34447 = StringFog.decrypt("J35yLw==\n", "ShMTWTiV8ts=\n");

    /* renamed from: ﻐ */
    public static final String f34446 = StringFog.decrypt("HMb/1g==\n", "cauLviVym+8=\n");

    /* renamed from: ﻏ */
    public static final String f34445 = StringFog.decrypt("Ee2iWw==\n", "fIDOLOE/4Qk=\n");

    /* renamed from: ﺙ */
    public static final String f34444 = StringFog.decrypt("G8gwTA==\n", "dqVEOLwiOs8=\n");

    /* renamed from: ﱡ */
    public static final String f34443 = StringFog.decrypt("sQ==\n", "xuHnBf8EqmQ=\n");

    /* renamed from: ﱟ */
    public static final String f34442 = StringFog.decrypt("2A==\n", "sBmIzmfUklY=\n");

    /* renamed from: ﮐ */
    public static final String f34441 = StringFog.decrypt("h/6m5A==\n", "9JfcgTMiIy0=\n");

    /* renamed from: ﮌ */
    public static final String f34440 = StringFog.decrypt("vgbJ7w==\n", "yWC6mwdS/x0=\n");

    /* renamed from: ﮉ */
    public static final String f34439 = StringFog.decrypt("hYTn7Q==\n", "8uKVnj0va60=\n");

    /* renamed from: ﭸ */
    public static final String f34438 = StringFog.decrypt("dROteA==\n", "AnXeCJiTgNQ=\n");

    /* renamed from: ﭴ */
    public static final String f34437 = StringFog.decrypt("LElL0A==\n", "Wy8/ow7GfxI=\n");

    /* renamed from: ﭖ */
    public static final String f34436 = StringFog.decrypt("M6rImQ==\n", "Xsi77TjzKm0=\n");

    /* renamed from: ףּ */
    public static final String f34435 = StringFog.decrypt("yQgHH2U=\n", "pGpzbwxH1dA=\n");

    /* renamed from: סּ */
    public static final String f34434 = StringFog.decrypt("sgODsQ==\n", "32H3wcwwDf4=\n");

    /* renamed from: טּ */
    public static final String f34433 = StringFog.decrypt("bZGhboc=\n", "APPSHu7/89k=\n");

    /* renamed from: ﬤ */
    public static final String f34432 = StringFog.decrypt("FGN02w==\n", "eQEHq1Vyk+w=\n");

    /* renamed from: 爫 */
    public static final String f34431 = StringFog.decrypt("K+Pphg==\n", "RoGH6abepKI=\n");

    /* renamed from: 乁 */
    public static final String f34430 = StringFog.decrypt("ueQsfQ==\n", "1IZDE1sC4NU=\n");

    /* renamed from: 丫 */
    public static final String f34429 = StringFog.decrypt("o3olOw==\n", "zhhGWFlQ94w=\n");

    /* renamed from: ヶ */
    public static final String f34428 = StringFog.decrypt("Wxw9GQ==\n", "Nn5OdkDEqJM=\n");

    /* renamed from: ヮ */
    public static final String f34427 = StringFog.decrypt("O4qmzQ==\n", "VujVo5taers=\n");

    /* renamed from: リ */
    public static final String f34426 = StringFog.decrypt("bFpyyg==\n", "Di4Cphp25oU=\n");

    /* renamed from: ト */
    public static final String f34425 = StringFog.decrypt("IOewTg==\n", "QpPcOJnR/U0=\n");

    /* renamed from: ゥ */
    public static JSONObject f34424 = null;

    /* renamed from: ｋ */
    public static synchronized void m21096(Context context) {
        DisplayMetrics displayMetrics;
        WindowMetrics currentWindowMetrics;
        Rect bounds;
        synchronized (AbstractC4875.class) {
            if (context != null) {
                try {
                    WindowManager windowManager = (WindowManager) context.getSystemService(StringFog.decrypt("ghoIgapg\n", "9XNm5cUX+yM=\n"));
                    if (windowManager != null && Build.VERSION.SDK_INT >= 30) {
                        try {
                            currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                            bounds = currentWindowMetrics.getBounds();
                            if (bounds != null) {
                                m21101(bounds.height(), bounds.width());
                                return;
                            }
                        } catch (Throwable th) {
                            String str = f34450;
                            AbstractC4050.m20627(str, str, StringFog.decrypt("mjaU9zZZ27f/I4PsMBDcvv8zj/YgFsWUujCU8ScKkr+tK4u4MxDcvbAzq/kqHter\n", "30TmmER5stk=\n"), th, null, false);
                        }
                    }
                    Resources resources = context.getResources();
                    if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                        m21101(displayMetrics.heightPixels, displayMetrics.widthPixels);
                    }
                } finally {
                    String str2 = f34450;
                    AbstractC4050.m20627(str2, str2, StringFog.decrypt("oZqoO+S2b4LEj78g4v9oi8Sssyfm+meVqY2uJv/1dcyCmrU5tvVpgpCNoiA=\n", "5OjaVJaWBuw=\n"), th, null, false);
                }
            }
        }
    }

    /* renamed from: ﾇ */
    public static void m21098(JSONObject jSONObject) {
        try {
            long totalRxBytes = TrafficStats.getTotalRxBytes();
            long currentTimeMillis = System.currentTimeMillis();
            long currentTimeMillis2 = System.currentTimeMillis();
            if (totalRxBytes != -1) {
                long totalRxBytes2 = TrafficStats.getTotalRxBytes();
                jSONObject.put(f34449, Math.round((1000.0f / (currentTimeMillis2 - currentTimeMillis)) * (totalRxBytes2 - totalRxBytes)));
                jSONObject.put(f34448, totalRxBytes2);
            }
        } catch (Throwable th) {
            String str = f34450;
            AbstractC4050.m20627(str, str, StringFog.decrypt("wzgCU3phS0ryPhlSb2FPX/NqEVJsYUJK8j0fTmNhWVznLRU=\n", "hkpwPAhBLC8=\n"), th, null, false);
        }
    }

    /* renamed from: ﾒ */
    public static synchronized JSONObject m21100() {
        JSONObject jSONObject;
        synchronized (AbstractC4875.class) {
            if (f34424 == null) {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
                f34424 = jsonObjectInit;
                try {
                    jsonObjectInit.put(f34443, -1);
                    f34424.put(f34442, -1);
                } catch (JSONException unused) {
                }
            }
            jSONObject = f34424;
        }
        return jSONObject;
    }

    /* renamed from: ﾒ */
    public static synchronized void m21102(Activity activity) {
        synchronized (AbstractC4875.class) {
            if (activity != null) {
                m21096(activity.getApplicationContext());
            }
        }
    }

    /* renamed from: ﾒ */
    public static void m21101(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        try {
            JSONObject m21100 = m21100();
            m21100.put(f34443, i2);
            m21100.put(f34442, i);
        } catch (Throwable th) {
            String str = f34450;
            AbstractC4050.m20627(str, str, StringFog.decrypt("ht9p5V4MYfa32XLkSwxh8LHIfuQMX3vppg==\n", "w60biiwsEpM=\n"), th, null, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if ((android.os.SystemClock.elapsedRealtime() - com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34421) >= (r2 == null ? 0 : java.lang.Math.max(0, r2.optInt(r0.f33596, 0)))) goto L14;
     */
    /* renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject m21097(android.content.Context r6) {
        /*
            org.json.JSONObject r0 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34422
            r1 = 0
            if (r0 != 0) goto L6
            goto L2a
        L6:
            com.ironsource.adqualitysdk.sdk.i.ἴ r0 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4622.m20895()
            com.ironsource.adqualitysdk.sdk.i.ἵ r0 = (com.ironsource.adqualitysdk.sdk.p016i.C4623) r0
            monitor-enter(r0)
            org.json.JSONObject r2 = r0.f32993     // Catch: java.lang.Throwable -> L7d
            monitor-exit(r0)
            if (r2 != 0) goto L14
            r0 = r1
            goto L1e
        L14:
            java.lang.String r0 = r0.f33596
            int r0 = r2.optInt(r0, r1)
            int r0 = java.lang.Math.max(r1, r0)
        L1e:
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r4 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34421
            long r2 = r2 - r4
            long r4 = (long) r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L76
        L2a:
            java.lang.String r0 = "r21K5Q==\n"
            java.lang.String r2 = "2AQsjLTi/z4=\n"
            java.lang.String r0 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt(r0, r2)
            java.lang.Object r6 = r6.getSystemService(r0)
            android.net.wifi.WifiManager r6 = (android.net.wifi.WifiManager) r6
            android.net.wifi.WifiInfo r6 = r6.getConnectionInfo()
            org.json.JSONObject r0 = com.safedk.android.internal.partials.IronSourceNetworkBridge.jsonObjectInit()
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34437
            long r3 = java.lang.System.currentTimeMillis()
            r0.put(r2, r3)
            if (r6 == 0) goto L6e
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34440
            android.net.wifi.SupplicantState r3 = r6.getSupplicantState()
            r0.put(r2, r3)
            android.net.wifi.SupplicantState r2 = r6.getSupplicantState()
            android.net.wifi.SupplicantState r3 = android.net.wifi.SupplicantState.COMPLETED
            if (r2 != r3) goto L6e
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34439
            int r3 = r6.getRssi()
            r0.put(r2, r3)
            java.lang.String r2 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34438
            int r6 = r6.getLinkSpeed()
            r0.put(r2, r6)
        L6e:
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34422 = r0
            long r2 = android.os.SystemClock.elapsedRealtime()
            com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34421 = r2
        L76:
            org.json.JSONObject r6 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.f34422
            org.json.JSONObject r6 = com.ironsource.adqualitysdk.sdk.p016i.AbstractC4666.m20963(r6, r1)
            return r6
        L7d:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.AbstractC4875.m21097(android.content.Context):org.json.JSONObject");
    }

    /* renamed from: ﾒ */
    public static void m21103(Context context, JSONObject jSONObject) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(StringFog.decrypt("/NnqDxgalJI=\n", "nbqeZm5z4Os=\n"));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            jSONObject.put(f34447, memoryInfo.availMem / 1048576);
            jSONObject.put(f34446, memoryInfo.threshold / 1048576);
            boolean z = memoryInfo.lowMemory;
            if (z) {
                jSONObject.put(f34445, z);
            }
            jSONObject.put(f34444, memoryInfo.totalMem / 1048576);
        } catch (Throwable th) {
            AbstractC4050.m20618(f34450, StringFog.decrypt("zhmXD2wNsqz/H4wOeQ24rOYElxk+WKao7A7fQA==\n", "i2vlYB4t1ck=\n") + th.getLocalizedMessage());
        }
    }

    /* renamed from: ﾒ */
    public static int m21099(Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService(StringFog.decrypt("/NnqDxgalJI=\n", "nbqeZm5z4Os=\n"));
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            return (int) (memoryInfo.availMem / 1048576);
        } catch (Throwable th) {
            AbstractC4050.m20618(f34450, StringFog.decrypt("e6IaLXzJvGxKpAEsacm6f1+5BCNshb4pU7UFLXyQ4Sk=\n", "PtBoQg7p2wk=\n") + th.getLocalizedMessage());
            return 0;
        }
    }

    /* renamed from: ﾒ */
    public static void m21104(JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (AbstractC4875.class) {
            jSONObject2 = f34423;
        }
        AbstractC4666.m20965(jSONObject, AbstractC4666.m20963(jSONObject2, false), false);
    }
}
