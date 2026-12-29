package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final /* synthetic */ class zzwl implements zzwo {
    static final /* synthetic */ zzwl zza = new zzwl();

    private /* synthetic */ zzwl() {
    }

    @Override // com.google.android.gms.internal.ads.zzwo
    public final /* synthetic */ int zza(Object obj) {
        int i = zzwp.zza;
        String str = ((zzvy) obj).zza;
        return (str.startsWith("OMX.google") || str.startsWith("c2.android")) ? 1 : 0;
    }
}
