package com.ironsource.adqualitysdk.sdk.p016i;

import android.view.View;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ڔ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ViewOnAttachStateChangeListenerC4209 implements View.OnAttachStateChangeListener {

    /* renamed from: ﺙ */
    public final /* synthetic */ C4864 f32166;

    /* renamed from: ﻏ */
    public final /* synthetic */ C4740 f32167;

    /* renamed from: ﻐ */
    public final /* synthetic */ C4431 f32168;

    /* renamed from: ﻛ */
    public final /* synthetic */ boolean f32169;

    /* renamed from: ｋ */
    public final /* synthetic */ List f32170;

    /* renamed from: ﾇ */
    public final /* synthetic */ C4671 f32171;

    /* renamed from: ﾒ */
    public final /* synthetic */ C4671 f32172;

    public ViewOnAttachStateChangeListenerC4209(C4864 c4864, C4671 c4671, C4671 c46712, List list, boolean z, C4431 c4431, C4740 c4740) {
        this.f32166 = c4864;
        this.f32172 = c4671;
        this.f32171 = c46712;
        this.f32170 = list;
        this.f32169 = z;
        this.f32168 = c4431;
        this.f32167 = c4740;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        m20695(this.f32172, view);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        m20695(this.f32171, view);
    }

    /* renamed from: ﾒ */
    public final void m20695(C4671 c4671, View view) {
        try {
            ArrayList m21061 = C4864.m21061(this.f32166, this.f32170, new Object[]{this, view});
            if (!this.f32169) {
                AbstractC3865n.m20533(new C4230(this, c4671, m21061));
                return;
            }
            C4431 c4431 = this.f32168;
            C4740 c4740 = this.f32167;
            c4671.getClass();
            c4671.m20968(c4431, c4431.f32835, c4740, m21061);
        } catch (Throwable th) {
            AbstractC4831.m21035(this.f32167.m21007(), StringFog.decrypt("tvgvcDFxGL3TxTNeNyUQsJvZKX43NDK7kuQ6eg84AqeW5DhtYzgfoJruOD8=\n", "84pdH0NRcdM=\n") + c4671.f33736, th, false);
        }
    }
}
