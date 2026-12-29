package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ˑ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4036 extends AbstractC4183 {
    public C4036(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312) {
        super(abstractC4631, abstractC46312);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4574 m20925 = this.f32124.m20925(c4431, c4740);
        Object obj = this.f32125.m20925(c4431, c4740).f33461;
        if (obj instanceof JSONObject) {
            return new C4574(((JSONObject) obj).opt((String) m20925.f33461));
        }
        if (obj instanceof JSONArray) {
            return new C4574(((JSONArray) obj).opt(m20925.m20884().intValue()));
        }
        if (obj instanceof Map) {
            return new C4574(((Map) obj).get(m20925.f33461));
        }
        if (obj instanceof List) {
            return new C4574(((List) obj).get(m20925.m20884().intValue()));
        }
        if (obj.getClass().isArray()) {
            return new C4574(((Object[]) obj)[m20925.m20884().intValue()]);
        }
        throw new C4833(c4740, c4431, StringFog.decrypt("LKJv8jU/nL4IvGj8M3aXr0mjaP80fIuhGaQ9+iJr2a0RoG/4NGyQpwfwOg==\n", "adAdnUcf+cg=\n") + this + StringFog.decrypt("UqBrYpzGJXYSuj95zso/fVXBFjaB0Wx5G7o+eJ3KPGga6D9zip8jeh//KGLO\n", "dZpLFu6/TBg=\n") + obj, null);
    }
}
