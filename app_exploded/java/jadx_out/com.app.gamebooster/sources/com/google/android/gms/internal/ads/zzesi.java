package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzesi extends zzcwx {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzesi(zzesm zzesmVar, View view, zzcly zzclyVar, zzcyw zzcywVar, zzflr zzflrVar) {
        super(view, null, zzcywVar, zzflrVar);
        Objects.requireNonNull(zzesmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcwx
    public final zzdfo zze(Set set) {
        return new zzdfo(Collections.EMPTY_SET);
    }
}
