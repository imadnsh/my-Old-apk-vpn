package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.Inflater;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzapo implements zzaoh {
    public static final zzanz zza = new zzanz(zzgzb.zzi(), C1848C.TIME_UNSET, C1848C.TIME_UNSET);
    private final zzey zzb = new zzey();
    private final zzey zzc = new zzey();
    private final zzapn zzd;
    private Inflater zze;

    public zzapo(List list) {
        zzapn zzapnVar = new zzapn();
        this.zzd = zzapnVar;
        zzapnVar.zza(new String((byte[]) list.get(0), StandardCharsets.UTF_8));
    }

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i, int i2, zzaog zzaogVar, zzdu zzduVar) {
        zzanz zzanzVar;
        zzey zzeyVar = this.zzb;
        zzeyVar.zzb(bArr, i2 + i);
        zzeyVar.zzh(i);
        if (this.zze == null) {
            this.zze = new Inflater();
        }
        zzey zzeyVar2 = this.zzc;
        if (zzfq.zzQ(zzeyVar, zzeyVar2, this.zze)) {
            zzeyVar.zzb(zzeyVar2.zzi(), zzeyVar2.zze());
        }
        zzapn zzapnVar = this.zzd;
        zzapnVar.zzc();
        int zzd = zzeyVar.zzd();
        if (zzd < 2 || zzeyVar.zzt() != zzd) {
            zzanzVar = zza;
        } else {
            zzapnVar.zzd(zzeyVar);
            long zzf = zzapnVar.zzf();
            zzcy zzb = zzapnVar.zzb(zzeyVar);
            long j = C1848C.TIME_UNSET;
            if (zzf != C1848C.TIME_UNSET) {
                if (zzapnVar.zze() != C1848C.TIME_UNSET) {
                    if (zzapnVar.zzf() > zzapnVar.zze()) {
                        j = zzapnVar.zzf() - zzapnVar.zze();
                    }
                }
                j = zzapnVar.zzf();
            }
            zzanzVar = new zzanz(zzb != null ? zzgzb.zzj(zzb) : zzgzb.zzi(), zzapnVar.zze(), j);
        }
        zzduVar.zza(zzanzVar);
    }
}
