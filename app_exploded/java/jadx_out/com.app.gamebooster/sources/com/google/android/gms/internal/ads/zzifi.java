package com.google.android.gms.internal.ads;

import java.io.InputStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzifi implements zziiq {
    static {
        int i = zzigm.zzb;
        int i2 = zzifk.zza;
    }

    @Override // com.google.android.gms.internal.ads.zziiq
    public final /* synthetic */ Object zza(InputStream inputStream, zzigm zzigmVar) throws zzihu {
        zzijj zzaU;
        zzigb zzI = zzigb.zzI(inputStream, 4096);
        zziii zziiiVar = (zziii) zzb(zzI, zzigmVar);
        zzI.zzb(0);
        if (zziiiVar == null || zziiiVar.zzbi()) {
            return zziiiVar;
        }
        if (zziiiVar instanceof zzifg) {
            zzaU = ((zzifg) zziiiVar).zzaU();
        } else {
            if (zziiiVar instanceof zzifh) {
                throw null;
            }
            zzaU = new zzijj(zziiiVar);
        }
        throw zzaU.zza();
    }
}
