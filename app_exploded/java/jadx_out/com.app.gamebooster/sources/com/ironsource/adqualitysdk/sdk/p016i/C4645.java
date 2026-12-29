package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.Ῑ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C4645 extends AbstractC4631 {

    /* renamed from: ｋ */
    public static final String f33643 = StringFog.decrypt("1Qud\n", "uWT6Y8el8y8=\n");

    /* renamed from: ﾇ */
    public final AbstractC4631[] f33644;

    /* renamed from: ﾒ */
    public final String f33645;

    public C4645(String str, ArrayList arrayList) {
        this.f33645 = AbstractC4016.m20615(str);
        AbstractC4631[] abstractC4631Arr = new AbstractC4631[arrayList.size()];
        this.f33644 = abstractC4631Arr;
        arrayList.toArray(abstractC4631Arr);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C4645 c4645 = (C4645) obj;
        if (this.f33645.equals(c4645.f33645)) {
            return Arrays.equals(this.f33644, c4645.f33644);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public int hashCode() {
        String str = this.f33645;
        return Arrays.hashCode(this.f33644) + ((str != null ? str.hashCode() : 0) * 31);
    }

    public String toString() {
        return mo20685(this.f33644);
    }

    /* renamed from: ﾇ */
    public String mo20685(Object[] objArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f33645);
        sb.append(StringFog.decrypt("lQ==\n", "vScSt84d+TU=\n"));
        sb.append(AbstractC4631.m20924(objArr));
        return AbstractC4697.m20998("oA==\n", "iTVUB+S5lNI=\n", sb);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4671 c4671;
        ArrayList arrayList = new ArrayList();
        for (AbstractC4631 abstractC4631 : this.f33644) {
            arrayList.add(abstractC4631.m20925(c4431, c4740).f33461);
        }
        if (this.f33645.equals(f33643)) {
            AbstractC4455.m20810(StringFog.decrypt("fqtKDpN6Ew==\n", "LfkGUd81VN0=\n"), c4740.m21007() + StringFog.decrypt("dXM=\n", "T1Pu/9eG0Ko=\n") + arrayList.get(0), null, null);
            return new C4574(null);
        }
        try {
            c4671 = (C4671) c4431.m20774(this.f33645);
        } catch (Exception unused) {
            c4671 = null;
        }
        if (c4671 != null) {
            C4574 m20968 = c4671.m20968(c4431, c4431.f32835, c4740, arrayList);
            return m20968 != null ? new C4574(m20968.f33461) : new C4574(null);
        }
        C4671 m20749 = c4740.f34079.m20749(this.f33645);
        if (m20749 == null) {
            return new C4574(c4740.f34077.mo20468(c4740, this.f33645, arrayList, c4740.f34075, c4431));
        }
        C4574 m209682 = m20749.m20968(c4431, c4431.f32835, c4740, arrayList);
        m209682.f33460 = false;
        return m209682;
    }
}
