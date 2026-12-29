package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.K0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3467K0 extends AbstractC3651U5 {

    /* renamed from: a */
    private final C5413x0 f28789a;

    /* renamed from: b */
    private final C5005g0 f28790b;

    /* renamed from: c */
    private final String f28791c;

    public /* synthetic */ C3467K0(C5413x0 c5413x0, C5005g0 c5005g0, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c5413x0, c5005g0, (i & 4) != 0 ? null : str);
    }

    @Override // com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        Map<String, Object> m19844a = m19844a(this.f28790b);
        m19844a.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        m19844a.put("sessionDepth", Integer.valueOf(this.f28789a.m24639g()));
        String str = this.f28791c;
        if (str != null) {
            m19844a.put(IronSourceConstants.EVENTS_MEDIATION_LOAD_STRATEGY, str);
        }
        return m19844a;
    }

    public C3467K0(C5413x0 c5413x0, C5005g0 c5005g0, String str) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        this.f28789a = c5413x0;
        this.f28790b = c5005g0;
        this.f28791c = str;
    }
}
