package com.google.android.gms.internal.ads;

import com.safedk.android.analytics.brandsafety.C5626m;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgll extends zzglw {
    private final Map zza;

    public zzgll(zzayj zzayjVar, zzgko zzgkoVar, Map map, zzgsw zzgswVar) {
        super("GURqWW4QG4REAys/dgFhV2rABuJukglkUpCWgGo2gA8o+tUa4gm5w5mbLTr1WVBG", "PM6sqImGl2uv8ekyTTAKbgbICIvsUCCuiaNt0GnSUZg=", zzayjVar, zzgkoVar, zzgswVar.zza(125));
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzglw
    public final void zza(Method method, zzayj zzayjVar) throws IllegalAccessException, InvocationTargetException {
        List list = (List) this.zza.get(C5626m.f40432B);
        if (list == null) {
            return;
        }
        Object invoke = method.invoke("", list);
        invoke.getClass();
        Long l = (Long) invoke;
        synchronized (zzayjVar) {
            try {
                zzayy zzb = zzayy.zzb(l.intValue());
                if (zzb == null) {
                    throw null;
                }
                zzayjVar.zzai(zzb);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
