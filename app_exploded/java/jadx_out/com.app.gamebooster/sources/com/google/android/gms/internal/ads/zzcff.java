package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ironsource.C5126m4;
import java.util.Map;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcff {
    public static String zza(String str, Context context, boolean z, Map map) {
        String zzk;
        if ((((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbi)).booleanValue() && !z) || !com.google.android.gms.ads.internal.zzt.zzD().zzb(context) || TextUtils.isEmpty(str) || (zzk = com.google.android.gms.ads.internal.zzt.zzD().zzk(context)) == null) {
            return str;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzba)).booleanValue() && str.contains(str2)) {
            if (com.google.android.gms.ads.internal.zzt.zzc().zzh(str)) {
                com.google.android.gms.ads.internal.zzt.zzD().zzl(context, zzk, (Map) map.get("_ac"));
                return zzd(str, context).replace(str2, zzk);
            }
            if (!com.google.android.gms.ads.internal.zzt.zzc().zzi(str)) {
                return str;
            }
            com.google.android.gms.ads.internal.zzt.zzD().zzm(context, zzk, (Map) map.get("_ai"));
            return zzd(str, context).replace(str2, zzk);
        }
        if (str.contains("fbs_aeid")) {
            return str;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaZ)).booleanValue()) {
            return str;
        }
        if (com.google.android.gms.ads.internal.zzt.zzc().zzh(str)) {
            com.google.android.gms.ads.internal.zzt.zzD().zzl(context, zzk, (Map) map.get("_ac"));
            return zzc(zzd(str, context), "fbs_aeid", zzk).toString();
        }
        if (!com.google.android.gms.ads.internal.zzt.zzc().zzi(str)) {
            return str;
        }
        com.google.android.gms.ads.internal.zzt.zzD().zzm(context, zzk, (Map) map.get("_ai"));
        return zzc(zzd(str, context), "fbs_aeid", zzk).toString();
    }

    public static String zzb(Uri uri, Context context, Map map) {
        String zzk;
        if (com.google.android.gms.ads.internal.zzt.zzD().zzb(context) && (zzk = com.google.android.gms.ads.internal.zzt.zzD().zzk(context)) != null) {
            String str = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzbb);
            String uri2 = uri.toString();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzba)).booleanValue() && uri2.contains(str)) {
                com.google.android.gms.ads.internal.zzt.zzD().zzl(context, zzk, (Map) map.get("_ac"));
                return zzd(uri2, context).replace(str, zzk);
            }
            if (TextUtils.isEmpty(uri.getQueryParameter("fbs_aeid"))) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzaZ)).booleanValue()) {
                    String uri3 = zzc(zzd(uri2, context), "fbs_aeid", zzk).toString();
                    com.google.android.gms.ads.internal.zzt.zzD().zzl(context, zzk, (Map) map.get("_ac"));
                    return uri3;
                }
            }
            return uri2;
        }
        return uri.toString();
    }

    public static Uri zzc(String str, String str2, String str3) {
        int indexOf = str.indexOf("&adurl");
        if (indexOf == -1) {
            indexOf = str.indexOf("?adurl");
        }
        if (indexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i = indexOf + 1;
        StringBuilder sb = new StringBuilder(str.substring(0, i));
        AbstractC8323vk.m35210u(sb, str2, "=", str3, C5126m4.j.f36035c);
        sb.append(str.substring(i));
        return Uri.parse(sb.toString());
    }

    private static String zzd(String str, Context context) {
        String zzi = com.google.android.gms.ads.internal.zzt.zzD().zzi(context);
        String zzj = com.google.android.gms.ads.internal.zzt.zzD().zzj(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(zzi)) {
            str = zzc(str, "gmp_app_id", zzi).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(zzj)) ? str : zzc(str, "fbs_aiid", zzj).toString();
    }
}
