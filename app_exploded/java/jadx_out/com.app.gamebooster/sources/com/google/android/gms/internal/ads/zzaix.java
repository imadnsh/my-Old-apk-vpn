package com.google.android.gms.internal.ads;

import androidx.media3.common.MimeTypes;
import java.util.Collections;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzaix extends zzajc {
    private static final int[] zzb = {5512, 11025, 22050, 44100};
    private boolean zzc;
    private boolean zzd;
    private int zze;

    public zzaix(zzaia zzaiaVar) {
        super(zzaiaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zza(zzey zzeyVar) throws zzajb {
        if (this.zzc) {
            zzeyVar.zzk(1);
        } else {
            int zzs = zzeyVar.zzs();
            int i = zzs >> 4;
            this.zze = i;
            if (i == 2) {
                int i2 = zzb[(zzs >> 2) & 3];
                zzt zztVar = new zzt();
                zztVar.zzn(MimeTypes.VIDEO_FLV);
                zztVar.zzo(MimeTypes.AUDIO_MPEG);
                zztVar.zzH(1);
                zztVar.zzJ(i2);
                this.zza.zzD(zztVar.zzQ());
                this.zzd = true;
            } else if (i == 7 || i == 8) {
                zzt zztVar2 = new zzt();
                zztVar2.zzn(MimeTypes.VIDEO_FLV);
                zztVar2.zzo(i == 7 ? MimeTypes.AUDIO_ALAW : MimeTypes.AUDIO_MLAW);
                zztVar2.zzH(1);
                zztVar2.zzJ(8000);
                this.zza.zzD(zztVar2.zzQ());
                this.zzd = true;
            } else if (i != 10) {
                throw new zzajb(AbstractC13186t92.m34591i(i, "Audio format not supported: ", new StringBuilder(String.valueOf(i).length() + 28)));
            }
            this.zzc = true;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzajc
    public final boolean zzb(zzey zzeyVar, long j) throws zzat {
        if (this.zze == 2) {
            int zzd = zzeyVar.zzd();
            zzaia zzaiaVar = this.zza;
            zzaiaVar.zzc(zzeyVar, zzd);
            zzaiaVar.zze(j, 1, zzd, 0, null);
            return true;
        }
        int zzs = zzeyVar.zzs();
        if (zzs != 0 || this.zzd) {
            if (this.zze == 10 && zzs != 1) {
                return false;
            }
            int zzd2 = zzeyVar.zzd();
            zzaia zzaiaVar2 = this.zza;
            zzaiaVar2.zzc(zzeyVar, zzd2);
            zzaiaVar2.zze(j, 1, zzd2, 0, null);
            return true;
        }
        int zzd3 = zzeyVar.zzd();
        byte[] bArr = new byte[zzd3];
        zzeyVar.zzm(bArr, 0, zzd3);
        zzafl zza = zzafm.zza(bArr);
        zzt zztVar = new zzt();
        zztVar.zzn(MimeTypes.VIDEO_FLV);
        zztVar.zzo(MimeTypes.AUDIO_AAC);
        zztVar.zzk(zza.zzc);
        zztVar.zzH(zza.zzb);
        zztVar.zzJ(zza.zza);
        zztVar.zzr(Collections.singletonList(bArr));
        this.zza.zzD(zztVar.zzQ());
        this.zzd = true;
        return false;
    }
}
