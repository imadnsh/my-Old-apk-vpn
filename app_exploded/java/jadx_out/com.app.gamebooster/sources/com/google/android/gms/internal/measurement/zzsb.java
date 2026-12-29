package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.File;
import p000.AbstractC12315ns0;
import p000.C11500is0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzsb {
    private final Uri.Builder zza = new Uri.Builder().scheme("file").authority("").path("/");
    private final C11500is0 zzb = AbstractC12315ns0.m32841n();

    private zzsb() {
    }

    public final zzsb zza(File file) {
        this.zza.path(file.getAbsolutePath());
        return this;
    }

    public final Uri zzb() {
        return this.zza.encodedFragment(zzsp.zzb(this.zzb.m31341g())).build();
    }

    public /* synthetic */ zzsb(byte[] bArr) {
    }
}
