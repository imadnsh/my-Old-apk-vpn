package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.კ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C4308 extends AbstractRunnableC4637 {

    /* renamed from: ﱟ */
    public final /* synthetic */ C4145 f32472;

    /* renamed from: ﱡ */
    public final /* synthetic */ C4340 f32473;

    /* renamed from: ﺙ */
    public final /* synthetic */ AbstractC3992 f32474;

    /* renamed from: ﻏ */
    public final /* synthetic */ String f32475;

    /* renamed from: ﻐ */
    public final /* synthetic */ String f32476;

    /* renamed from: ﻛ */
    public final /* synthetic */ AbstractC4076 f32477;

    /* renamed from: ｋ */
    public final /* synthetic */ String f32478;

    /* renamed from: ﾇ */
    public final /* synthetic */ Context f32479;

    public C4308(C4145 c4145, Context context, String str, AbstractC4076 abstractC4076, String str2, String str3, AbstractC3992 abstractC3992, C4340 c4340) {
        this.f32472 = c4145;
        this.f32479 = context;
        this.f32478 = str;
        this.f32477 = abstractC4076;
        this.f32476 = str2;
        this.f32475 = str3;
        this.f32474 = abstractC3992;
        this.f32473 = c4340;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4145 c4145 = this.f32472;
        Context context = this.f32479;
        String str = this.f32478;
        AbstractC4076 abstractC4076 = this.f32477;
        c4145.getClass();
        C4656 c4656 = TextUtils.isEmpty(str) ? null : new C4656(context, new C4393(str, c4145.f31929), c4145.f31923, c4145.f31930, abstractC4076);
        if (c4656 == null) {
            AbstractC3865n.m20536(this.f32473);
            return;
        }
        C4145 c41452 = this.f32472;
        Context context2 = this.f32479;
        String str2 = this.f32476;
        String str3 = this.f32475;
        AbstractC3992 abstractC3992 = this.f32474;
        AbstractC4076 abstractC40762 = this.f32477;
        C4340 c4340 = this.f32473;
        c41452.getClass();
        AbstractC3865n.m20536(new C4264(c41452, c4656, abstractC3992, str3, true, c4340, str2, abstractC40762, context2));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20717(Throwable th) {
        C4058 c4058 = this.f32472.f31927;
        if (c4058 != null && !C4145.m20664(this.f32472).contains(this.f32474)) {
            AbstractC3865n.m20532(new C4117(c4058, this.f32475, EnumC4132.f31905));
        }
        AbstractC4831.m21036(StringFog.decrypt("QOBVPhM8NVlxwlo+FzgkRA==\n", "A487UHZfQTY=\n"), StringFog.decrypt("K66qD2D2rpoLvawJfLHtiw+/sAV29q6HALK9A2a5v8g=\n", "btzYYBLWzeg=\n") + this.f32475, th, true, true, false);
        AbstractC3865n.m20536(this.f32473);
    }
}
