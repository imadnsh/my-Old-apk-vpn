package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfdb implements zzfdv {
    public static final /* synthetic */ int zzb = 0;
    private static final zzfdc zzc = new zzfdc(new JSONArray().toString(), new Bundle(), "");
    final String zza;
    private final zzher zzd;
    private final ScheduledExecutorService zze;
    private final zzeth zzf;
    private final Context zzg;
    private final zzfmj zzh;
    private final zzetc zzi;
    private final zzdyn zzj;
    private final zzedj zzk;

    public zzfdb(zzher zzherVar, ScheduledExecutorService scheduledExecutorService, String str, zzeth zzethVar, Context context, zzfmj zzfmjVar, zzetc zzetcVar, zzdyn zzdynVar, zzedj zzedjVar) {
        this.zzd = zzherVar;
        this.zze = scheduledExecutorService;
        this.zza = str;
        this.zzf = zzethVar;
        this.zzg = context;
        this.zzh = zzfmjVar;
        this.zzi = zzetcVar;
        this.zzj = zzdynVar;
        this.zzk = zzedjVar;
    }

    private final void zzf(List list, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            zzetl zzetlVar = (zzetl) ((Map.Entry) it.next()).getValue();
            String str = zzetlVar.zza;
            list.add(zzh(str, Collections.singletonList(zzetlVar.zze), zzg(str), zzetlVar.zzb, zzetlVar.zzc));
        }
    }

    private final Bundle zzg(String str) {
        Bundle bundle = this.zzh.zzd.zzm;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    private final zzhdy zzh(final String str, final List list, final Bundle bundle, final boolean z, final boolean z2) {
        zzhdn zzhdnVar = new zzhdn() { // from class: com.google.android.gms.internal.ads.zzfcw
            @Override // com.google.android.gms.internal.ads.zzhdn
            public final /* synthetic */ ListenableFuture zza() {
                return zzfdb.this.zzd(str, list, bundle, z, z2);
            }
        };
        zzher zzherVar = this.zzd;
        zzhdy zzw = zzhdy.zzw(zzheh.zzf(zzhdnVar, zzherVar));
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcs)).booleanValue()) {
            zzw = (zzhdy) zzheh.zzi(zzw, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcl)).longValue(), TimeUnit.MILLISECONDS, this.zze);
        }
        return (zzhdy) zzheh.zzg(zzw, Throwable.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzfcx
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                int i = zzfdb.zzb;
                String str2 = str;
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("Error calling adapter: ".concat(String.valueOf(str2)));
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpe)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzi(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                    return null;
                }
                com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                return null;
            }
        }, zzherVar);
    }

    private final void zzi(zzbyf zzbyfVar, Bundle bundle, List list, zzetk zzetkVar) throws RemoteException {
        zzbyfVar.zze(ObjectWrapper.wrap(this.zzg), this.zza, bundle, (Bundle) list.get(0), this.zzh.zzf, zzetkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        zzfmj zzfmjVar = this.zzh;
        if (zzfmjVar.zzs) {
            if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcy)).split(",")).contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzc(zzfmjVar.zzd)))) {
                return zzheh.zza(zzc);
            }
        }
        return zzheh.zzf(new zzhdn() { // from class: com.google.android.gms.internal.ads.zzfcz
            @Override // com.google.android.gms.internal.ads.zzhdn
            public final /* synthetic */ ListenableFuture zza() {
                return zzfdb.this.zzc();
            }
        }, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 32;
    }

    public final /* synthetic */ ListenableFuture zzc() {
        final String str;
        zzfdb zzfdbVar;
        String lowerCase = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmJ)).booleanValue() ? this.zzh.zzg.toLowerCase(Locale.ROOT) : this.zzh.zzg;
        final Bundle zzg = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcw)).booleanValue() ? this.zzk.zzg() : new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfs)).booleanValue()) {
            int zzk = com.google.android.gms.ads.internal.zzt.zzh().zzp().zzi().zzk();
            str = zzk != 1 ? zzk != 2 ? "EMPTY" : "INVALID" : "VALID";
        } else {
            str = "";
        }
        final ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = this.zzh.zzw;
        if (jSONArray != null) {
            HashMap hashMap = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    JSONArray optJSONArray = jSONObject.optJSONArray("rtb_adapters");
                    String string = (optJSONArray == null || optJSONArray.length() <= 0) ? "" : optJSONArray.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject optJSONObject = jSONObject.optJSONObject("data");
                        Bundle bundle = new Bundle();
                        if (optJSONObject != null) {
                            Iterator<String> keys = optJSONObject.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                bundle.putString(next, optJSONObject.optString(next, ""));
                            }
                        }
                        hashMap.put(string, new zzetl(string, true, true, false, bundle));
                    }
                } catch (JSONException e) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(new JSONException("Malformed RTB adapter config."), "RecursiveRtbAdapterMap.parseAdapters");
                    com.google.android.gms.ads.internal.util.zze.zzb("Malformed RTB adapter config.", e);
                }
            }
            zzf(arrayList, hashMap);
            zzfdbVar = this;
        } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcF)).booleanValue()) {
            zzfdbVar = this;
            zzf(arrayList, zzfdbVar.zzf.zzd(zzfdbVar.zza, lowerCase));
        } else {
            zzeth zzethVar = this.zzf;
            for (Map.Entry entry : zzethVar.zzc(this.zza, lowerCase).entrySet()) {
                String str2 = (String) entry.getKey();
                arrayList.add(zzh(str2, (List) entry.getValue(), zzg(str2), true, true));
            }
            zzfdbVar = this;
            zzf(arrayList, zzethVar.zzb());
        }
        return zzheh.zzp(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzfcv
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                int i2 = zzfdb.zzb;
                JSONArray jSONArray2 = new JSONArray();
                for (ListenableFuture listenableFuture : arrayList) {
                    if (((JSONObject) listenableFuture.get()) != null) {
                        jSONArray2.put(listenableFuture.get());
                    }
                }
                String str3 = str;
                Bundle bundle2 = zzg;
                if (jSONArray2.length() != 0) {
                    return new zzfdc(jSONArray2.toString(), bundle2, str3);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfs)).booleanValue()) {
                    return new zzfdc(new JSONArray().toString(), bundle2, str3);
                }
                return null;
            }
        }, zzfdbVar.zzd);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(3:5|6|(2:8|(2:10|11)(1:13))(3:14|(1:16)|(2:18|(2:20|21)(2:22|23))(2:24|25))))|26|27|6|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x002c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x002d, code lost:
    
        com.google.android.gms.ads.internal.util.zze.zzb("Couldn't create RTB adapter : ", r0);
        r2 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ com.google.common.util.concurrent.ListenableFuture zzd(java.lang.String r8, final java.util.List r9, final android.os.Bundle r10, boolean r11, boolean r12) {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzcha r3 = new com.google.android.gms.internal.ads.zzcha
            r3.<init>()
            r1 = 0
            if (r12 == 0) goto L25
            com.google.android.gms.internal.ads.zzbji r12 = com.google.android.gms.internal.ads.zzbjr.zzcx
            com.google.android.gms.internal.ads.zzbjp r0 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r12 = r0.zzd(r12)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L25
            com.google.android.gms.internal.ads.zzetc r12 = r7.zzi
            r12.zza(r8)
            com.google.android.gms.internal.ads.zzbyf r12 = r12.zzb(r8)
        L23:
            r2 = r12
            goto L34
        L25:
            com.google.android.gms.internal.ads.zzdyn r12 = r7.zzj     // Catch: android.os.RemoteException -> L2c
            com.google.android.gms.internal.ads.zzbyf r12 = r12.zzb(r8)     // Catch: android.os.RemoteException -> L2c
            goto L23
        L2c:
            r0 = move-exception
            r12 = r0
            java.lang.String r0 = "Couldn't create RTB adapter : "
            com.google.android.gms.ads.internal.util.zze.zzb(r0, r12)
            r2 = r1
        L34:
            if (r2 != 0) goto L4f
            com.google.android.gms.internal.ads.zzbji r9 = com.google.android.gms.internal.ads.zzbjr.zzcn
            com.google.android.gms.internal.ads.zzbjp r10 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r9 = r10.zzd(r9)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L4e
            com.google.android.gms.internal.ads.zzetk.zzc(r8, r3)
            r1 = r7
            goto Lbb
        L4e:
            throw r1
        L4f:
            com.google.android.gms.internal.ads.zzetk r0 = new com.google.android.gms.internal.ads.zzetk
            com.google.android.gms.common.util.Clock r12 = com.google.android.gms.ads.internal.zzt.zzk()
            long r4 = r12.elapsedRealtime()
            r1 = r8
            r0.<init>(r1, r2, r3, r4)
            com.google.android.gms.internal.ads.zzbji r8 = com.google.android.gms.internal.ads.zzbjr.zzcs
            com.google.android.gms.internal.ads.zzbjp r12 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r8 = r12.zzd(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L8b
            java.util.concurrent.ScheduledExecutorService r8 = r7.zze
            com.google.android.gms.internal.ads.zzfda r12 = new com.google.android.gms.internal.ads.zzfda
            r12.<init>()
            com.google.android.gms.internal.ads.zzbji r1 = com.google.android.gms.internal.ads.zzbjr.zzcl
            com.google.android.gms.internal.ads.zzbjp r4 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r1 = r4.zzd(r1)
            java.lang.Long r1 = (java.lang.Long) r1
            long r4 = r1.longValue()
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS
            r8.schedule(r12, r4, r1)
        L8b:
            if (r11 == 0) goto Lb7
            com.google.android.gms.internal.ads.zzbji r8 = com.google.android.gms.internal.ads.zzbjr.zzcz
            com.google.android.gms.internal.ads.zzbjp r11 = com.google.android.gms.ads.internal.client.zzba.zzc()
            java.lang.Object r8 = r11.zzd(r8)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto Lb0
            com.google.android.gms.internal.ads.zzher r8 = r7.zzd
            r5 = r0
            com.google.android.gms.internal.ads.zzfcy r0 = new com.google.android.gms.internal.ads.zzfcy
            r1 = r7
            r4 = r9
            r6 = r3
            r3 = r10
            r0.<init>()
            r3 = r6
            r8.submit(r0)
            goto Lbb
        Lb0:
            r1 = r7
            r4 = r9
            r8 = r10
            r7.zzi(r2, r8, r4, r0)
            goto Lbb
        Lb7:
            r1 = r7
            r0.zza()
        Lbb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfdb.zzd(java.lang.String, java.util.List, android.os.Bundle, boolean, boolean):com.google.common.util.concurrent.ListenableFuture");
    }

    public final /* synthetic */ void zze(zzbyf zzbyfVar, Bundle bundle, List list, zzetk zzetkVar, zzcha zzchaVar) {
        try {
            zzi(zzbyfVar, bundle, list, zzetkVar);
        } catch (RemoteException e) {
            zzchaVar.zzd(e);
        }
    }
}
