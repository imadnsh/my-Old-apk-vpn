package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ʖ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4000 extends BroadcastReceiver {

    /* renamed from: ﻏ */
    public final /* synthetic */ C4864 f31382;

    /* renamed from: ﻐ */
    public final /* synthetic */ List f31383;

    /* renamed from: ﻛ */
    public final /* synthetic */ C4740 f31384;

    /* renamed from: ｋ */
    public final /* synthetic */ C4431 f31385;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4671 f31386;

    /* renamed from: ﾒ */
    public final /* synthetic */ boolean f31387;

    public C4000(C4864 c4864, C4671 c4671, C4740 c4740, C4431 c4431, List list, boolean z) {
        this.f31382 = c4864;
        this.f31387 = z;
        this.f31386 = c4671;
        this.f31385 = c4431;
        this.f31384 = c4740;
        this.f31383 = list;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            if (!this.f31387) {
                AbstractC3865n.m20533(new C4014(this, context, intent));
                return;
            }
            C4671 c4671 = this.f31386;
            C4431 c4431 = this.f31385;
            C4740 c4740 = this.f31384;
            ArrayList m21061 = C4864.m21061(this.f31382, this.f31383, new Object[]{this, context, intent});
            c4671.getClass();
            c4671.m20968(c4431, c4431.f32835, c4740, m21061);
        } catch (Throwable th) {
            AbstractC4831.m21035(this.f31384.m21007(), StringFog.decrypt("cAING2aX8+oVMg0bddP55UYELRF30vPyUAJfHXrE8+BQUA==\n", "NXB/dBS3moQ=\n") + this.f31386.f33736, th, false);
        }
    }
}
