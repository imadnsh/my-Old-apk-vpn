package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Iterator;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ἷ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4633 implements InterfaceC4135 {

    /* renamed from: ﾒ */
    public final /* synthetic */ C4632 f33620;

    public C4633(C4632 c4632) {
        this.f33620 = c4632;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4135
    /* renamed from: ﾒ */
    public final void mo20661(C4413 c4413) {
        C4416 c4416 = c4413.f32804;
        int i = c4416.f32809;
        String str = c4416.f32808;
        if (i >= 200 && i <= 299) {
            String decrypt = StringFog.decrypt("CBE8zoki5rA6\n", "SX9dovBWj9M=\n");
            AbstractC4050.m20626(decrypt, decrypt, StringFog.decrypt("hZBTsmo9tBahnELheD21BrGPSPx4eOcFrY0H4W5zoya0mknmKg==\n", "wv8nkgsdx2M=\n"), this.f33620.f33619, true);
            Iterator it = this.f33620.f33618.iterator();
            while (it.hasNext()) {
                C4487 c4487 = (C4487) it.next();
                C4799 c4799 = this.f33620.f33616.f33015;
                C4868 c4868 = c4487.f32994;
                c4799.getClass();
                C4510.m20869().post(new C4803(c4799, c4868));
            }
            AbstractC3865n.m20532(new C4669(this, c4413));
            return;
        }
        if (i == 403) {
            synchronized (this.f33620.f33616) {
                try {
                    Iterator it2 = this.f33620.f33616.f33009.iterator();
                    while (it2.hasNext()) {
                        AbstractC3865n.m20532(new C4675((C4105) it2.next()));
                    }
                } finally {
                }
            }
        } else {
            AbstractC4050.m20625(StringFog.decrypt("C8Zn8y6yvNQ5\n", "SqgGn1fG1bc=\n"), StringFog.decrypt("oVKDFHmhTBuVHZkUY70FAoBSgBYtvkwBmh2dFGOtYAOXU5pfLY5KAdJPiwJ9pksGlwfO\n", "8j3ucQ3JJXU=\n") + i + " " + str);
        }
        AbstractC3865n.m20532(new C4664(this, c4413, i, str));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4135
    /* renamed from: ﾒ */
    public final void mo20662(C4413 c4413, String str) {
        AbstractC3865n.m20532(new C4661(this, c4413, str));
    }
}
