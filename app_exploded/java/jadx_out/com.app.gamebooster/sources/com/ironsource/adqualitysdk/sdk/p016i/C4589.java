package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ḻ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4589 {

    /* renamed from: ﾒ */
    public final ConcurrentHashMap f33482 = new ConcurrentHashMap();

    /* renamed from: ﾒ */
    public final byte[] m20886() {
        C4595 c4595 = (C4595) this.f33482.get(1);
        if (c4595 != null) {
            byte[] m20889 = c4595.m20889();
            byte[] bArr = new byte[m20889.length];
            System.arraycopy(m20889, 0, bArr, 0, m20889.length);
            return bArr;
        }
        throw new IllegalArgumentException(StringFog.decrypt("Nhlr3W9J3VwKViDLcxvNVg0YL45sVNkZExMyjkN/kRk=\n", "eHZLrgo7qzk=\n") + 1);
    }
}
