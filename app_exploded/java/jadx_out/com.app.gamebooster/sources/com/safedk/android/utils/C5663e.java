package com.safedk.android.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import androidx.media3.common.C1848C;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.C5573c;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.safedk.android.utils.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5663e {

    /* renamed from: a */
    private static final String f41137a = "MemoryUtils";

    /* renamed from: b */
    private static final int f41138b = 5000;

    /* renamed from: c */
    private static final double f41139c = 1.5d;

    /* renamed from: d */
    private static final double f41140d = 2.0d;

    /* renamed from: e */
    private static final long f41141e = 1024;

    /* renamed from: f */
    private static final long f41142f = 1048576;

    /* renamed from: g */
    private static final long f41143g = 1073741824;

    /* renamed from: h */
    private static final long f41144h = 1099511627776L;

    /* renamed from: i */
    private static final long f41145i = 1125899906842624L;

    /* renamed from: j */
    private static final long f41146j = 1152921504606846976L;

    /* renamed from: k */
    private static long f41147k = 0;

    /* renamed from: l */
    private static final a f41148l = new a();

    /* renamed from: m */
    private static final Object f41149m = new Object();

    /* renamed from: n */
    private static final long f41150n = 33554432;

    /* renamed from: o */
    private static final long f41151o = 67108864;

    /* renamed from: a */
    public static long m26841a(Context context) {
        return Runtime.getRuntime().freeMemory();
    }

    /* renamed from: a */
    public static String m26844a() {
        try {
            return m26846a(m26842a(Environment.getDataDirectory()));
        } catch (Throwable th) {
            Logger.m26790e(f41137a, "error in getHumanReadableFreeInternalMemory()");
            return "";
        }
    }

    /* renamed from: b */
    public static long m26856b() {
        return m26842a(Environment.getDataDirectory());
    }

    /* renamed from: a */
    private static long m26842a(File file) {
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            return Build.VERSION.SDK_INT >= 18 ? statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong() : statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable th) {
            Logger.m26790e(f41137a, "error in getAvailableMemoryInPath");
            return 0L;
        }
    }

    /* renamed from: a */
    public static String m26846a(long j) {
        if (j < 1024) {
            return m26845a(j) + " byte";
        }
        if (j >= 1024 && j < 1048576) {
            return m26845a(j / 1024.0d) + " Kb";
        }
        if (j >= 1048576 && j < 1073741824) {
            return m26845a(j / 1048576.0d) + " Mb";
        }
        if (j >= 1073741824 && j < 1099511627776L) {
            return m26845a(j / 1.073741824E9d) + " Gb";
        }
        if (j >= 1099511627776L && j < 1125899906842624L) {
            return m26845a(j / 1.099511627776E12d) + " Tb";
        }
        if (j >= 1125899906842624L && j < 1152921504606846976L) {
            return m26845a(j / 1.125899906842624E15d) + " Pb";
        }
        if (j < 1152921504606846976L) {
            return "???";
        }
        return m26845a(j / 1.15292150460684698E18d) + " Eb";
    }

    /* renamed from: a */
    private static String m26845a(double d) {
        return new DecimalFormat("#.##").format(d);
    }

    /* renamed from: c */
    public static long m26860c() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
    }

    /* renamed from: a */
    public static void m26852a(String str) {
        String m26846a = m26846a(str.getBytes().length);
        String m26846a2 = m26846a(m26860c());
        Logger.m26788d(f41137a, "loaded from prefs: ", m26846a);
        Logger.m26788d(f41137a, "available heap size: ", m26846a2);
        if (m26859b(SafeDK.getInstance().m25140m())) {
            Logger.m26790e(f41137a, "android low memory!");
        }
    }

    /* renamed from: b */
    public static void m26858b(String str) {
        String m26846a = m26846a(str.getBytes().length);
        String m26846a2 = m26846a(m26860c());
        Logger.m26788d(f41137a, "saved in prefs: ", m26846a);
        boolean m26859b = m26859b(SafeDK.getInstance().m25140m());
        Logger.m26788d(f41137a, "available heap size: ", m26846a2);
        if (m26859b) {
            Logger.m26790e(f41137a, "android low memory!");
        }
    }

    /* renamed from: a */
    public static void m26853a(Map<?, ?> map, String str) {
        char c;
        char c2;
        Throwable th;
        if (map == null || map.isEmpty()) {
            return;
        }
        String uuid = UUID.randomUUID().toString();
        try {
            String m26848a = m26848a(map);
            if (!CreativeInfoManager.m25904a(m26848a, AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_EXPIRATION, true)) {
                try {
                    Logger.m26788d(f41137a, "clear CIs from memory, don't clean on CI expiration, sdk: ", m26848a);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    c = 2;
                    c2 = 1;
                    Object[] objArr = new Object[5];
                    objArr[0] = "Exception in clear CIs from memory ";
                    objArr[c2] = uuid;
                    objArr[c] = " for ";
                    objArr[3] = str;
                    objArr[4] = th;
                    Logger.m26788d(f41137a, objArr);
                }
            }
            long m25861a = CreativeInfoManager.m25861a(m26848a, AdNetworkConfiguration.SDK_SPECIFIC_CACHED_CI_THRESHOLD, SafeDK.getInstance().m25108U());
            long m25861a2 = CreativeInfoManager.m25861a(m26848a, AdNetworkConfiguration.FULL_SCREEN_CI_MAX_AGE, 1200000L);
            long m25861a3 = CreativeInfoManager.m25861a(m26848a, AdNetworkConfiguration.BANNER_CI_MAX_AGE, AbstractC5606d.f39666D);
            Logger.m26788d(f41137a, "clear CIs from memory for ", str, ", map size:", Integer.valueOf(map.size()), ", sdk: ", m26848a, ", threshold: ", Long.valueOf(m25861a), ", fullscreen max age: ", Long.valueOf(m25861a2), ", banner max age: ", Long.valueOf(m25861a3));
            c2 = 1;
            c = 2;
            try {
                Map<BrandSafetyUtils.AdType, Integer> m26850a = m26850a(map, str, m25861a, m25861a2, m25861a3, uuid);
                for (BrandSafetyUtils.AdType adType : m26850a.keySet()) {
                    if (m26850a.get(adType) != null && r2.intValue() > m25861a) {
                        m26851a(adType, map, str, m25861a, uuid);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                Object[] objArr2 = new Object[5];
                objArr2[0] = "Exception in clear CIs from memory ";
                objArr2[c2] = uuid;
                objArr2[c] = " for ";
                objArr2[3] = str;
                objArr2[4] = th;
                Logger.m26788d(f41137a, objArr2);
            }
        } catch (Throwable th4) {
            th = th4;
            c = 2;
            c2 = 1;
        }
    }

    /* renamed from: a */
    private static String m26848a(Map<?, ?> map) {
        CreativeInfo m26843a;
        if (map != null && !map.isEmpty() && map.values().iterator().hasNext() && (m26843a = m26843a(map.values().iterator().next())) != null) {
            return m26843a.m26318Q();
        }
        return null;
    }

    /* renamed from: a */
    private static Map<BrandSafetyUtils.AdType, Integer> m26850a(Map<?, ?> map, String str, long j, long j2, long j3, String str2) {
        char c;
        int i;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (map) {
            Iterator<Map.Entry<?, ?>> it = map.entrySet().iterator();
            while (true) {
                c = 0;
                i = 1;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<?, ?> next = it.next();
                CreativeInfo m26843a = m26843a(next.getValue());
                if (m26843a != null) {
                    BrandSafetyUtils.AdType m26312K = m26843a.m26312K();
                    Integer num = (Integer) hashMap.get(m26312K);
                    if (num == null) {
                        num = 0;
                    }
                    hashMap.put(m26312K, Integer.valueOf(num.intValue() + 1));
                    if (m26843a.m26348ac() + (m26312K == BrandSafetyUtils.AdType.INTERSTITIAL ? j2 : j3) < elapsedRealtime) {
                        List list = (List) hashMap2.get(m26312K);
                        if (list == null) {
                            list = new ArrayList();
                            hashMap2.put(m26312K, list);
                        }
                        list.add(next.getKey());
                    }
                }
            }
        }
        char c2 = 2;
        char c3 = 3;
        Logger.m26788d(f41137a, "clear CIs from memory (expired) ", str2, ", total CI counts: ", hashMap);
        for (BrandSafetyUtils.AdType adType : hashMap2.keySet()) {
            Integer num2 = (Integer) hashMap.get(adType);
            if (num2 != null && num2.intValue() > j) {
                Object[] objArr = new Object[8];
                objArr[c] = "clear CIs from memory (expired) ";
                objArr[i] = str2;
                objArr[c2] = " for ";
                objArr[c3] = str;
                objArr[4] = ", type:";
                objArr[5] = adType;
                objArr[6] = ", total count: ";
                objArr[7] = num2;
                Logger.m26788d(f41137a, objArr);
                long intValue = num2.intValue() - j;
                List list2 = (List) hashMap2.get(adType);
                if (list2 != null) {
                    Integer num3 = num2;
                    int i2 = 0;
                    while (i2 < intValue && i2 < list2.size()) {
                        Object obj = list2.get(i2);
                        synchronized (map) {
                            if (map.remove(obj) != null) {
                                Integer valueOf = Integer.valueOf(num3.intValue() - i);
                                hashMap.put(adType, valueOf);
                                Logger.m26788d(f41137a, "clear CIs from memory (expired) ", str2, ", removing item with key: ", obj, ", remaining items: ", valueOf);
                                num3 = valueOf;
                            }
                        }
                        i2++;
                        i = 1;
                    }
                } else {
                    continue;
                }
            }
            c3 = 3;
            c = 0;
            i = 1;
            c2 = 2;
        }
        return hashMap;
    }

    /* renamed from: a */
    private static void m26851a(BrandSafetyUtils.AdType adType, Map<?, ?> map, String str, long j, String str2) {
        Map<Long, List<Object>> m26849a = m26849a(map, adType, str2);
        int m26855b = m26855b(m26849a, str2);
        long j2 = m26855b;
        if (j2 > j) {
            long j3 = j2 - j;
            if (j3 > 0) {
                ArrayList arrayList = new ArrayList(m26849a.keySet());
                Collections.sort(arrayList);
                Logger.m26788d(f41137a, "clear CIs from memory (oldest) ", str2, " for ", str, ", type:", adType, ", total count: ", Integer.valueOf(m26855b));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    List<Object> list = m26849a.get((Long) it.next());
                    if (list != null) {
                        for (Object obj : list) {
                            if (map.containsKey(obj)) {
                                synchronized (map) {
                                    map.remove(obj);
                                }
                                m26855b--;
                                Logger.m26788d(f41137a, "clear CIs from memory (oldest) ", str2, ", removing item with key: ", obj, ", remaining items: ", Integer.valueOf(m26855b));
                                long j4 = j3 - 1;
                                if (j4 <= 0) {
                                    return;
                                } else {
                                    j3 = j4;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private static CreativeInfo m26843a(Object obj) {
        if (obj instanceof CreativeInfo) {
            return (CreativeInfo) obj;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty() && (list.get(0) instanceof CreativeInfo)) {
                return (CreativeInfo) list.get(0);
            }
        }
        return null;
    }

    /* renamed from: b */
    private static int m26855b(Map<Long, List<Object>> map, String str) {
        int i;
        if (map != null) {
            Iterator<List<Object>> it = map.values().iterator();
            i = 0;
            while (it.hasNext()) {
                i += it.next().size();
            }
        } else {
            i = 0;
        }
        if (i > 0) {
            Logger.m26788d(f41137a, "clear CIs from memory (oldest) ", str, ", total values in TS map: ", Integer.valueOf(i));
        }
        return i;
    }

    /* renamed from: a */
    private static Map<Long, List<Object>> m26849a(Map<?, ?> map, BrandSafetyUtils.AdType adType, String str) {
        HashMap hashMap = new HashMap();
        synchronized (map) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                CreativeInfo m26843a = m26843a(entry.getValue());
                if (m26843a != null && ((m26843a.m26312K() == null && adType == null) || (m26843a.m26312K() != null && m26843a.m26312K().equals(adType)))) {
                    List list = (List) hashMap.get(Long.valueOf(m26843a.m26352ag()));
                    if (list == null) {
                        list = new ArrayList();
                        hashMap.put(Long.valueOf(m26843a.m26352ag()), list);
                    }
                    list.add(entry.getKey());
                }
            }
        }
        if (!hashMap.isEmpty()) {
            Object[] objArr = new Object[6];
            objArr[0] = "clear CIs from memory (oldest) ";
            objArr[1] = str;
            objArr[2] = ", total keys in TS map: ";
            objArr[3] = Integer.valueOf(hashMap.size());
            objArr[4] = ", adType: ";
            objArr[5] = adType != null ? adType.name() : "null";
            Logger.m26788d(f41137a, objArr);
        }
        return hashMap;
    }

    /* renamed from: a */
    public static boolean m26854a(C5573c c5573c) {
        if (m26859b(SafeDK.getInstance().m25140m())) {
            c5573c.m25732b(C5626m.f40438H, new C5626m.a("lvl", C5626m.f40459ab));
            return true;
        }
        if (m26862d()) {
            c5573c.m25732b(C5626m.f40438H, new C5626m.a("lvl", "low"));
        } else if (m26863e()) {
            c5573c.m25732b(C5626m.f40438H, new C5626m.a("lvl", C5626m.f40456Z));
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m26862d() {
        a.m26872b(SafeDK.getInstance().m25140m());
        return (f41148l.f41152a != null && ((double) f41148l.f41152a.availMem) < ((double) f41148l.f41152a.threshold) * f41139c) || m26870l();
    }

    /* renamed from: e */
    public static boolean m26863e() {
        a.m26872b(SafeDK.getInstance().m25140m());
        return (f41148l.f41152a != null && ((double) f41148l.f41152a.availMem) < ((double) f41148l.f41152a.threshold) * f41140d) || m26870l();
    }

    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public static String m26864f() {
        if (f41148l.f41152a != null) {
            return "{ available=" + m26846a(f41148l.f41152a.availMem) + ", total=" + m26846a(f41148l.f41152a.totalMem) + ", threshold=" + m26846a(f41148l.f41152a.threshold) + ", app heap free mem =" + m26846a(f41148l.f41153b) + " }";
        }
        return "{ }";
    }

    /* renamed from: a */
    private static String m26847a(Timestamp timestamp) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(timestamp.getTime()));
    }

    /* renamed from: b */
    public static String m26857b(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format((Object) new Date(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static long m26868j() {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() - (runtime.totalMemory() - runtime.freeMemory());
        if (maxMemory < 0) {
            return 0L;
        }
        return maxMemory;
    }

    /* renamed from: k */
    private static boolean m26869k() {
        long m26868j = m26868j();
        if (m26868j >= f41150n) {
            return false;
        }
        Logger.m26788d(f41137a, "app heap free mem critical : ", m26846a(m26868j));
        return true;
    }

    /* renamed from: l */
    private static boolean m26870l() {
        long m26868j = m26868j();
        if (m26868j >= f41151o || m26868j < f41150n) {
            return false;
        }
        Logger.m26788d(f41137a, "app heap free mem low : ", m26846a(m26868j));
        return true;
    }

    /* renamed from: b */
    public static boolean m26859b(Context context) {
        a.m26872b(context);
        return (f41148l.f41152a != null && f41148l.f41152a.lowMemory) || m26869k();
    }

    /* renamed from: com.safedk.android.utils.e$a */
    public static class a {

        /* renamed from: a */
        public ActivityManager.MemoryInfo f41152a = null;

        /* renamed from: b */
        public long f41153b;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static void m26872b(Context context) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - C5663e.f41147k > C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS && SafeDK.getInstance() != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                C5663e.f41148l.f41152a = memoryInfo;
                long unused = C5663e.f41147k = elapsedRealtime;
                C5663e.f41148l.f41153b = C5663e.m26868j();
                if (memoryInfo.lowMemory) {
                    Logger.m26787d(C5663e.f41137a, Logger.FeatureTag.MEMORY_LOAD, "critical RAM memory level reached: ", C5663e.m26864f());
                    return;
                }
                if (memoryInfo.availMem < memoryInfo.threshold * C5663e.f41139c) {
                    Logger.m26787d(C5663e.f41137a, Logger.FeatureTag.MEMORY_LOAD, "low RAM memory level reached: ", C5663e.m26864f());
                    return;
                }
                if (memoryInfo.availMem < memoryInfo.threshold * C5663e.f41140d) {
                    Logger.m26787d(C5663e.f41137a, Logger.FeatureTag.MEMORY_LOAD, "medium RAM memory level reached: ", C5663e.m26864f());
                } else if (C5663e.f41148l.f41153b < C5663e.f41150n) {
                    Logger.m26787d(C5663e.f41137a, Logger.FeatureTag.MEMORY_LOAD, "critical app-heap: avail app heap=", C5663e.m26864f());
                } else {
                    Logger.m26787d(C5663e.f41137a, Logger.FeatureTag.MEMORY_LOAD, "update memory info: ", C5663e.m26864f());
                }
            }
        }
    }
}
