package com.ironsource;

import com.ironsource.mediationsdk.metadata.C5173a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.eg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4980eg {

    /* renamed from: a */
    public static final C4980eg f34986a = new C4980eg();

    private C4980eg() {
    }

    /* renamed from: a */
    public final void m21651a(int i) {
        m21649a(EnumC3544O5.f29482x, Integer.valueOf(i), null);
    }

    /* renamed from: b */
    public final void m21653b() {
        m21650a(this, EnumC3544O5.f29466v, null, null, 6, null);
    }

    /* renamed from: c */
    public final void m21654c() {
        m21650a(this, EnumC3544O5.f29474w, null, null, 6, null);
    }

    /* renamed from: d */
    public final void m21655d() {
        m21650a(this, EnumC3544O5.f29490y, null, null, 6, null);
    }

    /* renamed from: a */
    public final void m21652a(String str) {
        AbstractC10379bz0.m10865q(str, "errorReason");
        m21649a(EnumC3544O5.f29498z, Integer.valueOf(IronSourceConstants.errorCode_TEST_SUITE_WEB_CONTROLLER_NOT_LOADED), str);
    }

    /* renamed from: a */
    public static /* synthetic */ void m21650a(C4980eg c4980eg, EnumC3544O5 enumC3544O5, Integer num, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        c4980eg.m21649a(enumC3544O5, num, str);
    }

    /* renamed from: a */
    private final void m21649a(EnumC3544O5 enumC3544O5, Integer num, String str) {
        C5204ng c5204ng = C5204ng.f36792a;
        JSONObject m23174a = c5204ng.m23174a(false);
        if (num != null) {
            m23174a.put("errorCode", num.intValue());
            JSONArray m21648a = m21648a();
            if (m21648a != null) {
                m23174a.put(C5173a.f36469f, m21648a);
            }
        }
        if (str != null) {
            m23174a.put("reason", str);
        }
        c5204ng.m23176a(enumC3544O5, m23174a);
    }

    /* renamed from: a */
    private final JSONArray m21648a() {
        ConcurrentHashMap<String, List<String>> m23186d = C5204ng.f36792a.m23186d();
        if (m23186d.containsKey(C5173a.f36469f)) {
            return new JSONArray((Collection) m23186d.get(C5173a.f36469f));
        }
        return null;
    }
}
