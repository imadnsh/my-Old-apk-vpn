package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ｚ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4856 extends AbstractRunnableC4637 {

    /* renamed from: ﻛ */
    public final /* synthetic */ C4799 f34375;

    /* renamed from: ｋ */
    public final /* synthetic */ C4679 f34376;

    /* renamed from: ﾇ */
    public final /* synthetic */ int f34377;

    public C4856(C4799 c4799, int i, C4679 c4679) {
        this.f34375 = c4799;
        this.f34377 = i;
        this.f34376 = c4679;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20469() {
        HashMap hashMap;
        ArrayList arrayList = new ArrayList();
        C4799 c4799 = this.f34375;
        C4510 c4510 = c4799.f34256;
        String m4595l = AbstractC0804Lz.m4595l(c4799.f34257, StringFog.decrypt("lA==\n", "vlmVksWxVwg=\n"), new StringBuilder());
        int i = this.f34377;
        C4112 c4112 = c4510.f33041;
        c4112.getClass();
        try {
            HashMap m20637 = c4112.f31850.m20637(m4595l, i);
            hashMap = new HashMap();
            for (String str : m20637.keySet()) {
                String str2 = (String) m20637.get(str);
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    try {
                        hashMap.put(str, c4112.f31851.m20654(str2));
                    } catch (C4120 unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
            hashMap = null;
        }
        for (String str3 : hashMap.values()) {
            try {
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str3);
                arrayList.add(new C4868(jsonObjectInit.optString(StringFog.decrypt("RPDDWA==\n", "MYWqPNdDw8I=\n")), jsonObjectInit.getJSONObject(StringFog.decrypt("vhchYNVIPBQ=\n", "znhSFJEpSHU=\n"))));
            } catch (Exception unused3) {
                AbstractC4050.m20627(C4799.m21028(this.f34375), StringFog.decrypt("O2hRKH22C/0KaFUl\n", "eAkyQBjlf5I=\n"), MA2.m4662k("BCFbSf+uIctnLVxA+rRjnyQvTU3+pCbaMStAUbXgdcs1J0BCu7Zn0zIrFAU=\n", "R04uJZvABr8=\n", str3), null, null, true);
            }
        }
        AbstractC3865n.m20533(new C4865(this, arrayList));
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractRunnableC4637
    /* renamed from: ﾒ */
    public final void mo20717(Throwable th) {
        super.mo20717(th);
        AbstractC3865n.m20533(new C4862(this));
    }
}
