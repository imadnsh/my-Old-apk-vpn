package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C3889v {

    /* renamed from: ﻛ */
    public static C3889v f30920;

    /* renamed from: ﾇ */
    public HashMap f30922;

    /* renamed from: ﾒ */
    public final HashMap f30923 = new HashMap();

    /* renamed from: ｋ */
    public final Handler f30921 = new Handler(Looper.getMainLooper());

    static {
        StringFog.decrypt("nVjNykmmdd2MVMzAToxE0JlS\n", "6Te4qSHiEKk=\n");
        StringFog.decrypt("A3+B\n", "YgvtADyh7es=\n");
        StringFog.decrypt("jik=\n", "/EVtTlSFaZs=\n");
        StringFog.decrypt("68sV\n", "haR7m9u/uK4=\n");
    }

    /* renamed from: ｋ */
    public static synchronized C3889v m20573() {
        C3889v c3889v;
        synchronized (C3889v.class) {
            try {
                if (f30920 == null) {
                    f30920 = new C3889v();
                }
                c3889v = f30920;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3889v;
    }

    /* renamed from: ﾇ */
    public final synchronized boolean m20576(Activity activity) {
        return EnumC3886u.f30916 == m20577(activity);
    }

    /* renamed from: ﾒ */
    public final synchronized EnumC3886u m20577(Activity activity) {
        if (activity != null) {
            String name = activity.getClass().getName();
            if (m20575().containsKey(name)) {
                return (EnumC3886u) m20575().get(name);
            }
            if (m20578().containsKey(name)) {
                return (EnumC3886u) m20578().get(name);
            }
        }
        return EnumC3886u.m20572(AbstractC4622.m20895().mo20909());
    }

    /* renamed from: ﾇ */
    public final synchronized HashMap m20575() {
        return new HashMap(this.f30923);
    }

    /* renamed from: ｋ */
    public final synchronized boolean m20574(Activity activity) {
        return EnumC3886u.f30915 == m20577(activity);
    }

    /* renamed from: ﾒ */
    public final synchronized Map m20578() {
        JSONObject jSONObject;
        try {
            if (this.f30922 == null) {
                this.f30922 = new HashMap();
                C4668 c4668 = ((C4623) AbstractC4622.m20895()).f32992;
                if (c4668 != null) {
                    jSONObject = c4668.f33720.optJSONObject(C4668.f33717);
                    if (jSONObject == null) {
                        jSONObject = c4668.f33719;
                    }
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        linkedHashMap.put(next, EnumC3886u.m20572(jSONObject.optString(next)));
                    }
                    this.f30922 = linkedHashMap;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f30922;
    }
}
