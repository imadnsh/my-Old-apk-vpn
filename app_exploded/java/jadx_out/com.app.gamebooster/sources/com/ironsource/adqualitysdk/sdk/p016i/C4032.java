package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.MA2;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ˍ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4032 extends AbstractC4183 {

    /* renamed from: ｋ */
    public final AbstractC4631 f31568;

    public C4032(AbstractC4631 abstractC4631, AbstractC4631 abstractC46312, AbstractC4631 abstractC46313) {
        super(abstractC4631, abstractC46312);
        this.f31568 = abstractC46313;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4183, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC4631 abstractC4631 = this.f31568;
        AbstractC4631 abstractC46312 = ((C4032) obj).f31568;
        return abstractC4631 != null ? abstractC4631.equals(abstractC46312) : abstractC46312 == null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4183, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        int hashCode = super.hashCode() * 31;
        AbstractC4631 abstractC4631 = this.f31568;
        return hashCode + (abstractC4631 != null ? abstractC4631.hashCode() : 0);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4183
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        MA2.m4668q(super.toString(), "6mVT\n", sb, "ylhzKh2Svuk=\n");
        sb.append(this.f31568.toString());
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4574 m20925 = this.f32124.m20925(c4431, c4740);
        C4574 m209252 = this.f31568.m20925(c4431, c4740);
        try {
            Object obj = this.f32125.m20925(c4431, c4740).f33461;
            if (obj instanceof JSONObject) {
                ((JSONObject) obj).put((String) m20925.f33461, m209252.f33461);
                return m209252;
            }
            if (obj instanceof JSONArray) {
                ((JSONArray) obj).put(m20925.m20884().intValue(), m209252.f33461);
                return m209252;
            }
            if (obj instanceof Map) {
                ((Map) obj).put(m20925.f33461, m209252.f33461);
                return m209252;
            }
            if (obj instanceof List) {
                ((List) obj).set(m20925.m20884().intValue(), m209252.f33461);
                return m209252;
            }
            if (obj.getClass().isArray()) {
                ((Object[]) obj)[m20925.m20884().intValue()] = m209252.f33461;
                return m209252;
            }
            throw new C4833(c4740, c4431, StringFog.decrypt("0X+Ze/ncG8/1YZ51/5UQ3rR+nnb4nwzQ5HnLZP6IXtzsfZlx+I8X1votzA==\n", "lA3rFIv8frk=\n") + this + StringFog.decrypt("ZWAT5eQwFEklekf+tjwOQmIBbrH5J11GLHpG/+U8DVctKEf08mkSRSg/UOW2\n", "QlozkZZJfSc=\n") + obj, null);
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("uXJ2k5yn8AOdbHGdmu77EtxzcZ6d5OccjHQkjJvztRCEcHaZnfT8GpIgIw==\n", "/AAE/O6HlXU=\n"));
            sb.append(this);
            throw new C4833(c4740, c4431, AbstractC4697.m20998("1A==\n", "8/+ku5aO/SA=\n", sb), e);
        }
    }
}
