package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class zziee {
    @Deprecated
    public zziee() {
    }

    public final String toString() {
        try {
            StringBuilder sb = new StringBuilder();
            zzifc zzifcVar = new zzifc(zziex.zza(sb));
            zzifcVar.zza(zziej.LENIENT);
            zziey.zza.zza(zzifcVar, this);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public String zzd() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public final zzieg zze() {
        if (this instanceof zzieg) {
            return (zzieg) this;
        }
        throw new IllegalStateException("Not a JSON Object: ".concat(toString()));
    }

    public final zzied zzf() {
        if (this instanceof zzied) {
            return (zzied) this;
        }
        throw new IllegalStateException("Not a JSON Array: ".concat(toString()));
    }

    public final zziei zzg() {
        if (this instanceof zziei) {
            return (zziei) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: ".concat(toString()));
    }
}
