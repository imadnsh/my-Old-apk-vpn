package com.google.android.gms.internal.measurement;

import p000.AbstractC13622vs0;
import p000.C12059mG1;
import p000.InterfaceC8824De0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzpj {
    private final InterfaceC8824De0 zza;
    private final AbstractC13622vs0 zzb;
    private boolean zzc;

    public zzpj(InterfaceC8824De0 interfaceC8824De0) {
        int i = AbstractC13622vs0.f59376c;
        this.zzb = C12059mG1.f52299j;
        this.zzc = false;
        this.zza = interfaceC8824De0;
    }

    public final zzpj zza() {
        this.zzc = true;
        return this;
    }

    public final zzph zzb() {
        return new zzpi(new zzon(this.zza, false, false, this.zzc, false, this.zzb), null);
    }
}
