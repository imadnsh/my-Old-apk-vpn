package com.ironsource.adqualitysdk.sdk.p016i;

import android.content.Context;
import com.applovin.communicator.AppLovinCommunicator;
import java.util.ArrayList;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᐵ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4341 implements InterfaceC4077 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4266 f32549;

    public C4341(C4266 c4266) {
        this.f32549 = c4266;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4077
    /* renamed from: ﾒ */
    public final Object mo20459(ArrayList arrayList, C4293 c4293) {
        C4266 c4266 = this.f32549;
        Context context = (Context) arrayList.get(0);
        String str = (String) arrayList.get(1);
        String str2 = (String) arrayList.get(2);
        c4266.getClass();
        AppLovinCommunicator.getInstance(context).subscribe(new C4289(str), str2);
        return null;
    }
}
