package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzglp extends zzglw {
    private final Context zza;

    public zzglp(zzayj zzayjVar, zzgko zzgkoVar, Context context, zzgsw zzgswVar) {
        super("kp8zvMvDuQEKQNS9y60L+4ulOuSXv+Gk6pn9TnrpCuaFxVpyjSfXV6pt9nOPICn2", "djkiTpDogfg+tiYFCIXATRgDiw6fJVwJuIupmpwzg0M=", zzayjVar, zzgkoVar, zzgswVar.zza(119));
        this.zza = context;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        Object[] objArr = (Object[]) method.invoke("", this.zza);
        objArr.getClass();
        synchronized (zzayjVar) {
            zzayjVar.zzc(((Long) objArr[0]).longValue());
            zzayjVar.zzS(((Long) objArr[1]).longValue());
        }
    }
}
