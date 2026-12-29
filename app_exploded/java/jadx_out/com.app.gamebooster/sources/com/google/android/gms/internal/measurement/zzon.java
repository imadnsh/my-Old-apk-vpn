package com.google.android.gms.internal.measurement;

import android.content.Context;
import p000.AbstractC13622vs0;
import p000.InterfaceC8824De0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzon {
    private final InterfaceC8824De0 zza;
    private final boolean zzb;
    private final AbstractC13622vs0 zzc;
    private volatile String zzd = null;

    public zzon(InterfaceC8824De0 interfaceC8824De0, boolean z, boolean z2, boolean z3, boolean z4, AbstractC13622vs0 abstractC13622vs0) {
        this.zza = interfaceC8824De0;
        this.zzb = z3;
        this.zzc = abstractC13622vs0;
    }

    public final String zza(Context context) {
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        String str2 = (String) this.zza.apply(context);
        this.zzd = str2;
        return str2;
    }

    public final boolean zzb() {
        return this.zzb;
    }

    public final AbstractC13622vs0 zzc() {
        return this.zzc;
    }
}
