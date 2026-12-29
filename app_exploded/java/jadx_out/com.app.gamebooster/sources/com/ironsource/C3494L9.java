package com.ironsource;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.mediationsdk.C5176p;
import com.unity3d.mediation.adapters.levelplay.LevelPlayBaseAdapter;

/* renamed from: com.ironsource.L9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
class C3494L9 {

    /* renamed from: a */
    private static final String f28883a = "IntegrationHelper";

    /* renamed from: b */
    private static final String f28884b = "getNetworkSDKVersion";

    /* renamed from: c */
    private static final String f28885c = "getAdapterSDKVersion";

    /* renamed from: d */
    private static final String f28886d = "getAdapterVersion";

    /* renamed from: e */
    private static final String f28887e = "getVersion";

    /* renamed from: com.ironsource.L9$a */
    public class a extends Thread {

        /* renamed from: a */
        final /* synthetic */ Context f28888a;

        public a(Context context) {
            this.f28888a = context;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                Log.w(C3494L9.f28883a, "--------------- Google Play Services --------------");
                if (!this.f28888a.getPackageManager().getApplicationInfo(this.f28888a.getPackageName(), 128).metaData.containsKey("com.google.android.gms.version")) {
                    Log.e(C3494L9.f28883a, "Google Play Services - MISSING");
                    return;
                }
                Log.i(C3494L9.f28883a, "Google Play Services - VERIFIED");
                String mo22416b = C5176p.m22887g().mo22416b(this.f28888a);
                if (TextUtils.isEmpty(mo22416b)) {
                    return;
                }
                Log.i(C3494L9.f28883a, "GAID is: " + mo22416b + " (use this for test devices)");
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                Log.e(C3494L9.f28883a, "Google Play Services - MISSING");
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:7|(9:37|(1:(1:(1:14)(1:32))(1:33))(1:34)|15|16|17|18|19|20|21)|10|(0)(0)|15|16|17|18|19|20|21) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        r0 = r0.getConstructor(null).newInstance(null);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a A[Catch: Exception -> 0x002b, TryCatch #0 {Exception -> 0x002b, blocks: (B:3:0x0007, B:14:0x0049, B:15:0x006f, B:20:0x00b0, B:30:0x00b7, B:27:0x00c4, B:32:0x005e, B:33:0x0064, B:34:0x006a, B:35:0x0021, B:38:0x002e, B:41:0x0038, B:17:0x008c, B:19:0x0090, B:25:0x00a8), top: B:2:0x0007, inners: #1, #2 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m18949a(android.content.Context r8, java.lang.String r9) {
        /*
            java.lang.String r8 = "IntegrationHelper"
            java.lang.String r0 = "com.ironsource.adapters."
            java.lang.String r1 = "--------------- "
            r2 = 0
            java.lang.String r3 = com.ironsource.environment.StringUtils.toLowerCase(r9)     // Catch: java.lang.Exception -> L2b
            int r4 = r3.hashCode()     // Catch: java.lang.Exception -> L2b
            r5 = -805296079(0xffffffffd0002831, float:-8.6004705E9)
            r6 = 2
            r7 = 1
            if (r4 == r5) goto L38
            r5 = 92668925(0x58603fd, float:1.2602765E-35)
            if (r4 == r5) goto L2e
            r5 = 497130182(0x1da19ac6, float:4.2776377E-21)
            if (r4 == r5) goto L21
            goto L42
        L21:
            java.lang.String r4 = "facebook"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L2b
            if (r3 == 0) goto L42
            r3 = r2
            goto L43
        L2b:
            r0 = move-exception
            goto Ld1
        L2e:
            java.lang.String r4 = "admob"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L2b
            if (r3 == 0) goto L42
            r3 = r7
            goto L43
        L38:
            java.lang.String r4 = "vungle"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L2b
            if (r3 == 0) goto L42
            r3 = r6
            goto L43
        L42:
            r3 = -1
        L43:
            if (r3 == 0) goto L6a
            if (r3 == r7) goto L64
            if (r3 == r6) goto L5e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2b
            r3.<init>(r1)     // Catch: java.lang.Exception -> L2b
            r3.append(r9)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = " --------------"
            r3.append(r1)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L2b
            android.util.Log.i(r8, r1)     // Catch: java.lang.Exception -> L2b
            goto L6f
        L5e:
            java.lang.String r1 = "--------------- Liftoff Monetization --------------"
            android.util.Log.i(r8, r1)     // Catch: java.lang.Exception -> L2b
            goto L6f
        L64:
            java.lang.String r1 = "--------------- Google (AdMob and Ad Manager) --------------"
            android.util.Log.i(r8, r1)     // Catch: java.lang.Exception -> L2b
            goto L6f
        L6a:
            java.lang.String r1 = "--------------- Meta --------------"
            android.util.Log.i(r8, r1)     // Catch: java.lang.Exception -> L2b
        L6f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2b
            r1.<init>(r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = com.ironsource.environment.StringUtils.toLowerCase(r9)     // Catch: java.lang.Exception -> L2b
            r1.append(r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = "."
            r1.append(r0)     // Catch: java.lang.Exception -> L2b
            r1.append(r9)     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = "Adapter"
            r1.append(r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L2b
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch: java.lang.Exception -> La3 java.lang.ClassNotFoundException -> La5
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            java.lang.Class[] r1 = new java.lang.Class[]{r1}     // Catch: java.lang.Exception -> La3 java.lang.ClassNotFoundException -> La5 java.lang.NoSuchMethodException -> La7
            java.lang.reflect.Constructor r1 = r0.getDeclaredConstructor(r1)     // Catch: java.lang.Exception -> La3 java.lang.ClassNotFoundException -> La5 java.lang.NoSuchMethodException -> La7
            java.lang.Object[] r3 = new java.lang.Object[]{r9}     // Catch: java.lang.Exception -> La3 java.lang.ClassNotFoundException -> La5 java.lang.NoSuchMethodException -> La7
            java.lang.Object r0 = r1.newInstance(r3)     // Catch: java.lang.Exception -> La3 java.lang.ClassNotFoundException -> La5 java.lang.NoSuchMethodException -> La7
            goto Lb0
        La3:
            r0 = move-exception
            goto Lb7
        La5:
            r0 = move-exception
            goto Lc4
        La7:
            r1 = 0
            java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch: java.lang.Exception -> La3 java.lang.ClassNotFoundException -> La5
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.Exception -> La3 java.lang.ClassNotFoundException -> La5
        Lb0:
            m18951b(r0)     // Catch: java.lang.Exception -> L2b
            m18948a(r0)     // Catch: java.lang.Exception -> L2b
            return r7
        Lb7:
            com.ironsource.C4 r1 = com.ironsource.C3327C4.m17884d()     // Catch: java.lang.Exception -> L2b
            r1.m17887a(r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = "Failed to instantiate adapter"
            android.util.Log.e(r8, r0)     // Catch: java.lang.Exception -> L2b
            return r2
        Lc4:
            com.ironsource.C4 r1 = com.ironsource.C3327C4.m17884d()     // Catch: java.lang.Exception -> L2b
            r1.m17887a(r0)     // Catch: java.lang.Exception -> L2b
            java.lang.String r0 = "Adapter - MISSING"
            android.util.Log.e(r8, r0)     // Catch: java.lang.Exception -> L2b
            return r2
        Ld1:
            com.ironsource.C4 r1 = com.ironsource.C3327C4.m17884d()
            r1.m17887a(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "isAdapterValid "
            r1.<init>(r3)
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            android.util.Log.e(r8, r9, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3494L9.m18949a(android.content.Context, java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0096, code lost:
    
        if (r3.equals("facebook") == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0044, code lost:
    
        if (r3.equals("facebook") == false) goto L9;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m18950b(android.content.Context r13) {
        /*
            java.lang.String r0 = "Verifying Integration:"
            java.lang.String r1 = "IntegrationHelper"
            android.util.Log.i(r1, r0)
            m18952c(r13)
            java.util.List r0 = com.ironsource.C3476K9.m18853a()
            java.util.Iterator r0 = r0.iterator()
        L12:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Ld8
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r3 = m18949a(r13, r2)
            r4 = 2
            java.lang.String r5 = "facebook"
            r6 = 1
            java.lang.String r7 = "admob"
            r8 = 0
            java.lang.String r9 = "vungle"
            r10 = -1
            java.lang.String r11 = ">>>> "
            if (r3 == 0) goto L82
            java.lang.String r3 = com.ironsource.environment.StringUtils.toLowerCase(r2)
            r3.getClass()
            int r12 = r3.hashCode()
            switch(r12) {
                case -805296079: goto L50;
                case 92668925: goto L47;
                case 497130182: goto L40;
                default: goto L3e;
            }
        L3e:
            r4 = r10
            goto L58
        L40:
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L58
            goto L3e
        L47:
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto L4e
            goto L3e
        L4e:
            r4 = r6
            goto L58
        L50:
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L57
            goto L3e
        L57:
            r4 = r8
        L58:
            switch(r4) {
                case 0: goto L7c;
                case 1: goto L76;
                case 2: goto L70;
                default: goto L5b;
            }
        L5b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            r3.append(r2)
            java.lang.String r2 = " - VERIFIED"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            android.util.Log.i(r1, r2)
            goto L12
        L70:
            java.lang.String r2 = ">>>> Meta - VERIFIED"
            android.util.Log.i(r1, r2)
            goto L12
        L76:
            java.lang.String r2 = ">>>> Google (AdMob and Ad Manager) - VERIFIED"
            android.util.Log.i(r1, r2)
            goto L12
        L7c:
            java.lang.String r2 = ">>>> Liftoff Monetization - VERIFIED"
            android.util.Log.i(r1, r2)
            goto L12
        L82:
            java.lang.String r3 = com.ironsource.environment.StringUtils.toLowerCase(r2)
            r3.getClass()
            int r12 = r3.hashCode()
            switch(r12) {
                case -805296079: goto La2;
                case 92668925: goto L99;
                case 497130182: goto L92;
                default: goto L90;
            }
        L90:
            r4 = r10
            goto Laa
        L92:
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto Laa
            goto L90
        L99:
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto La0
            goto L90
        La0:
            r4 = r6
            goto Laa
        La2:
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto La9
            goto L90
        La9:
            r4 = r8
        Laa:
            switch(r4) {
                case 0: goto Ld1;
                case 1: goto Lca;
                case 2: goto Lc3;
                default: goto Lad;
            }
        Lad:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r11)
            r3.append(r2)
            java.lang.String r2 = " - NOT VERIFIED"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            android.util.Log.e(r1, r2)
            goto L12
        Lc3:
            java.lang.String r2 = ">>>> Meta - NOT VERIFIED"
            android.util.Log.i(r1, r2)
            goto L12
        Lca:
            java.lang.String r2 = ">>>> Google (AdMob and Ad Manager) - NOT VERIFIED"
            android.util.Log.i(r1, r2)
            goto L12
        Ld1:
            java.lang.String r2 = ">>>> Liftoff Monetization - NOT VERIFIED"
            android.util.Log.i(r1, r2)
            goto L12
        Ld8:
            m18947a(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3494L9.m18950b(android.content.Context):void");
    }

    /* renamed from: c */
    private static void m18952c(Context context) {
        Log.i(f28883a, "*** Permissions ***");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager.checkPermission("android.permission.INTERNET", context.getPackageName()) == 0) {
            Log.i(f28883a, "android.permission.INTERNET - VERIFIED");
        } else {
            Log.e(f28883a, "android.permission.INTERNET - MISSING");
        }
        if (packageManager.checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0) {
            Log.i(f28883a, "android.permission.ACCESS_NETWORK_STATE - VERIFIED");
        } else {
            Log.e(f28883a, "android.permission.ACCESS_NETWORK_STATE - MISSING");
        }
    }

    /* renamed from: b */
    private static void m18951b(Object obj) {
        String str;
        try {
            Class<?> cls = obj.getClass();
            if (obj instanceof LevelPlayBaseAdapter) {
                str = f28884b;
            } else {
                str = f28885c;
            }
            Log.i(f28883a, "SDK Version - " + ((String) cls.getMethod(str, null).invoke(obj, null)));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            Log.w(f28883a, "Unable to get SDK version");
        }
    }

    /* renamed from: a */
    private static void m18947a(Context context) {
        new a(context).start();
    }

    /* renamed from: a */
    private static void m18948a(Object obj) {
        try {
            Log.i(f28883a, "Adapter Version - " + ((String) obj.getClass().getMethod(obj instanceof LevelPlayBaseAdapter ? f28886d : "getVersion", null).invoke(obj, null)));
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            Log.w(f28883a, "Unable to get adapter version");
        }
    }
}
