package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class zzeqd implements zzend {
    private static Bundle zzd(Bundle bundle) {
        return bundle == null ? new Bundle() : new Bundle(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        return !TextUtils.isEmpty(zzflqVar.zzv.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, ""));
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(zzfmb zzfmbVar, zzflq zzflqVar) {
        JSONObject jSONObject = zzflqVar.zzv;
        String optString = jSONObject.optString(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "");
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        zzfmi zzfmiVar = new zzfmi();
        zzfmiVar.zzA(zzfmjVar);
        zzfmiVar.zzg(optString);
        zzfmiVar.zzy(true);
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzfmjVar.zzd;
        Bundle zzd = zzd(zzmVar.zzm);
        Bundle zzd2 = zzd(zzd.getBundle("com.google.ads.mediation.admob.AdMobAdapter"));
        zzd2.putInt("gw", 1);
        String optString2 = jSONObject.optString("mad_hac", null);
        if (optString2 != null) {
            zzd2.putString("mad_hac", optString2);
        }
        String optString3 = jSONObject.optString("adJson", null);
        if (optString3 != null) {
            zzd2.putString("_ad", optString3);
        }
        zzd2.putBoolean("_noRefresh", true);
        JSONObject jSONObject2 = zzflqVar.zzD;
        Iterator<String> keys = jSONObject2.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String optString4 = jSONObject2.optString(next, null);
            if (next != null) {
                zzd2.putString(next, optString4);
            }
        }
        zzd.putBundle("com.google.ads.mediation.admob.AdMobAdapter", zzd2);
        zzfmiVar.zza(new com.google.android.gms.ads.internal.client.zzm(zzmVar.zza, zzmVar.zzb, zzd2, zzmVar.zzd, zzmVar.zze, zzmVar.zzf, zzmVar.zzg, zzmVar.zzh, zzmVar.zzi, zzmVar.zzj, zzmVar.zzk, zzmVar.zzl, zzd, zzmVar.zzn, zzmVar.zzo, zzmVar.zzp, zzmVar.zzq, zzmVar.zzr, zzmVar.zzs, zzmVar.zzt, zzmVar.zzu, zzmVar.zzv, zzmVar.zzw, zzmVar.zzx, zzmVar.zzy, zzmVar.zzz, zzmVar.zzA, zzmVar.zzB));
        zzfmiVar.zzz(zzflqVar.zzaK);
        zzfmj zzB = zzfmiVar.zzB();
        Bundle bundle = new Bundle();
        zzflt zzfltVar = zzfmbVar.zzb.zzb;
        Bundle bundle2 = new Bundle();
        bundle2.putStringArrayList("nofill_urls", new ArrayList<>(zzfltVar.zza));
        bundle2.putInt("refresh_interval", zzfltVar.zzc);
        bundle2.putString("gws_query_id", zzfltVar.zzb);
        bundle.putBundle("parent_common_config", bundle2);
        Bundle m4658g = MA2.m4658g("initial_ad_unit_id", zzfmjVar.zzg);
        m4658g.putString("allocation_id", zzflqVar.zzw);
        m4658g.putString("ad_source_name", zzflqVar.zzF);
        m4658g.putStringArrayList("click_urls", new ArrayList<>(zzflqVar.zzc));
        m4658g.putStringArrayList("imp_urls", new ArrayList<>(zzflqVar.zzd));
        m4658g.putStringArrayList("manual_tracking_urls", new ArrayList<>(zzflqVar.zzp));
        m4658g.putStringArrayList("fill_urls", new ArrayList<>(zzflqVar.zzm));
        m4658g.putStringArrayList("video_start_urls", new ArrayList<>(zzflqVar.zzg));
        m4658g.putStringArrayList("video_reward_urls", new ArrayList<>(zzflqVar.zzh));
        m4658g.putStringArrayList("video_complete_urls", new ArrayList<>(zzflqVar.zzi));
        m4658g.putString("transaction_id", zzflqVar.zzj);
        m4658g.putString("valid_from_timestamp", zzflqVar.zzk);
        m4658g.putBoolean("is_closable_area_disabled", zzflqVar.zzP);
        m4658g.putString("recursive_server_response_data", zzflqVar.zzao);
        m4658g.putBoolean("is_analytics_logging_enabled", zzflqVar.zzW);
        zzcdf zzcdfVar = zzflqVar.zzl;
        if (zzcdfVar != null) {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("rb_amount", zzcdfVar.zzb);
            bundle3.putString("rb_type", zzcdfVar.zza);
            m4658g.putParcelableArray("rewards", new Bundle[]{bundle3});
        }
        bundle.putBundle("parent_ad_config", m4658g);
        return zzc(zzB, bundle, zzflqVar, zzfmbVar);
    }

    public abstract ListenableFuture zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar);
}
