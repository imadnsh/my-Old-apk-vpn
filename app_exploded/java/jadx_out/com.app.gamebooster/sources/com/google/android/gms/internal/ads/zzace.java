package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.media3.common.C1848C;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.C3463Je;
import com.ironsource.InterfaceC3727Y9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzace implements zzaca, zziu {
    public static final zzgzb zza = zzgzb.zzm(4300000L, 3200000L, 2400000L, 1700000L, 860000L);
    public static final zzgzb zzb = zzgzb.zzm(1500000L, 980000L, 750000L, 520000L, 290000L);
    public static final zzgzb zzc;
    public static final zzgzb zzd;
    public static final zzgzb zze;
    public static final zzgzb zzf;

    @SuppressLint({"NonFinalStaticField", "StaticFieldLeak"})
    private static zzace zzg;
    private final Context zzh;
    private final zzgze zzi;
    private final zzaby zzj;
    private final zzacs zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private long zzr;
    private int zzs;
    private String zzt;

    static {
        Long valueOf = Long.valueOf(C1848C.MICROS_PER_SECOND);
        zzc = zzgzb.zzm(2000000L, 1300000L, valueOf, 860000L, 610000L);
        zzd = zzgzb.zzm(2500000L, 1700000L, 1200000L, 970000L, 680000L);
        zze = zzgzb.zzm(4700000L, 2800000L, 2100000L, 1700000L, 980000L);
        zzf = zzgzb.zzm(2700000L, 2000000L, 1600000L, 1300000L, valueOf);
    }

    public /* synthetic */ zzace(Context context, Map map, int i, zzdp zzdpVar, boolean z, zzacd zzacdVar, byte[] bArr) {
        this.zzh = context == null ? null : context.getApplicationContext();
        this.zzi = zzgze.zzc(map);
        this.zzj = new zzaby();
        this.zzk = new zzacs(2000);
        if (context == null) {
            this.zzs = 0;
            this.zzq = C1848C.MICROS_PER_SECOND;
            return;
        }
        zzes zza2 = zzes.zza(context);
        int zzc2 = zza2.zzc();
        this.zzs = zzc2;
        this.zzq = zzk(zzc2);
        zza2.zzb(new zzem() { // from class: com.google.android.gms.internal.ads.zzacc
            @Override // com.google.android.gms.internal.ads.zzem
            public final /* synthetic */ void zza(int i2) {
                zzace.this.zzi(i2);
            }
        }, zzdi.zza());
    }

    public static synchronized zzace zzh(Context context) {
        zzace zzaceVar;
        synchronized (zzace.class) {
            try {
                if (zzg == null) {
                    Context applicationContext = context == null ? null : context.getApplicationContext();
                    zzdp zzdpVar = zzdp.zza;
                    HashMap hashMap = new HashMap(8);
                    hashMap.put(0, Long.valueOf(C1848C.MICROS_PER_SECOND));
                    Long valueOf = Long.valueOf(C1848C.TIME_UNSET);
                    hashMap.put(2, valueOf);
                    hashMap.put(3, valueOf);
                    hashMap.put(4, valueOf);
                    hashMap.put(5, valueOf);
                    hashMap.put(10, valueOf);
                    hashMap.put(9, valueOf);
                    hashMap.put(7, valueOf);
                    zzg = new zzace(applicationContext, hashMap, 2000, zzdpVar, true, null, null);
                }
                zzaceVar = zzg;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzaceVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public final synchronized void zzi(int i) {
        int i2;
        long j;
        String zzb2;
        TelephonyManager telephonyManager;
        try {
            if (this.zzs != i || this.zzt == null) {
                this.zzs = i;
                if (i != 1 && i != 0 && i != 8) {
                    if (this.zzt == null) {
                        Context context = this.zzh;
                        String str = zzfq.zza;
                        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                            String networkCountryIso = telephonyManager.getNetworkCountryIso();
                            if (!TextUtils.isEmpty(networkCountryIso)) {
                                zzb2 = zzgvh.zzb(networkCountryIso);
                                this.zzt = zzb2;
                            }
                        }
                        zzb2 = zzgvh.zzb(Locale.getDefault().getCountry());
                        this.zzt = zzb2;
                    }
                    this.zzq = zzk(i);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    int i3 = this.zzl > 0 ? (int) (elapsedRealtime - this.zzm) : 0;
                    long j2 = this.zzn;
                    long j3 = this.zzq;
                    if (i3 != 0) {
                        i2 = i3;
                    } else {
                        if (j2 == 0) {
                            if (j3 != this.zzr) {
                                i2 = 0;
                                j = 0;
                                this.zzr = j3;
                                this.zzj.zzc(i2, j, j3);
                            }
                            this.zzm = elapsedRealtime;
                            this.zzn = 0L;
                            this.zzp = 0L;
                            this.zzo = 0L;
                            this.zzk.zza();
                        }
                        i2 = 0;
                    }
                    j = j2;
                    this.zzr = j3;
                    this.zzj.zzc(i2, j, j3);
                    this.zzm = elapsedRealtime;
                    this.zzn = 0L;
                    this.zzp = 0L;
                    this.zzo = 0L;
                    this.zzk.zza();
                }
            }
        } finally {
        }
    }

    private final long zzk(int i) {
        long longValue;
        zzgze zzgzeVar = this.zzi;
        Long l = (Long) zzgzeVar.get(Integer.valueOf(i));
        if (l == null) {
            l = (Long) zzgzeVar.get(0);
        } else if (l.longValue() == C1848C.TIME_UNSET) {
            int zzm = zzm(zzgwq.zza(this.zzt));
            if (i != 2) {
                if (i == 3) {
                    longValue = ((Long) zzb.get((zzm >> 3) & 7)).longValue();
                } else if (i == 4) {
                    longValue = ((Long) zzc.get((zzm >> 6) & 7)).longValue();
                } else if (i == 5) {
                    longValue = ((Long) zzd.get((zzm >> 9) & 7)).longValue();
                } else if (i != 7) {
                    if (i == 9) {
                        longValue = ((Long) zzf.get(zzm >> 15)).longValue();
                    } else if (i != 10) {
                        longValue = 1000000;
                    } else {
                        longValue = ((Long) zze.get((zzm >> 12) & 7)).longValue();
                    }
                }
                l = Long.valueOf(longValue);
            }
            longValue = ((Long) zza.get(zzm & 7)).longValue();
            l = Long.valueOf(longValue);
        }
        if (l == null) {
            l = Long.valueOf(C1848C.MICROS_PER_SECOND);
        }
        return l.longValue();
    }

    private static boolean zzl(zzia zziaVar, boolean z) {
        return z && !zziaVar.zza(8);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private static int zzm(String str) {
        int hashCode = str.hashCode();
        if (hashCode == 2091) {
            return str.equals("AL") ? 74825 : 74898;
        }
        if (hashCode == 2092) {
            return str.equals("AM") ? 75418 : 74898;
        }
        if (hashCode == 2102) {
            return str.equals("AW") ? 75986 : 74898;
        }
        if (hashCode == 2103) {
            return str.equals("AX") ? 74896 : 74898;
        }
        if (hashCode == 2111) {
            return str.equals("BA") ? 74313 : 74898;
        }
        if (hashCode == 2112) {
            return str.equals("BB") ? 73745 : 74898;
        }
        if (hashCode == 2135) {
            return str.equals("BY") ? 75473 : 74898;
        }
        if (hashCode == 2136) {
            return str.equals("BZ") ? 74386 : 74898;
        }
        switch (hashCode) {
            case 2083:
                return str.equals("AD") ? 73745 : 74898;
            case 2084:
                return str.equals("AE") ? 50849 : 74898;
            case 2085:
                return str.equals("AF") ? 76004 : 74898;
            case 2086:
                return str.equals("AG") ? 76002 : 74898;
            default:
                switch (hashCode) {
                    case 2088:
                        return str.equals("AI") ? 73745 : 74898;
                    case 2094:
                        return str.equals("AO") ? 75555 : 74898;
                    case 2105:
                        return str.equals("AZ") ? 75476 : 74898;
                    case 2114:
                        return str.equals("BD") ? 83146 : 74898;
                    case 2115:
                        return str.equals("BE") ? 69696 : 74898;
                    case 2116:
                        return str.equals("BF") ? 76060 : 74898;
                    case 2117:
                        return str.equals("BG") ? 69632 : 74898;
                    case 2118:
                        return str.equals("BH") ? 83545 : 74898;
                    case 2119:
                        return str.equals("BI") ? 76068 : 74898;
                    case 2120:
                        return str.equals("BJ") ? 75428 : 74898;
                    case 2133:
                        return str.equals("BW") ? 73811 : 74898;
                    case 2142:
                        return str.equals("CA") ? 111696 : 74898;
                    case 2145:
                        return str.equals("CD") ? 74907 : 74898;
                    case 2152:
                        return str.equals("CK") ? 74386 : 74898;
                    case 2153:
                        return str.equals("CL") ? 74888 : 74898;
                    case 2154:
                        return str.equals("CM") ? 75996 : 74898;
                    case 2155:
                        return str.equals("CN") ? 45634 : 74898;
                    case 2156:
                        return str.equals("CO") ? 74970 : 74898;
                    case 2159:
                        return str.equals("CR") ? 76066 : 74898;
                    case 2162:
                        return str.equals("CU") ? 76052 : 74898;
                    case 2163:
                        return str.equals("CV") ? 74266 : 74898;
                    case 2164:
                        return str.equals("CW") ? 73745 : 74898;
                    case 2165:
                        return str.equals("CX") ? 74896 : 74898;
                    case 2166:
                        return str.equals("CY") ? 65601 : 74898;
                    case 2167:
                        return str.equals("CZ") ? 69760 : 74898;
                    case 2177:
                        return str.equals("DE") ? 42248 : 74898;
                    case 2182:
                        return str.equals("DJ") ? 75476 : 74898;
                    case 2183:
                        return str.equals("DK") ? 65664 : 74898;
                    case 2185:
                        return str.equals("DM") ? 73745 : 74898;
                    case 2187:
                        return str.equals("DO") ? 76067 : 74898;
                    case 2198:
                        return str.equals("DZ") ? 76059 : 74898;
                    case 2206:
                        return str.equals("EC") ? 74393 : 74898;
                    case 2208:
                        if (str.equals("EE")) {
                            return C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        return 74898;
                    case InterfaceC3727Y9.a.f30241e /* 2210 */:
                        return str.equals("EG") ? 75491 : 74898;
                    case 2221:
                        return str.equals("ER") ? 74900 : 74898;
                    case 2222:
                        return str.equals("ES") ? 4096 : 74898;
                    case 2223:
                        return str.equals("ET") ? 84252 : 74898;
                    case 2243:
                        return str.equals("FI") ? 66048 : 74898;
                    case 2244:
                        return str.equals("FJ") ? 75411 : 74898;
                    case 2245:
                        return str.equals("FK") ? 74899 : 74898;
                    case 2247:
                        return str.equals("FM") ? 74004 : 74898;
                    case 2249:
                        return str.equals("FO") ? 73872 : 74898;
                    case 2252:
                        return str.equals("FR") ? 66121 : 74898;
                    case 2266:
                        return str.equals("GA") ? 73763 : 74898;
                    case 2267:
                        return str.equals("GB") ? 74953 : 74898;
                    case 2269:
                        return str.equals("GD") ? 73746 : 74898;
                    case 2270:
                        return str.equals("GE") ? 74761 : 74898;
                    case 2271:
                        return str.equals("GF") ? 75475 : 74898;
                    case 2272:
                        return str.equals("GG") ? 74320 : 74898;
                    case 2273:
                        return str.equals("GH") ? 74971 : 74898;
                    case 2274:
                        return str.equals("GI") ? 74256 : 74898;
                    case 2277:
                        return str.equals("GL") ? 73873 : 74898;
                    case 2278:
                        return str.equals("GM") ? 75932 : 74898;
                    case 2279:
                        return str.equals("GN") ? 75043 : 74898;
                    case 2281:
                        return str.equals("GP") ? 75338 : 74898;
                    case 2282:
                        return str.equals("GQ") ? 76068 : 74898;
                    case 2283:
                        return str.equals("GR") ? 69633 : 74898;
                    case 2285:
                        return str.equals("GT") ? 74378 : 74898;
                    case 2286:
                        return str.equals("GU") ? 79634 : 74898;
                    case 2288:
                        return str.equals("GW") ? 74852 : 74898;
                    case 2290:
                        return str.equals("GY") ? 75339 : 74898;
                    case 2307:
                        return str.equals("HK") ? 4616 : 74898;
                    case 2314:
                        return str.equals("HR") ? 65537 : 74898;
                    case 2316:
                        return str.equals("HT") ? 76068 : 74898;
                    case 2317:
                        if (str.equals("HU")) {
                            return C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        return 74898;
                    case 2331:
                        return str.equals("ID") ? 141003 : 74898;
                    case 2332:
                        return str.equals("IE") ? 70217 : 74898;
                    case 2339:
                        return str.equals("IL") ? 83601 : 74898;
                    case 2340:
                        return str.equals("IM") ? 74256 : 74898;
                    case 2341:
                        return str.equals("IN") ? 107721 : 74898;
                    case 2342:
                        return str.equals("IO") ? 73875 : 74898;
                    case 2344:
                        return str.equals("IQ") ? 74963 : 74898;
                    case 2345:
                        return str.equals("IR") ? 116436 : 74898;
                    case 2346:
                        if (str.equals(IronSourceConstants.INTERSTITIAL_EVENT_TYPE)) {
                            return C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        return 74898;
                    case 2347:
                        return str.equals("IT") ? 70728 : 74898;
                    case 2363:
                        return str.equals("JE") ? 74256 : 74898;
                    case 2371:
                        return str.equals("JM") ? 74466 : 74898;
                    case 2373:
                        return str.equals("JO") ? 74313 : 74898;
                    case 2374:
                        return str.equals("JP") ? 83608 : 74898;
                    case 2394:
                        return str.equals("KE") ? 70227 : 74898;
                    case 2396:
                        return str.equals("KG") ? 74826 : 74898;
                    case 2397:
                        return str.equals("KH") ? 75009 : 74898;
                    case 2398:
                        return str.equals("KI") ? 76052 : 74898;
                    case 2402:
                        return str.equals("KM") ? 74972 : 74898;
                    case 2403:
                        return str.equals("KN") ? 73745 : 74898;
                    case 2407:
                        return str.equals("KR") ? 149648 : 74898;
                    case 2412:
                        return str.equals("KW") ? 65537 : 74898;
                    case 2414:
                        return str.equals("KY") ? 73745 : 74898;
                    case 2415:
                        return str.equals("KZ") ? 78986 : 74898;
                    case 2421:
                        return str.equals("LA") ? 75345 : 74898;
                    case 2422:
                        return str.equals("LB") ? 74827 : 74898;
                    case 2423:
                        return str.equals("LC") ? 74322 : 74898;
                    case 2429:
                        return str.equals("LI") ? 74896 : 74898;
                    case 2431:
                        return str.equals("LK") ? 83667 : 74898;
                    case 2438:
                        return str.equals("LR") ? 76067 : 74898;
                    case 2439:
                        return str.equals("LS") ? 75484 : 74898;
                    case 2440:
                        return str.equals("LT") ? 66056 : 74898;
                    case 2441:
                        return str.equals("LU") ? 103620 : 74898;
                    case 2442:
                        if (str.equals("LV")) {
                            return C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        return 74898;
                    case 2445:
                        return str.equals("LY") ? 75476 : 74898;
                    case 2452:
                        return str.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_MA) ? 74331 : 74898;
                    case 2454:
                        return str.equals("MC") ? 73873 : 74898;
                    case 2455:
                        return str.equals("MD") ? 73729 : 74898;
                    case 2456:
                        return str.equals("ME") ? 78338 : 74898;
                    case 2457:
                        return str.equals("MF") ? 75409 : 74898;
                    case 2458:
                        return str.equals("MG") ? 75491 : 74898;
                    case 2459:
                        return str.equals("MH") ? 75924 : 74898;
                    case 2462:
                        return str.equals("MK") ? 78337 : 74898;
                    case 2463:
                        return str.equals("ML") ? 74907 : 74898;
                    case 2464:
                        return str.equals("MM") ? 83667 : 74898;
                    case 2465:
                        return str.equals("MN") ? 74882 : 74898;
                    case 2466:
                        return str.equals("MO") ? 47376 : 74898;
                    case 2467:
                        return str.equals("MP") ? 74897 : 74898;
                    case 2468:
                        return str.equals("MQ") ? 75402 : 74898;
                    case 2469:
                        return str.equals("MR") ? 75996 : 74898;
                    case 2470:
                        return str.equals("MS") ? 74896 : 74898;
                    case 2471:
                        if (str.equals("MT")) {
                            return C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        return 74898;
                    case 2472:
                        return str.equals("MU") ? 74763 : 74898;
                    case 2473:
                        return str.equals("MV") ? 83539 : 74898;
                    case 2474:
                        return str.equals("MW") ? 74387 : 74898;
                    case 2475:
                        return str.equals("MX") ? 80162 : 74898;
                    case 2476:
                        return str.equals("MY") ? 4865 : 74898;
                    case 2477:
                        return str.equals("MZ") ? 74891 : 74898;
                    case 2483:
                        return str.equals("NA") ? 74979 : 74898;
                    case 2485:
                        return str.equals("NC") ? 75994 : 74898;
                    case 2487:
                        return str.equals("NE") ? 76068 : 74898;
                    case 2488:
                        return str.equals("NF") ? 74899 : 74898;
                    case 2489:
                        return str.equals("NG") ? 74403 : 74898;
                    case 2491:
                        return str.equals("NI") ? 76066 : 74898;
                    case 2494:
                        return str.equals("NL") ? 132874 : 74898;
                    case 2497:
                        return str.equals("NO") ? 65728 : 74898;
                    case 2498:
                        return str.equals("NP") ? 75538 : 74898;
                    case UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL /* 2500 */:
                        return str.equals("NR") ? 76052 : 74898;
                    case InterfaceC3727Y9.b.f30251e /* 2503 */:
                        return str.equals("NU") ? 74900 : 74898;
                    case 2508:
                        return str.equals("NZ") ? 83008 : 74898;
                    case 2526:
                        return str.equals("OM") ? 83034 : 74898;
                    case 2545:
                        return str.equals("PA") ? 75418 : 74898;
                    case 2549:
                        return str.equals("PE") ? 80145 : 74898;
                    case 2550:
                        return str.equals("PF") ? 74450 : 74898;
                    case 2551:
                        return str.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_PG) ? 75484 : 74898;
                    case 2552:
                        return str.equals("PH") ? 42634 : 74898;
                    case 2555:
                        return str.equals("PK") ? 75483 : 74898;
                    case 2556:
                        return str.equals("PL") ? 148609 : 74898;
                    case 2557:
                        return str.equals("PM") ? 74896 : 74898;
                    case 2562:
                        return str.equals("PR") ? 8834 : 74898;
                    case 2563:
                        return str.equals("PS") ? 75363 : 74898;
                    case 2564:
                        return str.equals("PT") ? 69632 : 74898;
                    case 2567:
                        return str.equals("PW") ? 74514 : 74898;
                    case 2569:
                        return str.equals("PY") ? 74897 : 74898;
                    case 2576:
                        return str.equals("QA") ? 84257 : 74898;
                    case 2611:
                        return str.equals("RE") ? 71320 : 74898;
                    case 2621:
                        return str.equals("RO") ? 78400 : 74898;
                    case 2625:
                        return str.equals("RS") ? 74241 : 74898;
                    case 2627:
                        return str.equals("RU") ? 111105 : 74898;
                    case 2629:
                        return str.equals("RW") ? 73883 : 74898;
                    case 2638:
                        return str.equals("SA") ? 9291 : 74898;
                    case 2639:
                        return str.equals("SB") ? 75540 : 74898;
                    case 2640:
                        return str.equals("SC") ? 74900 : 74898;
                    case 2641:
                        return str.equals("SD") ? 76060 : 74898;
                    case 2642:
                        if (str.equals("SE")) {
                            return C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        return 74898;
                    case 2644:
                        return str.equals("SG") ? 38618 : 74898;
                    case 2645:
                        return str.equals("SH") ? 74900 : 74898;
                    case 2646:
                        return str.equals("SI") ? 69632 : 74898;
                    case 2647:
                        return str.equals("SJ") ? 74899 : 74898;
                    case 2648:
                        return str.equals("SK") ? 74312 : 74898;
                    case 2649:
                        return str.equals("SL") ? 75476 : 74898;
                    case 2650:
                        return str.equals("SM") ? 74896 : 74898;
                    case 2651:
                        return str.equals("SN") ? 74980 : 74898;
                    case 2652:
                        return str.equals("SO") ? 84178 : 74898;
                    case 2655:
                        return str.equals("SR") ? 74530 : 74898;
                    case 2656:
                        return str.equals("SS") ? 75932 : 74898;
                    case 2657:
                        return str.equals("ST") ? 74834 : 74898;
                    case 2659:
                        return str.equals("SV") ? 74394 : 74898;
                    case 2661:
                        return str.equals("SX") ? 73745 : 74898;
                    case 2662:
                        return str.equals("SY") ? 76060 : 74898;
                    case 2663:
                        return str.equals("SZ") ? 76004 : 74898;
                    case 2671:
                        return str.equals("TC") ? 74835 : 74898;
                    case 2672:
                        return str.equals("TD") ? 76060 : 74898;
                    case 2675:
                        return str.equals("TG") ? 73827 : 74898;
                    case 2676:
                        return str.equals("TH") ? 74888 : 74898;
                    case 2678:
                        return str.equals("TJ") ? 76059 : 74898;
                    case 2680:
                        return str.equals("TL") ? 76052 : 74898;
                    case 2681:
                        return str.equals("TM") ? 75924 : 74898;
                    case 2682:
                        return str.equals("TN") ? 74315 : 74898;
                    case 2683:
                        return str.equals("TO") ? 75539 : 74898;
                    case 2686:
                        return str.equals("TR") ? 74313 : 74898;
                    case 2688:
                        return str.equals("TT") ? 73826 : 74898;
                    case 2690:
                        return str.equals("TV") ? 75924 : 74898;
                    case 2691:
                        return str.equals("TW") ? 0 : 74898;
                    case 2694:
                        return str.equals("TZ") ? 78499 : 74898;
                    case 2700:
                        return str.equals("UA") ? 111696 : 74898;
                    case 2706:
                        return str.equals("UG") ? 83611 : 74898;
                    case 2718:
                        return str.equals("US") ? 45842 : 74898;
                    case 2724:
                        return str.equals("UY") ? 70730 : 74898;
                    case 2725:
                        return str.equals("UZ") ? 80081 : 74898;
                    case 2731:
                        return str.equals("VA") ? 74896 : 74898;
                    case 2733:
                        return str.equals("VC") ? 73745 : 74898;
                    case 2735:
                        return str.equals("VE") ? 76068 : 74898;
                    case 2737:
                        return str.equals("VG") ? 139858 : 74898;
                    case 2739:
                        return str.equals("VI") ? 74832 : 74898;
                    case 2744:
                        return str.equals("VN") ? 74816 : 74898;
                    case 2751:
                        return str.equals("VU") ? 74972 : 74898;
                    case 2767:
                        return str.equals("WF") ? 75924 : 74898;
                    case 2780:
                        return str.equals("WS") ? 74891 : 74898;
                    case 2803:
                        return str.equals("XK") ? 74321 : 74898;
                    case 2828:
                        return str.equals("YE") ? 76068 : 74898;
                    case 2843:
                        return str.equals("YT") ? 75994 : 74898;
                    case 2855:
                        return str.equals("ZA") ? 70306 : 74898;
                    case 2867:
                        return str.equals("ZM") ? 75556 : 74898;
                    case 2877:
                        return str.equals("ZW") ? 75540 : 74898;
                    default:
                        switch (hashCode) {
                            case 2096:
                                return str.equals("AQ") ? 74900 : 74898;
                            case 2097:
                                return str.equals("AR") ? 70802 : 74898;
                            case 2098:
                                return str.equals("AS") ? 75474 : 74898;
                            case 2099:
                                if (str.equals("AT")) {
                                    return C1848C.DEFAULT_BUFFER_SEGMENT_SIZE;
                                }
                                return 74898;
                            case C3463Je.f28779g /* 2100 */:
                                return str.equals("AU") ? 12888 : 74898;
                            default:
                                switch (hashCode) {
                                    case 2122:
                                        return str.equals("BL") ? 74897 : 74898;
                                    case 2123:
                                        return str.equals("BM") ? 73744 : 74898;
                                    case 2124:
                                        return str.equals("BN") ? 73747 : 74898;
                                    case 2125:
                                        return str.equals("BO") ? 76049 : 74898;
                                    default:
                                        switch (hashCode) {
                                            case 2127:
                                                return str.equals("BQ") ? 73745 : 74898;
                                            case 2128:
                                                return str.equals("BR") ? 139849 : 74898;
                                            case 2129:
                                                return str.equals("BS") ? 74323 : 74898;
                                            case 2130:
                                                return str.equals("BT") ? 78987 : 74898;
                                            default:
                                                switch (hashCode) {
                                                    case 2147:
                                                        return str.equals("CF") ? 75028 : 74898;
                                                    case 2148:
                                                        return str.equals("CG") ? 75491 : 74898;
                                                    case 2149:
                                                        return str.equals("CH") ? 65544 : 74898;
                                                    case 2150:
                                                        return str.equals("CI") ? 76002 : 74898;
                                                    default:
                                                        return 74898;
                                                }
                                        }
                                }
                        }
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final void zza(zzhw zzhwVar, zzia zziaVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final synchronized void zzb(zzhw zzhwVar, zzia zziaVar, boolean z) {
        try {
            if (zzl(zziaVar, z)) {
                if (this.zzl == 0) {
                    this.zzm = SystemClock.elapsedRealtime();
                }
                this.zzl++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final synchronized void zzc(zzhw zzhwVar, zzia zziaVar, boolean z, int i) {
        if (zzl(zziaVar, z)) {
            this.zzn += i;
        }
    }

    @Override // com.google.android.gms.internal.ads.zziu
    public final synchronized void zzd(zzhw zzhwVar, zzia zziaVar, boolean z) {
        try {
            if (zzl(zziaVar, z)) {
                zzgvz.zzh(this.zzl > 0);
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int i = (int) (elapsedRealtime - this.zzm);
                this.zzo += i;
                long j = this.zzp;
                long j2 = this.zzn;
                this.zzp = j + j2;
                if (i > 0) {
                    zzacs zzacsVar = this.zzk;
                    zzacsVar.zzb((int) Math.sqrt(j2), (j2 * 8000.0f) / i);
                    if (this.zzo < 2000) {
                        if (this.zzp >= 524288) {
                        }
                        long j3 = this.zzn;
                        long j4 = this.zzq;
                        this.zzr = j4;
                        this.zzj.zzc(i, j3, j4);
                        this.zzm = elapsedRealtime;
                        this.zzn = 0L;
                    }
                    this.zzq = (long) zzacsVar.zzc(0.5f);
                    long j32 = this.zzn;
                    long j42 = this.zzq;
                    this.zzr = j42;
                    this.zzj.zzc(i, j32, j42);
                    this.zzm = elapsedRealtime;
                    this.zzn = 0L;
                }
                this.zzl--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaca
    public final zziu zze() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzaca
    public final void zzf(Handler handler, zzabz zzabzVar) {
        zzabzVar.getClass();
        this.zzj.zza(handler, zzabzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaca
    public final void zzg(zzabz zzabzVar) {
        this.zzj.zzb(zzabzVar);
    }
}
