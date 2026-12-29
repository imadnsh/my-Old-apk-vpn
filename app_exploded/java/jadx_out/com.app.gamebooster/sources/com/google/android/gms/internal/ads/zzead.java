package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.C5126m4;
import p000.Or2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzead implements zzdhi, zzdfq, zzdef, zzdmv {
    private final zzear zza;
    private final zzebb zzb;
    private final Context zzc;

    public zzead(zzear zzearVar, zzebb zzebbVar, Context context) {
        this.zza = zzearVar;
        this.zzb = zzebbVar;
        this.zzc = context;
    }

    private final void zzc(Bundle bundle, zzgzb zzgzbVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcV)).booleanValue() || bundle == null) {
            return;
        }
        bundle.putLong(zzeaf.PUBLIC_API_CALLBACK.zza(), com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        zzear zzearVar = this.zza;
        zzearVar.zzh();
        if (bundle.containsKey("ls")) {
            zzearVar.zzd("ls", true != bundle.getBoolean("ls") ? "0" : "1");
        }
        int size = zzgzbVar.size();
        for (int i = 0; i < size; i++) {
            zzeag zzeagVar = (zzeag) zzgzbVar.get(i);
            long j = bundle.getLong(zzeagVar.zzb().zza(), -1L);
            long j2 = bundle.getLong(zzeagVar.zzc().zza(), -1L);
            if (j > 0 && j2 > 0) {
                zzearVar.zzd(zzeagVar.zza(), String.valueOf(j2 - j));
            }
        }
        zzf(bundle.getBundle("client_sig_latency_key"));
        zzf(bundle.getBundle("gms_sig_latency_key"));
    }

    private final void zzf(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (String str : bundle.keySet()) {
            long j = bundle.getLong(str);
            if (j >= 0) {
                this.zza.zzd(str, String.valueOf(j));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        r2 = r3.getHistoricalProcessExitReasons(r2.getPackageName(), 0, 1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzh() {
        /*
            r6 = this;
            com.google.android.gms.internal.ads.zzblb r0 = com.google.android.gms.internal.ads.zzbly.zzd
            java.lang.Object r0 = r0.zze()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r1 = "Invalid number format in appExitInfoReasonAllowlist: "
            if (r0 == 0) goto L12
            goto Ld4
        L12:
            com.google.android.gms.internal.ads.zzcgh r0 = com.google.android.gms.ads.internal.zzt.zzh()
            r2 = 1
            boolean r0 = r0.zze(r2)
            if (r0 != 0) goto Ld4
            boolean r0 = com.google.android.gms.common.util.PlatformVersion.isAtLeastR()
            if (r0 == 0) goto Ld4
            com.google.android.gms.internal.ads.zzbji r0 = com.google.android.gms.internal.ads.zzbjr.zzln
            com.google.android.gms.internal.ads.zzbjp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r2.zzd(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto Ld4
            android.content.Context r2 = r6.zzc     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.lang.String r3 = "activity"
            java.lang.Object r3 = r2.getSystemService(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            android.app.ActivityManager r3 = (android.app.ActivityManager) r3     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            if (r3 == 0) goto Ld4
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.util.List r2 = p000.AbstractC1204S2.m6591o(r3, r2)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            if (r2 == 0) goto Ld4
            boolean r3 = r2.isEmpty()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            if (r3 != 0) goto Ld4
            r3 = 0
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            android.app.ApplicationExitInfo r2 = p000.AbstractC1204S2.m6585i(r2)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            int r2 = p000.AbstractC1204S2.m6578b(r2)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            r3 = 44
            com.google.android.gms.internal.ads.zzgvn r3 = com.google.android.gms.internal.ads.zzgvn.zzd(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            com.google.android.gms.internal.ads.zzgwo r3 = com.google.android.gms.internal.ads.zzgwo.zza(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            com.google.android.gms.internal.ads.zzgvn r4 = com.google.android.gms.internal.ads.zzgvn.zzc()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            com.google.android.gms.internal.ads.zzgwo r3 = r3.zze(r4)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            com.google.android.gms.internal.ads.zzgwo r3 = r3.zzd()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.lang.Iterable r0 = r3.zzf(r0)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
        L7c:
            boolean r3 = r0.hasNext()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            if (r3 == 0) goto Ld4
            java.lang.Object r3 = r0.next()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac java.lang.NumberFormatException -> Lae
            if (r3 != r2) goto L7c
            com.google.android.gms.internal.ads.zzebb r0 = r6.zzb     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.util.Map r1 = r0.zza()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.lang.String r3 = "action"
            java.lang.String r4 = "aei"
            r1.put(r3, r4)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.lang.String r3 = "aeir"
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            r1.put(r3, r2)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            r0.zzf(r1)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            goto Ld4
        La8:
            r0 = move-exception
            goto Lcb
        Laa:
            r0 = move-exception
            goto Lcb
        Lac:
            r0 = move-exception
            goto Lcb
        Lae:
            java.lang.String r4 = java.lang.String.valueOf(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            int r4 = r4.length()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            int r4 = r4 + 53
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            r5.<init>(r4)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            r5.append(r1)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            r5.append(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            java.lang.String r3 = r5.toString()     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            com.google.android.gms.ads.internal.util.zze.zza(r3)     // Catch: java.lang.RuntimeException -> La8 java.lang.NoClassDefFoundError -> Laa java.lang.NoSuchMethodError -> Lac
            goto L7c
        Lcb:
            java.lang.String r1 = "CsiAdLoadListener.maybeLogAppExitInfo"
            com.google.android.gms.internal.ads.zzcgh r2 = com.google.android.gms.ads.internal.zzt.zzh()
            r2.zzh(r0, r1)
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzead.zzh():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzdmv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzd(com.google.android.gms.ads.nonagon.signalgeneration.zzbc r6) {
        /*
            r5 = this;
            com.google.android.gms.internal.ads.zzbji r0 = com.google.android.gms.internal.ads.zzbjr.zzig
            com.google.android.gms.internal.ads.zzbjp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r0 = r1.zzd(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L14
            goto Lbc
        L14:
            java.lang.String r0 = "sgs"
            java.lang.String r1 = "action"
            if (r6 != 0) goto L38
            com.google.android.gms.internal.ads.zzear r6 = r5.zza
            java.util.Map r2 = r6.zzc()
            r2.put(r1, r0)
            java.util.Map r0 = r6.zzc()
            java.lang.String r1 = "request_id"
            java.lang.String r2 = "-1"
            r0.put(r1, r2)
            com.google.android.gms.internal.ads.zzebb r0 = r5.zzb
            java.util.Map r6 = r6.zzc()
            r0.zzb(r6)
            return
        L38:
            com.google.android.gms.internal.ads.zzcch r2 = r6.zzc
            if (r2 == 0) goto L43
            android.os.Bundle r2 = r2.zzm
            com.google.android.gms.internal.ads.zzgzb r3 = com.google.android.gms.internal.ads.zzeag.zza
            r5.zzc(r2, r3)
        L43:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> Lbd
            java.lang.String r3 = r6.zzb     // Catch: org.json.JSONException -> Lbd
            r2.<init>(r3)     // Catch: org.json.JSONException -> Lbd
            com.google.android.gms.internal.ads.zzear r3 = r5.zza
            java.util.Map r4 = r3.zzc()
            r4.put(r1, r0)
            java.util.Map r0 = r3.zzc()
            com.google.android.gms.internal.ads.zzbji r1 = com.google.android.gms.internal.ads.zzbjr.zzlu
            com.google.android.gms.internal.ads.zzbjp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r3.zzd(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L6a
            goto L87
        L6a:
            java.lang.String r1 = "extras"
            org.json.JSONObject r1 = r2.getJSONObject(r1)     // Catch: org.json.JSONException -> L7b
            java.lang.String r2 = "accept_3p_cookie"
            boolean r1 = r1.getBoolean(r2)     // Catch: org.json.JSONException -> L7b
            if (r1 == 0) goto L7d
            java.lang.String r1 = "1"
            goto L89
        L7b:
            r1 = move-exception
            goto L80
        L7d:
            java.lang.String r1 = "0"
            goto L89
        L80:
            int r2 = com.google.android.gms.ads.internal.util.zze.zza
            java.lang.String r2 = "Error retrieving JSONObject from the requestJson, "
            com.google.android.gms.ads.internal.util.client.zzo.zzg(r2, r1)
        L87:
            java.lang.String r1 = "na"
        L89:
            java.lang.String r2 = "tpc"
            r0.put(r2, r1)
            com.google.android.gms.internal.ads.zzcch r6 = r6.zzc
            if (r6 == 0) goto L99
            com.google.android.gms.internal.ads.zzear r0 = r5.zza
            android.os.Bundle r6 = r6.zza
            r0.zzb(r6)
        L99:
            com.google.android.gms.internal.ads.zzear r6 = r5.zza
            r6.zzi()
            com.google.android.gms.internal.ads.zzebb r0 = r5.zzb
            java.util.Map r6 = r6.zzc()
            r0.zzb(r6)
            com.google.android.gms.internal.ads.zzbji r6 = com.google.android.gms.internal.ads.zzbjr.zzlm
            com.google.android.gms.internal.ads.zzbjp r0 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r6 = r0.zzd(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto Lbc
            r5.zzh()
        Lbc:
            return
        Lbd:
            com.google.android.gms.internal.ads.zzear r6 = r5.zza
            java.util.Map r0 = r6.zzc()
            java.lang.String r2 = "sgf"
            r0.put(r1, r2)
            java.util.Map r0 = r6.zzc()
            java.lang.String r1 = "sgf_reason"
            java.lang.String r2 = "request_invalid"
            r0.put(r1, r2)
            com.google.android.gms.internal.ads.zzebb r0 = r5.zzb
            java.util.Map r6 = r6.zzc()
            r0.zzb(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzead.zzd(com.google.android.gms.ads.nonagon.signalgeneration.zzbc):void");
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzear zzearVar = this.zza;
        zzearVar.zzc().put("action", "ftl");
        zzearVar.zzd("ftl", String.valueOf(zzeVar.zza));
        zzearVar.zzd("ed", zzeVar.zzc);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziv)).booleanValue()) {
            zzearVar.zzd("emsg", zzeVar.zzb);
        }
        zzearVar.zzi();
        this.zzb.zzb(zzearVar.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdQ(zzcch zzcchVar) {
        this.zza.zzb(zzcchVar.zza);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzll)).booleanValue()) {
            zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final void zzdR(zzfmb zzfmbVar) {
        this.zza.zza(zzfmbVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlk)).booleanValue()) {
            zzh();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdmv
    public final void zze(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzig)).booleanValue()) {
            zzear zzearVar = this.zza;
            zzearVar.zzc().put("action", "sgf");
            zzearVar.zzd("sgf_reason", str);
            zzearVar.zzi();
            this.zzb.zzb(zzearVar.zzc());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final void zzg() {
        zzear zzearVar = this.zza;
        zzearVar.zzc().put("action", C5126m4.i.f35993u);
        zzc(zzearVar.zze(), zzeag.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzoy)).booleanValue()) {
            zzearVar.zzc().put("mafe", true != Or2.m5410b("MUTE_AUDIO") ? "0" : "1");
        }
        zzearVar.zzi();
        this.zzb.zzb(zzearVar.zzc());
    }
}
