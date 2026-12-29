package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒬ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4369 extends AbstractRunnableC4637 {

    /* renamed from: ﱡ */
    public final /* synthetic */ C4145 f32645;

    /* renamed from: ﺙ */
    public final /* synthetic */ C4175 f32646;

    /* renamed from: ﻏ */
    public final /* synthetic */ LinkedHashMap f32647;

    /* renamed from: ﻐ */
    public final /* synthetic */ List f32648;

    /* renamed from: ﻛ */
    public final /* synthetic */ String f32649;

    /* renamed from: ｋ */
    public final /* synthetic */ Context f32650;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f32651;

    public C4369(C4145 c4145, String str, Context context, String str2, List list, LinkedHashMap linkedHashMap, C4175 c4175) {
        this.f32645 = c4145;
        this.f32651 = str;
        this.f32650 = context;
        this.f32649 = str2;
        this.f32648 = list;
        this.f32647 = linkedHashMap;
        this.f32646 = c4175;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        AbstractC4622 m20895 = AbstractC4622.m20895();
        String str = this.f32651;
        String str2 = this.f32645.f31926;
        C4380 c4380 = (C4380) ((C4623) m20895).mo20911().get(str);
        if (c4380 != null && c4380.m20756(str2)) {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            this.f32645.m20681(this.f32651, jsonObjectInit);
            C4145.m20665(this.f32645).put(this.f32651, jsonObjectInit);
            AbstractC3865n.m20535(new C4370(this), AbstractC4622.m20895().mo20912());
            return;
        }
        C4145 c4145 = this.f32645;
        Context context = this.f32650;
        String str3 = this.f32649;
        String str4 = this.f32651;
        List list = this.f32648;
        C4371 c4371 = new C4371(this);
        c4145.getClass();
        AbstractC3865n.m20536(new C4353(c4145, str4, context, str3, list, c4371));
    }
}
