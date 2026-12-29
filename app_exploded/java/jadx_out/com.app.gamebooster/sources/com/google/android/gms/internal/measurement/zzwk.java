package com.google.android.gms.internal.measurement;

import p000.C10456cU1;
import p000.Cg2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzwk extends zzwl {
    static final zzwl zza;
    static final zzwl zzb;

    static {
        zzwj zzwjVar;
        zzwl zzb2 = new zzwk(null, new C10456cU1(0)).zzb();
        zza = zzb2;
        zzwk zzwkVar = new zzwk(zzb2, new C10456cU1(0), null);
        boolean z = !zzwkVar.zzh();
        Boolean bool = Boolean.TRUE;
        Cg2.m1291D(z, "Can't mutate after handing to trace");
        zzwjVar = zzwl.zza;
        Cg2.m1291D(!zzwkVar.zzd(zzwjVar), "Key already present");
        zzwkVar.zzg().put(zzwjVar, bool);
        zzb = zzwkVar.zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private zzwk(zzwl zzwlVar, C10456cU1 c10456cU1) {
        super(null, c10456cU1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ zzwk(zzwl zzwlVar, C10456cU1 c10456cU1, byte[] bArr) {
        super(zzwlVar, c10456cU1, null);
    }
}
