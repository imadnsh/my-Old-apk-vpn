package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import p000.AbstractC8323vk;
import p000.GD0;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzeqn {
    final String zza;
    final String zzb;
    int zzc;
    long zzd;
    final Integer zze;

    public zzeqn(String str, String str2, int i, long j, Integer num) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        this.zzd = j;
        this.zze = num;
    }

    public final String toString() {
        Integer num;
        String str = this.zza;
        int i = this.zzc;
        long j = this.zzd;
        StringBuilder sb = new StringBuilder(MA2.m4672u(String.valueOf(str).length(), 1, String.valueOf(i).length(), 1, String.valueOf(j).length()));
        AbstractC8323vk.m35208s(i, str, ".", ".", sb);
        sb.append(j);
        String sb2 = sb.toString();
        String str2 = this.zzb;
        if (!TextUtils.isEmpty(str2)) {
            sb2 = GD0.m2530l(sb2, ".", new StringBuilder(sb2.length() + 1 + String.valueOf(str2).length()), str2);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcv)).booleanValue() || (num = this.zze) == null || TextUtils.isEmpty(str2)) {
            return sb2;
        }
        StringBuilder sb3 = new StringBuilder(sb2.length() + 1 + num.toString().length());
        sb3.append(sb2);
        sb3.append(".");
        sb3.append(num);
        return sb3.toString();
    }
}
