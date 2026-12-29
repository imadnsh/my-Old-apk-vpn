package com.ironsource.adqualitysdk.sdk.p016i;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ε */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4058 {

    /* renamed from: ﻐ */
    public ArrayList f31609;

    /* renamed from: ﻛ */
    public C4375 f31610;

    /* renamed from: ｋ */
    public final C4102 f31611;

    /* renamed from: ﾇ */
    public C4730 f31612;

    /* renamed from: ﾒ */
    public final HashMap f31613 = new HashMap();

    public C4058(C4102 c4102) {
        this.f31611 = c4102;
        new Handler(Looper.getMainLooper());
    }

    /* renamed from: ﾒ */
    public static ArrayList m20639(boolean z) {
        ArrayList arrayList = new ArrayList();
        if (!z) {
            arrayList.add(AbstractC4429.f32828.toLowerCase());
            return arrayList;
        }
        Iterator it = AbstractC4429.f32827.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()).toLowerCase());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0024, code lost:
    
        r0 = r3.f31613;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0026, code lost:
    
        if (r0 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002c, code lost:
    
        if (r0.isEmpty() == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002f, code lost:
    
        r0 = r0.keySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003b, code lost:
    
        if (r0.hasNext() == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        r1 = (java.lang.String) r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r4.contains(r1) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004a, code lost:
    
        r1 = m20642(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004e, code lost:
    
        if (r1 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0054, code lost:
    
        if (r1.f31879 != com.ironsource.adqualitysdk.sdk.p016i.EnumC4125.f31891) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0056, code lost:
    
        r4 = true;
     */
    /* renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean m20641(boolean r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.ArrayList r4 = m20639(r4)     // Catch: java.lang.Throwable -> L22
            java.util.Iterator r0 = r4.iterator()     // Catch: java.lang.Throwable -> L22
        L9:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L24
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L22
            com.ironsource.adqualitysdk.sdk.i.Һ r1 = r3.m20642(r1)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L58
            com.ironsource.adqualitysdk.sdk.i.ӌ r1 = r1.f31879     // Catch: java.lang.Throwable -> L22
            com.ironsource.adqualitysdk.sdk.i.ӌ r2 = com.ironsource.adqualitysdk.sdk.p016i.EnumC4125.f31891     // Catch: java.lang.Throwable -> L22
            if (r1 == r2) goto L9
            goto L58
        L22:
            r4 = move-exception
            goto L5b
        L24:
            java.util.HashMap r0 = r3.f31613     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L58
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L2f
            goto L58
        L2f:
            java.util.Set r0 = r0.keySet()     // Catch: java.lang.Throwable -> L22
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L22
        L37:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L58
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L22
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L22
            boolean r2 = r4.contains(r1)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L4a
            goto L37
        L4a:
            com.ironsource.adqualitysdk.sdk.i.Һ r1 = r3.m20642(r1)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L37
            com.ironsource.adqualitysdk.sdk.i.ӌ r1 = r1.f31879     // Catch: java.lang.Throwable -> L22
            com.ironsource.adqualitysdk.sdk.i.ӌ r2 = com.ironsource.adqualitysdk.sdk.p016i.EnumC4125.f31891     // Catch: java.lang.Throwable -> L22
            if (r1 != r2) goto L37
            r4 = 1
            goto L59
        L58:
            r4 = 0
        L59:
            monitor-exit(r3)
            return r4
        L5b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.C4058.m20641(boolean):boolean");
    }

    /* renamed from: ﾒ */
    public static void m20640(C4058 c4058, String str, C4123 c4123) {
        EnumC4125 enumC4125;
        EnumC4125 enumC41252;
        ArrayList arrayList;
        C4730 c4730 = c4058.f31612;
        if (c4730 != null && (enumC41252 = c4123.f31879) != EnumC4125.f31893 && enumC41252 != EnumC4125.f31892 && enumC41252 != EnumC4125.f31894 && !c4730.f34029) {
            String str2 = AbstractC3929.f31263;
            c4730.f34025 = SystemClock.elapsedRealtime();
            c4730.f34024 = AbstractC4875.m21099(c4730.f34032.f31615);
            if (c4730.f34023 && !c4730.f34021) {
                Handler handler = c4730.f34031;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                Handler handler2 = c4730.f34031;
                if (handler2 != null) {
                    handler2.postDelayed(new C4759(c4730), c4730.f34022);
                }
            }
            if (c4730.f34028) {
                HashMap hashMap = c4730.f34034.f31763.f31613;
                if (hashMap != null && !hashMap.isEmpty()) {
                    arrayList = new ArrayList(hashMap.values());
                } else {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        EnumC4125 enumC41253 = ((C4123) it.next()).f31879;
                        if (enumC41253 == EnumC4125.f31893 || enumC41253 == EnumC4125.f31892 || enumC41253 == EnumC4125.f31894) {
                            break;
                        }
                    } else {
                        c4730.m21001(false);
                        break;
                    }
                }
            }
        }
        if (c4058.f31610 == null || !c4058.f31609.contains(str)) {
            return;
        }
        Iterator it2 = c4058.f31609.iterator();
        while (it2.hasNext()) {
            C4123 m20642 = c4058.m20642((String) it2.next());
            if (m20642 == null || m20642.f31879 != EnumC4125.f31891) {
                Iterator it3 = c4058.f31609.iterator();
                while (it3.hasNext()) {
                    C4123 m206422 = c4058.m20642((String) it3.next());
                    if (m206422 != null && ((enumC4125 = m206422.f31879) == EnumC4125.f31889 || enumC4125 == EnumC4125.f31890)) {
                        C4375 c4375 = c4058.f31610;
                        c4375.f32657 = true;
                        Iterator it4 = new ArrayList(c4375.f32659).iterator();
                        while (it4.hasNext()) {
                            C4376 c4376 = (C4376) it4.next();
                            if (!c4376.f32661) {
                                c4376.f32661 = true;
                                C4058 c40582 = c4375.f32660;
                                String str3 = c4376.f32664;
                                EnumC4132 enumC4132 = EnumC4132.f31902;
                                c40582.getClass();
                                AbstractC3865n.m20532(new C4121(c40582, str3, enumC4132));
                            }
                        }
                        return;
                    }
                }
                return;
            }
        }
        C4375 c43752 = c4058.f31610;
        c43752.f32658 = true;
        c43752.f32657 = false;
        ArrayList arrayList2 = new ArrayList(c43752.f32659);
        c43752.f32659.clear();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            C4376 c43762 = (C4376) it5.next();
            C4058 c40583 = c43752.f32660;
            String str4 = c43762.f32664;
            long j = currentTimeMillis - c43762.f32662;
            C4123 m206423 = c40583.m20642(str4);
            if (m206423 != null) {
                m206423.f31873 = j;
            }
            AbstractC3865n.m20536(c43762.f32663.f31871);
        }
    }

    /* renamed from: ﾒ */
    public final JSONObject m20643() {
        ArrayList arrayList;
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        HashMap hashMap = this.f31613;
        if (hashMap != null && !hashMap.isEmpty()) {
            arrayList = new ArrayList(hashMap.values());
        } else {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C4123 c4123 = (C4123) it.next();
            String str = c4123.f31886;
            JSONObject jsonObjectInit2 = IronSourceNetworkBridge.jsonObjectInit();
            try {
                jsonObjectInit2.put(AbstractC4760.f34118, c4123.f31884);
                if (c4123.f31877) {
                    jsonObjectInit2.put(StringFog.decrypt("kAFuHrlF\n", "82ANdtwh7os=\n"), true);
                }
                jsonObjectInit2.put(StringFog.decrypt("BkdaLSD9\n", "dTM7WVWOeeY=\n"), c4123.f31879.name());
                if (c4123.f31878 != EnumC4132.f31909) {
                    jsonObjectInit2.put(StringFog.decrypt("1Wf4bYQ=\n", "sBWKAva8/rs=\n"), c4123.f31879 == EnumC4125.f31889 ? c4123.f31878.name() : null);
                    EnumC4132 enumC4132 = c4123.f31878;
                    if (enumC4132 == EnumC4132.f31907 || enumC4132 == EnumC4132.f31908) {
                        jsonObjectInit2.put(AbstractC4760.f34117, c4123.f31883);
                        if (c4123.f31878 == EnumC4132.f31908) {
                            jsonObjectInit2.put(StringFog.decrypt("Hd0nwtpjYW4=\n", "b7hWtqoVBBw=\n"), c4123.f31880);
                        }
                    }
                }
                if (c4123.f31875 > 0 && !c4123.f31877) {
                    jsonObjectInit2.put(StringFog.decrypt("qb8=\n", "z8tw7sHgH78=\n"), c4123.f31875 - c4123.f31876);
                }
                if (c4123.f31874 > 0) {
                    jsonObjectInit2.put(StringFog.decrypt("KyY=\n", "QlLEgy2BJHM=\n"), c4123.f31874 - c4123.f31875);
                }
                if (c4123.f31873 >= 0) {
                    jsonObjectInit2.put(StringFog.decrypt("f/uY\n", "DIzsSDBz8VY=\n"), c4123.f31873);
                }
            } catch (JSONException unused) {
            }
            jsonObjectInit.put(str, jsonObjectInit2);
        }
        return jsonObjectInit;
    }

    /* renamed from: ﾒ */
    public final C4123 m20642(String str) {
        HashMap hashMap = this.f31613;
        if (hashMap != null) {
            return (C4123) hashMap.get(str);
        }
        return null;
    }
}
