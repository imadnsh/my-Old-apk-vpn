package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.apache.commons.p027io.IOUtils;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᚁ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4494 extends AbstractC4778 {

    /* renamed from: ﾇ */
    public final AbstractC4140[] f33023;

    public C4494(ArrayList arrayList, byte b) {
        super(b);
        AbstractC4140[] abstractC4140Arr = new AbstractC4140[arrayList.size()];
        this.f33023 = abstractC4140Arr;
        arrayList.toArray(abstractC4140Arr);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return Arrays.equals(this.f33023, ((C4494) obj).f33023);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final int hashCode() {
        return Arrays.hashCode(this.f33023);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("rzo=\n", "1DAtlHqbBls=\n"));
        for (AbstractC4140 abstractC4140 : this.f33023) {
            byte b = this.f34199;
            for (int i = 0; i < b; i++) {
                sb.append("  ");
            }
            sb.append(abstractC4140.toString());
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        int i2 = this.f34199 - 1;
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
        sb.append(StringFog.decrypt("IQ==\n", "XGeIplefFOU=\n"));
        return sb.toString();
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final C4574 mo20496(C4431 c4431, C4740 c4740) {
        C4574 c4574 = new C4574(null);
        C4431 c44312 = new C4431(new HashMap(), c4431, false);
        int i = c4431.f32829;
        c4431.f32829 = 0;
        for (AbstractC4140 abstractC4140 : this.f33023) {
            c4574 = abstractC4140.m20663(c44312, c4740);
            if (c4574.f33460 || c4574.f33459 || c4574.f33458) {
                c4431.f32829 = i;
                return c4574;
            }
            c4431.f32829++;
        }
        c4431.f32829 = i;
        return c4574;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20521() {
        int i = 2;
        for (AbstractC4140 abstractC4140 : this.f33023) {
            i += abstractC4140.mo20521();
        }
        return i;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final int mo20522(C4431 c4431) {
        int i = 1;
        for (int i2 = 0; i2 < c4431.f32829; i2++) {
            i += this.f33023[i2].mo20521();
        }
        return i;
    }
}
