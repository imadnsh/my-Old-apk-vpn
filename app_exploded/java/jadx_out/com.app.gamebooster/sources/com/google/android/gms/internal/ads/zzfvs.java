package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* synthetic */ class zzfvs implements Comparator {
    static final /* synthetic */ zzfvs zza = new zzfvs();

    private /* synthetic */ zzfvs() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzfvh zzfvhVar = (zzfvh) obj2;
        zzfvh zzfvhVar2 = (zzfvh) obj;
        int compare = Double.compare(zzfvhVar.zze(), zzfvhVar2.zze());
        return compare == 0 ? Long.compare(zzfvhVar2.zzd(), zzfvhVar.zzd()) : compare;
    }
}
