package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.HashMap;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ঽ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4264 extends AbstractRunnableC4637 {

    /* renamed from: ﱟ */
    public final /* synthetic */ C4145 f32261;

    /* renamed from: ﱡ */
    public final /* synthetic */ AbstractC4076 f32262;

    /* renamed from: ﺙ */
    public final /* synthetic */ String f32263;

    /* renamed from: ﻏ */
    public final /* synthetic */ C4340 f32264;

    /* renamed from: ﻐ */
    public final /* synthetic */ boolean f32265;

    /* renamed from: ﻛ */
    public final /* synthetic */ String f32266;

    /* renamed from: ｋ */
    public final /* synthetic */ AbstractC3992 f32267;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4656 f32268;

    public C4264(C4145 c4145, C4656 c4656, AbstractC3992 abstractC3992, String str, boolean z, C4340 c4340, String str2, AbstractC4076 abstractC4076, Context context) {
        this.f32261 = c4145;
        this.f32268 = c4656;
        this.f32267 = abstractC3992;
        this.f32266 = str;
        this.f32265 = z;
        this.f32264 = c4340;
        this.f32263 = str2;
        this.f32262 = abstractC4076;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4058 c4058;
        boolean mo20589;
        String str;
        String str2;
        C4340 c4340;
        C4340 c43402;
        if (this.f32261.f31936.get() || this.f32268 == null || C4145.m20664(this.f32261).contains(this.f32267) || (c4058 = this.f32261.f31927) == null) {
            return;
        }
        AbstractC3865n.m20532(new C4094(c4058, this.f32266, this.f32268, this.f32265));
        C4656 c4656 = this.f32268;
        synchronized (c4656) {
            mo20589 = c4656.f33682.mo20589();
        }
        if (!mo20589 && (c43402 = this.f32264) != null) {
            AbstractC3865n.m20536(c43402);
        }
        C4145 c4145 = this.f32261;
        C4656 c46562 = this.f32268;
        c4145.getClass();
        String m20953 = c46562.m20953();
        if (m20953 != null && AbstractC4334.m20739(IronSourceAdQuality.getSDKVersion(), m20953) < 0) {
            AbstractC3865n.m20532(new C4270(this));
            return;
        }
        String decrypt = StringFog.decrypt("agGa6nyEavpbI5XqeIB75w==\n", "KW70hBnnHpU=\n");
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("GogwnUc0dRYpjzeODg==\n", "U+ZZ6S5VGX8=\n"));
        MA2.m4668q(this.f32263, "+u2O5Ij5P9658IXngu4ukai/\n", sb, "2p/rieeNWv4=\n");
        if (this.f32265) {
            str = "lARXCxd7jtA=\n";
            str2 = "vGc2aH8e6vk=\n";
        } else {
            str = "I99W/pUzK74i\n";
            str2 = "C7kzivZbTto=\n";
        }
        sb.append(StringFog.decrypt(str, str2));
        String sb2 = sb.toString();
        int i = AbstractC4455.f32868;
        String m20645 = AbstractC4070.m20645("a/AiTg==\n", "OKJubkAABDM=\n", new StringBuilder(), decrypt);
        AbstractC4050.m20628(m20645, m20645, sb2, false);
        AbstractC4076 abstractC4076 = this.f32262;
        HashMap mo20462 = abstractC4076.mo20462();
        abstractC4076.f31747 = mo20462;
        mo20462.put(AbstractC4076.f31743, new C4087(abstractC4076));
        abstractC4076.f31747.put(AbstractC4076.f31742, new C4081(abstractC4076));
        abstractC4076.f31747.put(AbstractC4076.f31741, new C4080(abstractC4076));
        if (this.f32268.m20952() && (c4340 = this.f32264) != null) {
            AbstractC3865n.m20536(c4340);
        }
        if (C4869.m21078().m21086()) {
            return;
        }
        C4145 c41452 = this.f32261;
        C4656 c46563 = this.f32268;
        String str3 = this.f32263;
        if (!c41452.f31936.get()) {
            String str4 = c46563.f33685.f32710;
            C4058 c40582 = c41452.f31927;
            if (c40582 != null) {
                AbstractC3865n.m20532(new C4103(c40582, str4, EnumC4125.f31892));
                AbstractC3865n.m20532(new C4343(c41452, c46563, str4, str3));
            }
        }
        if (this.f32261.m20682(this.f32268.f33685.f32710)) {
            return;
        }
        C4145.m20664(this.f32261).add(this.f32267);
    }
}
