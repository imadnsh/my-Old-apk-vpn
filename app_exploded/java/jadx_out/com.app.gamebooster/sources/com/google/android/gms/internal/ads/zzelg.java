package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import p000.AbstractC8323vk;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzelg extends zzelj {
    private final String zza;
    private final String zzb;
    private final Drawable zzc;

    public zzelg(String str, String str2, Drawable drawable) {
        this.zza = str;
        if (str2 == null) {
            throw new NullPointerException("Null imageUrl");
        }
        this.zzb = str2;
        this.zzc = drawable;
    }

    public final boolean equals(Object obj) {
        Drawable drawable;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzelj) {
            zzelj zzeljVar = (zzelj) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzeljVar.zza()) : zzeljVar.zza() == null) {
                if (this.zzb.equals(zzeljVar.zzb()) && ((drawable = this.zzc) != null ? drawable.equals(zzeljVar.zzc()) : zzeljVar.zzc() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.zza;
        int hashCode = (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        Drawable drawable = this.zzc;
        return (hashCode * 1000003) ^ (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzc);
        String str = this.zza;
        int length = String.valueOf(str).length();
        int length2 = valueOf.length();
        String str2 = this.zzb;
        StringBuilder sb = new StringBuilder(str2.length() + length + 42 + 7 + length2 + 1);
        AbstractC8323vk.m35210u(sb, "OfflineAdAssets{advertiserName=", str, ", imageUrl=", str2);
        return GD0.m2530l(", icon=", valueOf, sb, "}");
    }

    @Override // com.google.android.gms.internal.ads.zzelj
    public final String zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzelj
    public final String zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzelj
    public final Drawable zzc() {
        return this.zzc;
    }
}
