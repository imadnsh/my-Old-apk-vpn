package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.firebase.messaging.Constants;
import com.ironsource.C5126m4;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzhi implements Runnable {
    final /* synthetic */ com.google.android.gms.internal.measurement.zzbs zza;
    final /* synthetic */ ServiceConnection zzb;
    final /* synthetic */ zzhj zzc;

    public zzhi(zzhj zzhjVar, com.google.android.gms.internal.measurement.zzbs zzbsVar, ServiceConnection serviceConnection) {
        this.zza = zzbsVar;
        this.zzb = serviceConnection;
        Objects.requireNonNull(zzhjVar);
        this.zzc = zzhjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        zzhj zzhjVar = this.zzc;
        zzhk zzhkVar = zzhjVar.zza;
        zzic zzicVar = zzhkVar.zza;
        zzicVar.zzaX().zzg();
        Bundle bundle2 = new Bundle();
        String zza = zzhjVar.zza();
        bundle2.putString(C5126m4.i.f35952Y, zza);
        try {
            bundle = this.zza.zze(bundle2);
        } catch (Exception e) {
            zzhkVar.zza.zzaW().zzb().zzb("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        if (bundle == null) {
            zzicVar.zzaW().zzb().zza("Install Referrer Service returned a null response");
            bundle = null;
        }
        zzic zzicVar2 = zzhkVar.zza;
        zzicVar2.zzaX().zzg();
        zzic.zzL();
        if (bundle != null) {
            long j = bundle.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                AbstractC0804Lz.m4609z(zzicVar2, "Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundle.getString(Constants.INSTALL_REFERRER);
                if (string == null || string.isEmpty()) {
                    AbstractC0804Lz.m4604u(zzicVar2, "No referrer defined in Install Referrer response");
                } else {
                    zzicVar2.zzaW().zzk().zzb("InstallReferrer API result", string);
                    Bundle zzi = zzicVar2.zzk().zzi(Uri.parse("?".concat(string)));
                    if (zzi == null) {
                        AbstractC0804Lz.m4604u(zzicVar2, "No campaign params defined in Install Referrer result");
                    } else {
                        List asList = Arrays.asList(((String) zzfy.zzbb.zzb(null)).split(","));
                        Iterator<String> it = zzi.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (asList.contains(it.next())) {
                                long j2 = bundle.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j2 > 0) {
                                    zzi.putLong("click_timestamp", j2);
                                }
                            }
                        }
                        if (j == zzicVar2.zzd().zzd.zza()) {
                            zzicVar2.zzaW().zzk().zza("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (zzicVar2.zzB()) {
                            zzicVar2.zzd().zzd.zzb(j);
                            zzicVar2.zzaW().zzk().zzb("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            zzi.putString("_cis", "referrer API v2");
                            zzicVar2.zzj().zzH("auto", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, zzi, zza);
                        }
                    }
                }
            }
        }
        ConnectionTracker.getInstance().unbindService(zzicVar2.zzaZ(), this.zzb);
    }
}
