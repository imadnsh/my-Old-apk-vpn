package com.ironsource.adqualitysdk.sdk.p016i;

import android.app.Activity;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒃ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4349 implements InterfaceC4216 {

    /* renamed from: ﾇ */
    public final /* synthetic */ C4740 f32568;

    /* renamed from: ﾒ */
    public final /* synthetic */ ArrayList f32569;

    public C4349(C4740 c4740, ArrayList arrayList) {
        this.f32568 = c4740;
        this.f32569 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4216
    /* renamed from: ﾇ */
    public final void mo20696(Activity activity) {
        String decrypt = StringFog.decrypt("euv+YkZLhPpw9sxiV1uT\n", "FYW4DSU+96g=\n");
        if (C4740.m21005(this.f32568, activity, this.f32569)) {
            String m4662k = MA2.m4662k("3ce+WBFndyHQ3r1qG2pnILI=\n", "nLfOHn4EAlI=\n", decrypt);
            C4740.m21004(this.f32568, m4662k, true, false, Collections.singletonList(activity));
            AbstractC3865n.m20533(new C4390(this, m4662k, activity));
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.InterfaceC4216
    /* renamed from: ﾒ */
    public final void mo20697(Activity activity) {
        String decrypt = StringFog.decrypt("IdBdX884HsMhzW8=\n", "Tr4bMKxNbY8=\n");
        if (C4740.m21005(this.f32568, activity, this.f32569)) {
            String m4662k = MA2.m4662k("3ce+WBFndyHQ3r1qG2pnILI=\n", "nLfOHn4EAlI=\n", decrypt);
            C4740.m21004(this.f32568, m4662k, true, false, Collections.singletonList(activity));
            AbstractC3865n.m20533(new C4390(this, m4662k, activity));
        }
    }
}
