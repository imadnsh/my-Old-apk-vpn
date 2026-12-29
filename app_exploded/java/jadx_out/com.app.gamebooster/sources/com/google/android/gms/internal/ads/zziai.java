package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zziai extends zziac {
    private final zziaf zza;
    private final zziag zzb;
    private final zziah zzc;

    private zziai(zziaf zziafVar, int i, zziag zziagVar, zziah zziahVar) {
        this.zza = zziafVar;
        this.zzb = zziagVar;
        this.zzc = zziahVar;
    }

    public static zziai zzb(zziah zziahVar) {
        return new zziai(zziaf.zza, 64, zziag.zza, zziahVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zziai)) {
            return false;
        }
        zziai zziaiVar = (zziai) obj;
        return zziaiVar.zza == this.zza && zziaiVar.zzb == this.zzb && zziaiVar.zzc == this.zzc;
    }

    public final int hashCode() {
        return Objects.hash(zziai.class, this.zza, 64, this.zzb, this.zzc);
    }

    public final String toString() {
        String zziafVar = this.zza.toString();
        int length = zziafVar.length();
        String zziagVar = this.zzb.toString();
        int length2 = zziagVar.length();
        String zziahVar = this.zzc.toString();
        StringBuilder sb = new StringBuilder(length + 12 + length2 + 20 + zziahVar.length());
        AbstractC8323vk.m35210u(sb, "SLH-DSA-", zziafVar, "-128", zziagVar);
        return AbstractC0804Lz.m4595l(" instance, variant: ", zziahVar, sb);
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzc != zziah.zzb;
    }
}
