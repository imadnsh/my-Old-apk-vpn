package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.C1848C;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzarz implements zzago {
    private final int zza;
    private final List zzb;
    private final zzey zzc;
    private final SparseIntArray zzd;
    private final zzasc zze;
    private final zzaof zzf;
    private final SparseArray zzg;
    private final SparseBooleanArray zzh;
    private final SparseBooleanArray zzi;
    private final zzarv zzj;
    private zzaru zzk;
    private zzagr zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;

    @Deprecated
    public zzarz() {
        this(1, 1, zzaof.zza, new zzfn(0L), new zzaqm(0), 112800);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // com.google.android.gms.internal.ads.zzago
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zza(com.google.android.gms.internal.ads.zzagp r7) throws java.io.IOException {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzey r0 = r6.zzc
            byte[] r0 = r0.zzi()
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.zzi(r0, r2, r1)
            r1 = r2
        Ld:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L29
            r3 = r2
        L12:
            r4 = 5
            if (r3 >= r4) goto L24
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L21
            int r1 = r1 + 1
            goto Ld
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            r7.zzf(r1)
            r7 = 1
            return r7
        L29:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzarz.zza(com.google.android.gms.internal.ads.zzagp):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        if (this.zza == 0) {
            zzagrVar = new zzaoi(zzagrVar, this.zzf);
        }
        this.zzl = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        long j;
        long j2;
        long zzo = zzagpVar.zzo();
        if (this.zzn) {
            if (zzo != -1) {
                zzarv zzarvVar = this.zzj;
                if (!zzarvVar.zza()) {
                    return zzarvVar.zzb(zzagpVar, zzahoVar, this.zzr);
                }
            }
            if (this.zzo) {
                j = -1;
                j2 = 0;
            } else {
                this.zzo = true;
                zzarv zzarvVar2 = this.zzj;
                if (zzarvVar2.zzc() != C1848C.TIME_UNSET) {
                    j = -1;
                    j2 = 0;
                    zzaru zzaruVar = new zzaru(zzarvVar2.zzd(), zzarvVar2.zzc(), zzo, this.zzr, 112800);
                    this.zzk = zzaruVar;
                    this.zzl.zzx(zzaruVar.zza());
                } else {
                    j = -1;
                    j2 = 0;
                    this.zzl.zzx(new zzahq(zzarvVar2.zzc(), 0L));
                }
            }
            if (this.zzp) {
                this.zzp = false;
                zze(j2, j2);
                if (zzagpVar.zzn() != j2) {
                    zzahoVar.zza = j2;
                    return 1;
                }
            }
            zzaru zzaruVar2 = this.zzk;
            if (zzaruVar2 != null && zzaruVar2.zzc()) {
                return zzaruVar2.zzd(zzagpVar, zzahoVar);
            }
        } else {
            j = -1;
        }
        zzey zzeyVar = this.zzc;
        byte[] zzi = zzeyVar.zzi();
        if (9400 - zzeyVar.zzg() < 188) {
            int zzd = zzeyVar.zzd();
            if (zzd > 0) {
                System.arraycopy(zzi, zzeyVar.zzg(), zzi, 0, zzd);
            }
            zzeyVar.zzb(zzi, zzd);
        }
        while (zzeyVar.zzd() < 188) {
            int zze = zzeyVar.zze();
            int zza = zzagpVar.zza(zzi, zze, 9400 - zze);
            if (zza == -1) {
                int i = 0;
                while (true) {
                    SparseArray sparseArray = this.zzg;
                    if (i >= sparseArray.size()) {
                        return -1;
                    }
                    zzase zzaseVar = (zzase) sparseArray.valueAt(i);
                    if (zzaseVar instanceof zzari) {
                        zzari zzariVar = (zzari) zzaseVar;
                        if (zzariVar.zzd(false)) {
                            zzariVar.zzc(new zzey(), 1);
                        }
                    }
                    i++;
                }
            } else {
                zzeyVar.zzf(zze + zza);
            }
        }
        int zzg = zzeyVar.zzg();
        int zze2 = zzeyVar.zze();
        int zza2 = zzasf.zza(zzeyVar.zzi(), zzg, zze2);
        zzeyVar.zzh(zza2);
        int i2 = zza2 + 188;
        if (i2 > zze2) {
            this.zzq = (zza2 - zzg) + this.zzq;
        } else {
            this.zzq = 0;
        }
        int zze3 = zzeyVar.zze();
        if (i2 > zze3) {
            return 0;
        }
        int zzB = zzeyVar.zzB();
        if ((8388608 & zzB) != 0) {
            zzeyVar.zzh(i2);
            return 0;
        }
        int i3 = (4194304 & zzB) != 0 ? 1 : 0;
        int i4 = zzB & 32;
        int i5 = (zzB >> 8) & 8191;
        zzase zzaseVar2 = (zzB & 16) != 0 ? (zzase) this.zzg.get(i5) : null;
        if (zzaseVar2 == null) {
            zzeyVar.zzh(i2);
            return 0;
        }
        int i6 = zzB & 15;
        SparseIntArray sparseIntArray = this.zzd;
        int i7 = sparseIntArray.get(i5, i6 - 1);
        sparseIntArray.put(i5, i6);
        if (i7 == i6) {
            zzeyVar.zzh(i2);
            return 0;
        }
        if (i6 != ((i7 + 1) & 15)) {
            zzaseVar2.zzb();
        }
        if (i4 != 0) {
            int zzs = zzeyVar.zzs();
            i3 |= (zzeyVar.zzs() & 64) != 0 ? 2 : 0;
            zzeyVar.zzk(zzs - 1);
        }
        boolean z = this.zzn;
        if (z || !this.zzi.get(i5, false)) {
            zzeyVar.zzf(i2);
            zzaseVar2.zzc(zzeyVar, i3);
            zzeyVar.zzf(zze3);
        }
        if (!z && this.zzn && zzo != j) {
            this.zzp = true;
        }
        zzeyVar.zzh(i2);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        zzaru zzaruVar;
        List list = this.zzb;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            zzfn zzfnVar = (zzfn) list.get(i);
            if (zzfnVar.zzc() != C1848C.TIME_UNSET) {
                long zza = zzfnVar.zza();
                if (zza != C1848C.TIME_UNSET) {
                    if (zza != 0) {
                        if (zza == j2) {
                        }
                    }
                }
            }
            zzfnVar.zzd(j2);
        }
        if (j2 != 0 && (zzaruVar = this.zzk) != null) {
            zzaruVar.zzb(j2);
        }
        this.zzc.zza(0);
        this.zzd.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.zzg;
            if (i2 >= sparseArray.size()) {
                this.zzq = 0;
                return;
            } else {
                ((zzase) sparseArray.valueAt(i2)).zzb();
                i2++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public final /* synthetic */ List zzh() {
        return this.zzb;
    }

    public final /* synthetic */ zzasc zzi() {
        return this.zze;
    }

    public final /* synthetic */ SparseArray zzj() {
        return this.zzg;
    }

    public final /* synthetic */ SparseBooleanArray zzk() {
        return this.zzh;
    }

    public final /* synthetic */ SparseBooleanArray zzl() {
        return this.zzi;
    }

    public final /* synthetic */ zzagr zzm() {
        return this.zzl;
    }

    public final /* synthetic */ int zzn() {
        return this.zzm;
    }

    public final /* synthetic */ void zzo(int i) {
        this.zzm = i;
    }

    public final /* synthetic */ void zzp(boolean z) {
        this.zzn = true;
    }

    public final /* synthetic */ void zzq(int i) {
        this.zzr = i;
    }

    public zzarz(int i, int i2, zzaof zzaofVar, zzfn zzfnVar, zzasc zzascVar, int i3) {
        this.zze = zzascVar;
        this.zza = i2;
        this.zzf = zzaofVar;
        this.zzb = Collections.singletonList(zzfnVar);
        this.zzc = new zzey(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.zzh = sparseBooleanArray;
        this.zzi = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.zzg = sparseArray;
        this.zzd = new SparseIntArray();
        this.zzj = new zzarv(112800);
        this.zzl = zzagr.zza;
        this.zzr = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray zza = zzascVar.zza();
        int size = zza.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.zzg.put(zza.keyAt(i4), (zzase) zza.valueAt(i4));
        }
        this.zzg.put(0, new zzarq(new zzarw(this)));
    }
}
