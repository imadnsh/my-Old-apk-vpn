package com.vungle.ads.internal.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.tasks.Task;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.model.C6076n0;
import com.vungle.ads.internal.network.C6179x;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.C10502cl2;
import p000.C11574jI1;
import p000.E12;
import p000.InterfaceC0082BE;
import p000.OM0;
import p000.RunnableC11336hr2;

/* renamed from: com.vungle.ads.internal.platform.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6199c implements InterfaceC6202f {

    /* renamed from: a */
    public final Context f42370a;

    /* renamed from: b */
    public final C5940j f42371b;

    /* renamed from: c */
    public final PowerManager f42372c;

    /* renamed from: d */
    public final AudioManager f42373d;

    /* renamed from: e */
    public Long f42374e;

    /* renamed from: f */
    public String f42375f;

    /* renamed from: g */
    public Integer f42376g;

    /* renamed from: h */
    public C6076n0 f42377h;

    /* renamed from: i */
    public String f42378i;

    public C6199c(Context context, C5940j c5940j, PowerManager powerManager, AudioManager audioManager) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c5940j, "uaExecutor");
        AbstractC10379bz0.m10865q(powerManager, "powerManager");
        AbstractC10379bz0.m10865q(audioManager, "audioManager");
        this.f42370a = context;
        this.f42371b = c5940j;
        this.f42372c = powerManager;
        this.f42373d = audioManager;
        m28214p();
    }

    /* renamed from: a */
    public final void m28199a(C6179x c6179x) {
        AbstractC10379bz0.m10865q(c6179x, "consumer");
        this.f42371b.execute(new RunnableC11336hr2(18, this, c6179x));
    }

    /* renamed from: b */
    public final String m28200b() {
        return this.f42375f;
    }

    /* renamed from: c */
    public final Integer m28201c() {
        return this.f42376g;
    }

    /* renamed from: d */
    public final long m28202d() {
        return Build.TIME;
    }

    /* renamed from: e */
    public final String m28203e() {
        return AbstractC6197a.m28195a(this.f42370a);
    }

    /* renamed from: f */
    public final String m28204f() {
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of;
        String str = this.f42378i;
        if (str != null) {
            return str;
        }
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                PackageManager packageManager = this.f42370a.getPackageManager();
                of = PackageManager.PackageInfoFlags.of(0L);
                packageInfo = packageManager.getPackageInfo("com.android.vending", of);
            } else {
                packageInfo = this.f42370a.getPackageManager().getPackageInfo("com.android.vending", 0);
            }
            String str2 = packageInfo.versionName;
            this.f42378i = str2;
            return str2;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public final long m28205g() {
        return System.currentTimeMillis() - SystemClock.elapsedRealtime();
    }

    /* renamed from: h */
    public final long m28206h() {
        Object m34972o;
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                PackageManager packageManager = this.f42370a.getPackageManager();
                of = PackageManager.PackageInfoFlags.of(0L);
                packageInfo = packageManager.getPackageInfo("android", of);
            } else {
                packageInfo = this.f42370a.getPackageManager().getPackageInfo("android", 0);
            }
            m34972o = Long.valueOf(packageInfo.firstInstallTime);
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            if (m31478a instanceof PackageManager.NameNotFoundException) {
                boolean z = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Error getting OS installation time: ");
                m17298a.append(((PackageManager.NameNotFoundException) m31478a).getLocalizedMessage());
                AbstractC6363v.m28588b("AndroidPlatform", m17298a.toString());
            }
            m34972o = -1L;
        }
        return ((Number) m34972o).longValue();
    }

    /* renamed from: i */
    public final long m28207i() {
        Lazy m34079V = AbstractC13019s81.m34079V(OM0.f10861a, new C6198b(this.f42370a));
        Long l = this.f42374e;
        if (l != null) {
            return l.longValue();
        }
        long m28186a = ((FilePreferences) m34079V.getValue()).m28186a("sit", 0L);
        if (m28186a == 0) {
            m28186a = System.currentTimeMillis();
            ((FilePreferences) m34079V.getValue()).m28191b("sit", m28186a).m28192b();
        }
        this.f42374e = Long.valueOf(m28186a);
        return m28186a;
    }

    /* renamed from: j */
    public final String m28208j() {
        return System.getProperty("http.agent");
    }

    /* renamed from: k */
    public final float m28209k() {
        try {
            float streamVolume = this.f42373d.getStreamVolume(3) / this.f42373d.getStreamMaxVolume(3);
            if (!Float.isNaN(streamVolume)) {
                if (!Float.isInfinite(streamVolume) && streamVolume >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    if (streamVolume > 1.0f) {
                        return 1.0f;
                    }
                    return streamVolume;
                }
            }
        } catch (Exception unused) {
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: l */
    public final boolean m28210l() {
        return this.f42372c.isPowerSaveMode();
    }

    /* renamed from: m */
    public final boolean m28211m() {
        try {
            return AbstractC10379bz0.m10859k(Environment.getExternalStorageState(), "mounted");
        } catch (Exception e) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28585a("AndroidPlatform", "Acquiring external storage state failed", e);
            return false;
        }
    }

    /* renamed from: n */
    public final boolean m28212n() {
        try {
            if (this.f42373d.getRingerMode() != 0) {
                if (this.f42373d.getRingerMode() != 1) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: o */
    public final boolean m28213o() {
        try {
            return this.f42373d.getStreamVolume(3) > 0;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: p */
    public final void m28214p() {
        String str = this.f42375f;
        if (str == null || str.length() == 0) {
            try {
                AppSetIdClient client = AppSet.getClient(this.f42370a);
                AbstractC10379bz0.m10864p(client, "getClient(context)");
                Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
                AbstractC10379bz0.m10864p(appSetIdInfo, "client.appSetIdInfo");
                appSetIdInfo.addOnSuccessListener(new C10502cl2(this, 4));
            } catch (Exception e) {
                boolean z = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Error getting AppSetID: ");
                m17298a.append(e.getLocalizedMessage());
                AbstractC6363v.m28588b("AndroidPlatform", m17298a.toString());
            } catch (NoClassDefFoundError e2) {
                boolean z2 = AbstractC6364w.f42790a;
                StringBuilder m17298a2 = AbstractC3251l.m17298a("Required libs to get AppSetID Not available: ");
                m17298a2.append(e2.getLocalizedMessage());
                AbstractC6363v.m28588b("AndroidPlatform", m17298a2.toString());
            }
        }
    }

    /* renamed from: a */
    public static final void m28196a(C6199c c6199c, InterfaceC0082BE interfaceC0082BE) {
        AbstractC10379bz0.m10865q(c6199c, "this$0");
        AbstractC10379bz0.m10865q(interfaceC0082BE, "$consumer");
        AbstractC6203g.m28224a(c6199c.f42370a, interfaceC0082BE);
    }

    /* renamed from: a */
    public final C6076n0 m28198a() {
        C6076n0 c6076n0;
        String m27975a;
        C6076n0 c6076n02 = this.f42377h;
        if (c6076n02 != null && (m27975a = c6076n02.m27975a()) != null && m27975a.length() != 0) {
            return c6076n02;
        }
        boolean z = true;
        if (E12.m1726m0(Build.MANUFACTURER, "Amazon", true)) {
            c6076n0 = new C6076n0();
            try {
                ContentResolver contentResolver = this.f42370a.getContentResolver();
                if (Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 1) {
                    z = false;
                }
                c6076n0.f42103b = z;
                c6076n0.f42102a = Settings.Secure.getString(contentResolver, "advertising_id");
            } catch (Settings.SettingNotFoundException e) {
                boolean z2 = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("AndroidPlatform", "Error getting Amazon advertising info: Setting not found.", e);
            } catch (Exception e2) {
                boolean z3 = AbstractC6364w.f42790a;
                AbstractC6363v.m28585a("AndroidPlatform", "Error getting Amazon advertising info", e2);
            }
        } else {
            C6076n0 c6076n03 = new C6076n0();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f42370a);
                AbstractC10379bz0.m10864p(advertisingIdInfo, "getAdvertisingIdInfo(context)");
                c6076n03.m27976a(advertisingIdInfo.getId());
                c6076n03.m27977a(advertisingIdInfo.isLimitAdTrackingEnabled());
            } catch (GooglePlayServicesNotAvailableException e3) {
                boolean z4 = AbstractC6364w.f42790a;
                StringBuilder m17298a = AbstractC3251l.m17298a("Play services Not available: ");
                m17298a.append(e3.getLocalizedMessage());
                AbstractC6363v.m28588b("AndroidPlatform", m17298a.toString());
            } catch (Exception e4) {
                boolean z5 = AbstractC6364w.f42790a;
                StringBuilder m17298a2 = AbstractC3251l.m17298a("Error getting Google advertising info: ");
                m17298a2.append(e4.getLocalizedMessage());
                AbstractC6363v.m28588b("AndroidPlatform", m17298a2.toString());
            } catch (NoClassDefFoundError e5) {
                boolean z6 = AbstractC6364w.f42790a;
                StringBuilder m17298a3 = AbstractC3251l.m17298a("Play services Not available: ");
                m17298a3.append(e5.getLocalizedMessage());
                AbstractC6363v.m28588b("AndroidPlatform", m17298a3.toString());
                c6076n03.m27976a(Settings.Secure.getString(this.f42370a.getContentResolver(), "advertising_id"));
            }
            c6076n0 = c6076n03;
        }
        this.f42377h = c6076n0;
        return c6076n0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C6199c(android.content.Context r4, com.vungle.ads.internal.executor.C5940j r5) {
        /*
            r3 = this;
            java.lang.String r0 = "power"
            java.lang.Object r0 = r4.getSystemService(r0)
            java.lang.String r1 = "null cannot be cast to non-null type android.os.PowerManager"
            p000.AbstractC10379bz0.m10863o(r0, r1)
            android.os.PowerManager r0 = (android.os.PowerManager) r0
            java.lang.String r1 = "audio"
            java.lang.Object r1 = r4.getSystemService(r1)
            java.lang.String r2 = "null cannot be cast to non-null type android.media.AudioManager"
            p000.AbstractC10379bz0.m10863o(r1, r2)
            android.media.AudioManager r1 = (android.media.AudioManager) r1
            r3.<init>(r4, r5, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.platform.C6199c.<init>(android.content.Context, com.vungle.ads.internal.executor.j):void");
    }

    /* renamed from: a */
    public static final void m28197a(C6199c c6199c, AppSetIdInfo appSetIdInfo) {
        AbstractC10379bz0.m10865q(c6199c, "this$0");
        if (appSetIdInfo != null) {
            c6199c.f42375f = appSetIdInfo.getId();
            c6199c.f42376g = Integer.valueOf(appSetIdInfo.getScope());
        }
    }
}
