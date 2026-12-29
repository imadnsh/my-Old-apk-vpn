package com.ironsource.mediationsdk;

import com.ironsource.C3559P2;
import com.ironsource.C4978ee;
import com.ironsource.C5345t8;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.mediationsdk.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C5168l {

    /* renamed from: f */
    private static final C5168l f36433f = new C5168l();

    /* renamed from: a */
    private final Map<String, Long> f36434a = new HashMap();

    /* renamed from: b */
    private final Map<String, Boolean> f36435b = new HashMap();

    /* renamed from: c */
    private int f36436c;

    /* renamed from: d */
    private int f36437d;

    /* renamed from: e */
    private int f36438e;

    /* renamed from: com.ironsource.mediationsdk.l$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSource.EnumC5137a f36439a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f36440b;

        /* renamed from: c */
        final /* synthetic */ String f36441c;

        public a(IronSource.EnumC5137a enumC5137a, IronSourceError ironSourceError, String str) {
            this.f36439a = enumC5137a;
            this.f36440b = ironSourceError;
            this.f36441c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            IronLog.INTERNAL.verbose("onAdLoadFailed - invokeCallback after delaying");
            C5168l.this.m22817a(this.f36439a, this.f36440b);
            C5168l.this.f36435b.put(this.f36441c, Boolean.FALSE);
        }
    }

    private C5168l() {
    }

    /* renamed from: a */
    public static synchronized C5168l m22815a() {
        C5168l c5168l;
        synchronized (C5168l.class) {
            c5168l = f36433f;
        }
        return c5168l;
    }

    /* renamed from: b */
    public synchronized void m22820b(IronSource.EnumC5137a enumC5137a, IronSourceError ironSourceError) {
        if (m22821b(enumC5137a)) {
            return;
        }
        String enumC5137a2 = enumC5137a.toString();
        if (!this.f36434a.containsKey(enumC5137a2)) {
            m22817a(enumC5137a, ironSourceError);
            return;
        }
        long m22814a = m22814a(enumC5137a) * 1000;
        long currentTimeMillis = System.currentTimeMillis() - this.f36434a.get(enumC5137a2).longValue();
        if (currentTimeMillis > m22814a) {
            m22817a(enumC5137a, ironSourceError);
            return;
        }
        this.f36435b.put(enumC5137a2, Boolean.TRUE);
        long j = m22814a - currentTimeMillis;
        IronLog.INTERNAL.verbose("delaying callback by " + j);
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(enumC5137a, ironSourceError, enumC5137a2), j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m22817a(IronSource.EnumC5137a enumC5137a, IronSourceError ironSourceError) {
        this.f36434a.put(enumC5137a.toString(), Long.valueOf(System.currentTimeMillis()));
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            C4978ee.m21604a().m21636a(ironSourceError);
            return;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            C5345t8.m24245a().m24272a(ironSourceError);
            return;
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            C3559P2.m19272a().m19296a(ironSourceError);
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
    }

    /* renamed from: a */
    public void m22819a(IronSource.EnumC5137a enumC5137a, int i) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            this.f36437d = i;
            return;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            this.f36436c = i;
            return;
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            this.f36438e = i;
            return;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
    }

    /* renamed from: b */
    public synchronized boolean m22821b(IronSource.EnumC5137a enumC5137a) {
        if (!this.f36435b.containsKey(enumC5137a.toString())) {
            return false;
        }
        return this.f36435b.get(enumC5137a.toString()).booleanValue();
    }

    /* renamed from: a */
    private int m22814a(IronSource.EnumC5137a enumC5137a) {
        if (enumC5137a == IronSource.EnumC5137a.REWARDED_VIDEO) {
            return this.f36437d;
        }
        if (enumC5137a == IronSource.EnumC5137a.INTERSTITIAL) {
            return this.f36436c;
        }
        if (enumC5137a == IronSource.EnumC5137a.BANNER) {
            return this.f36438e;
        }
        IronLog.INTERNAL.warning("ad unit not supported - " + enumC5137a);
        return 0;
    }
}
