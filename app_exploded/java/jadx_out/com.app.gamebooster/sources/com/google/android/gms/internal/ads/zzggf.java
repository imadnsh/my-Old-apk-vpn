package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzggf implements zzgft {
    private ExecutorService zza;
    private Context zzb;
    private zzgfx zzc;

    private zzggf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgft
    public final zzgfu zza() {
        zzipn.zzc(this.zza, ExecutorService.class);
        zzipn.zzc(this.zzb, Context.class);
        zzipn.zzc(this.zzc, zzgfx.class);
        return new zzgge(new zzgmg(), new zzgmi(), new zzgmk(), new zzgmm(), this.zza, this.zzb, this.zzc);
    }

    public final zzggf zzb(ExecutorService executorService) {
        executorService.getClass();
        this.zza = executorService;
        return this;
    }

    public final zzggf zzc(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }

    public final zzggf zzd(zzgfx zzgfxVar) {
        zzgfxVar.getClass();
        this.zzc = zzgfxVar;
        return this;
    }

    public /* synthetic */ zzggf(byte[] bArr) {
    }
}
