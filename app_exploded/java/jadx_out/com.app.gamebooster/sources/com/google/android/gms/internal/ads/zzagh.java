package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final /* synthetic */ class zzagh implements zzagi {
    static final /* synthetic */ zzagh zza = new zzagh();

    private /* synthetic */ zzagh() {
    }

    @Override // com.google.android.gms.internal.ads.zzagi
    public final /* synthetic */ Constructor zza() {
        int i = zzagk.zza;
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(zzago.class).getConstructor(Integer.TYPE);
        }
        return null;
    }
}
