package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzhqd {
    private final Class zza;
    private final Class zzb;

    public /* synthetic */ zzhqd(Class cls, Class cls2, byte[] bArr) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhqd)) {
            return false;
        }
        zzhqd zzhqdVar = (zzhqd) obj;
        return zzhqdVar.zza.equals(this.zza) && zzhqdVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Objects.hash(this.zza, this.zzb);
    }

    public final String toString() {
        Class cls = this.zzb;
        String simpleName = this.zza.getSimpleName();
        String simpleName2 = cls.getSimpleName();
        return GD0.m2530l(simpleName, " with primitive type: ", new StringBuilder(simpleName.length() + 22 + simpleName2.length()), simpleName2);
    }
}
