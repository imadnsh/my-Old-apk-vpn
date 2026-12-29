package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhow {
    private HashMap zza = new HashMap();

    public final zzhox zza() {
        if (this.zza == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        zzhox zzhoxVar = new zzhox(Collections.unmodifiableMap(this.zza), null);
        this.zza = null;
        return zzhoxVar;
    }
}
