package com.ironsource;

import com.ironsource.C5336t;
import com.ironsource.InterfaceC4972e8;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.Ti2;

/* renamed from: com.ironsource.me */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5136me {

    /* renamed from: a */
    private final C3478Kb f36111a;

    /* renamed from: b */
    private final Map<String, C5336t.b> f36112b;

    /* renamed from: c */
    private final Map<String, C5336t.b> f36113c;

    public C5136me(C3478Kb c3478Kb, Map<String, C5336t.b> map, Map<String, C5336t.b> map2) {
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        this.f36111a = c3478Kb;
        this.f36112b = map;
        this.f36113c = map2;
    }

    /* renamed from: b */
    private final void m22440b(InterfaceC4972e8.a aVar, String str, String str2, Integer num) {
        Object m22438a = m22438a(str2, num);
        if (!(m22438a instanceof C11411iI1)) {
            AbstractC10379bz0.m10862n(str2);
            AbstractC10379bz0.m10862n(num);
            aVar.mo21589a(str, str2, num.intValue());
        }
        Throwable m31478a = C11574jI1.m31478a(m22438a);
        if (m31478a != null) {
            this.f36111a.m18884b(str, 3004, m31478a.getMessage());
        }
    }

    /* renamed from: a */
    public final void m22441a(InterfaceC4972e8.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "rewardService");
        Map<String, C5336t.b> map = this.f36113c;
        if (map != null && (r0 = map.entrySet().iterator()) != null) {
            for (Map.Entry<String, C5336t.b> entry : map.entrySet()) {
                String key = entry.getKey();
                C5095ke m24208f = entry.getValue().m24208f();
                if (m24208f != null) {
                    m22440b(aVar, key, m24208f.m22211b(), m24208f.m22210a());
                }
            }
        }
        Map<String, C5336t.b> map2 = this.f36112b;
        if (map2 == null || (r0 = map2.entrySet().iterator()) == null) {
            return;
        }
        for (Map.Entry<String, C5336t.b> entry2 : map2.entrySet()) {
            String key2 = entry2.getKey();
            C5095ke m24203a = entry2.getValue().m24203a();
            if (m24203a != null) {
                m22439a(aVar, key2, m24203a.m22211b(), m24203a.m22210a());
            }
        }
    }

    /* renamed from: a */
    private final void m22439a(InterfaceC4972e8.a aVar, String str, String str2, Integer num) {
        Object m22438a = m22438a(str2, num);
        if (!(m22438a instanceof C11411iI1)) {
            AbstractC10379bz0.m10862n(str2);
            AbstractC10379bz0.m10862n(num);
            aVar.mo21590b(str, str2, num.intValue());
        }
        Throwable m31478a = C11574jI1.m31478a(m22438a);
        if (m31478a != null) {
            this.f36111a.m18884b(str, 3004, m31478a.getMessage());
        }
    }

    /* renamed from: a */
    private final Object m22438a(String str, Integer num) {
        if (str != null && num != null) {
            return Ti2.f14964a;
        }
        return AbstractC13426uh0.m34972o(new Exception("name - " + str + " or amount - " + num + " is not provided or invalid"));
    }
}
