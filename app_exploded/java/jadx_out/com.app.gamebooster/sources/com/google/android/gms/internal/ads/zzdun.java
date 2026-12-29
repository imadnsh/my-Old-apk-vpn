package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.common.util.concurrent.ListenableFuture;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdun {
    private final Context zza;
    private final zzdtt zzb;
    private final zzbbo zzc;
    private final VersionInfoParcel zzd;
    private final com.google.android.gms.ads.internal.zza zze;
    private final zzbiq zzf;
    private final Executor zzg;
    private final zzbmv zzh;
    private final zzdvf zzi;
    private final zzdxt zzj;
    private final ScheduledExecutorService zzk;
    private final zzdwo zzl;
    private final zzeaw zzm;
    private final zzftx zzn;
    private final zzelr zzo;
    private final zzemc zzp;
    private final zzfmn zzq;
    private final zzear zzr;
    private final zzebz zzs;
    private final zzdct zzt;

    public zzdun(Context context, zzdtt zzdttVar, zzbbo zzbboVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzbiq zzbiqVar, Executor executor, zzfmj zzfmjVar, zzdvf zzdvfVar, zzdxt zzdxtVar, ScheduledExecutorService scheduledExecutorService, zzeaw zzeawVar, zzftx zzftxVar, zzelr zzelrVar, zzdwo zzdwoVar, zzemc zzemcVar, zzfmn zzfmnVar, zzear zzearVar, zzebz zzebzVar, zzdct zzdctVar) {
        this.zza = context;
        this.zzb = zzdttVar;
        this.zzc = zzbboVar;
        this.zzd = versionInfoParcel;
        this.zze = zzaVar;
        this.zzf = zzbiqVar;
        this.zzg = executor;
        this.zzh = zzfmjVar.zzj;
        this.zzi = zzdvfVar;
        this.zzj = zzdxtVar;
        this.zzk = scheduledExecutorService;
        this.zzm = zzeawVar;
        this.zzn = zzftxVar;
        this.zzo = zzelrVar;
        this.zzl = zzdwoVar;
        this.zzp = zzemcVar;
        this.zzq = zzfmnVar;
        this.zzr = zzearVar;
        this.zzs = zzebzVar;
        this.zzt = zzdctVar;
    }

    public static final com.google.android.gms.ads.internal.client.zzew zzk(JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2 = jSONObject.optJSONObject("mute");
        if (optJSONObject2 == null || (optJSONObject = optJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return zzs(optJSONObject);
    }

    public static final List zzl(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("mute");
        if (optJSONObject == null) {
            return zzgzb.zzi();
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("reasons");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return zzgzb.zzi();
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            com.google.android.gms.ads.internal.client.zzew zzs = zzs(optJSONArray.optJSONObject(i));
            if (zzs != null) {
                arrayList.add(zzs);
            }
        }
        return zzgzb.zzp(arrayList);
    }

    private final ListenableFuture zzm(JSONArray jSONArray, boolean z, boolean z2, zzeaf zzeafVar) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return zzheh.zza(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        int length = z2 ? jSONArray.length() : 1;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            MA2.m4665n(zzeafVar.zza(), this.zzr);
        }
        for (int i = 0; i < length; i++) {
            arrayList.add(zzn(jSONArray.optJSONObject(i), z, null));
        }
        return zzheh.zzk(zzheh.zzm(arrayList), zzdum.zza, this.zzg);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.common.util.concurrent.ListenableFuture zzn(org.json.JSONObject r14, boolean r15, com.google.android.gms.internal.ads.zzeaf r16) {
        /*
            r13 = this;
            r0 = 0
            if (r14 != 0) goto L8
            com.google.common.util.concurrent.ListenableFuture r14 = com.google.android.gms.internal.ads.zzheh.zza(r0)
            return r14
        L8:
            com.google.android.gms.internal.ads.zzbji r1 = com.google.android.gms.internal.ads.zzbjr.zzfe
            com.google.android.gms.internal.ads.zzbjp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzd(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L55
            com.google.android.gms.internal.ads.zzbji r1 = com.google.android.gms.internal.ads.zzbjr.zzff
            com.google.android.gms.internal.ads.zzbjp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzd(r1)
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r14.has(r1)
            if (r1 == 0) goto L55
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            com.google.android.gms.internal.ads.zzbji r2 = com.google.android.gms.internal.ads.zzbjr.zzfg
            com.google.android.gms.internal.ads.zzbjp r3 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r2 = r3.zzd(r2)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = ","
            java.lang.String[] r2 = r2.split(r3)
            int r3 = r2.length
            r4 = 0
        L45:
            if (r4 >= r3) goto L53
            r5 = r2[r4]
            java.lang.String r6 = r14.getString(r5)     // Catch: org.json.JSONException -> L50
            r1.put(r5, r6)     // Catch: org.json.JSONException -> L50
        L50:
            int r4 = r4 + 1
            goto L45
        L53:
            r12 = r1
            goto L56
        L55:
            r12 = r0
        L56:
            java.lang.String r1 = "url"
            java.lang.String r3 = r14.optString(r1)
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 == 0) goto L6a
            if (r12 == 0) goto L65
            goto L6a
        L65:
            com.google.common.util.concurrent.ListenableFuture r14 = com.google.android.gms.internal.ads.zzheh.zza(r0)
            return r14
        L6a:
            com.google.android.gms.internal.ads.zzbji r1 = com.google.android.gms.internal.ads.zzbjr.zzdc
            com.google.android.gms.internal.ads.zzbjp r2 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r2.zzd(r1)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L87
            if (r16 == 0) goto L87
            com.google.android.gms.internal.ads.zzear r1 = r13.zzr
            java.lang.String r2 = r16.zza()
            p000.MA2.m4665n(r2, r1)
        L87:
            java.lang.String r1 = "scale"
            r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r14.optDouble(r1, r4)
            java.lang.String r1 = "is_transparent"
            r2 = 1
            boolean r1 = r14.optBoolean(r1, r2)
            java.lang.String r2 = "width"
            r6 = -1
            int r10 = r14.optInt(r2, r6)
            java.lang.String r2 = "height"
            int r7 = r14.optInt(r2, r6)
            if (r15 != 0) goto Lc9
            if (r12 == 0) goto Laa
            r8 = r4
            r6 = r10
            goto Lcb
        Laa:
            com.google.android.gms.internal.ads.zzdtt r2 = r13.zzb
            com.google.common.util.concurrent.ListenableFuture r1 = r2.zza(r3, r4, r1)
            com.google.android.gms.internal.ads.zzduc r2 = new com.google.android.gms.internal.ads.zzduc
            r6 = r10
            r2.<init>()
            java.util.concurrent.Executor r3 = r13.zzg
            com.google.common.util.concurrent.ListenableFuture r1 = com.google.android.gms.internal.ads.zzheh.zzk(r1, r2, r3)
            java.lang.String r2 = "require"
            boolean r14 = r14.optBoolean(r2)
            java.lang.String r2 = "NativeAssetsLoader.loadImage"
            com.google.common.util.concurrent.ListenableFuture r14 = r13.zzq(r2, r14, r1, r0)
            return r14
        Lc9:
            r6 = r10
            r8 = r4
        Lcb:
            com.google.android.gms.internal.ads.zzbmr r5 = new com.google.android.gms.internal.ads.zzbmr
            r10 = r6
            r6 = 0
            android.net.Uri r14 = android.net.Uri.parse(r3)
            r11 = r7
            r7 = r14
            r5.<init>(r6, r7, r8, r10, r11, r12)
            com.google.common.util.concurrent.ListenableFuture r14 = com.google.android.gms.internal.ads.zzheh.zza(r5)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzdun.zzn(org.json.JSONObject, boolean, com.google.android.gms.internal.ads.zzeaf):com.google.common.util.concurrent.ListenableFuture");
    }

    private static Integer zzo(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ), jSONObject2.getInt("g"), jSONObject2.getInt(FutureC5932b.f41786b)));
        } catch (JSONException unused) {
            return null;
        }
    }

    private final ListenableFuture zzp(JSONObject jSONObject, zzflq zzflqVar, zzflt zzfltVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar) {
        final ListenableFuture zzb = this.zzi.zzb(jSONObject.optString("base_url"), jSONObject.optString(CreativeInfo.f40166al), zzflqVar, zzfltVar, zzr(jSONObject.optInt("width", 0), jSONObject.optInt("height", 0)), zzbVar, zzcerVar);
        return zzheh.zzj(zzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzduh
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                zzcly zzclyVar = (zzcly) obj;
                if (zzclyVar != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfa)).booleanValue() || zzclyVar.zzh() != null) {
                        return ListenableFuture.this;
                    }
                }
                throw new zzeqs(1, "Retrieve video view in html5 ad response failed.");
            }
        }, zzcgv.zzh);
    }

    private final ListenableFuture zzq(String str, boolean z, final ListenableFuture listenableFuture, Object obj) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdd)).booleanValue()) {
            zzcgy.zza(listenableFuture, str, this.zzg);
        }
        if (z) {
            return zzheh.zzj(listenableFuture, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzduj
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ ListenableFuture zza(Object obj2) {
                    return obj2 != null ? ListenableFuture.this : zzheh.zzc(new zzeqs(1, "Retrieve required value in native ad response failed."));
                }
            }, zzcgv.zzh);
        }
        final Object obj2 = null;
        return zzheh.zzh(listenableFuture, Exception.class, new zzhdo(obj2) { // from class: com.google.android.gms.internal.ads.zzdui
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj3) {
                com.google.android.gms.ads.internal.util.zze.zzb("Error during loading assets.", (Exception) obj3);
                return zzheh.zza(null);
            }
        }, zzcgv.zzh);
    }

    private final com.google.android.gms.ads.internal.client.zzr zzr(int i, int i2) {
        if (i == 0) {
            if (i2 == 0) {
                return com.google.android.gms.ads.internal.client.zzr.zzb();
            }
            i = 0;
        }
        return new com.google.android.gms.ads.internal.client.zzr(this.zza, new AdSize(i, i2));
    }

    private static final com.google.android.gms.ads.internal.client.zzew zzs(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("reason");
        String optString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
            return null;
        }
        return new com.google.android.gms.ads.internal.client.zzew(optString, optString2);
    }

    public final ListenableFuture zza(JSONObject jSONObject, String str, zzeaf zzeafVar) {
        return zzn(jSONObject.optJSONObject(str), this.zzh.zzb, zzeafVar);
    }

    public final ListenableFuture zzb(JSONObject jSONObject, String str, zzeaf zzeafVar) {
        zzbmv zzbmvVar = this.zzh;
        return zzm(jSONObject.optJSONArray("images"), zzbmvVar.zzb, zzbmvVar.zzd, zzeafVar);
    }

    public final ListenableFuture zzc(JSONObject jSONObject, String str, final zzflq zzflqVar, final zzflt zzfltVar, final com.google.android.gms.ads.internal.zzb zzbVar, final zzcer zzcerVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlN)).booleanValue()) {
            return zzheh.zza(null);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("images");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return zzheh.zza(null);
        }
        JSONObject optJSONObject = optJSONArray.optJSONObject(0);
        if (optJSONObject == null) {
            return zzheh.zza(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfe)).booleanValue()) {
            if (optJSONObject.has((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzff))) {
                return zzheh.zza(null);
            }
        }
        final String optString = optJSONObject.optString("base_url");
        final String optString2 = optJSONObject.optString(CreativeInfo.f40166al);
        final com.google.android.gms.ads.internal.client.zzr zzr = zzr(optJSONObject.optInt("width", 0), optJSONObject.optInt("height", 0));
        if (TextUtils.isEmpty(optString2)) {
            return zzheh.zza(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            MA2.m4665n(zzeaf.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_START.zza(), this.zzr);
        }
        final ListenableFuture zzj = zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdud
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzdun.this.zzh(zzr, zzflqVar, zzfltVar, zzbVar, zzcerVar, optString, optString2, obj);
            }
        }, zzcgv.zzf);
        ListenableFuture zzj2 = zzheh.zzj(zzj, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdue
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                if (((zzcly) obj) != null) {
                    return ListenableFuture.this;
                }
                throw new zzeqs(1, "Retrieve Web View from image ad response failed.");
            }
        }, zzcgv.zzh);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdd)).booleanValue()) {
            zzcgy.zza(zzj2, "NativeAssetsLoader.loadImageHtml", this.zzg);
        }
        return zzj2;
    }

    public final ListenableFuture zzd(JSONObject jSONObject, String str, zzeaf zzeafVar) {
        final JSONObject optJSONObject = jSONObject.optJSONObject("attribution");
        if (optJSONObject == null) {
            return zzheh.zza(null);
        }
        JSONArray optJSONArray = optJSONObject.optJSONArray("images");
        JSONObject optJSONObject2 = optJSONObject.optJSONObject("image");
        if (optJSONArray == null && optJSONObject2 != null) {
            optJSONArray = new JSONArray();
            optJSONArray.put(optJSONObject2);
        }
        return zzq("NativeAssetsLoader.loadAttributionInfo", optJSONObject.optBoolean("require"), zzheh.zzk(zzm(optJSONArray, false, true, zzeafVar), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzduf
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return zzdun.this.zzi(optJSONObject, (List) obj);
            }
        }, this.zzg), null);
    }

    public final ListenableFuture zze(JSONObject jSONObject, final com.google.android.gms.ads.internal.zzb zzbVar, final zzcer zzcerVar) {
        JSONObject optJSONObject;
        if (jSONObject.optBoolean("enable_omid") && (optJSONObject = jSONObject.optJSONObject("omid_settings")) != null) {
            final String optString = optJSONObject.optString("omid_html");
            if (TextUtils.isEmpty(optString)) {
                return zzheh.zza(null);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
                MA2.m4665n(zzeaf.NATIVE_ASSETS_LOADING_OMID_START.zza(), this.zzr);
            }
            ListenableFuture zzj = zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdug
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ ListenableFuture zza(Object obj) {
                    return zzdun.this.zzj(optString, zzcerVar, zzbVar, obj);
                }
            }, zzcgv.zzf);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdd)).booleanValue()) {
                zzcgy.zza(zzj, "NativeAssetsLoader.omidWebView", this.zzg);
            }
            return zzj;
        }
        return zzheh.zza(null);
    }

    public final ListenableFuture zzf(ListenableFuture listenableFuture) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            MA2.m4665n(zzeaf.NATIVE_ASSETS_LOADING_MEDIA_START.zza(), this.zzr);
        }
        zzcha zzchaVar = new zzcha();
        zzheh.zzs(listenableFuture, new zzdub(this, zzchaVar), zzcgv.zzf);
        return zzchaVar;
    }

    public final ListenableFuture zzg(JSONObject jSONObject, zzflq zzflqVar, zzflt zzfltVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar) {
        zzdun zzdunVar;
        ListenableFuture zza;
        JSONObject zzi = com.google.android.gms.ads.internal.util.zzbp.zzi(jSONObject, "html_containers", "instream");
        if (zzi != null) {
            return zzp(zzi, zzflqVar, zzfltVar, zzbVar, zzcerVar);
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("video");
        if (optJSONObject == null) {
            return zzheh.zza(null);
        }
        String optString = optJSONObject.optString("vast_xml");
        boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlM)).booleanValue() && optJSONObject.has(CreativeInfo.f40166al);
        if (TextUtils.isEmpty(optString) && !z) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi("Required field 'vast_xml' or 'html' is missing");
            return zzheh.zza(null);
        }
        if (z) {
            zzdunVar = this;
            zza = zzdunVar.zzp(optJSONObject, zzflqVar, zzfltVar, zzbVar, zzcerVar);
        } else {
            zzdunVar = this;
            zza = zzdunVar.zzi.zza(optJSONObject, zzbVar, zzcerVar);
        }
        return zzq(true != z ? "NativeAssetsLoader.loadVideoView" : "NativeAssetsLoader.loadVideoHtml", false, zzheh.zzi(zza, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeV)).intValue(), TimeUnit.SECONDS, zzdunVar.zzk), null);
    }

    public final /* synthetic */ ListenableFuture zzh(com.google.android.gms.ads.internal.client.zzr zzrVar, zzflq zzflqVar, zzflt zzfltVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar, String str, String str2, Object obj) {
        zzebz zzebzVar;
        zzcly zza = this.zzj.zza(zzrVar, zzflqVar, zzfltVar);
        final zzcgz zza2 = zzcgz.zza(zza);
        zzdwl zza3 = this.zzl.zza();
        zzcnx zzP = zza.zzP();
        zzbji zzbjiVar = zzbjr.zzpJ;
        zzP.zzab(zza3, zza3, zza3, zza3, zza3, false, null, !((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() ? new com.google.android.gms.ads.internal.zzb(this.zza, null, null) : zzbVar, null, true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() ? null : zzcerVar, this.zzo, this.zzn, this.zzm, null, zza3, null, null, null, null, null, null, null, this.zzt);
        zza.zzab("/getNativeAdViewSignals", zzbqr.zzs);
        zza.zzab("/getNativeClickMeta", zzbqr.zzt);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziX)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziZ)).booleanValue() && (zzebzVar = this.zzs) != null) {
                zza.zzab("/onDeviceStorageEvent", new zzbra(zzebzVar));
            }
        }
        zza.zzP().zzS(true);
        zza.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdul
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i, String str3, String str4) {
                zzcgz zzcgzVar = zzcgz.this;
                if (z) {
                    zzcgzVar.zzb();
                    return;
                }
                int length = String.valueOf(i).length();
                StringBuilder sb = new StringBuilder(length + 58 + String.valueOf(str3).length() + 15 + String.valueOf(str4).length());
                MA2.m4664m(i, "Image Web View failed to load. Error code: ", ", Description: ", str3, sb);
                zzcgzVar.zzd(new zzeqs(1, AbstractC0804Lz.m4595l(", Failing URL: ", str4, sb)));
            }
        });
        zza.zzau(str, str2, null);
        return zza2;
    }

    public final /* synthetic */ zzbmo zzi(JSONObject jSONObject, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String optString = jSONObject.optString("text");
        Integer zzo = zzo(jSONObject, "bg_color");
        Integer zzo2 = zzo(jSONObject, "text_color");
        int optInt = jSONObject.optInt("text_size", -1);
        boolean optBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int optInt2 = jSONObject.optInt("animation_ms", 1000);
        return new zzbmo(optString, list, zzo, zzo2, optInt > 0 ? Integer.valueOf(optInt) : null, jSONObject.optInt("presentation_ms", Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE) + optInt2, this.zzh.zze, optBoolean);
    }

    public final /* synthetic */ ListenableFuture zzj(String str, zzcer zzcerVar, com.google.android.gms.ads.internal.zzb zzbVar, Object obj) {
        com.google.android.gms.ads.internal.zzt.zzd();
        Context context = this.zza;
        zzemc zzemcVar = this.zzp;
        zzcly zza = zzcmo.zza(context, zzcoj.zzb(), "native-omid", false, false, this.zzc, null, this.zzd, null, null, this.zze, this.zzf, null, null, zzemcVar, this.zzq, this.zzm);
        final zzcgz zza2 = zzcgz.zza(zza);
        zza.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzduk
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i, String str2, String str3) {
                zzcgz.this.zzb();
            }
        });
        zza.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", "base64");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpJ)).booleanValue()) {
            if (zzcerVar != null) {
                zza.zzP().zzj(zzcerVar);
            }
            zza.zzP().zzi(zzbVar);
        }
        return zza2;
    }
}
