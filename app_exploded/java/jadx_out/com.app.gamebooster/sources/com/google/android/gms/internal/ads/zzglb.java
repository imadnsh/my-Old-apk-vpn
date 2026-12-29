package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzglb extends zzglw {
    public zzglb(zzayj zzayjVar, zzgko zzgkoVar, zzgsw zzgswVar) {
        super("wZmsDxUwnWOYfEC6IybPugMC/+F8MJaGF4Dq7bWHWWfeEwGSZNHRv1ZpVdsal+NX", "S5hQu2fMXVVHeAr+s6ADiWuGqeaYSIiJFoJ3EF3pgvI=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE));
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        synchronized (zzayjVar) {
            zzayjVar.zza("E");
            zzayjVar.zzB(0L);
            zzayjVar.zzaa("D");
        }
        Object[] objArr = (Object[]) method.invoke("", null);
        objArr.getClass();
        synchronized (zzayjVar) {
            zzayjVar.zza((String) objArr[0]);
            zzayjVar.zzB(((Long) objArr[1]).longValue());
            zzayjVar.zzaa((String) objArr[2]);
        }
    }
}
