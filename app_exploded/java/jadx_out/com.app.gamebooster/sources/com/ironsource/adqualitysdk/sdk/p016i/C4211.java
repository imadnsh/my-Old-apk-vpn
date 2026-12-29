package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ږ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4211 implements InterfaceC4806 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4051 f32178;

    /* renamed from: ﾒ */
    public final /* synthetic */ String f32179;

    public C4211(C4051 c4051, String str) {
        this.f32178 = c4051;
        this.f32179 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4806
    /* renamed from: ﾒ */
    public final void mo20549() {
        C4380 c4380;
        AbstractC4622 m20895 = AbstractC4622.m20895();
        String decrypt = StringFog.decrypt("AmFMFrKh\n", "cQ4je97AdAA=\n");
        String str = this.f32179;
        C4623 c4623 = (C4623) m20895;
        if (decrypt != null) {
            c4380 = (C4380) c4623.mo20911().get(decrypt);
        } else {
            c4623.getClass();
            c4380 = null;
        }
        if (c4380 == null || !c4380.m20756(str)) {
            return;
        }
        C4869 c4869 = this.f32178.f31591;
        String str2 = C4869.f34397;
        c4869.m21094(true);
    }
}
