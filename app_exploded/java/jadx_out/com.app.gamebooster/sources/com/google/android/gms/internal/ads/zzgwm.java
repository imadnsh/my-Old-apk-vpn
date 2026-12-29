package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
abstract class zzgwm extends zzgvg {
    final CharSequence zzb;
    final zzgvn zzc;
    final boolean zzd;
    int zze = 0;
    int zzf = Integer.MAX_VALUE;

    public zzgwm(zzgwo zzgwoVar, CharSequence charSequence) {
        this.zzc = zzgwoVar.zzi();
        this.zzd = zzgwoVar.zzj();
        this.zzb = charSequence;
    }

    @Override // com.google.android.gms.internal.ads.zzgvg
    public final /* bridge */ /* synthetic */ Object zza() {
        int zzc;
        int zzd;
        int i = this.zze;
        while (true) {
            int i2 = this.zze;
            if (i2 == -1) {
                zzb();
                return null;
            }
            zzc = zzc(i2);
            if (zzc == -1) {
                zzc = this.zzb.length();
                this.zze = -1;
                zzd = -1;
            } else {
                zzd = zzd(zzc);
                this.zze = zzd;
            }
            if (zzd == i) {
                int i3 = zzd + 1;
                this.zze = i3;
                if (i3 > this.zzb.length()) {
                    this.zze = -1;
                }
            } else {
                while (i < zzc && this.zzc.zzb(this.zzb.charAt(i))) {
                    i++;
                }
                while (zzc > i) {
                    int i4 = zzc - 1;
                    if (!this.zzc.zzb(this.zzb.charAt(i4))) {
                        break;
                    }
                    zzc = i4;
                }
                if (!this.zzd || i != zzc) {
                    break;
                }
                i = this.zze;
            }
        }
        int i5 = this.zzf;
        if (i5 == 1) {
            CharSequence charSequence = this.zzb;
            int length = charSequence.length();
            this.zze = -1;
            while (length > i) {
                int i6 = length - 1;
                if (!this.zzc.zzb(charSequence.charAt(i6))) {
                    break;
                }
                length = i6;
            }
            zzc = length;
        } else {
            this.zzf = i5 - 1;
        }
        return this.zzb.subSequence(i, zzc).toString();
    }

    public abstract int zzc(int i);

    public abstract int zzd(int i);
}
