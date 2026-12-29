package com.google.android.gms.internal.ads;

import android.content.Context;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zznr {
    private final zzka zza;

    @Deprecated
    public zznr(Context context, zznn zznnVar) {
        this.zza = new zzka(context, zznnVar);
    }

    @Deprecated
    public final zznr zza(final zzabr zzabrVar) {
        zzka zzkaVar = this.zza;
        zzgvz.zzh(!zzkaVar.zzw);
        zzabrVar.getClass();
        zzkaVar.zze = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjx
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i = zzka.zzB;
                return zzabr.this;
            }
        };
        return this;
    }

    @Deprecated
    public final zznr zzb(final zzmg zzmgVar) {
        zzka zzkaVar = this.zza;
        zzgvz.zzh(!zzkaVar.zzw);
        zzmgVar.getClass();
        zzkaVar.zzf = new zzgwr() { // from class: com.google.android.gms.internal.ads.zzjy
            @Override // com.google.android.gms.internal.ads.zzgwr
            public final /* synthetic */ Object zza() {
                int i = zzka.zzB;
                return zzmg.this;
            }
        };
        return this;
    }

    @Deprecated
    public final zzns zzc() {
        zzka zzkaVar = this.zza;
        zzgvz.zzh(!zzkaVar.zzw);
        zzkaVar.zzw = true;
        return new zzns(zzkaVar);
    }
}
