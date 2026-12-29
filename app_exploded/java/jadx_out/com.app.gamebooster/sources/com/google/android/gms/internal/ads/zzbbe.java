package com.google.android.gms.internal.ads;

import java.io.File;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbbe implements zzgbo {
    final /* synthetic */ zzfzs zza;

    public zzbbe(zzbbg zzbbgVar, zzfzs zzfzsVar) {
        this.zza = zzfzsVar;
        Objects.requireNonNull(zzbbgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final boolean zza(File file) {
        try {
            return this.zza.zza(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
