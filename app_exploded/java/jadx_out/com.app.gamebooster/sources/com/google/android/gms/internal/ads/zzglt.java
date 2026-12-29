package com.google.android.gms.internal.ads;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzglt extends zzglw {
    private static final Long zza = -1L;
    private final zzggx zzb;
    private final Context zzc;
    private final Map zzd;

    public zzglt(zzayj zzayjVar, zzgko zzgkoVar, zzggx zzggxVar, Context context, Map map, zzgsw zzgswVar) {
        super("QC2inX2rVYlLyAvYmAXGTvbmRz6tw3/Dxo4VAeyxBtKEa41CBMsNZzZtM5Qczqdz", "65AIbr2mG+cwymkto1zLryK4Ep8XjueiX2SWmLe4Cqg=", zzayjVar, zzgkoVar, zzgswVar.zza(Sdk.SDKError.Reason.TPAT_ERROR_VALUE));
        this.zzb = zzggxVar;
        this.zzc = context;
        this.zzd = map;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        zzggx zzggxVar = this.zzb;
        Object[] objArr = (Object[]) method.invoke("", Integer.valueOf(zzggxVar.ordinal()), this.zzc, zzgvw.zza(this.zzd.get("up"), Boolean.TRUE));
        objArr.getClass();
        synchronized (zzayjVar) {
            try {
                if (zzggxVar == zzggx.QUERY) {
                    Object obj = objArr[0];
                    Long l = zza;
                    zzayjVar.zzq(((Long) zzgvw.zza(obj, l)).longValue());
                    zzayjVar.zzr(((Long) zzgvw.zza(objArr[1], l)).longValue());
                }
                zzayjVar.zzg(((Long) objArr[2]).longValue());
                zzayjVar.zzT(((Long) objArr[3]).longValue());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
