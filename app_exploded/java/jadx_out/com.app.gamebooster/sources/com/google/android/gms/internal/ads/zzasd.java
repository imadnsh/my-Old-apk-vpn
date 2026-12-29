package com.google.android.gms.internal.ads;

import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzasd {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private String zze;

    public zzasd(int i, int i2, int i3) {
        this.zza = i != Integer.MIN_VALUE ? AbstractC0804Lz.m4590g(i, "/", new StringBuilder(String.valueOf(i).length() + 1)) : "";
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = Integer.MIN_VALUE;
        this.zze = "";
    }

    private final void zzd() {
        if (this.zzd == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public final void zza() {
        int i = this.zzd;
        int i2 = i == Integer.MIN_VALUE ? this.zzb : i + this.zzc;
        this.zzd = i2;
        String str = this.zza;
        this.zze = AbstractC13186t92.m34591i(i2, str, new StringBuilder(str.length() + String.valueOf(i2).length()));
    }

    public final int zzb() {
        zzd();
        return this.zzd;
    }

    public final String zzc() {
        zzd();
        return this.zze;
    }
}
