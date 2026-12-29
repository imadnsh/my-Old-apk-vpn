package com.google.android.gms.internal.ads;

import android.net.NetworkCapabilities;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgln extends zzglw {
    private final Map zza;

    public zzgln(zzayj zzayjVar, zzgko zzgkoVar, Map map, zzgsw zzgswVar) {
        super("JHPgrF/GJ+xfdFc5M0Va3VgcDOPprwjcv3t5xEePlXbcDZRjC1x7kZViVabklJhB", "PXMSyPL2PaN0Txfytv/w/tYKy/8JjWBBsH5AksHt7WE=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE));
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        Map map = this.zza;
        Object[] objArr = (Object[]) method.invoke("", (NetworkCapabilities) map.get("ntc"), (Long) map.get("vs"), (Long) map.get("vf"));
        objArr.getClass();
        synchronized (zzayjVar) {
            try {
                zzayjVar.zzf(((Long) objArr[0]).longValue());
                long longValue = ((Long) objArr[1]).longValue();
                if (longValue >= 0) {
                    zzayjVar.zzab(longValue);
                }
                long longValue2 = ((Long) objArr[2]).longValue();
                if (longValue2 >= 0) {
                    zzayjVar.zzac(longValue2);
                }
                if (objArr.length > 3 && (obj = objArr[3]) != null) {
                    zzazv zzb = zzazv.zzb(((Long) obj).intValue());
                    if (zzb == null) {
                        throw null;
                    }
                    zzayjVar.zzY(zzb);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
