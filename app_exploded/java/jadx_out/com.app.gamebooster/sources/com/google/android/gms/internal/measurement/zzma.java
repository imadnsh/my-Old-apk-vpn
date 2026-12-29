package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import p000.C1969bi;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzma {
    private static final Map zza = new C1969bi(0);
    private final SharedPreferences zzb;
    private SharedPreferences.OnSharedPreferenceChangeListener zzc;

    public static synchronized void zza() {
        synchronized (zzma.class) {
            Map map = zza;
            Iterator it = map.values().iterator();
            if (it.hasNext()) {
                SharedPreferences sharedPreferences = ((zzma) it.next()).zzb;
                throw null;
            }
            map.clear();
        }
    }
}
