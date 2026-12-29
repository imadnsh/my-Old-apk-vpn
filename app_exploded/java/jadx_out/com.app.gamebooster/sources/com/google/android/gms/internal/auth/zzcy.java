package com.google.android.gms.internal.auth;

import android.util.Base64;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzcy extends zzdc {
    final /* synthetic */ zzhy zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcy(zzcz zzczVar, String str, Object obj, boolean z, zzhy zzhyVar) {
        super(zzczVar, "getTokenRefactor__blocked_packages", obj, true, null);
        this.zza = zzhyVar;
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final Object zza(Object obj) {
        try {
            return zzhs.zzp(Base64.decode((String) obj, 3));
        } catch (IOException | IllegalArgumentException unused) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Invalid byte[] value for ", this.zzc, ": ");
            m4597n.append((String) obj);
            AbstractC6925S.m30751h("PhenotypeFlag", m4597n.toString());
            return null;
        }
    }
}
