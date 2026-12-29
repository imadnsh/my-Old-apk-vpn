package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzapz implements zzaoh {
    private final zzey zza = new zzey();
    private final zzapq zzb = new zzapq();

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i, int i2, zzaog zzaogVar, zzdu zzduVar) {
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i2 + i);
        zzeyVar.zzh(i);
        ArrayList arrayList = new ArrayList();
        try {
            int zzg = zzeyVar.zzg();
            Charset charset = StandardCharsets.UTF_8;
            String zzN = zzeyVar.zzN(charset);
            if (zzN == null || !zzN.startsWith("WEBVTT")) {
                zzeyVar.zzh(zzg);
                throw zzat.zzb("Expected WEBVTT. Got ".concat(String.valueOf(zzeyVar.zzN(charset))), null);
            }
            while (!TextUtils.isEmpty(zzeyVar.zzN(StandardCharsets.UTF_8))) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                char c = 65535;
                int i3 = 0;
                while (c == 65535) {
                    i3 = zzeyVar.zzg();
                    String zzN2 = zzeyVar.zzN(StandardCharsets.UTF_8);
                    c = zzN2 == null ? (char) 0 : "STYLE".equals(zzN2) ? (char) 2 : zzN2.startsWith("NOTE") ? (char) 1 : (char) 3;
                }
                zzeyVar.zzh(i3);
                if (c == 0) {
                    zzaob.zza(new zzaqc(arrayList2), zzaogVar, zzduVar);
                    return;
                }
                if (c == 1) {
                    while (!TextUtils.isEmpty(zzeyVar.zzN(StandardCharsets.UTF_8))) {
                    }
                } else if (c != 2) {
                    zzaps zza = zzapy.zza(zzeyVar, arrayList);
                    if (zza != null) {
                        arrayList2.add(zza);
                    }
                } else {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    zzeyVar.zzN(StandardCharsets.UTF_8);
                    arrayList.addAll(this.zzb.zza(zzeyVar));
                }
            }
        } catch (zzat e) {
            throw new IllegalArgumentException(e);
        }
    }
}
