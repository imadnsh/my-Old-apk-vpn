package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.f0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3842f0 extends AbstractC4140 {

    /* renamed from: ﾒ */
    public final ArrayList f30772;

    public C3842f0(ArrayList arrayList) {
        this.f30772 = arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (super.equals(obj)) {
            return this.f30772.equals(((C3842f0) obj).f30772);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    public final int hashCode() {
        return this.f30772.hashCode() + (C3842f0.class.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(StringFog.decrypt("abJoag==\n", "H9MaSuZbT7I=\n"));
        sb.append(TextUtils.join(StringFog.decrypt("A4E=\n", "L6G9yeM78uc=\n"), this.f30772));
        return AbstractC4697.m20998("pg==\n", "napx5J3S/rc=\n", sb);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.AbstractC4140
    /* renamed from: ﾒ */
    public final C4574 mo20496(C4431 c4431, C4740 c4740) {
        List asList;
        Iterator it = this.f30772.iterator();
        while (it.hasNext()) {
            AbstractC4631 abstractC4631 = (AbstractC4631) it.next();
            C3839e0 c3839e0 = abstractC4631 instanceof C3839e0 ? (C3839e0) abstractC4631 : abstractC4631 instanceof C4254 ? ((C4254) abstractC4631).f32245 : null;
            if (c3839e0 != null && (asList = Arrays.asList(c3839e0.f30769)) != null) {
                Iterator it2 = asList.iterator();
                while (it2.hasNext()) {
                    c4431.f32837.put((String) it2.next(), null);
                }
            }
            abstractC4631.mo20495(c4431, c4740);
        }
        return new C4574(null);
    }
}
