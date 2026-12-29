package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ڹ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4215 extends AbstractRunnableC4637 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4210 f32182;

    public C4215(C4210 c4210) {
        this.f32182 = c4210;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.ironsource.adqualitysdk.sdk.i.ڕ] */
    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C4210 c4210 = this.f32182;
        C4145 c4145 = c4210.f32173;
        Context context = c4210.f32177;
        ArrayList arrayList = c4210.f32176;
        ArrayList arrayList2 = c4210.f32175;
        C4223 c4223 = c4210.f32174;
        String str = C4145.f31922;
        c4145.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC3992 abstractC3992 = (AbstractC3992) arrayList.remove(0);
        String str2 = (String) arrayList2.remove(0);
        if (!arrayList.isEmpty()) {
            c4223 = new C4210(c4145, context, arrayList, arrayList2, c4223);
        }
        AbstractC3865n.m20532(new C4200(c4145, str2, context, abstractC3992, c4223));
    }
}
