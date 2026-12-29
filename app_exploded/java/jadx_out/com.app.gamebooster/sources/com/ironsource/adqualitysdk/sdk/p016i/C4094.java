package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.л */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4094 extends AbstractRunnableC4637 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4058 f31767;

    /* renamed from: ﻛ */
    public final /* synthetic */ boolean f31768;

    /* renamed from: ｋ */
    public final /* synthetic */ C4656 f31769;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f31770;

    public C4094(C4058 c4058, String str, C4656 c4656, boolean z) {
        this.f31767 = c4058;
        this.f31770 = str;
        this.f31769 = c4656;
        this.f31768 = z;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4123 m20642 = this.f31767.m20642(this.f31770);
        if (m20642 != null) {
            C4656 c4656 = this.f31769;
            boolean z = this.f31768;
            C4393 c4393 = c4656.f33685;
            m20642.f31886 = c4393.f32710;
            m20642.f31885 = c4393.f32709;
            m20642.f31884 = c4393.f32708;
            m20642.f31883 = c4656.f33682.m20647();
            if (StringFog.decrypt("DrWO4NKv6A==\n", "S/vPop7qrCY=\n").equals(m20642.f31883) || StringFog.decrypt("FKQuqRRr8a0=\n", "UO196FYntOk=\n").equals(m20642.f31883)) {
                m20642.f31883 = C4123.f31872;
            }
            C4393 c43932 = c4656.f33685;
            m20642.f31882 = c43932.f32707;
            m20642.f31881 = c43932.f32706;
            m20642.f31880 = c4656.m20953();
            m20642.f31877 = z;
        }
    }
}
