package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzajd extends zzajc {
    private final zzey zzb;
    private final zzey zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;

    public zzajd(zzaia zzaiaVar) {
        super(zzaiaVar);
        this.zzb = new zzey(zzgv.zza);
        this.zzc = new zzey(4);
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zza(zzey zzeyVar) throws zzajb {
        int zzs = zzeyVar.zzs();
        int i = zzs >> 4;
        int i2 = zzs & 15;
        if (i2 != 7) {
            throw new zzajb(AbstractC13186t92.m34591i(i2, "Video format not supported: ", new StringBuilder(String.valueOf(i2).length() + 28)));
        }
        this.zzg = i;
        return i != 5;
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zzb(zzey zzeyVar, long j) throws zzat {
        int i;
        int zzs = zzeyVar.zzs();
        long zzy = zzeyVar.zzy();
        if (zzs == 0) {
            if (!this.zze) {
                zzey zzeyVar2 = new zzey(new byte[zzeyVar.zzd()]);
                zzeyVar.zzm(zzeyVar2.zzi(), 0, zzeyVar.zzd());
                zzaft zza = zzaft.zza(zzeyVar2);
                this.zzd = zza.zzb;
                zzt zztVar = new zzt();
                zztVar.zzn(MimeTypes.VIDEO_FLV);
                zztVar.zzo("video/avc");
                zztVar.zzk(zza.zzl);
                zztVar.zzv(zza.zzc);
                zztVar.zzw(zza.zzd);
                zztVar.zzC(zza.zzk);
                zztVar.zzr(zza.zza);
                this.zza.zzD(zztVar.zzQ());
                this.zze = true;
                return false;
            }
        } else if (zzs == 1 && this.zze) {
            int i2 = this.zzg == 1 ? 1 : 0;
            if (this.zzf) {
                i = i2;
            } else if (i2 != 0) {
                i = 1;
            }
            zzey zzeyVar3 = this.zzc;
            byte[] zzi = zzeyVar3.zzi();
            zzi[0] = 0;
            zzi[1] = 0;
            zzi[2] = 0;
            int i3 = 4 - this.zzd;
            int i4 = 0;
            while (zzeyVar.zzd() > 0) {
                zzeyVar.zzm(zzeyVar3.zzi(), i3, this.zzd);
                zzeyVar3.zzh(0);
                zzey zzeyVar4 = this.zzb;
                int zzH = zzeyVar3.zzH();
                zzeyVar4.zzh(0);
                zzaia zzaiaVar = this.zza;
                zzaiaVar.zzc(zzeyVar4, 4);
                zzaiaVar.zzc(zzeyVar, zzH);
                i4 = i4 + 4 + zzH;
            }
            this.zza.zze((zzy * 1000) + j, i, i4, 0, null);
            this.zzf = true;
            return true;
        }
        return false;
    }
}
