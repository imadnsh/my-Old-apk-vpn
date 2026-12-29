package com.google.android.gms.internal.ads;

import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzgzc {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    public zzgzc(Object obj, Object obj2, Object obj3) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = obj3;
    }

    public final IllegalArgumentException zza() {
        Object obj = this.zzc;
        Object obj2 = this.zzb;
        Object obj3 = this.zza;
        String valueOf = String.valueOf(obj3);
        String valueOf2 = String.valueOf(obj2);
        String valueOf3 = String.valueOf(obj3);
        String valueOf4 = String.valueOf(obj);
        int length = valueOf.length();
        int length2 = valueOf2.length();
        int length3 = valueOf3.length();
        StringBuilder sb = new StringBuilder(MA2.m4672u(length, 33, length2, 5, length3) + 1 + valueOf4.length());
        AbstractC8323vk.m35210u(sb, "Multiple entries with same key: ", valueOf, "=", valueOf2);
        return new IllegalArgumentException(AbstractC8432xM.m35722h(sb, " and ", valueOf3, "=", valueOf4));
    }
}
