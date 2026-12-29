package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.crypto.Mac;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzidl extends ThreadLocal {
    final /* synthetic */ zzidm zza;

    public zzidl(zzidm zzidmVar) {
        Objects.requireNonNull(zzidmVar);
        this.zza = zzidmVar;
    }

    @Override // java.lang.ThreadLocal
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Mac initialValue() {
        try {
            zzicx zzicxVar = zzicx.zzb;
            zzidm zzidmVar = this.zza;
            Mac mac = (Mac) zzicxVar.zzb(zzidmVar.zzb());
            mac.init(zzidmVar.zzc());
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
