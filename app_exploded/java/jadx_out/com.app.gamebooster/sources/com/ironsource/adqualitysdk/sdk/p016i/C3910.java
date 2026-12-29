package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ī */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3910 implements InterfaceC4795 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4864 f31157;

    /* renamed from: ﻛ */
    public final /* synthetic */ List f31158;

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f31159;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4431 f31160;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4671 f31161;

    public C3910(C4864 c4864, C4671 c4671, C4431 c4431, C4740 c4740, List list) {
        this.f31157 = c4864;
        this.f31161 = c4671;
        this.f31160 = c4431;
        this.f31159 = c4740;
        this.f31158 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4795
    /* renamed from: ﾒ */
    public final void mo20582(C4789 c4789, MediaPlayer mediaPlayer) {
        C4671 c4671 = this.f31161;
        C4431 c4431 = this.f31160;
        C4740 c4740 = this.f31159;
        ArrayList m21061 = C4864.m21061(this.f31157, this.f31158, new Object[]{this, c4789, mediaPlayer});
        c4671.getClass();
        c4671.m20968(c4431, c4431.f32835, c4740, m21061);
    }
}
