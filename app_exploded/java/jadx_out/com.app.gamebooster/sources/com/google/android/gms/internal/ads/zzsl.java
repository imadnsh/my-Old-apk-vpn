package com.google.android.gms.internal.ads;

import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzsl extends Exception {
    public final int zza;
    public final boolean zzb;
    public final zzv zzc;

    public zzsl(int i, zzv zzvVar, boolean z) {
        super(AbstractC13186t92.m34591i(i, "AudioTrack write failed: ", new StringBuilder(String.valueOf(i).length() + 25)));
        this.zzb = z;
        this.zza = i;
        this.zzc = zzvVar;
    }
}
