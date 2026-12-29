package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ܢ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ViewOnLayoutChangeListenerC4236 implements View.OnLayoutChangeListener {

    /* renamed from: ﻏ */
    public final /* synthetic */ C4864 f32211;

    /* renamed from: ﻐ */
    public final /* synthetic */ C4740 f32212;

    /* renamed from: ﻛ */
    public final /* synthetic */ C4431 f32213;

    /* renamed from: ｋ */
    public final /* synthetic */ C4671 f32214;

    /* renamed from: ﾇ */
    public final /* synthetic */ boolean f32215;

    /* renamed from: ﾒ */
    public final /* synthetic */ List f32216;

    public ViewOnLayoutChangeListenerC4236(C4864 c4864, C4671 c4671, C4740 c4740, C4431 c4431, List list, boolean z) {
        this.f32211 = c4864;
        this.f32216 = list;
        this.f32215 = z;
        this.f32214 = c4671;
        this.f32213 = c4431;
        this.f32212 = c4740;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        try {
            ArrayList m21061 = C4864.m21061(this.f32211, this.f32216, new Object[]{this, view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)});
            if (!this.f32215) {
                AbstractC3865n.m20533(new C4305(this, m21061));
                return;
            }
            C4671 c4671 = this.f32214;
            C4431 c4431 = this.f32213;
            C4740 c4740 = this.f32212;
            c4671.getClass();
            c4671.m20968(c4431, c4431.f32835, c4740, m21061);
        } catch (Throwable th) {
            AbstractC4831.m21035(this.f32212.m21007(), StringFog.decrypt("0MXwDfpWLIW1+Owu6Q8qnuH06gPmESCn/MT2B+YTN8v82fEL7BNl\n", "lbeCYoh2Res=\n") + this.f32214.f33736, th, false);
        }
    }
}
