package com.safedk.android.analytics.brandsafety;

import com.safedk.android.analytics.events.C5640a;
import com.safedk.android.analytics.events.MaxEvents;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.Iterator;

/* renamed from: com.safedk.android.analytics.brandsafety.q */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5630q {

    /* renamed from: a */
    public static final int f40534a = 50;

    /* renamed from: b */
    public static final int f40535b = 10;

    /* renamed from: c */
    public static final int f40536c = 30000;

    /* renamed from: d */
    private static final String f40537d = "MaxEventsManager";

    /* renamed from: e */
    private static final Object f40538e = new Object();

    /* renamed from: f */
    private static C5630q f40539f;

    /* renamed from: g */
    private MaxEvents f40540g = new MaxEvents(50);

    /* renamed from: h */
    private MaxEvents f40541h = new MaxEvents(5);

    private C5630q() {
    }

    /* renamed from: a */
    public static C5630q m26545a() {
        C5630q c5630q;
        synchronized (f40538e) {
            if (f40539f == null) {
                f40539f = new C5630q();
            }
            c5630q = f40539f;
        }
        return c5630q;
    }

    /* renamed from: a */
    public synchronized void m26548a(C5640a c5640a) {
        this.f40540g.add(c5640a);
    }

    /* renamed from: b */
    public void m26550b(C5640a c5640a) {
        Logger.m26788d(f40537d, "Adding MAX Will display event. #event is ", Integer.valueOf(this.f40541h.size()), ",  maxEvent=", c5640a.toString());
        this.f40541h.add(c5640a);
    }

    /* renamed from: b */
    public MaxEvents m26549b() {
        MaxEvents m26546d = m26546d();
        if (m26546d.size() >= 10) {
            return m26546d;
        }
        return m26547a(10);
    }

    /* renamed from: d */
    private synchronized MaxEvents m26546d() {
        MaxEvents maxEvents;
        long currentTimeMillis = System.currentTimeMillis();
        Logger.m26788d(f40537d, "");
        maxEvents = new MaxEvents(50);
        Iterator<C5640a> it = this.f40540g.iterator();
        while (it.hasNext()) {
            C5640a next = it.next();
            if (currentTimeMillis - (next.m26624c() * 1000) < DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS) {
                Logger.m26788d(f40537d, "getEventFromLastInterval Adding max event ts = ", Long.valueOf(currentTimeMillis), ", ", next.toString());
                maxEvents.add(next);
            }
        }
        return maxEvents;
    }

    /* renamed from: a */
    public synchronized MaxEvents m26547a(int i) {
        MaxEvents maxEvents;
        int size;
        maxEvents = new MaxEvents(i);
        if (this.f40540g.size() >= 10) {
            size = this.f40540g.size() - 10;
        } else {
            size = 0;
        }
        while (size < this.f40540g.size()) {
            Logger.m26788d(f40537d, "getLastXEvents adding max event index ", Integer.valueOf(size), " ", this.f40540g.get(size).toString());
            maxEvents.add(new C5640a(this.f40540g.get(size)));
            size++;
        }
        return maxEvents;
    }

    /* renamed from: c */
    public MaxEvents m26551c() {
        return this.f40541h;
    }
}
