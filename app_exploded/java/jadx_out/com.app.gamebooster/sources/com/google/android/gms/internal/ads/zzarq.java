package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzarq implements zzase {
    private final zzarp zza;
    private final zzey zzb = new zzey(32);
    private int zzc;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    public zzarq(zzarp zzarpVar) {
        this.zza = zzarpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
        this.zza.zza(zzfnVar, zzagrVar, zzasdVar);
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzb() {
        this.zzf = true;
    }

    @Override // com.google.android.gms.internal.ads.zzase
    public final void zzc(zzey zzeyVar, int i) {
        int i2 = i & 1;
        int zzg = i2 != 0 ? zzeyVar.zzg() + zzeyVar.zzs() : -1;
        if (this.zzf) {
            if (i2 == 0) {
                return;
            }
            this.zzf = false;
            zzeyVar.zzh(zzg);
            this.zzd = 0;
        }
        while (zzeyVar.zzd() > 0) {
            int i3 = this.zzd;
            if (i3 < 3) {
                if (i3 == 0) {
                    int zzs = zzeyVar.zzs();
                    zzeyVar.zzh(zzeyVar.zzg() - 1);
                    if (zzs == 255) {
                        this.zzf = true;
                        return;
                    }
                }
                int min = Math.min(zzeyVar.zzd(), 3 - this.zzd);
                zzey zzeyVar2 = this.zzb;
                zzeyVar.zzm(zzeyVar2.zzi(), this.zzd, min);
                int i4 = this.zzd + min;
                this.zzd = i4;
                if (i4 == 3) {
                    zzeyVar2.zzh(0);
                    zzeyVar2.zzf(3);
                    zzeyVar2.zzk(1);
                    int zzs2 = zzeyVar2.zzs();
                    boolean z = (zzs2 & 128) != 0;
                    int zzs3 = zzeyVar2.zzs();
                    this.zze = z;
                    this.zzc = (((zzs2 & 15) << 8) | zzs3) + 3;
                    int zzj = zzeyVar2.zzj();
                    int i5 = this.zzc;
                    if (zzj < i5) {
                        int zzj2 = zzeyVar2.zzj();
                        zzeyVar2.zzc(Math.min(4098, Math.max(i5, zzj2 + zzj2)));
                    }
                }
            } else {
                int min2 = Math.min(zzeyVar.zzd(), this.zzc - this.zzd);
                zzey zzeyVar3 = this.zzb;
                zzeyVar.zzm(zzeyVar3.zzi(), this.zzd, min2);
                int i6 = this.zzd + min2;
                this.zzd = i6;
                int i7 = this.zzc;
                if (i6 != i7) {
                    continue;
                } else {
                    if (!this.zze) {
                        zzeyVar3.zzf(i7);
                    } else {
                        if (zzfq.zzL(zzeyVar3.zzi(), 0, i7, -1) != 0) {
                            this.zzf = true;
                            return;
                        }
                        zzeyVar3.zzf(this.zzc - 4);
                    }
                    zzeyVar3.zzh(0);
                    this.zza.zzb(zzeyVar3);
                    this.zzd = 0;
                }
            }
        }
    }
}
