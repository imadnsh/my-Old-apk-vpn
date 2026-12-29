package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Į */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3914 implements InterfaceC3913 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4864 f31169;

    /* renamed from: ﻛ */
    public final /* synthetic */ List f31170;

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f31171;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4431 f31172;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4671 f31173;

    public C3914(C4864 c4864, C4671 c4671, C4431 c4431, C4740 c4740, List list) {
        this.f31169 = c4864;
        this.f31173 = c4671;
        this.f31172 = c4431;
        this.f31171 = c4740;
        this.f31170 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3913
    /* renamed from: ﾒ */
    public final boolean mo20584(C3911 c3911, MediaPlayer mediaPlayer, int i, int i2) {
        C4671 c4671 = this.f31173;
        C4431 c4431 = this.f31172;
        C4740 c4740 = this.f31171;
        ArrayList m21061 = C4864.m21061(this.f31169, this.f31170, new Object[]{this, c3911, mediaPlayer, Integer.valueOf(i), Integer.valueOf(i2)});
        c4671.getClass();
        return c4671.m20968(c4431, c4431.f32835, c4740, m21061).m20885();
    }
}
