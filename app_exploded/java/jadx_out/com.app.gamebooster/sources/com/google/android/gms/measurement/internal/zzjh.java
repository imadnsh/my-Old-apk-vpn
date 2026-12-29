package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.ironsource.C5126m4;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzjh {
    public static void zza(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static Object zzb(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        throw new IllegalStateException(AbstractC0804Lz.m4595l(obj2.getClass().getCanonicalName(), C5126m4.j.f36039e, AbstractC13186t92.m34593k("Invalid conditional user property field type. '", str, "' expected [", cls.getCanonicalName(), "] but was [")));
    }
}
