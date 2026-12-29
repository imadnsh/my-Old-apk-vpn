package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.view.View;
import com.adjust.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdsr {
    private final zzdxt zza;
    private final zzdwi zzb;
    private final zzcvv zzc;
    private final zzdrm zzd;

    public zzdsr(zzdxt zzdxtVar, zzdwi zzdwiVar, zzcvv zzcvvVar, zzdrm zzdrmVar) {
        this.zza = zzdxtVar;
        this.zzb = zzdwiVar;
        this.zzc = zzcvvVar;
        this.zzd = zzdrmVar;
    }

    public final View zza() throws zzcmn {
        zzcly zza = this.zza.zza(com.google.android.gms.ads.internal.client.zzr.zzb(), null, null);
        zza.zzE().setVisibility(8);
        zza.zzab("/sendMessageToSdk", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsq
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzdsr.this.zzb((zzcly) obj, map);
            }
        });
        zza.zzab("/adMuted", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsl
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzdsr.this.zzc((zzcly) obj, map);
            }
        });
        WeakReference weakReference = new WeakReference(zza);
        zzbqs zzbqsVar = new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsm
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, final Map map) {
                zzcly zzclyVar = (zzcly) obj;
                zzcnx zzP = zzclyVar.zzP();
                final zzdsr zzdsrVar = zzdsr.this;
                zzP.zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdsp
                    @Override // com.google.android.gms.internal.ads.zzcnv
                    public final /* synthetic */ void zza(boolean z, int i, String str, String str2) {
                        zzdsr.this.zzf(map, z, i, str, str2);
                    }
                });
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    zzclyVar.loadData(str, "text/html", Constants.ENCODING);
                } else {
                    zzclyVar.loadDataWithBaseURL(str2, str, "text/html", Constants.ENCODING, null);
                }
            }
        };
        zzdwi zzdwiVar = this.zzb;
        zzdwiVar.zzh(weakReference, "/loadHtml", zzbqsVar);
        zzdwiVar.zzh(new WeakReference(zza), "/showOverlay", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsn
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzdsr.this.zzd((zzcly) obj, map);
            }
        });
        zzdwiVar.zzh(new WeakReference(zza), "/hideOverlay", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdso
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzdsr.this.zze((zzcly) obj, map);
            }
        });
        return zza.zzE();
    }

    public final /* synthetic */ void zzb(zzcly zzclyVar, Map map) {
        this.zzb.zzf("sendMessageToNativeJs", map);
    }

    public final /* synthetic */ void zzc(zzcly zzclyVar, Map map) {
        this.zzd.zzt();
    }

    public final /* synthetic */ void zzd(zzcly zzclyVar, Map map) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("Showing native ads overlay.");
        zzclyVar.zzE().setVisibility(0);
        this.zzc.zze(true);
    }

    public final /* synthetic */ void zze(zzcly zzclyVar, Map map) {
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("Hiding native ads overlay.");
        zzclyVar.zzE().setVisibility(8);
        this.zzc.zze(false);
    }

    public final /* synthetic */ void zzf(Map map, boolean z, int i, String str, String str2) {
        HashMap m34594l = AbstractC13186t92.m34594l("messageType", "htmlLoaded");
        m34594l.put("id", (String) map.get("id"));
        this.zzb.zzf("sendMessageToNativeJs", m34594l);
    }
}
