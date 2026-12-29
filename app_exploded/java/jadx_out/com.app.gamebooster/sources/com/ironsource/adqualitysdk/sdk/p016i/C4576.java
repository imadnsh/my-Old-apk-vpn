package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵩ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4576 extends AbstractRunnableC4637 {

    /* renamed from: ｋ */
    public final /* synthetic */ C4567 f33463;

    /* renamed from: ﾇ */
    public final /* synthetic */ String f33464;

    public C4576(C4567 c4567, String str) {
        this.f33463 = c4567;
        this.f33464 = str;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        C3989 c3989 = this.f33463.f33450;
        boolean isEmpty = TextUtils.isEmpty(this.f33464);
        if (isEmpty) {
            C4510 c4510 = c3989.f31353.f31350.f31156.f31148.f34402;
            String decrypt = StringFog.decrypt("J4JZNS3YTJUymms3ZtA=\n", "Qe44UgO+Jec=\n");
            String decrypt2 = StringFog.decrypt("Qdq6Vd8=\n", "J7vWJrrqlQY=\n");
            c4510.getClass();
            C4510.m20869().post(new C4531(c4510, decrypt, decrypt2));
        }
        AbstractC3865n.m20533(new C3995(c3989, isEmpty));
    }
}
