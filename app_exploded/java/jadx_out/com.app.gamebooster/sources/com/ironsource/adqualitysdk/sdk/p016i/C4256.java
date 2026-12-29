package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ন */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C4256 extends AbstractC4631 {

    /* renamed from: ﾒ */
    public final AbstractC4631[] f32246;

    public C4256(ArrayList arrayList) {
        AbstractC4631[] abstractC4631Arr = new AbstractC4631[arrayList.size()];
        this.f32246 = abstractC4631Arr;
        arrayList.toArray(abstractC4631Arr);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return Arrays.equals(this.f32246, ((C4256) obj).f32246);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        return Arrays.hashCode(this.f32246);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("Hw==\n", "RNchdj7Lrpc=\n"));
        sb.append(AbstractC4631.m20924(this.f32246));
        return AbstractC4697.m20998("zg==\n", "k2gHXfNLo04=\n", sb);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC4631 abstractC4631 : this.f32246) {
            arrayList.add(abstractC4631.m20925(c4431, c4740).f33461);
        }
        return new C4574(arrayList);
    }
}
