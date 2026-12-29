package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.IOException;
import java.math.RoundingMode;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzask implements zzasj {
    private final zzagr zza;
    private final zzaia zzb;
    private final zzasn zzc;
    private final zzv zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzask(zzagr zzagrVar, zzaia zzaiaVar, zzasn zzasnVar, String str, int i) throws zzat {
        this.zza = zzagrVar;
        this.zzb = zzaiaVar;
        this.zzc = zzasnVar;
        int i2 = zzasnVar.zzb * zzasnVar.zze;
        int i3 = zzasnVar.zzd;
        int i4 = i2 / 8;
        if (i3 != i4) {
            throw zzat.zzb(AbstractC9327Mm1.m4804k(i4, i3, "Expected block size: ", "; got: ", new StringBuilder(String.valueOf(i4).length() + 28 + String.valueOf(i3).length())), null);
        }
        int i5 = zzasnVar.zzc * i4;
        int i6 = i5 * 8;
        int max = Math.max(i4, i5 / 10);
        this.zze = max;
        zzt zztVar = new zzt();
        zztVar.zzn(MimeTypes.AUDIO_WAV);
        zztVar.zzo(str);
        zztVar.zzi(i6);
        zztVar.zzj(i6);
        zztVar.zzp(max);
        zztVar.zzH(zzasnVar.zzb);
        zztVar.zzI(zzfx.zzb(zzasnVar.zzg));
        zztVar.zzJ(zzasnVar.zzc);
        zztVar.zzK(i);
        this.zzd = zztVar.zzQ();
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zza(long j) {
        this.zzf = j;
        this.zzg = 0;
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final void zzb(int i, long j) {
        zzasq zzasqVar = new zzasq(this.zzc, 1, i, j);
        this.zza.zzx(zzasqVar);
        zzaia zzaiaVar = this.zzb;
        zzaiaVar.zzD(this.zzd);
        zzaiaVar.zzU(zzasqVar.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzasj
    public final boolean zzc(zzagp zzagpVar, long j) throws IOException {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.zzg) < (i2 = this.zze)) {
            int zza = this.zzb.zza(zzagpVar, (int) Math.min(i2 - i, j2), true);
            if (zza == -1) {
                j2 = 0;
            } else {
                this.zzg += zza;
                j2 -= zza;
            }
        }
        zzasn zzasnVar = this.zzc;
        int i3 = this.zzg;
        int i4 = zzasnVar.zzd;
        int i5 = i3 / i4;
        if (i5 > 0) {
            long zzw = this.zzf + zzfq.zzw(this.zzh, C1848C.MICROS_PER_SECOND, zzasnVar.zzc, RoundingMode.DOWN);
            int i6 = i5 * i4;
            int i7 = this.zzg - i6;
            this.zzb.zze(zzw, 1, i6, i7, null);
            this.zzh += i5;
            this.zzg = i7;
        }
        return j2 <= 0;
    }
}
