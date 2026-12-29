package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzbqr {
    public static final zzbqs zza = zzbqq.zza;
    public static final zzbqs zzb = zzbqh.zza;
    public static final zzbqs zzc = zzbqi.zza;
    public static final zzbqs zzd = new zzbpz();
    public static final zzbqs zze = new zzbqa();
    public static final zzbqs zzf = zzbqn.zza;
    public static final zzbqs zzg = new zzbqb();
    public static final zzbqs zzh = new zzbqc();
    public static final zzbqs zzi = zzbqo.zza;
    public static final zzbqs zzj = new zzbqd();
    public static final zzbqs zzk = new zzbqe();
    public static final zzbqs zzl = new zzcjs();
    public static final zzbqs zzm = new zzcjt();
    public static final zzbqs zzn = new zzbpl();
    public static final zzbrl zzo = new zzbrl();
    public static final zzbqs zzp = new zzbqf();
    public static final zzbqs zzq = new zzbqg();
    public static final zzbqs zzr = new zzbpm();
    public static final zzbqs zzs = new zzbpn();
    public static final zzbqs zzt = new zzbpo();
    public static final zzbqs zzu = new zzbpp();
    public static final zzbqs zzv = new zzbpq();
    public static final zzbqs zzw = new zzbpr();
    public static final zzbqs zzx = new zzbps();
    public static final zzbqs zzy = new zzbpt();
    public static final zzbqs zzz = new zzbpu();
    public static final zzbqs zzA = new zzbpv();
    public static final zzbqs zzB = new zzbpx();
    public static final zzbqs zzC = new zzbpy();

    public static ListenableFuture zza(zzcly zzclyVar, String str) {
        Uri parse = Uri.parse(str);
        try {
            zzbbo zzS = zzclyVar.zzS();
            zzfmn zzT = zzclyVar.zzT();
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznR)).booleanValue() || zzT == null) {
                if (zzS != null && zzS.zza(parse)) {
                    parse = zzS.zzd(parse, zzclyVar.getContext(), zzclyVar.zzE(), zzclyVar.zzj());
                }
            } else if (zzS != null && zzS.zza(parse)) {
                parse = zzT.zza(parse, zzclyVar.getContext(), zzclyVar.zzE(), zzclyVar.zzj());
            }
        } catch (zzbbp unused) {
            String concat = "Unable to append parameter to URL: ".concat(str);
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(concat);
        }
        Map hashMap = new HashMap();
        if (zzclyVar.zzC() != null) {
            hashMap = zzclyVar.zzC().zzaw;
        }
        final String zzb2 = zzcff.zzb(parse, zzclyVar.getContext(), hashMap);
        long longValue = ((Long) zzblr.zze.zze()).longValue();
        if (longValue <= 0 || longValue > 263305000) {
            return zzheh.zza(zzb2);
        }
        zzhdy zzw2 = zzhdy.zzw(zzclyVar.zzaF());
        zzbqj zzbqjVar = zzbqj.zza;
        zzher zzherVar = zzcgv.zzh;
        return (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzg(zzw2, Throwable.class, zzbqjVar, zzherVar), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzbqk
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                String str2 = (String) obj;
                zzbqs zzbqsVar = zzbqr.zza;
                String str3 = zzb2;
                if (str2 != null) {
                    if (((Boolean) zzblr.zzf.zze()).booleanValue()) {
                        String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                        String host = Uri.parse(str3).getHost();
                        for (int i2 = 0; i2 < 3; i2++) {
                            if (!host.endsWith(strArr[i2])) {
                            }
                        }
                    }
                    String str4 = (String) zzblr.zza.zze();
                    String str5 = (String) zzblr.zzb.zze();
                    if (!TextUtils.isEmpty(str4)) {
                        str3 = str3.replace(str4, str2);
                    }
                    if (!TextUtils.isEmpty(str5)) {
                        Uri parse2 = Uri.parse(str3);
                        if (TextUtils.isEmpty(parse2.getQueryParameter(str5))) {
                            return parse2.buildUpon().appendQueryParameter(str5, str2).toString();
                        }
                    }
                }
                return str3;
            }
        }, zzherVar), Throwable.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzbql
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                zzbqs zzbqsVar = zzbqr.zza;
                if (((Boolean) zzblr.zzi.zze()).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "prepareClickUrl.attestation2");
                }
                return zzb2;
            }
        }, zzherVar);
    }

    public static zzbqs zzb(final zzdmj zzdmjVar, final zzcuo zzcuoVar) {
        return new zzbqs() { // from class: com.google.android.gms.internal.ads.zzbqm
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzcly zzclyVar = (zzcly) obj;
                zzbqr.zzc(map, zzdmj.this);
                final String str = (String) map.get("u");
                if (str == null) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("URL missing from click GMSG.");
                    return;
                }
                final zzcuo zzcuoVar2 = zzcuoVar;
                zzhdy zzw2 = zzhdy.zzw(zzbqr.zza(zzclyVar, str));
                zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzbqp
                    @Override // com.google.android.gms.internal.ads.zzhdo
                    public final /* synthetic */ ListenableFuture zza(Object obj2) {
                        zzcuo zzcuoVar3;
                        String str2 = (String) obj2;
                        zzbqs zzbqsVar = zzbqr.zza;
                        return (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlO)).booleanValue() && (zzcuoVar3 = zzcuo.this) != null && zzcuo.zzc(str)) ? zzcuoVar3.zzb(str2, com.google.android.gms.ads.internal.client.zzay.zzh()) : zzheh.zza(str2);
                    }
                };
                zzher zzherVar = zzcgv.zza;
                zzheh.zzs((zzhdy) zzheh.zzj(zzw2, zzhdoVar, zzherVar), new zzbpw(zzclyVar), zzherVar);
            }
        };
    }

    public static void zzc(Map map, zzdmj zzdmjVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmy)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && zzdmjVar != null) {
            zzdmjVar.zzdv();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(14:(3:10|11|12)|(12:50|51|15|(10:17|(1:19)|20|(1:22)|23|(1:25)|26|(1:28)|29|(2:31|(1:33)))|34|35|36|(1:38)|39|40|42|43)|14|15|(0)|34|35|36|(0)|39|40|42|43|8) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:10|11|12|(12:50|51|15|(10:17|(1:19)|20|(1:22)|23|(1:25)|26|(1:28)|29|(2:31|(1:33)))|34|35|36|(1:38)|39|40|42|43)|14|15|(0)|34|35|36|(0)|39|40|42|43|8) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00df, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e0, code lost:
    
        r7 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzg("Error constructing openable urls response.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cc, code lost:
    
        com.google.android.gms.ads.internal.zzt.zzh().zzh(r0, r8.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void zze(com.google.android.gms.internal.ads.zzcnl r16, java.util.Map r17) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbqr.zze(com.google.android.gms.internal.ads.zzcnl, java.util.Map):void");
    }
}
