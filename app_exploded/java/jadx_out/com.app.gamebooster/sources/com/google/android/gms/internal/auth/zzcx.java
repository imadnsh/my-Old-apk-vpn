package com.google.android.gms.internal.auth;

import io.sentry.android.core.AbstractC6925S;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzcx extends zzdc {
    public zzcx(zzcz zzczVar, String str, Double d, boolean z) {
        super(zzczVar, str, d, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder m4597n = AbstractC0804Lz.m4597n("Invalid double value for ", this.zzc, ": ");
            m4597n.append((String) obj);
            AbstractC6925S.m30751h("PhenotypeFlag", m4597n.toString());
            return null;
        }
    }
}
