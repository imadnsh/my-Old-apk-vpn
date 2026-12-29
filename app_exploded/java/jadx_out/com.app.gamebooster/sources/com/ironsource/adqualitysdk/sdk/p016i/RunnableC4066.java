package com.ironsource.adqualitysdk.sdk.p016i;

import android.webkit.WebView;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.υ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class RunnableC4066 implements Runnable {

    /* renamed from: ﻛ */
    public final /* synthetic */ AbstractC4052 f31720;

    /* renamed from: ｋ */
    public final /* synthetic */ JSONObject f31721;

    /* renamed from: ﾇ */
    public final /* synthetic */ ArrayList f31722;

    /* renamed from: ﾒ */
    public final /* synthetic */ Object f31723;

    public RunnableC4066(AbstractC4052 abstractC4052, Object obj, ArrayList arrayList, JSONObject jSONObject) {
        this.f31720 = abstractC4052;
        this.f31723 = obj;
        this.f31722 = arrayList;
        this.f31721 = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31720.m20633(this.f31723, this.f31722);
        AbstractC4052.m20630(this.f31720, this.f31721, (WebView) this.f31722.get(0), this.f31723);
    }
}
