package com.google.android.gms.internal.auth;

import io.sentry.android.core.AbstractC6925S;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzcw extends zzdc {
    public zzcw(zzcz zzczVar, String str, Boolean bool, boolean z) {
        super(zzczVar, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        if (zzcb.zzc.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (zzcb.zzd.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        StringBuilder m4597n = AbstractC0804Lz.m4597n("Invalid boolean value for ", this.zzc, ": ");
        m4597n.append((String) obj);
        AbstractC6925S.m30751h("PhenotypeFlag", m4597n.toString());
        return null;
    }
}
