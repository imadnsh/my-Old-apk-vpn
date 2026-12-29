package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzihy {
    public static final List zza(Object obj, long j) {
        zziho zzihoVar = (zziho) zzijr.zzl(obj, j);
        if (zzihoVar.zza()) {
            return zzihoVar;
        }
        int size = zzihoVar.size();
        zziho zzh = zzihoVar.zzh(size == 0 ? 10 : size + size);
        zzijr.zzm(obj, j, zzh);
        return zzh;
    }
}
