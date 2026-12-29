package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaro implements zzago {
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private long zzh;
    private zzark zzi;
    private zzagr zzj;
    private boolean zzk;
    private final zzfn zza = new zzfn(0);
    private final zzey zzc = new zzey(4096);
    private final SparseArray zzb = new SparseArray();
    private final zzarl zzd = new zzarl();

    private final void zzh() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.zzb;
            if (i >= sparseArray.size()) {
                return;
            }
            ((zzarm) sparseArray.valueAt(i)).zzc();
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        byte[] bArr = new byte[14];
        zzagpVar.zzi(bArr, 0, 14);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) != 442 || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        zzagpVar.zzk(bArr[13] & 7);
        zzagpVar.zzi(bArr, 0, 3);
        return ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255)) == 1;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zzj = zzagrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        zzaqp zzaqpVar;
        zzagr zzagrVar = this.zzj;
        zzagrVar.getClass();
        long zzo = zzagpVar.zzo();
        if (zzo != -1) {
            zzarl zzarlVar = this.zzd;
            if (!zzarlVar.zza()) {
                return zzarlVar.zzc(zzagpVar, zzahoVar);
            }
        }
        if (!this.zzk) {
            this.zzk = true;
            zzarl zzarlVar2 = this.zzd;
            if (zzarlVar2.zzd() != C1848C.TIME_UNSET) {
                zzark zzarkVar = new zzark(zzarlVar2.zzb(), zzarlVar2.zzd(), zzo);
                this.zzi = zzarkVar;
                this.zzj.zzx(zzarkVar.zza());
            } else {
                zzagrVar.zzx(new zzahq(zzarlVar2.zzd(), 0L));
            }
        }
        zzark zzarkVar2 = this.zzi;
        if (zzarkVar2 != null && zzarkVar2.zzc()) {
            return zzarkVar2.zzd(zzagpVar, zzahoVar);
        }
        zzagpVar.zzl();
        long zzm = zzo != -1 ? zzo - zzagpVar.zzm() : -1L;
        if (zzm != -1 && zzm < 4) {
            zzh();
            return -1;
        }
        zzey zzeyVar = this.zzc;
        if (!zzagpVar.zzh(zzeyVar.zzi(), 0, 4, true)) {
            zzh();
            return -1;
        }
        zzeyVar.zzh(0);
        int zzB = zzeyVar.zzB();
        if (zzB == 441) {
            zzh();
            return -1;
        }
        if (zzB == 442) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 10);
            zzeyVar.zzh(9);
            zzagpVar.zzf((zzeyVar.zzs() & 7) + 14);
            return 0;
        }
        if (zzB == 443) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
            zzeyVar.zzh(0);
            zzagpVar.zzf(zzeyVar.zzt() + 6);
            return 0;
        }
        if ((zzB >> 8) != 1) {
            zzagpVar.zzf(1);
            return 0;
        }
        int i = zzB & 255;
        SparseArray sparseArray = this.zzb;
        zzarm zzarmVar = (zzarm) sparseArray.get(i);
        if (!this.zze) {
            if (zzarmVar == null) {
                if (i == 189) {
                    zzaqpVar = new zzaqf(null, 0, MimeTypes.VIDEO_PS);
                    this.zzf = true;
                    this.zzh = zzagpVar.zzn();
                } else if ((zzB & Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE) == 192) {
                    zzaqpVar = new zzarb(null, 0, MimeTypes.VIDEO_PS);
                    this.zzf = true;
                    this.zzh = zzagpVar.zzn();
                } else if ((zzB & 240) == 224) {
                    zzaqpVar = new zzaqr(null, MimeTypes.VIDEO_PS);
                    this.zzg = true;
                    this.zzh = zzagpVar.zzn();
                } else {
                    zzaqpVar = null;
                }
                if (zzaqpVar != null) {
                    zzaqpVar.zzb(this.zzj, new zzasd(Integer.MIN_VALUE, i, 256));
                    zzarm zzarmVar2 = new zzarm(zzaqpVar, this.zza, i == 189, null);
                    sparseArray.put(i, zzarmVar2);
                    zzarmVar = zzarmVar2;
                }
            }
            long j = 1048576;
            if (this.zzf && this.zzg) {
                j = 8192 + this.zzh;
            }
            if (zzagpVar.zzn() > j) {
                this.zze = true;
                this.zzj.zzw();
            }
        }
        zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
        zzeyVar.zzh(0);
        int zzt = zzeyVar.zzt() + 6;
        if (zzarmVar == null) {
            zzagpVar.zzf(zzt);
        } else {
            zzeyVar.zza(zzt);
            zzagpVar.zzc(zzeyVar.zzi(), 0, zzt);
            zzeyVar.zzh(6);
            zzarmVar.zzb(zzeyVar);
            zzeyVar.zzf(zzeyVar.zzj());
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (r0 != r7) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[LOOP:0: B:13:0x002c->B:15:0x0034, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzago
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zze(long r5, long r7) {
        /*
            r4 = this;
            com.google.android.gms.internal.ads.zzfn r5 = r4.zza
            long r0 = r5.zzc()
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L21
            long r0 = r5.zza()
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L24
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L24
            int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r6 == 0) goto L24
        L21:
            r5.zzd(r7)
        L24:
            com.google.android.gms.internal.ads.zzark r5 = r4.zzi
            r6 = 0
            if (r5 == 0) goto L2c
            r5.zzb(r7)
        L2c:
            android.util.SparseArray r5 = r4.zzb
            int r7 = r5.size()
            if (r6 >= r7) goto L40
            java.lang.Object r5 = r5.valueAt(r6)
            com.google.android.gms.internal.ads.zzarm r5 = (com.google.android.gms.internal.ads.zzarm) r5
            r5.zza()
            int r6 = r6 + 1
            goto L2c
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaro.zze(long, long):void");
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
