package com.google.android.gms.internal.ads;

import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class zzfzi extends zzfzj {
    protected final HashSet zza;
    protected final JSONObject zzb;
    protected final long zzc;

    public zzfzi(zzfzb zzfzbVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(zzfzbVar);
        this.zza = new HashSet(hashSet);
        this.zzb = jSONObject;
        this.zzc = j;
    }
}
