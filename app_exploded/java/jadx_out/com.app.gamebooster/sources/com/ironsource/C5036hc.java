package com.ironsource;

import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.Uv2;

/* renamed from: com.ironsource.hc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5036hc {

    /* renamed from: a */
    private final C5141c f35183a;

    /* renamed from: b */
    private final C3387Fa f35184b;

    /* renamed from: c */
    private final C5198na f35185c;

    /* renamed from: d */
    private final C5031h7 f35186d;

    /* renamed from: e */
    private final C3327C4 f35187e;

    public C5036hc() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: a */
    public final void m21929a(boolean z) {
        m21928a(Uv2.m7483R(C5173a.f36464a), z);
    }

    /* renamed from: b */
    public final void m21930b(boolean z) {
        List<String> list = C5173a.f36470g;
        AbstractC10379bz0.m10864p(list, "META_DATA_COPPA_FLAGS");
        m21928a(list, z);
    }

    public C5036hc(C5141c c5141c, C3387Fa c3387Fa, C5198na c5198na, C5031h7 c5031h7, C3327C4 c3327c4) {
        AbstractC10379bz0.m10865q(c5141c, "adapterRepository");
        AbstractC10379bz0.m10865q(c3387Fa, "publisherDataHolder");
        AbstractC10379bz0.m10865q(c5198na, "globalDataWriter");
        AbstractC10379bz0.m10865q(c5031h7, "googleWaterMarkDataWriter");
        AbstractC10379bz0.m10865q(c3327c4, C3629T1.f29870h);
        this.f35183a = c5141c;
        this.f35184b = c3387Fa;
        this.f35185c = c5198na;
        this.f35186d = c5031h7;
        this.f35187e = c3327c4;
    }

    /* renamed from: a */
    private final void m21927a(String str, boolean z) {
        List<String> m7483R = Uv2.m7483R(String.valueOf(z));
        if (MetaDataUtils.isMediationOnlyKey(str)) {
            this.f35184b.m18355a(str, m7483R);
        } else {
            this.f35183a.m22558c(str, m7483R);
        }
    }

    /* renamed from: a */
    private final void m21926a() {
        try {
            HashMap hashMap = new HashMap(this.f35183a.m22562e());
            hashMap.putAll(this.f35184b.m18357c());
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            for (Map.Entry entry : hashMap.entrySet()) {
                jsonObjectInit.put((String) entry.getKey(), (List) entry.getValue());
            }
            this.f35186d.m21875a(jsonObjectInit);
            this.f35185c.m23131a(jsonObjectInit);
        } catch (JSONException e) {
            this.f35187e.m17887a(e);
            IronLog.INTERNAL.error("got the following error " + e.getMessage());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C5036hc(com.ironsource.mediationsdk.C5141c r1, com.ironsource.C3387Fa r2, com.ironsource.C5198na r3, com.ironsource.C5031h7 r4, com.ironsource.C3327C4 r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
        /*
            r0 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L8
            com.ironsource.mediationsdk.c r1 = com.ironsource.mediationsdk.C5141c.m22536c()
        L8:
            r7 = r6 & 2
            if (r7 == 0) goto L10
            com.ironsource.Fa r2 = com.ironsource.C3387Fa.m18352b()
        L10:
            r7 = r6 & 4
            if (r7 == 0) goto L19
            com.ironsource.na r3 = new com.ironsource.na
            r3.<init>()
        L19:
            r7 = r6 & 8
            if (r7 == 0) goto L22
            com.ironsource.h7 r4 = new com.ironsource.h7
            r4.<init>(r3)
        L22:
            r6 = r6 & 16
            if (r6 == 0) goto L2a
            com.ironsource.C4 r5 = com.ironsource.C3327C4.m17884d()
        L2a:
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r2 = r0
            r3 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C5036hc.<init>(com.ironsource.mediationsdk.c, com.ironsource.Fa, com.ironsource.na, com.ironsource.h7, com.ironsource.C4, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* renamed from: a */
    private final void m21928a(List<String> list, boolean z) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m21927a((String) it.next(), z);
        }
        m21926a();
    }
}
