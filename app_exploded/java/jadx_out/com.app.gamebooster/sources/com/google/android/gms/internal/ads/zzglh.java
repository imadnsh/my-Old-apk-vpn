package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.InputEvent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzglh extends zzglw {
    private final Map zza;
    private final Context zzb;

    public zzglh(zzayj zzayjVar, zzgko zzgkoVar, Map map, Context context, zzgsw zzgswVar) {
        super("dPrB1FLd/Bbo5RxKgSdvfibnIOv6FMtX1AY/D2kPsF68xRbDLjx5GOOKLLT66SVV", "W8iCLPrCMGpmWfg7tHbzyws4cx7ybwue/Yte0DtmBT8=", zzayjVar, zzgkoVar, zzgswVar.zza(126));
        this.zza = map;
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object invoke = method.invoke("", (InputEvent) this.zza.get("evt"), this.zzb);
        invoke.getClass();
        Object[] objArr = (Object[]) invoke;
        zzays zza = zzayt.zza();
        zza.zza(((Long) objArr[0]).longValue());
        zzazv zzb = zzazv.zzb(((Long) objArr[1]).intValue());
        zzb.getClass();
        zza.zzb(zzb);
        zzazv zzb2 = zzazv.zzb(((Long) objArr[2]).intValue());
        zzb2.getClass();
        zza.zzc(zzb2);
        synchronized (zzayjVar) {
            zzayjVar.zzag((zzayt) zza.zzbu());
        }
    }
}
