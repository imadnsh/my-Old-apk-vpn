package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000.C0954OI;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeoq implements zzend {
    private final Context zza;
    private final zzdor zzb;
    private final Executor zzc;
    private final zzflp zzd;
    private final zzeaw zze;

    public zzeoq(Context context, Executor executor, zzdor zzdorVar, zzflp zzflpVar, zzeaw zzeawVar) {
        this.zza = context;
        this.zzb = zzdorVar;
        this.zzc = executor;
        this.zzd = zzflpVar;
        this.zze = zzeawVar;
    }

    private static String zze(zzflq zzflqVar) {
        try {
            return zzflqVar.zzv.getString("tab_url");
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        Context context = this.zza;
        return (context instanceof Activity) && zzbks.zza(context) && !TextUtils.isEmpty(zze(zzflqVar));
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpg)).booleanValue()) {
            zzeav zza = this.zze.zza();
            zza.zzc("action", "cstm_tbs_rndr");
            zza.zzd();
        }
        String zze = zze(zzflqVar);
        final Uri parse = zze != null ? Uri.parse(zze) : null;
        final zzflt zzfltVar = zzfmbVar.zzb.zzb;
        return zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeop
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzeoq.this.zzc(parse, zzfmbVar, zzflqVar, zzfltVar, obj);
            }
        }, this.zzc);
    }

    public final /* synthetic */ ListenableFuture zzc(Uri uri, zzfmb zzfmbVar, zzflq zzflqVar, zzflt zzfltVar, Object obj) {
        try {
            CustomTabsIntent m5191a = new C0954OI().m5191a();
            m5191a.intent.setData(uri);
            com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc(m5191a.intent, null);
            zzcha zzchaVar = new zzcha();
            zzdnl zzd = this.zzb.zzd(new zzczo(zzfmbVar, zzflqVar, null), new zzdno(new zzeoo(this, zzchaVar, zzflqVar), null));
            zzchaVar.zzc(new AdOverlayInfoParcel(zzcVar, null, zzd.zzi(), null, new VersionInfoParcel(0, 0, false), null, null, zzfltVar.zzb));
            this.zzd.zzd();
            return zzheh.zza(zzd.zzh());
        } catch (Throwable th) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error in CustomTabsAdRenderer", th);
            throw th;
        }
    }

    public final /* synthetic */ zzeaw zzd() {
        return this.zze;
    }
}
