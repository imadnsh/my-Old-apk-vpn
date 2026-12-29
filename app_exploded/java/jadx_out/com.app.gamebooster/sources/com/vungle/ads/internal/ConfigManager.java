package com.vungle.ads.internal;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.downloader.C5890u;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.ilrd.C5958b;
import com.vungle.ads.internal.ilrd.C5965i;
import com.vungle.ads.internal.model.C6014b3;
import com.vungle.ads.internal.model.C6020c3;
import com.vungle.ads.internal.model.C6037f2;
import com.vungle.ads.internal.model.C6038f3;
import com.vungle.ads.internal.model.C6054i3;
import com.vungle.ads.internal.model.C6058j2;
import com.vungle.ads.internal.model.C6059j3;
import com.vungle.ads.internal.model.C6073m2;
import com.vungle.ads.internal.model.C6088p2;
import com.vungle.ads.internal.model.C6108t2;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.model.C6128x2;
import com.vungle.ads.internal.model.EnumC6103s2;
import com.vungle.ads.internal.network.C6168m;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13190tB0;
import p000.AbstractC8207tz;
import p000.IF1;
import p000.OM0;
import p000.RunnableC7593lD;

@Metadata(m32048bv = {}, m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002¨\u0006\n²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m32050d2 = {"Lcom/vungle/ads/internal/ConfigManager;", "", "", "getAdsEndpoint", "getConfigExtension", "<init>", "()V", "com/vungle/ads/internal/s0", "Lcom/vungle/ads/internal/network/VungleApiClient;", "vungleApiClient", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ConfigManager {

    /* renamed from: a */
    public static volatile C6059j3 f41602a;

    /* renamed from: b */
    public static volatile Map f41603b;

    /* renamed from: c */
    public static volatile C6073m2 f41604c;

    /* renamed from: d */
    public static volatile List f41605d;

    /* renamed from: e */
    public static volatile String f41606e;

    /* renamed from: f */
    public static Map f41607f;

    /* renamed from: h */
    public static String f41609h;
    public static final ConfigManager INSTANCE = new ConfigManager();

    /* renamed from: g */
    public static final Lazy f41608g = AbstractC13019s81.m34079V(OM0.f10861a, C6373w0.f42798a);

    private ConfigManager() {
    }

    /* renamed from: a */
    public static C6059j3 m27577a(FilePreferences filePreferences, String str) {
        Long m27922a;
        AbstractC10379bz0.m10865q(filePreferences, "filePreferences");
        AbstractC10379bz0.m10865q(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        try {
            String string = filePreferences.getString("config_app_id");
            if (string != null && string.length() != 0 && string.equalsIgnoreCase(str)) {
                String string2 = filePreferences.getString("config_response");
                if (string2 == null) {
                    return null;
                }
                long m28186a = filePreferences.m28186a("config_update_time", 0L);
                INSTANCE.getClass();
                AbstractC13190tB0 abstractC13190tB0 = (AbstractC13190tB0) f41608g.getValue();
                C6059j3 c6059j3 = (C6059j3) abstractC13190tB0.m34608b(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6059j3.class)), string2);
                C6058j2 m27925b = c6059j3.m27925b();
                if (((m27925b == null || (m27922a = m27925b.m27922a()) == null) ? -1L : m27922a.longValue()) + m28186a < System.currentTimeMillis()) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28589c("ConfigManager", "cache config expired. re-config");
                    return null;
                }
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6363v.m28589c("ConfigManager", "use cache config.");
                return c6059j3;
            }
            boolean z3 = AbstractC6364w.f42790a;
            AbstractC6363v.m28589c("ConfigManager", "app id mismatch, re-config");
            return null;
        } catch (Exception e) {
            boolean z4 = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Error while parsing cached config: ");
            m17298a.append(e.getMessage());
            AbstractC6363v.m28588b("ConfigManager", m17298a.toString());
            return null;
        }
    }

    /* renamed from: b */
    public static String m27588b() {
        String str = f41609h;
        if (str != null) {
            return str;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000b, code lost:
    
        r1 = com.vungle.ads.internal.ServiceLocator.INSTANCE;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m27589c() {
        /*
            java.util.Map r0 = com.vungle.ads.internal.ConfigManager.f41603b
            if (r0 == 0) goto L2e
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            goto L2e
        Lb:
            com.vungle.ads.internal.ServiceLocator r1 = com.vungle.ads.internal.ServiceLocator.m27613a()
            if (r1 != 0) goto L12
            goto L2e
        L12:
            java.lang.Class<com.vungle.ads.internal.downloader.u> r2 = com.vungle.ads.internal.downloader.C5890u.class
            java.lang.Object r2 = r1.getService(r2)
            com.vungle.ads.internal.downloader.u r2 = (com.vungle.ads.internal.downloader.C5890u) r2
            java.lang.Class<com.vungle.ads.internal.executor.a> r3 = com.vungle.ads.internal.executor.InterfaceC5931a.class
            java.lang.Object r1 = r1.getService(r3)
            com.vungle.ads.internal.executor.a r1 = (com.vungle.ads.internal.executor.InterfaceC5931a) r1
            com.vungle.ads.internal.executor.d r1 = (com.vungle.ads.internal.executor.C5934d) r1
            com.vungle.ads.internal.executor.j r1 = r1.f41791a
            lD r3 = new lD
            r3.<init>(r0, r2)
            r1.execute(r3)
        L2e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.m27589c():void");
    }

    /* renamed from: d */
    public static void m27591d(String str) {
        AbstractC10379bz0.m10865q(str, "applicationId");
        f41609h = str;
    }

    /* renamed from: e */
    public static String m27593e() {
        C6073m2 c6073m2 = f41604c;
        String str = null;
        String str2 = c6073m2 != null ? c6073m2.f42098e : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.f41610a : str;
    }

    /* renamed from: f */
    public static int m27594f() {
        C6037f2 c6037f2;
        Integer num;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (c6037f2 = c6059j3.f42048a) == null || (num = c6037f2.f41986b) == null) {
            return 3;
        }
        return num.intValue();
    }

    /* renamed from: g */
    public static long m27595g() {
        C6037f2 c6037f2;
        Long l;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (c6037f2 = c6059j3.f42048a) == null || (l = c6037f2.f41985a) == null) {
            return 1048576000L;
        }
        long j = 1024;
        return l.longValue() * j * j;
    }

    /* renamed from: h */
    public static String m27596h() {
        C6073m2 c6073m2 = f41604c;
        String str = null;
        String str2 = c6073m2 != null ? c6073m2.f42096c : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.f41611b : str;
    }

    /* renamed from: i */
    public static String m27597i() {
        C6054i3 c6054i3;
        C6088p2 c6088p2;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (c6054i3 = c6059j3.f42053f) == null || (c6088p2 = c6054i3.f42038a) == null) {
            return null;
        }
        return c6088p2.f42140e;
    }

    /* renamed from: j */
    public static String m27598j() {
        C6054i3 c6054i3;
        C6088p2 c6088p2;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (c6054i3 = c6059j3.f42053f) == null || (c6088p2 = c6054i3.f42038a) == null) {
            return null;
        }
        return c6088p2.f42141f;
    }

    /* renamed from: k */
    public static String m27599k() {
        C6054i3 c6054i3;
        C6088p2 c6088p2;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (c6054i3 = c6059j3.f42053f) == null || (c6088p2 = c6054i3.f42038a) == null) {
            return null;
        }
        return c6088p2.f42138c;
    }

    /* renamed from: l */
    public static String m27600l() {
        C6054i3 c6054i3;
        C6088p2 c6088p2;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (c6054i3 = c6059j3.f42053f) == null || (c6088p2 = c6054i3.f42038a) == null) {
            return null;
        }
        return c6088p2.f42137b;
    }

    /* renamed from: m */
    public static boolean m27601m() {
        C6054i3 c6054i3;
        C6088p2 c6088p2;
        Boolean bool;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (c6054i3 = c6059j3.f42053f) == null || (c6088p2 = c6054i3.f42038a) == null || (bool = c6088p2.f42136a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: n */
    public static String m27602n() {
        String str;
        C6073m2 c6073m2 = f41604c;
        return (c6073m2 == null || (str = c6073m2.f42099f) == null) ? "" : str;
    }

    /* renamed from: o */
    public static String m27603o() {
        C6073m2 c6073m2 = f41604c;
        String str = null;
        String str2 = c6073m2 != null ? c6073m2.f42097d : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.f41612c : str;
    }

    /* renamed from: p */
    public static String m27604p() {
        C6073m2 c6073m2 = f41604c;
        if (c6073m2 != null) {
            return c6073m2.f42095b;
        }
        return null;
    }

    /* renamed from: q */
    public static long m27605q() {
        Integer num;
        C6059j3 c6059j3 = f41602a;
        return ((c6059j3 == null || (num = c6059j3.f42057j) == null) ? 900 : num.intValue()) * 1000;
    }

    /* renamed from: r */
    public static EnumC6103s2 m27606r() {
        C6054i3 c6054i3;
        C6108t2 c6108t2;
        LinkedHashMap linkedHashMap = EnumC6103s2.f42177b;
        C6059j3 c6059j3 = f41602a;
        return (EnumC6103s2) EnumC6103s2.f42177b.get((c6059j3 == null || (c6054i3 = c6059j3.f42053f) == null || (c6108t2 = c6054i3.f42039b) == null) ? null : c6108t2.f42185a);
    }

    /* renamed from: s */
    public static boolean m27607s() {
        Boolean bool;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (bool = c6059j3.f42066s) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: t */
    public static boolean m27608t() {
        Boolean bool;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (bool = c6059j3.f42065r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: u */
    public static boolean m27609u() {
        Boolean bool;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (bool = c6059j3.f42062o) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    /* renamed from: v */
    public static boolean m27610v() {
        Boolean bool;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (bool = c6059j3.f42060m) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String getAdsEndpoint() {
        C6073m2 c6073m2 = f41604c;
        String str = null;
        String str2 = c6073m2 != null ? c6073m2.f42094a : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.DEFAULT_ADS_ENDPOINT : str;
    }

    public final String getConfigExtension() {
        String str = f41606e;
        return str == null ? "" : str;
    }

    /* renamed from: b */
    public static C6124w3 m27587b(String str) {
        List list = f41605d;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (AbstractC10379bz0.m10859k(((C6124w3) next).m28047b(), str)) {
                obj = next;
                break;
            }
        }
        return (C6124w3) obj;
    }

    /* renamed from: d */
    public static boolean m27592d() {
        Boolean bool;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (bool = c6059j3.f42061n) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* renamed from: c */
    public static boolean m27590c(String str) {
        C6020c3 m27927d;
        Map m27890a;
        AbstractC10379bz0.m10865q(str, "source");
        if (m27602n().length() <= 0) {
            return false;
        }
        C6059j3 c6059j3 = f41602a;
        return ((c6059j3 == null || (m27927d = c6059j3.m27927d()) == null || (m27890a = m27927d.m27890a()) == null) ? null : (C6014b3) m27890a.get(str)) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0080 A[Catch: all -> 0x0040, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:5:0x000b, B:10:0x0017, B:16:0x0048, B:23:0x005e, B:26:0x0064, B:28:0x0068, B:29:0x006c, B:32:0x0077, B:34:0x007b, B:35:0x0071, B:38:0x0080, B:41:0x002b, B:43:0x002f, B:46:0x0038), top: B:4:0x000b, outer: #1 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m27612a(android.content.Context r10, com.vungle.ads.internal.model.C6059j3 r11, com.vungle.ads.internal.EnumC6255s0 r12, com.vungle.ads.internal.C6003m2 r13) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            p000.AbstractC10379bz0.m10865q(r10, r0)
            java.lang.String r0 = "source"
            p000.AbstractC10379bz0.m10865q(r12, r0)
            monitor-enter(r9)     // Catch: java.lang.Exception -> L13
            com.vungle.ads.internal.ServiceLocator r5 = com.vungle.ads.internal.C6297u1.m28405b()     // Catch: java.lang.Throwable -> L40
            if (r5 != 0) goto L17
            monitor-exit(r9)     // Catch: java.lang.Exception -> L13
            return
        L13:
            r0 = move-exception
            r10 = r0
            goto L8d
        L17:
            java.lang.Class<com.vungle.ads.internal.persistence.FilePreferences> r0 = com.vungle.ads.internal.persistence.FilePreferences.class
            java.lang.Object r0 = r5.getService(r0)     // Catch: java.lang.Throwable -> L40
            r6 = r0
            com.vungle.ads.internal.persistence.FilePreferences r6 = (com.vungle.ads.internal.persistence.FilePreferences) r6     // Catch: java.lang.Throwable -> L40
            com.vungle.ads.internal.ConfigManager r0 = com.vungle.ads.internal.ConfigManager.INSTANCE     // Catch: java.lang.Throwable -> L40
            r0.getClass()     // Catch: java.lang.Throwable -> L40
            r0 = 1
            r7 = -1
            if (r11 != 0) goto L2b
            goto L43
        L2b:
            java.lang.Long r1 = r11.f42063p     // Catch: java.lang.Throwable -> L40
            if (r1 == 0) goto L43
            long r1 = r1.longValue()     // Catch: java.lang.Throwable -> L40
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 != 0) goto L38
            goto L43
        L38:
            com.vungle.ads.internal.model.m2 r1 = r11.f42050c     // Catch: java.lang.Throwable -> L40
            if (r1 != 0) goto L3e
            r1 = r0
            goto L44
        L3e:
            r1 = 2
            goto L44
        L40:
            r0 = move-exception
            r10 = r0
            goto L8b
        L43:
            r1 = 0
        L44:
            if (r1 == 0) goto L80
            if (r1 == r0) goto L5c
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            java.util.Map r10 = m27580a(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L40
            monitor-exit(r9)     // Catch: java.lang.Exception -> L13
            if (r10 == 0) goto L56
            m27585a(r10)
        L56:
            com.vungle.ads.internal.ilrd.i r10 = com.vungle.ads.internal.ilrd.C5965i.f41849a
            r10.m27815a(r1)
            return
        L5c:
            r2 = r11
            r3 = r12
            com.vungle.ads.internal.s0 r10 = com.vungle.ads.internal.EnumC6255s0.INIT_CACHED     // Catch: java.lang.Throwable -> L40
            if (r3 == r10) goto L7e
            if (r2 == 0) goto L7e
            java.lang.Long r10 = r2.f42063p     // Catch: java.lang.Throwable -> L40
            if (r10 == 0) goto L6c
            long r7 = r10.longValue()     // Catch: java.lang.Throwable -> L40
        L6c:
            com.vungle.ads.internal.model.j3 r10 = com.vungle.ads.internal.ConfigManager.f41602a     // Catch: java.lang.Throwable -> L40
            if (r10 != 0) goto L71
            goto L77
        L71:
            java.lang.Long r11 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Throwable -> L40
            r10.f42063p = r11     // Catch: java.lang.Throwable -> L40
        L77:
            com.vungle.ads.internal.model.j3 r10 = com.vungle.ads.internal.ConfigManager.f41602a     // Catch: java.lang.Throwable -> L40
            if (r10 == 0) goto L7e
            m27584a(r10, r6)     // Catch: java.lang.Throwable -> L40
        L7e:
            monitor-exit(r9)     // Catch: java.lang.Exception -> L13
            return
        L80:
            boolean r10 = com.vungle.ads.internal.util.AbstractC6364w.f42790a     // Catch: java.lang.Throwable -> L40
            java.lang.String r10 = "ConfigManager"
            java.lang.String r11 = "Config is not available."
            com.vungle.ads.internal.util.AbstractC6363v.m28588b(r10, r11)     // Catch: java.lang.Throwable -> L40
            monitor-exit(r9)     // Catch: java.lang.Exception -> L13
            return
        L8b:
            monitor-exit(r9)     // Catch: java.lang.Exception -> L13
            throw r10     // Catch: java.lang.Exception -> L13
        L8d:
            boolean r11 = com.vungle.ads.internal.util.AbstractC6364w.f42790a
            java.lang.String r11 = "Error while validating config: "
            java.lang.StringBuilder r11 = com.iab.omid.library.vungle.internal.AbstractC3251l.m17298a(r11)
            java.lang.String r10 = r10.getMessage()
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            java.lang.String r11 = "ConfigManager"
            com.vungle.ads.internal.util.AbstractC6363v.m28588b(r11, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.ConfigManager.m27612a(android.content.Context, com.vungle.ads.internal.model.j3, com.vungle.ads.internal.s0, com.vungle.ads.internal.m2):void");
    }

    /* renamed from: a */
    public static void m27585a(Map map) {
        ServiceLocator serviceLocator;
        serviceLocator = ServiceLocator.INSTANCE;
        if (serviceLocator == null) {
            return;
        }
        ((C5934d) ((InterfaceC5931a) serviceLocator.getService(InterfaceC5931a.class))).f41791a.execute(new RunnableC7593lD((C5890u) serviceLocator.getService(C5890u.class), map));
    }

    /* renamed from: a */
    public static Map m27580a(Context context, C6059j3 c6059j3, EnumC6255s0 enumC6255s0, C6003m2 c6003m2, ServiceLocator serviceLocator, FilePreferences filePreferences) {
        boolean z;
        Boolean bool;
        FilePreferences filePreferences2;
        C6020c3 c6020c3;
        C6128x2 c6128x2;
        Long l;
        C6020c3 c6020c32;
        C6128x2 c6128x22;
        Integer num;
        C6059j3 c6059j32;
        C6020c3 c6020c33;
        Map map;
        Collection values;
        C6038f3 c6038f3;
        Boolean bool2;
        C6038f3 c6038f32;
        Integer num2;
        f41602a = c6059j3;
        if (enumC6255s0 != EnumC6255s0.AD_RESPONSE) {
            f41603b = c6059j3 != null ? c6059j3.m27929f() : null;
        }
        f41604c = c6059j3 != null ? c6059j3.m27926c() : null;
        f41605d = c6059j3 != null ? c6059j3.m27928e() : null;
        VungleApiClient vungleApiClient = (VungleApiClient) serviceLocator.getService(VungleApiClient.class);
        InterfaceC5931a interfaceC5931a = (InterfaceC5931a) serviceLocator.getService(InterfaceC5931a.class);
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C5934d c5934d = (C5934d) interfaceC5931a;
        C5940j m27775e = c5934d.m27775e();
        C6059j3 c6059j33 = f41602a;
        boolean z2 = true;
        int intValue = (c6059j33 == null || (c6038f32 = c6059j33.f42051d) == null || (num2 = c6038f32.f41987a) == null) ? 1 : num2.intValue();
        C6059j3 c6059j34 = f41602a;
        analyticsClient.m27572a(vungleApiClient, m27775e, intValue, (c6059j34 == null || (c6038f3 = c6059j34.f42051d) == null || (bool2 = c6038f3.f41988b) == null) ? false : bool2.booleanValue());
        C5958b c5958b = C5958b.f41835a;
        C5940j m27775e2 = c5934d.m27775e();
        if (m27602n().length() > 0 && (c6059j32 = f41602a) != null && (c6020c33 = c6059j32.f42068u) != null && (map = c6020c33.f41962a) != null && (values = map.values()) != null && !values.isEmpty()) {
            Iterator it = values.iterator();
            while (it.hasNext()) {
                if (((C6014b3) it.next()) != null) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        C6059j3 c6059j35 = f41602a;
        int intValue2 = (c6059j35 == null || (c6020c32 = c6059j35.f42068u) == null || (c6128x22 = c6020c32.f41963b) == null || (num = c6128x22.f42229a) == null) ? 1 : num.intValue();
        C6059j3 c6059j36 = f41602a;
        c5958b.m27811a(vungleApiClient, m27775e2, z, intValue2, (c6059j36 == null || (c6020c3 = c6059j36.f42068u) == null || (c6128x2 = c6020c3.f41963b) == null || (l = c6128x2.f42230b) == null) ? 5L : l.longValue());
        if (enumC6255s0 != EnumC6255s0.INIT_CACHED && c6059j3 != null) {
            m27584a(c6059j3, filePreferences);
            String m27924a = c6059j3.m27924a();
            if (m27924a != null) {
                ConfigManager configManager = INSTANCE;
                configManager.getClass();
                AbstractC10379bz0.m10865q(context, "context");
                synchronized (configManager) {
                    f41606e = m27924a;
                }
                ServiceLocator m28405b = C6297u1.m28405b();
                if (m28405b != null && (filePreferences2 = (FilePreferences) m28405b.getService(FilePreferences.class)) != null) {
                    filePreferences2.m28187a("config_extension", m27924a).m28192b();
                }
            }
        }
        if (c6003m2 != null) {
            AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, c6003m2, (C6362u) null, 6);
        }
        PrivacyManager privacyManager = PrivacyManager.INSTANCE;
        C6059j3 c6059j37 = f41602a;
        if (c6059j37 != null && (bool = c6059j37.f42055h) != null) {
            z2 = bool.booleanValue();
        }
        privacyManager.getClass();
        PrivacyManager.m28284a(z2);
        Map m27929f = c6059j3 != null ? c6059j3.m27929f() : null;
        if (m27929f == null || m27929f.isEmpty() || AbstractC10379bz0.m10859k(m27929f, f41607f)) {
            return null;
        }
        f41607f = m27929f;
        return m27929f;
    }

    /* renamed from: a */
    public static final void m27586a(Map map, C5890u c5890u) {
        AbstractC10379bz0.m10865q(c5890u, "$capturedTdm");
        Set keySet = map.keySet();
        ArrayList arrayList = new ArrayList();
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            String m27671a = C5890u.m27671a((String) it.next());
            if (m27671a != null) {
                arrayList.add(m27671a);
            }
        }
        c5890u.m27679a(AbstractC8207tz.m34829y1(arrayList));
        c5890u.m27678a(map);
    }

    /* renamed from: a */
    public static final void m27583a(C5890u c5890u, Map map) {
        AbstractC10379bz0.m10865q(c5890u, "$capturedTdm");
        AbstractC10379bz0.m10865q(map, "$templates");
        c5890u.m27680b(map);
    }

    /* renamed from: a */
    public static long m27576a() {
        Long l;
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (l = c6059j3.f42063p) == null) {
            return -1L;
        }
        return l.longValue();
    }

    /* renamed from: a */
    public static String m27579a(String str) {
        C6020c3 m27927d;
        Map m27890a;
        C6014b3 c6014b3;
        AbstractC10379bz0.m10865q(str, "source");
        C6059j3 c6059j3 = f41602a;
        if (c6059j3 == null || (m27927d = c6059j3.m27927d()) == null || (m27890a = m27927d.m27890a()) == null || (c6014b3 = (C6014b3) m27890a.get(str)) == null) {
            return null;
        }
        return c6014b3.m27887a();
    }

    /* renamed from: a */
    public static String m27578a(FilePreferences filePreferences) {
        AbstractC10379bz0.m10865q(filePreferences, "filePreferences");
        return filePreferences.getString("config_app_id");
    }

    /* renamed from: a */
    public static void m27584a(C6059j3 c6059j3, FilePreferences filePreferences) {
        AbstractC10379bz0.m10865q(c6059j3, "config");
        AbstractC10379bz0.m10865q(filePreferences, "filePreferences");
        try {
            String str = f41609h;
            if (str != null) {
                filePreferences.m28187a("config_app_id", str);
                filePreferences.m28191b("config_update_time", System.currentTimeMillis());
                AbstractC13190tB0 abstractC13190tB0 = (AbstractC13190tB0) f41608g.getValue();
                filePreferences.m28187a("config_response", abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6059j3.class)), c6059j3));
                filePreferences.m28192b();
                return;
            }
            AbstractC10379bz0.m10851d0("applicationId");
            throw null;
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Exception: ");
            m17298a.append(e.getMessage());
            m17298a.append(" for updating cached config");
            AbstractC6363v.m28588b("ConfigManager", m17298a.toString());
        }
    }

    /* renamed from: a */
    public final void m27611a(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        synchronized (this) {
            f41604c = null;
            f41605d = null;
            f41602a = null;
            f41603b = null;
            f41606e = null;
            f41607f = null;
        }
        C5965i.f41849a.m27815a(context);
        C5958b.f41835a.m27810a();
    }

    /* renamed from: a */
    public static void m27581a(Context context, C6257s2 c6257s2) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c6257s2, "onComplete");
        try {
            C6168m m28085a = ((VungleApiClient) AbstractC13019s81.m34079V(OM0.f10861a, new C6274t0(context)).getValue()).m28085a();
            if (m28085a != null) {
                m28085a.m28129a(new C6296u0(context, c6257s2));
            }
        } catch (Throwable th) {
            if (th instanceof UnknownHostException ? true : th instanceof SecurityException) {
                StringBuilder m17298a = AbstractC3251l.m17298a("Config unknown: ");
                m17298a.append(th.getMessage());
                new NetworkUnreachable(m17298a.toString()).logErrorNoReturnValue$vungle_ads_release();
            } else {
                StringBuilder m17298a2 = AbstractC3251l.m17298a("Config: ");
                m17298a2.append(th.getMessage());
                new NetworkUnreachable(m17298a2.toString()).logErrorNoReturnValue$vungle_ads_release();
            }
            c6257s2.invoke(Boolean.FALSE);
        }
    }
}
