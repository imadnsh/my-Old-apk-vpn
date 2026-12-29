package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzts implements zzrb {
    final /* synthetic */ zzub zza;
    private final zzrm zzb;

    public /* synthetic */ zzts(zzub zzubVar, zzrm zzrmVar, byte[] bArr) {
        Objects.requireNonNull(zzubVar);
        this.zza = zzubVar;
        this.zzb = zzrmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zza(long j) {
        zzub zzubVar = this.zza;
        if (equals(zzubVar.zzI()) && zzubVar.zzJ() != null) {
            zzuh zzuhVar = ((zzug) zzubVar.zzJ()).zza;
            zzuhVar.zzaE(true);
            zzuhVar.zzaB().zzd(j);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        r0 = ((com.google.android.gms.internal.ads.zzug) r0.zzJ()).zza.zzbe();
     */
    @Override // com.google.android.gms.internal.ads.zzrb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzb() {
        /*
            r2 = this;
            com.google.android.gms.internal.ads.zzub r0 = r2.zza
            com.google.android.gms.internal.ads.zzts r1 = r0.zzI()
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto Ld
            goto L2a
        Ld:
            com.google.android.gms.internal.ads.zzsj r1 = r0.zzJ()
            if (r1 == 0) goto L2a
            boolean r1 = r0.zzO()
            if (r1 == 0) goto L2a
            com.google.android.gms.internal.ads.zzsj r0 = r0.zzJ()
            com.google.android.gms.internal.ads.zzug r0 = (com.google.android.gms.internal.ads.zzug) r0
            com.google.android.gms.internal.ads.zzuh r0 = r0.zza
            com.google.android.gms.internal.ads.zznh r0 = com.google.android.gms.internal.ads.zzuh.zzay(r0)
            if (r0 == 0) goto L2a
            r0.zza()
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzts.zzb():void");
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zzc() {
        zzub zzubVar = this.zza;
        if (equals(zzubVar.zzI()) && zzubVar.zzM()) {
            zzubVar.zzN(true);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zzd() {
        long j;
        zzub zzubVar = this.zza;
        if (equals(zzubVar.zzI()) && zzubVar.zzJ() != null) {
            if (zzubVar.zzK().zzi() != -1) {
                long zzi = zzubVar.zzK().zzj().zze / zzubVar.zzK().zzi();
                zzrd zzL = zzubVar.zzL();
                zzL.getClass();
                j = zzfq.zzu(zzi, zzL.zzi());
            } else {
                j = C1848C.TIME_UNSET;
            }
            ((zzug) zzubVar.zzJ()).zza.zzaB().zze(zzubVar.zzK().zzj().zze, zzfq.zzs(j), SystemClock.elapsedRealtime() - zzubVar.zzP());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrb
    public final void zze() {
        zzub zzubVar = this.zza;
        if (zzubVar.zzJ() != null) {
            zzrm zzrmVar = this.zzb;
            ((zzug) zzubVar.zzJ()).zza.zzaB().zzl(new zzsg(zzrmVar.zza, zzrmVar.zzb, zzrmVar.zzc, false, false, zzrmVar.zze));
        }
    }
}
