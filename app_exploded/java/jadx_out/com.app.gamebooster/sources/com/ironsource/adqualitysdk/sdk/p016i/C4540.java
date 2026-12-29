package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵄ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C4540 {

    /* renamed from: ｋ */
    public final List f33290;

    /* renamed from: ﾇ */
    public final boolean f33291;

    /* renamed from: ﾒ */
    public final boolean f33292;

    public C4540(boolean z, boolean z2, ArrayList arrayList) {
        this.f33292 = z;
        this.f33291 = z2;
        this.f33290 = Collections.unmodifiableList(new ArrayList(arrayList));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4540.class != obj.getClass()) {
            return false;
        }
        C4540 c4540 = (C4540) obj;
        if (this.f33292 == c4540.f33292 && this.f33291 == c4540.f33291) {
            return this.f33290.equals(c4540.f33290);
        }
        return false;
    }

    public final int hashCode() {
        return this.f33290.hashCode() + ((((this.f33292 ? 1 : 0) * 31) + (this.f33291 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return StringFog.decrypt("OR1SnsaQS+QIBlSF7Kda8h4eSZHrhm3uBAZYjr8=\n", "a3I96oL1P4E=\n") + this.f33292 + StringFog.decrypt("MBkj+SD0pGV9TSX4WA==\n", "HDlKimWZ0Qk=\n") + this.f33291 + StringFog.decrypt("SAblzsC2l8IXGw==\n", "ZCaWp6fY9q4=\n") + this.f33290 + '}';
    }
}
