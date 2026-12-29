package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhjz {
    private zzhkb zza;
    private String zzb;
    private zzhka zzc;
    private zzhhq zzd;

    private zzhjz() {
        throw null;
    }

    public final zzhjz zza(zzhkb zzhkbVar) {
        this.zza = zzhkbVar;
        return this;
    }

    public final zzhjz zzb(String str) {
        this.zzb = str;
        return this;
    }

    public final zzhjz zzc(zzhka zzhkaVar) {
        this.zzc = zzhkaVar;
        return this;
    }

    public final zzhjz zzd(zzhhq zzhhqVar) {
        this.zzd = zzhhqVar;
        return this;
    }

    public final zzhkc zze() throws GeneralSecurityException {
        if (this.zza == null) {
            this.zza = zzhkb.zzb;
        }
        if (this.zzb == null) {
            throw new GeneralSecurityException("kekUri must be set");
        }
        zzhka zzhkaVar = this.zzc;
        if (zzhkaVar == null) {
            throw new GeneralSecurityException("dekParsingStrategy must be set");
        }
        zzhhq zzhhqVar = this.zzd;
        if (zzhhqVar == null) {
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        }
        if (zzhhqVar.zza()) {
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        }
        if ((zzhkaVar.equals(zzhka.zza) && (zzhhqVar instanceof zzhit)) || ((zzhkaVar.equals(zzhka.zzc) && (zzhhqVar instanceof zzhji)) || ((zzhkaVar.equals(zzhka.zzb) && (zzhhqVar instanceof zzhle)) || ((zzhkaVar.equals(zzhka.zzd) && (zzhhqVar instanceof zzhic)) || ((zzhkaVar.equals(zzhka.zze) && (zzhhqVar instanceof zzhik)) || (zzhkaVar.equals(zzhka.zzf) && (zzhhqVar instanceof zzhjc))))))) {
            return new zzhkc(this.zza, this.zzb, this.zzc, this.zzd, null);
        }
        String zzhkaVar2 = this.zzc.toString();
        String valueOf = String.valueOf(this.zzd);
        StringBuilder sb = new StringBuilder(valueOf.length() + zzhkaVar2.length() + 67 + 1);
        AbstractC8323vk.m35210u(sb, "Cannot use parsing strategy ", zzhkaVar2, " when new keys are picked according to ", valueOf);
        sb.append(".");
        throw new GeneralSecurityException(sb.toString());
    }

    public /* synthetic */ zzhjz(byte[] bArr) {
    }
}
