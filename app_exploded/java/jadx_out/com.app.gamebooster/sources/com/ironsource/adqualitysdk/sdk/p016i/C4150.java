package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ד */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4150 extends C4645 {

    /* renamed from: ﻐ */
    public final AbstractC4631[] f31942;

    /* renamed from: ﻛ */
    public final AbstractC4631 f31943;

    public C4150(AbstractC4631 abstractC4631, String str, ArrayList arrayList, ArrayList arrayList2) {
        super(str, arrayList2);
        this.f31943 = abstractC4631;
        if (arrayList != null) {
            AbstractC4631[] abstractC4631Arr = new AbstractC4631[arrayList.size()];
            this.f31942 = abstractC4631Arr;
            arrayList.toArray(abstractC4631Arr);
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4645, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        C4150 c4150 = (C4150) obj;
        AbstractC4631 abstractC4631 = this.f31943;
        if (abstractC4631 == null ? c4150.f31943 == null : abstractC4631.equals(c4150.f31943)) {
            return Arrays.equals(this.f31942, c4150.f31942);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4645, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    public final int hashCode() {
        int hashCode = super.hashCode() * 31;
        AbstractC4631 abstractC4631 = this.f31943;
        return Arrays.hashCode(this.f31942) + ((hashCode + (abstractC4631 != null ? abstractC4631.hashCode() : 0)) * 31);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4645
    public final String toString() {
        return mo20685(this.f33644);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4645
    /* renamed from: ﾇ */
    public final String mo20685(Object[] objArr) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f31943);
        sb.append(StringFog.decrypt("pg==\n", "iKKFLO5+myE=\n"));
        sb.append(this.f33645);
        if (this.f31942 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(StringFog.decrypt("nw==\n", "o7+CrOmewpQ=\n"));
            sb2.append(AbstractC4631.m20924(this.f31942));
            str = AbstractC4697.m20998("pw==\n", "mSRntv+wHHg=\n", sb2);
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(StringFog.decrypt("Tg==\n", "ZmPP5h5osjc=\n"));
        sb.append(AbstractC4631.m20924(objArr));
        return AbstractC4697.m20998("Kw==\n", "AreEyzDfvMM=\n", sb);
    }

    @Override // com.ironsource.adqualitysdk.sdk.p016i.C4645, com.ironsource.adqualitysdk.sdk.p016i.AbstractC4631
    /* renamed from: ﾒ */
    public final C4574 mo20495(C4431 c4431, C4740 c4740) {
        C4671 c4671;
        C4574 m20968;
        ArrayList arrayList = new ArrayList();
        for (AbstractC4631 abstractC4631 : this.f33644) {
            arrayList.add(abstractC4631.m20925(c4431, c4740).f33461);
        }
        AbstractC4631 abstractC46312 = this.f31943;
        if ((abstractC46312 instanceof C3839e0) && ((C3839e0) abstractC46312).f30769.equals(StringFog.decrypt("Gtygs4U=\n", "aanQ1vdKtB8=\n"))) {
            C4671 m20749 = c4740.f34079.f32625.m20749(this.f33645);
            m20749.getClass();
            C4574 m209682 = m20749.m20968(c4431, c4431.f32835, c4740, arrayList);
            m209682.f33460 = false;
            return m209682;
        }
        Object obj = this.f31943.m20925(c4431, c4740).f33461;
        if (obj instanceof InterfaceC4189) {
            return new C4574(((InterfaceC4189) obj).mo20468(c4740, this.f33645, arrayList, c4740.f34075, c4431));
        }
        if (obj instanceof C4740) {
            synchronized (obj) {
                try {
                    C4740 c47402 = (C4740) obj;
                    String str = this.f33645;
                    if (str != null) {
                        c4671 = c47402.f34079.m20749(str);
                    } else {
                        c47402.getClass();
                        c4671 = null;
                    }
                    if (c4671 == null) {
                        throw new C3901z(c4740, c4431, this.f33645, StringFog.decrypt("ldFQ/vvLvma1wFfl4IW8Pr3GVvnmj/s=\n", "0KMikYnr2x4=\n") + this.f33645);
                    }
                    m20968 = c4671.m20968(c4431, c47402.f34078.f32835, c47402, arrayList);
                    m20968.f33460 = false;
                } finally {
                }
            }
            return m20968;
        }
        try {
            AbstractC4631[] abstractC4631Arr = this.f31942;
            Method m20863 = abstractC4631Arr != null ? AbstractC4492.m20863(obj, this.f33645, m20684(abstractC4631Arr, c4431, c4740)) : AbstractC4492.m20864(obj, this.f33645, (List) arrayList);
            if (m20863 == null) {
                arrayList.add(0, obj);
                return new C4574(c4740.f34077.mo20468(c4740, this.f33645, arrayList, c4740.f34075, c4431));
            }
            if (!Modifier.isPublic(m20863.getDeclaringClass().getModifiers())) {
                try {
                    m20863.setAccessible(true);
                } catch (RuntimeException unused) {
                }
            }
            return new C4574(m20863.invoke(obj, arrayList.toArray()));
        } catch (IllegalAccessException e) {
            e = e;
            throw new C4833(c4740, c4431, StringFog.decrypt("C6/BFI3cFakrvsYPlpIX8SO4xxOQmFA=\n", "Tt2ze//8cNE=\n") + this, e);
        } catch (InvocationTargetException e2) {
            e = e2;
            throw new C4833(c4740, c4431, StringFog.decrypt("C6/BFI3cFakrvsYPlpIX8SO4xxOQmFA=\n", "Tt2ze//8cNE=\n") + this, e);
        }
    }

    /* renamed from: ﾒ */
    public static ArrayList m20684(AbstractC4631[] abstractC4631Arr, C4431 c4431, C4740 c4740) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC4631 abstractC4631 : abstractC4631Arr) {
            arrayList.add((Class) abstractC4631.m20925(c4431, c4740).f33461);
        }
        return arrayList;
    }
}
