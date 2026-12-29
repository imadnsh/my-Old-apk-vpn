package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzadr {
    private final Context zza;
    private boolean zzb;
    private zzwh zzc = zzwh.zzb;
    private final zzvs zzd;
    private Handler zze;
    private zzaff zzf;

    public zzadr(Context context) {
        this.zza = context;
        this.zzd = new zzvm(context, null, null);
    }

    public final zzadr zza(zzwh zzwhVar) {
        this.zzc = zzwhVar;
        return this;
    }

    public final zzadr zzb(Handler handler) {
        this.zze = handler;
        return this;
    }

    public final zzadr zzc(zzaff zzaffVar) {
        this.zzf = zzaffVar;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        if (r3.zzf != null) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.ads.zzadu zzd() {
        /*
            r3 = this;
            boolean r0 = r3.zzb
            r1 = 1
            r0 = r0 ^ r1
            com.google.android.gms.internal.ads.zzgvz.zzh(r0)
            android.os.Handler r0 = r3.zze
            if (r0 != 0) goto L12
            com.google.android.gms.internal.ads.zzaff r2 = r3.zzf
            if (r2 == 0) goto L10
            goto L12
        L10:
            r2 = r1
            goto L1a
        L12:
            r2 = 0
            if (r0 == 0) goto L1a
            com.google.android.gms.internal.ads.zzaff r0 = r3.zzf
            if (r0 == 0) goto L1a
            goto L10
        L1a:
            com.google.android.gms.internal.ads.zzgvz.zzh(r2)
            r3.zzb = r1
            com.google.android.gms.internal.ads.zzadu r0 = new com.google.android.gms.internal.ads.zzadu
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzadr.zzd():com.google.android.gms.internal.ads.zzadu");
    }

    public final /* synthetic */ Context zze() {
        return this.zza;
    }

    public final /* synthetic */ zzwh zzf() {
        return this.zzc;
    }

    public final /* synthetic */ zzvs zzg() {
        return this.zzd;
    }

    public final /* synthetic */ Handler zzh() {
        return this.zze;
    }

    public final /* synthetic */ zzaff zzi() {
        return this.zzf;
    }
}
