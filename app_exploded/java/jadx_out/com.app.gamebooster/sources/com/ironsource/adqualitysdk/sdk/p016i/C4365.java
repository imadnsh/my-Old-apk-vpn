package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒨ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4365 {

    /* renamed from: ﻐ */
    public final List f32639;

    /* renamed from: ﻛ */
    public final boolean f32640;

    /* renamed from: ｋ */
    public final boolean f32641;

    /* renamed from: ﾇ */
    public final boolean f32642;

    /* renamed from: ﾒ */
    public final boolean f32643;

    public C4365(boolean z, boolean z2, boolean z3, boolean z4, ArrayList arrayList) {
        this.f32643 = z;
        this.f32642 = z2;
        this.f32641 = z3;
        this.f32640 = z4;
        this.f32639 = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4365.class != obj.getClass()) {
            return false;
        }
        C4365 c4365 = (C4365) obj;
        if (this.f32643 == c4365.f32643 && this.f32642 == c4365.f32642 && this.f32641 == c4365.f32641 && this.f32640 == c4365.f32640) {
            return this.f32639.equals(c4365.f32639);
        }
        return false;
    }

    public final int hashCode() {
        return this.f32639.hashCode() + ((((((((this.f32643 ? 1 : 0) * 31) + (this.f32642 ? 1 : 0)) * 31) + (this.f32641 ? 1 : 0)) * 31) + (this.f32640 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return StringFog.decrypt("df4YZuszQ+VS5Apm8ClA0lnjHn7tPUfzeuICdvgCS/RZ8x93/Xs=\n", "PJBrEplGLoA=\n") + this.f32643 + StringFog.decrypt("z0pBQh85gY2GDmxUMyyNioYOFQ==\n", "42ooMUdJ7v4=\n") + this.f32642 + StringFog.decrypt("7Q31gCg9cs+mSvmBLSxk26JF+ZdR\n", "wS2c82xYELo=\n") + this.f32641 + StringFog.decrypt("DJ5Znp/Ri7JT1XSIptWPr0XaDQ==\n", "IL4w7dKw7Ns=\n") + this.f32640 + StringFog.decrypt("K1GhLGU/EjF0TA==\n", "B3HSRQJRc10=\n") + this.f32639 + '}';
    }
}
