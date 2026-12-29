package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitError;
import com.ironsource.adqualitysdk.sdk.ISAdQualityInitListener;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ւ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4145 {

    /* renamed from: ﭴ */
    public final C4662 f31923;

    /* renamed from: ﭸ */
    public final C4446 f31924;

    /* renamed from: ﮉ */
    public final C4072 f31925;

    /* renamed from: ﮌ */
    public final String f31926;

    /* renamed from: ﮐ */
    public volatile C4058 f31927;

    /* renamed from: ﭖ */
    public static final String f31922 = StringFog.decrypt("2AQr7m+jwaXpJiTua6fQuA==\n", "m2tFgArAtco=\n");

    /* renamed from: ףּ */
    public static final String f31921 = StringFog.decrypt("FD1Tn6DOPg==\n", "UXMS3eyLel8=\n");

    /* renamed from: ﾒ */
    public final AtomicBoolean f31936 = new AtomicBoolean(false);

    /* renamed from: ﾇ */
    public boolean f31935 = false;

    /* renamed from: ｋ */
    public volatile ArrayList f31934 = new ArrayList();

    /* renamed from: ﻛ */
    public final ArrayList f31933 = new ArrayList();

    /* renamed from: ﻐ */
    public final HashMap f31932 = new HashMap();

    /* renamed from: ﻏ */
    public final HashMap f31931 = new HashMap();

    /* renamed from: ﺙ */
    public final C4156 f31930 = new C4156();

    /* renamed from: ﱡ */
    public C4431 f31929 = C4431.m20772();

    /* renamed from: ﱟ */
    public HashMap f31928 = new HashMap();

    static {
        StringFog.decrypt("UkcXjoCzwco=\n", "Fg5Ez8L/hI4=\n");
    }

    public C4145(C4446 c4446, C4490 c4490, String str, C4058 c4058, C4072 c4072) {
        this.f31924 = c4446;
        C4662 c4662 = new C4662(AbstractC3865n.f30857, c4490);
        this.f31923 = c4662;
        AbstractC4831.f34334 = new WeakReference(c4662);
        c4662.f33707.add(new C4252(this));
        this.f31926 = str;
        this.f31927 = c4058;
        this.f31925 = c4072;
    }

    /* renamed from: ﻛ */
    public static ArrayList m20664(C4145 c4145) {
        ArrayList arrayList;
        synchronized (c4145) {
            arrayList = c4145.f31933;
        }
        return arrayList;
    }

    /* renamed from: ｋ */
    public static HashMap m20665(C4145 c4145) {
        HashMap hashMap;
        synchronized (c4145) {
            hashMap = c4145.f31932;
        }
        return hashMap;
    }

    /* renamed from: ﾇ */
    public static void m20666(C4145 c4145) {
        synchronized (c4145) {
            try {
                C3880s.m20564();
                C4058 c4058 = c4145.f31927;
                if (c4058 == null) {
                    return;
                }
                if (c4058.m20641(c4145.m20671())) {
                    ((C4072) c4145.m20676()).adQualitySdkInitSuccess();
                } else {
                    ((C4072) c4145.m20676()).adQualitySdkInitFailed(ISAdQualityInitError.CONNECTOR_LOAD_TIMEOUT, StringFog.decrypt("MaL5qIDp0sUcuba5nKfLxQ2o+aeA5tjFG+2qvozk2dMMq6yng/4=\n", "f83Zy++HvKA=\n"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾒ */
    public static HashMap m20667(C4145 c4145) {
        HashMap hashMap;
        synchronized (c4145) {
            hashMap = c4145.f31931;
        }
        return hashMap;
    }

    /* renamed from: ﺙ */
    public final synchronized void m20670() {
        try {
            if (this.f31936.getAndSet(true)) {
                return;
            }
            C4058 c4058 = this.f31927;
            AbstractC3865n.m20536(new C4219(this));
            if (c4058 != null) {
                AbstractC3865n.m20532(new C4092(c4058));
            }
            this.f31927 = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﻏ */
    public final synchronized boolean m20671() {
        return AbstractC4622.m20895().mo20898();
    }

    /* renamed from: ﻐ */
    public final synchronized boolean m20672() {
        return this.f31935;
    }

    /* renamed from: ﾒ */
    public static JSONObject m20668(C4145 c4145, C4656 c4656) {
        c4145.getClass();
        String m20647 = c4656.f33682.m20647();
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        try {
            jsonObjectInit.put(AbstractC4760.f34117, m20647);
        } catch (JSONException e) {
            String str = f31922;
            AbstractC4050.m20627(str, str, StringFog.decrypt("/BFSpp38MiTcAlSggbtxNdYNTqyMqD4kmRVFu5y1PjiZCVOmgQ==\n", "uWMgye/cUVY=\n"), e, null, false);
        }
        try {
            jsonObjectInit.put(AbstractC4760.f34118, c4656.f33685.f32708);
        } catch (JSONException e2) {
            String str2 = f31922;
            AbstractC4050.m20627(str2, str2, StringFog.decrypt("G0ISlYf/8kg7URSTm7ixWTFeDp+Wq/5IfkYFiIa2/lR+WhOVmw==\n", "XjBg+vXfkTo=\n"), e2, null, false);
        }
        return jsonObjectInit;
    }

    /* renamed from: ﻛ */
    public final synchronized List m20673() {
        return this.f31934;
    }

    /* renamed from: ｋ */
    public final JSONObject m20674() {
        HashMap hashMap;
        try {
            synchronized (this) {
                hashMap = this.f31932;
            }
            return m20669(hashMap);
        } catch (JSONException e) {
            String str = f31922;
            AbstractC4050.m20627(str, str, StringFog.decrypt("bVLQCxujHpVMScwDSeAQn0ZFwRAG8V+HTVLRDQbtDA==\n", "KCCiZGmDf/E=\n"), e, null, false);
            return IronSourceNetworkBridge.jsonObjectInit();
        }
    }

    /* renamed from: ﾇ */
    public final synchronized HashMap m20675() {
        return this.f31931;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.ironsource.adqualitysdk.sdk.i.ڕ] */
    /* renamed from: ﾒ */
    public final synchronized void m20677(Context context, C3986 c3986, LinkedHashMap linkedHashMap) {
        if (this.f31936.get()) {
            return;
        }
        if (m20672()) {
            AbstractC3865n.m20532(new C4240(c3986));
            return;
        }
        String decrypt = StringFog.decrypt("60wDdVljeYLTexZL\n", "qihSADgPEPY=\n");
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("12QG6e9TANHXZAbp71MNlYgmRZetC1+fn2lqoJMLTJCTPVLk\n", "+kkrxMJ+Lfw=\n"));
        sb.append(IronSourceAdQuality.getSDKVersion());
        AbstractC4050.m20628(decrypt, decrypt, AbstractC4697.m20998("xm8WBK4WUADLbxYErhZQ\n", "5kI7KYM7fS0=\n", sb), true);
        boolean m20671 = m20671();
        AbstractC3865n.m20532(new C4238(this, linkedHashMap, m20671, context, AbstractC4622.m20895().mo20899()));
        C4223 c4223 = new C4223(this, c3986, context, linkedHashMap);
        if (m20671) {
            String str = AbstractC4429.f32828;
            ArrayList arrayList = new ArrayList(Arrays.asList(new C3931(), new C3944(), new C3969()));
            ArrayList arrayList2 = new ArrayList(AbstractC4429.f32827);
            if (!arrayList.isEmpty()) {
                AbstractC3992 abstractC3992 = (AbstractC3992) arrayList.remove(0);
                String str2 = (String) arrayList2.remove(0);
                if (!arrayList.isEmpty()) {
                    c4223 = new C4210(this, context, arrayList, arrayList2, c4223);
                }
                AbstractC3865n.m20532(new C4200(this, str2, context, abstractC3992, c4223));
            }
        } else {
            AbstractC3865n.m20532(new C4200(this, AbstractC4429.f32828, context, new C3936(), c4223));
        }
        this.f31935 = true;
    }

    /* renamed from: ﾒ */
    public final void m20679(Context context, LinkedHashMap linkedHashMap, C4175 c4175) {
        boolean mo20896;
        if (linkedHashMap.size() > 0) {
            String str = (String) linkedHashMap.keySet().iterator().next();
            List list = (List) linkedHashMap.remove(str);
            String mo20466 = (list == null || list.isEmpty() || list.get(0) == null) ? null : ((AbstractC3992) list.get(0)).mo20466();
            if (mo20466 != null) {
                AbstractC3865n.m20534(new C4369(this, mo20466, context, str, list, linkedHashMap, c4175));
                synchronized (this) {
                    mo20896 = AbstractC4622.m20895().mo20896();
                }
                if (mo20896) {
                    return;
                }
                m20679(context, linkedHashMap, c4175);
                return;
            }
            m20679(context, linkedHashMap, c4175);
            return;
        }
        AbstractC3865n.m20536(new C4355(c4175));
    }

    /* renamed from: ﾒ */
    public final void m20681(String str, JSONObject jSONObject) {
        C4058 c4058 = this.f31927;
        if (c4058 != null) {
            AbstractC3865n.m20532(new C4103(c4058, str, EnumC4125.f31890));
        }
        if (jSONObject != null) {
            try {
                jSONObject.put(StringFog.decrypt("eRck\n", "HXRXuf3DALI=\n"), true);
            } catch (JSONException unused) {
            }
        }
    }

    /* renamed from: ﾒ */
    public final void m20678(Context context, String str, String str2, AbstractC3992 abstractC3992, AbstractRunnableC4637 abstractRunnableC4637) {
        HashMap hashMap;
        int mo20914;
        long j;
        AbstractC4347 abstractC4347 = null;
        C4340 c4340 = abstractRunnableC4637 == null ? null : new C4340(new AtomicBoolean(false), abstractRunnableC4637);
        abstractC3992.getClass();
        String mo20915 = AbstractC4622.m20895().mo20915();
        if (((C4623) AbstractC4622.m20895()).f33577.m20659()) {
            String m20660 = ((C4623) AbstractC4622.m20895()).f33577.m20660(abstractC3992.mo20606());
            if (!TextUtils.isEmpty(m20660)) {
                abstractC4347 = new C4348(StringFog.decrypt("V9rL/yqXS3NGxoo=\n", "NLWlkU/0Pxw=\n") + abstractC3992.mo20606(), mo20915, m20660);
            }
        } else {
            abstractC4347 = new C4387(StringFog.decrypt("QnakuOLv5kFTauU=\n", "IRnK1oeMki4=\n") + abstractC3992.mo20606(), mo20915);
        }
        AbstractC4347 abstractC43472 = abstractC4347;
        if (abstractC43472 != null) {
            AbstractC4076 mo20465 = abstractC3992.mo20465();
            String m20647 = mo20465.m20647();
            synchronized (this) {
                hashMap = this.f31932;
            }
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            try {
                jsonObjectInit.put(AbstractC4760.f34117, m20647);
            } catch (JSONException e) {
                String str3 = f31922;
                AbstractC4050.m20627(str3, str3, StringFog.decrypt("/BFSpp38MiTcAlSggbtxNdYNTqyMqD4kmRVFu5y1PjiZCVOmgQ==\n", "uWMgye/cUVY=\n"), e, null, false);
            }
            hashMap.put(str2, jsonObjectInit);
            C4058 c4058 = this.f31927;
            if (c4058 != null) {
                AbstractC3865n.m20532(new C4103(c4058, str2, EnumC4125.f31893));
            }
            C4446 c4446 = this.f31924;
            c4446.getClass();
            C4308 c4308 = new C4308(this, context, this.f31924.m20808(abstractC43472, new C4337(this, c4446.f32859.m20871(C4446.m20805(abstractC43472).mo20746().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"))) != null, str2, context, mo20465, str, abstractC3992, c4340)), mo20465, str, str2, abstractC3992, c4340);
            if (AbstractC4622.m20895().mo20900()) {
                mo20914 = AbstractC4622.m20895().mo20914();
            } else {
                C4446 c44462 = this.f31924;
                c44462.getClass();
                if (c44462.f32859.m20871(C4446.m20805(abstractC43472).mo20746().replace(StringFog.decrypt("Lg==\n", "AVJvdcVBWbI=\n"), StringFog.decrypt("Cw==\n", "JSrjU93IFwA=\n"))) == null) {
                    mo20914 = AbstractC4622.m20895().mo20914();
                } else {
                    j = 0;
                    AbstractC3865n.m20537(c4308, j);
                    return;
                }
            }
            j = mo20914;
            AbstractC3865n.m20537(c4308, j);
            return;
        }
        AbstractC3865n.m20536(c4340);
    }

    /* renamed from: ﾒ */
    public final boolean m20682(String str) {
        return this.f31928.containsKey(str) && ((C4380) this.f31928.get(str)).m20756(this.f31926);
    }

    /* renamed from: ﾒ */
    public static JSONObject m20669(HashMap hashMap) {
        JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
        JSONObject jsonObjectInit2 = IronSourceNetworkBridge.jsonObjectInit();
        Iterator it = new HashSet(hashMap.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            jsonObjectInit2.put(str.toLowerCase(), (JSONObject) hashMap.get(str));
        }
        jsonObjectInit.put(StringFog.decrypt("oKZ00g==\n", "1tUaoSVF7is=\n"), jsonObjectInit2);
        return jsonObjectInit;
    }

    /* renamed from: ﾒ */
    public final void m20680(String str, List list) {
        ArrayList arrayList;
        if (this.f31936.get()) {
            return;
        }
        if (this.f31934 != null) {
            arrayList = new ArrayList(this.f31934);
        } else {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((C4656) it.next()).m20954().iterator();
            while (it2.hasNext()) {
                C4740 c4740 = (C4740) it2.next();
                c4740.getClass();
                String m4595l = AbstractC0804Lz.m4595l(C4740.f34064, str, new StringBuilder());
                AbstractC3865n.m20533(new C4234(c4740, m4595l, list));
                AbstractC3865n.m20532(new C4218(c4740, m4595l, list));
                try {
                    AbstractC3865n.m20534(new C4169(new C4179(c4740, m4595l, list)));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: ﾒ */
    public final synchronized ISAdQualityInitListener m20676() {
        return this.f31925;
    }
}
