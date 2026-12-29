package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ĭ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3912 implements InterfaceC3924 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4864 f31164;

    /* renamed from: ﻛ */
    public final /* synthetic */ List f31165;

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f31166;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4431 f31167;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4671 f31168;

    public C3912(C4864 c4864, C4671 c4671, C4431 c4431, C4740 c4740, List list) {
        this.f31164 = c4864;
        this.f31168 = c4671;
        this.f31167 = c4431;
        this.f31166 = c4740;
        this.f31165 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC3924
    /* renamed from: ﾒ */
    public final void mo20583(C3922 c3922, MediaPlayer mediaPlayer) {
        C4671 c4671 = this.f31168;
        C4431 c4431 = this.f31167;
        C4740 c4740 = this.f31166;
        ArrayList m21061 = C4864.m21061(this.f31164, this.f31165, new Object[]{this, c3922, mediaPlayer});
        c4671.getClass();
        c4671.m20968(c4431, c4431.f32835, c4740, m21061);
    }
}
