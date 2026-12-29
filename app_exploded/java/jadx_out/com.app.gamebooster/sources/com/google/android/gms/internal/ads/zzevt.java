package com.google.android.gms.internal.ads;

import android.location.Location;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.ironsource.C4933c7;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzevt implements zzfdt {
    final zzfmj zza;
    private final long zzb;
    private final long zzc;

    public zzevt(zzfmj zzfmjVar, long j, long j2) {
        this.zza = zzfmjVar;
        this.zzb = j;
        this.zzc = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        Bundle bundle = (Bundle) obj;
        zzfmj zzfmjVar = this.zza;
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzfmjVar.zzd;
        bundle.putInt("http_timeout_millis", zzmVar.zzw);
        bundle.putString("slotname", zzfmjVar.zzg);
        int i = zzfmjVar.zzp.zza;
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 1) {
            bundle.putBoolean("is_new_rewarded", true);
        } else if (i2 == 2) {
            bundle.putBoolean("is_rewarded_interstitial", true);
        }
        long j = this.zzb;
        bundle.putLong("start_signals_timestamp", j);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpA)).booleanValue()) {
            bundle.putLong("tsi", j - this.zzc);
        }
        zzfmy.zzd(bundle, "is_sdk_preload", true, zzmVar.zzc());
        zzfmy.zzb(bundle, "prefetch_type", "zenith_v2", zzmVar.zzd());
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.US);
        long j2 = zzmVar.zzb;
        zzfmy.zzb(bundle, "cust_age", simpleDateFormat.format(new Date(j2)), j2 != -1);
        zzfmy.zzf(bundle, HandleInvocationsFromAdViewer.KEY_EXTRAS, zzmVar.zzc);
        int i3 = zzmVar.zzd;
        zzfmy.zzc(bundle, "cust_gender", i3, i3 != -1);
        zzfmy.zzg(bundle, "kw", zzmVar.zze);
        int i4 = zzmVar.zzg;
        zzfmy.zzc(bundle, "tag_for_child_directed_treatment", i4, i4 != -1);
        if (zzmVar.zzf) {
            bundle.putBoolean("test_request", true);
        }
        bundle.putInt("ppt_p13n", zzmVar.zzy);
        int i5 = zzmVar.zza;
        zzfmy.zzc(bundle, "d_imp_hdr", 1, i5 >= 2 && zzmVar.zzh);
        String str = zzmVar.zzi;
        zzfmy.zzb(bundle, "ppid", str, i5 >= 2 && !TextUtils.isEmpty(str));
        Location location = zzmVar.zzk;
        if (location != null) {
            float accuracy = location.getAccuracy() * 1000.0f;
            long time = location.getTime() * 1000;
            double latitude = location.getLatitude() * 1.0E7d;
            double longitude = 1.0E7d * location.getLongitude();
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("radius", accuracy);
            bundle2.putLong(C4933c7.f34729s, (long) latitude);
            bundle2.putLong(Constants.LONG, (long) longitude);
            bundle2.putLong("time", time);
            bundle.putBundle("uule", bundle2);
        }
        zzfmy.zze(bundle, "url", zzmVar.zzl);
        zzfmy.zzg(bundle, "neighboring_content_urls", zzmVar.zzv);
        zzfmy.zzf(bundle, "custom_targeting", zzmVar.zzn);
        zzfmy.zzg(bundle, "category_exclusions", zzmVar.zzo);
        zzfmy.zze(bundle, "request_agent", zzmVar.zzp);
        zzfmy.zze(bundle, "request_pkg", zzmVar.zzq);
        zzfmy.zzd(bundle, "is_designed_for_families", zzmVar.zzr, i5 >= 7);
        if (i5 >= 8) {
            int i6 = zzmVar.zzt;
            zzfmy.zzc(bundle, "tag_for_under_age_of_consent", i6, i6 != -1);
            zzfmy.zze(bundle, "max_ad_content_rating", zzmVar.zzu);
        }
        int i7 = zzmVar.zzB;
        zzfmy.zzc(bundle, "tfat", i7, i7 != -1);
        Bundle bundle3 = zzfmjVar.zze;
        zzfmy.zzh(bundle, "plcs", Integer.valueOf(bundle3.getInt("plcs")));
        zzfmy.zzh(bundle, "plbs", Integer.valueOf(bundle3.getInt("plbs")));
        zzfmy.zze(bundle, "plid", bundle3.getString("plid"));
        zzfmy.zzc(bundle, "s2s_rr", 1, zzfmjVar.zzv && !(zzmVar.zzs == null && zzmVar.zzx == null));
    }
}
