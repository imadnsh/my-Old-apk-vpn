package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzakp implements zzao {
    public final float zza;
    public final int zzb;

    public zzakp(float f, int i) {
        this.zza = f;
        this.zzb = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzakp.class == obj.getClass()) {
            zzakp zzakpVar = (zzakp) obj;
            if (this.zza == zzakpVar.zza && this.zzb == zzakpVar.zzb) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC8432xM.m35716b(this.zza, IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31) + this.zzb;
    }

    public final String toString() {
        float f = this.zza;
        int length = String.valueOf(f).length();
        int i = this.zzb;
        StringBuilder sb = new StringBuilder(length + 47 + String.valueOf(i).length());
        sb.append("smta: captureFrameRate=");
        sb.append(f);
        sb.append(", svcTemporalLayerCount=");
        sb.append(i);
        return sb.toString();
    }
}
