package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzaue;
import com.google.android.gms.internal.ads.zzauj;
import java.util.Objects;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC8432xM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzbg implements zzaue {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbi zzb;

    public zzbg(zzbl zzblVar, String str, zzbi zzbiVar) {
        this.zza = str;
        this.zzb = zzbiVar;
        Objects.requireNonNull(zzblVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaue
    public final void zza(zzauj zzaujVar) {
        String str = this.zza;
        String obj = zzaujVar.toString();
        String m35722h = AbstractC8432xM.m35722h(new StringBuilder(String.valueOf(str).length() + 21 + String.valueOf(obj).length()), "Failed to load URL: ", str, IOUtils.LINE_SEPARATOR_UNIX, obj);
        int i = zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(m35722h);
        this.zzb.zza((Object) null);
    }
}
