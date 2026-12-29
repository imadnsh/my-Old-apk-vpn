package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzapp implements zzaoh {
    private final zzey zza = new zzey();

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i, int i2, zzaog zzaogVar, zzdu zzduVar) {
        zzcy zzr;
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i2 + i);
        zzeyVar.zzh(i);
        ArrayList arrayList = new ArrayList();
        while (zzeyVar.zzd() > 0) {
            zzgvz.zzb(zzeyVar.zzd() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int zzB = zzeyVar.zzB() - 8;
            if (zzeyVar.zzB() == 1987343459) {
                CharSequence charSequence = null;
                zzcx zzcxVar = null;
                while (zzB > 0) {
                    zzgvz.zzb(zzB >= 8, "Incomplete vtt cue box header found.");
                    int zzB2 = zzeyVar.zzB();
                    int zzB3 = zzeyVar.zzB();
                    int i3 = zzB - 8;
                    int i4 = zzB2 - 8;
                    String zzk = zzfq.zzk(zzeyVar.zzi(), zzeyVar.zzg(), i4);
                    zzeyVar.zzk(i4);
                    if (zzB3 == 1937011815) {
                        zzcxVar = zzapy.zzb(zzk);
                    } else if (zzB3 == 1885436268) {
                        charSequence = zzapy.zzc(null, zzk.trim(), Collections.EMPTY_LIST);
                    }
                    zzB = i3 - i4;
                }
                if (charSequence == null) {
                    charSequence = "";
                }
                if (zzcxVar != null) {
                    zzcxVar.zza(charSequence);
                    zzr = zzcxVar.zzr();
                } else {
                    Pattern pattern = zzapy.zza;
                    zzapx zzapxVar = new zzapx();
                    zzapxVar.zzc = charSequence;
                    zzr = zzapxVar.zza().zzr();
                }
                arrayList.add(zzr);
            } else {
                zzeyVar.zzk(zzB);
            }
        }
        zzduVar.zza(new zzanz(arrayList, C1848C.TIME_UNSET, C1848C.TIME_UNSET));
    }
}
