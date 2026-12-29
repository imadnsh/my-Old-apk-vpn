package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐯ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4337 implements InterfaceC4750 {

    /* renamed from: ﱡ */
    public final /* synthetic */ C4145 f32533;

    /* renamed from: ﺙ */
    public final /* synthetic */ C4340 f32534;

    /* renamed from: ﻏ */
    public final /* synthetic */ AbstractC3992 f32535;

    /* renamed from: ﻐ */
    public final /* synthetic */ String f32536;

    /* renamed from: ﻛ */
    public final /* synthetic */ AbstractC4076 f32537;

    /* renamed from: ｋ */
    public final /* synthetic */ Context f32538;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f32539;

    /* renamed from: ﾒ */
    public final /* synthetic */ boolean f32540;

    public C4337(C4145 c4145, boolean z, String str, Context context, AbstractC4076 abstractC4076, String str2, AbstractC3992 abstractC3992, C4340 c4340) {
        this.f32533 = c4145;
        this.f32540 = z;
        this.f32539 = str;
        this.f32538 = context;
        this.f32537 = abstractC4076;
        this.f32536 = str2;
        this.f32535 = abstractC3992;
        this.f32534 = c4340;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4750
    /* renamed from: ﾒ */
    public final void mo20743(String str) {
        C4058 c4058;
        if (TextUtils.isEmpty(str)) {
            if (this.f32540 || (c4058 = this.f32533.f31927) == null) {
                return;
            }
            AbstractC3865n.m20532(new C4121(c4058, this.f32539, EnumC4132.f31904));
            return;
        }
        C4145 c4145 = this.f32533;
        Context context = this.f32538;
        AbstractC4076 abstractC4076 = this.f32537;
        c4145.getClass();
        C4656 c4656 = TextUtils.isEmpty(str) ? null : new C4656(context, new C4393(str, c4145.f31929), c4145.f31923, c4145.f31930, abstractC4076);
        C4145 c41452 = this.f32533;
        Context context2 = this.f32538;
        String str2 = this.f32536;
        String str3 = this.f32539;
        AbstractC3992 abstractC3992 = this.f32535;
        AbstractC4076 abstractC40762 = this.f32537;
        C4340 c4340 = this.f32534;
        c41452.getClass();
        AbstractC3865n.m20536(new C4264(c41452, c4656, abstractC3992, str3, false, c4340, str2, abstractC40762, context2));
    }
}
