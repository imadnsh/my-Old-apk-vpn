package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzali implements zzago {
    public static final /* synthetic */ int zza = 0;
    private final zzey zzb;
    private final zzahl zzc;
    private final zzahh zzd;
    private final zzahj zze;
    private final zzaia zzf;
    private zzagr zzg;
    private zzaia zzh;
    private zzaia zzi;
    private int zzj;
    private zzap zzk;
    private zzap zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private int zzq;
    private zzaln zzr;
    private boolean zzs;

    public zzali() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int zzi(com.google.android.gms.internal.ads.zzagp r32) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzali.zzi(com.google.android.gms.internal.ads.zzagp):int");
    }

    private final long zzj(long j) {
        zzahl zzahlVar = this.zzc;
        return ((j * C1848C.MICROS_PER_SECOND) / zzahlVar.zzd) + this.zzm;
    }

    private final boolean zzk(zzagp zzagpVar, boolean z) throws IOException {
        int i;
        int i2;
        int zza2;
        zzagpVar.zzl();
        if (zzagpVar.zzn() == 0) {
            zzap zza3 = this.zze.zza(zzagpVar, null, 131072);
            this.zzk = zza3;
            if (zza3 != null) {
                this.zzd.zza(zza3);
            }
            i = (int) zzagpVar.zzm();
            if (!z) {
                zzagpVar.zzf(i);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i3 = i2;
        int i4 = i3;
        while (true) {
            if (!zzl(zzagpVar)) {
                zzey zzeyVar = this.zzb;
                zzeyVar.zzh(0);
                int zzB = zzeyVar.zzB();
                if ((i2 == 0 || zzn(zzB, i2)) && (zza2 = zzahm.zza(zzB)) != -1) {
                    i3++;
                    if (i3 != 1) {
                        if (i3 == 4) {
                            break;
                        }
                    } else {
                        this.zzc.zza(zzB);
                        i2 = zzB;
                    }
                    zzagpVar.zzk(zza2 - 4);
                } else {
                    int i5 = i4 + 1;
                    if (i4 == 131072) {
                        if (z) {
                            return false;
                        }
                        zzm();
                        throw new EOFException();
                    }
                    if (z) {
                        zzagpVar.zzl();
                        zzagpVar.zzk(i + i5);
                    } else {
                        zzagpVar.zzf(1);
                    }
                    i3 = 0;
                    i4 = i5;
                    i2 = 0;
                }
            } else if (i3 <= 0) {
                zzm();
                throw new EOFException();
            }
        }
        if (z) {
            zzagpVar.zzf(i + i4);
        } else {
            zzagpVar.zzl();
        }
        this.zzj = i2;
        return true;
    }

    private final boolean zzl(zzagp zzagpVar) throws IOException {
        zzaln zzalnVar = this.zzr;
        if (zzalnVar != null) {
            long zzj = zzalnVar.zzj();
            if (zzj != -1 && zzagpVar.zzm() > zzj - 4) {
                return true;
            }
        }
        try {
            return !zzagpVar.zzh(this.zzb.zzi(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final void zzm() {
        zzaln zzalnVar = this.zzr;
        if ((zzalnVar instanceof zzald) && zzalnVar.zzb()) {
            long j = this.zzp;
            if (j == -1 || j == this.zzr.zzj()) {
                return;
            }
            this.zzr = ((zzald) this.zzr).zzl(this.zzp);
            zzagr zzagrVar = this.zzg;
            zzagrVar.getClass();
            zzagrVar.zzx(this.zzr);
            this.zzh.getClass();
            this.zzr.zza();
        }
    }

    private static boolean zzn(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        return zzk(zzagpVar, true);
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzg = zzagrVar;
        zzaia zzt = zzagrVar.zzt(0, 1);
        this.zzh = zzt;
        this.zzi = zzt;
        this.zzg.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        this.zzh.getClass();
        String str = zzfq.zza;
        int zzi = zzi(zzagpVar);
        if (zzi == -1 && (this.zzr instanceof zzale)) {
            long j = this.zzn - 1;
            long j2 = C1848C.TIME_UNSET;
            if (j >= 0) {
                if (this.zzd.zzb()) {
                    j = (j - r10.zza) - r10.zzb;
                }
                if (j >= 0) {
                    j2 = zzj(j);
                }
            }
            if (this.zzr.zza() != j2) {
                throw null;
            }
        }
        return zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzj = 0;
        this.zzm = C1848C.TIME_UNSET;
        this.zzn = 0L;
        this.zzq = 0;
        this.zzp = -1L;
        if (this.zzr instanceof zzale) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public final void zzh() {
        this.zzs = true;
    }

    public zzali(int i, long j) {
        this.zzb = new zzey(10);
        this.zzc = new zzahl();
        this.zzd = new zzahh();
        this.zzm = C1848C.TIME_UNSET;
        this.zze = new zzahj();
        zzagl zzaglVar = new zzagl();
        this.zzf = zzaglVar;
        this.zzi = zzaglVar;
        this.zzp = -1L;
    }
}
