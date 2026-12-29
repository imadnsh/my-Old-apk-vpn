package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import p000.Ac2;
import p000.C12608pg0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzenb {
    private final Context zza;

    public zzenb(Context context) {
        this.zza = context;
    }

    public final ListenableFuture zza(boolean z) {
        try {
            C12608pg0 c12608pg0 = new C12608pg0(z);
            Ac2 m233a = Ac2.m233a(this.zza);
            return m233a != null ? m233a.m234b(c12608pg0) : zzheh.zzc(new IllegalStateException());
        } catch (Exception e) {
            return zzheh.zzc(e);
        }
    }
}
