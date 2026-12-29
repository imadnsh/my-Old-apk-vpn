package com.ironsource.adqualitysdk.sdk.p016i;

import android.media.MediaPlayer;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Г */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4086 extends AbstractRunnableC4637 {

    /* renamed from: ﻏ */
    public final /* synthetic */ C4065 f31755;

    /* renamed from: ﻐ */
    public final /* synthetic */ int f31756;

    /* renamed from: ﻛ */
    public final /* synthetic */ int f31757;

    /* renamed from: ｋ */
    public final /* synthetic */ MediaPlayer f31758;

    /* renamed from: ﾇ */
    public final /* synthetic */ C3911 f31759;

    public C4086(C4065 c4065, C3911 c3911, MediaPlayer mediaPlayer, int i, int i2) {
        this.f31755 = c4065;
        this.f31759 = c3911;
        this.f31758 = mediaPlayer;
        this.f31757 = i;
        this.f31756 = i2;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        this.f31755.f31719.mo20584(this.f31759, this.f31758, this.f31757, this.f31756);
    }
}
