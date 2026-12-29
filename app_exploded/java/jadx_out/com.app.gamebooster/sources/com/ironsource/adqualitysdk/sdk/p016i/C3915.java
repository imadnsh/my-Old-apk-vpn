package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.į */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3915 implements InterfaceC4838 {

    /* renamed from: ﻐ */
    public final /* synthetic */ C4864 f31174;

    /* renamed from: ﻛ */
    public final /* synthetic */ List f31175;

    /* renamed from: ｋ */
    public final /* synthetic */ C4740 f31176;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4431 f31177;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4671 f31178;

    public C3915(C4864 c4864, C4671 c4671, C4431 c4431, C4740 c4740, List list) {
        this.f31174 = c4864;
        this.f31178 = c4671;
        this.f31177 = c4431;
        this.f31176 = c4740;
        this.f31175 = list;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4838
    /* renamed from: ﾒ */
    public final void mo20585(C4815 c4815, MediaPlayer mediaPlayer) {
        C4671 c4671 = this.f31178;
        C4431 c4431 = this.f31177;
        C4740 c4740 = this.f31176;
        ArrayList m21061 = C4864.m21061(this.f31174, this.f31175, new Object[]{this, c4815, mediaPlayer});
        c4671.getClass();
        c4671.m20968(c4431, c4431.f32835, c4740, m21061);
    }
}
