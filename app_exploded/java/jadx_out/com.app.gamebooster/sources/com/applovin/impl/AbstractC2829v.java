package com.applovin.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: com.applovin.impl.v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC2829v {

    /* renamed from: a */
    private static boolean f26087a = true;

    /* renamed from: b */
    private static final Object f26088b = new Object();

    /* renamed from: c */
    private static final Collection f26089c = new HashSet();

    /* renamed from: d */
    private static boolean f26090d = false;

    /* renamed from: e */
    private static a f26091e = null;

    /* renamed from: com.applovin.impl.v$a */
    public static class a {

        /* renamed from: a */
        private boolean f26092a;

        /* renamed from: b */
        private String f26093b = "";

        /* renamed from: c */
        private EnumC8615a f26094c = EnumC8615a.NOT_SET;

        /* renamed from: com.applovin.impl.v$a$a, reason: collision with other inner class name */
        public enum EnumC8615a {
            NOT_SET("dnt_not_set"),
            ON("dnt_on"),
            OFF("dnt_off");


            /* renamed from: a */
            private final String f26099a;

            EnumC8615a(String str) {
                this.f26099a = str;
            }

            /* renamed from: b */
            public String m15392b() {
                return this.f26099a;
            }
        }

        /* renamed from: a */
        public boolean m15388a(Object obj) {
            return obj instanceof a;
        }

        /* renamed from: b */
        public EnumC8615a m15389b() {
            return this.f26094c;
        }

        /* renamed from: c */
        public boolean m15390c() {
            return this.f26092a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!aVar.m15388a(this) || m15390c() != aVar.m15390c()) {
                return false;
            }
            String m15384a = m15384a();
            String m15384a2 = aVar.m15384a();
            if (m15384a != null ? !m15384a.equals(m15384a2) : m15384a2 != null) {
                return false;
            }
            EnumC8615a m15389b = m15389b();
            EnumC8615a m15389b2 = aVar.m15389b();
            return m15389b != null ? m15389b.equals(m15389b2) : m15389b2 == null;
        }

        public int hashCode() {
            int i = m15390c() ? 79 : 97;
            String m15384a = m15384a();
            int hashCode = ((i + 59) * 59) + (m15384a == null ? 43 : m15384a.hashCode());
            EnumC8615a m15389b = m15389b();
            return (hashCode * 59) + (m15389b != null ? m15389b.hashCode() : 43);
        }

        public String toString() {
            return "AdvertisingInfoCollector.AdvertisingIdInformation(adTrackingLimited=" + m15390c() + ", advertisingId=" + m15384a() + ", dntCode=" + m15389b() + ")";
        }

        /* renamed from: a */
        public void m15387a(boolean z) {
            this.f26092a = z;
        }

        /* renamed from: a */
        public void m15386a(String str) {
            this.f26093b = str;
        }

        /* renamed from: a */
        public void m15385a(EnumC8615a enumC8615a) {
            this.f26094c = enumC8615a;
        }

        /* renamed from: a */
        public String m15384a() {
            return this.f26093b;
        }
    }

    /* renamed from: a */
    private static a m15380a(Context context) {
        a aVar;
        HashSet hashSet;
        AbstractC2817t7.m15165a();
        Object obj = f26088b;
        synchronized (obj) {
            try {
                if (f26090d) {
                    return f26091e;
                }
                Collection collection = f26089c;
                boolean isEmpty = collection.isEmpty();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                collection.add(countDownLatch);
                if (isEmpty) {
                    a m15383c = m15383c(context);
                    synchronized (obj) {
                        f26090d = true;
                        f26091e = m15383c;
                        hashSet = new HashSet(collection);
                        collection.clear();
                    }
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        ((CountDownLatch) it.next()).countDown();
                    }
                }
                try {
                    if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
                        C2803p.m15046h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }: collection timeout");
                    }
                } catch (InterruptedException e) {
                    C2803p.m15043c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", e);
                }
                synchronized (f26088b) {
                    aVar = f26091e;
                }
                return aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public static a m15382b(Context context) {
        return m15380a(context);
    }

    /* renamed from: c */
    private static a m15383c(Context context) {
        a collectGoogleAdvertisingInfo = collectGoogleAdvertisingInfo(context);
        if (collectGoogleAdvertisingInfo == null) {
            collectGoogleAdvertisingInfo = collectFireOSAdvertisingInfo(context);
        }
        return collectGoogleAdvertisingInfo == null ? new a() : collectGoogleAdvertisingInfo;
    }

    private static a collectFireOSAdvertisingInfo(Context context) {
        if (f26087a) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                a aVar = new a();
                aVar.m15386a(StringUtils.emptyIfNull(Settings.Secure.getString(contentResolver, "advertising_id")));
                boolean z = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") != 0;
                aVar.m15387a(z);
                aVar.m15385a(z ? a.EnumC8615a.ON : a.EnumC8615a.OFF);
                return aVar;
            } catch (Settings.SettingNotFoundException e) {
                C2803p.m15043c("DataCollector", "Unable to determine if Fire OS limited ad tracking is turned on", e);
            } catch (Throwable th) {
                C2803p.m15043c("DataCollector", "Unable to collect Fire OS IDFA", th);
            }
        }
        f26087a = false;
        return null;
    }

    private static a collectGoogleAdvertisingInfo(Context context) {
        AbstractC2817t7.m15165a();
        if (!m15381a()) {
            if (AppLovinSdkUtils.isFireOS(context)) {
                return null;
            }
            C2803p.m15046h("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }");
            return null;
        }
        try {
            a aVar = new a();
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            boolean isLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            aVar.m15387a(isLimitAdTrackingEnabled);
            aVar.m15385a(isLimitAdTrackingEnabled ? a.EnumC8615a.ON : a.EnumC8615a.OFF);
            aVar.m15386a(advertisingIdInfo.getId());
            return aVar;
        } catch (Throwable th) {
            if (AppLovinSdkUtils.isFireOS(context)) {
                return null;
            }
            C2803p.m15043c("DataCollector", "Could not collect Google Advertising ID - this will negatively impact your eCPMs! Please integrate the Google Play Services SDK into your application. More info can be found online at http://developer.android.com/google/play-services/setup.html. If you're sure you've integrated the SDK and are still seeing this message, you may need to add a ProGuard exception: -keep public class com.google.android.gms.** { public protected *; }", th);
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m15381a() {
        return AbstractC2817t7.m15187a("com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }
}
