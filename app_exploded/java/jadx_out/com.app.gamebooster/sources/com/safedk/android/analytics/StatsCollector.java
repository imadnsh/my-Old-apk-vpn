package com.safedk.android.analytics;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.C5634u;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.analytics.events.RedirectEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.internal.C5649b;
import com.safedk.android.internal.C5651d;
import com.safedk.android.internal.InterfaceC5648a;
import com.safedk.android.utils.C5672n;
import com.safedk.android.utils.LinkedHashSetWithItemLimit;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.PersistentConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class StatsCollector implements InterfaceC5648a {

    /* renamed from: a */
    public static volatile int f38643a = 0;

    /* renamed from: c */
    private static final String f38644c = "StatsCollector";

    /* renamed from: d */
    private static final String f38645d = "SafeDKEvents.";

    /* renamed from: e */
    private static StatsCollector f38646e;

    /* renamed from: n */
    private static boolean f38647n;

    /* renamed from: p */
    private static boolean f38648p = false;

    /* renamed from: q */
    private static boolean f38649q = false;

    /* renamed from: r */
    private static final Object f38650r = new Object();

    /* renamed from: i */
    private SharedPreferences f38655i;

    /* renamed from: j */
    private volatile AtomicBoolean f38656j;

    /* renamed from: l */
    private StatsReporter f38658l;

    /* renamed from: o */
    private String f38660o;

    /* renamed from: f */
    private PersistentConcurrentHashMap<String, StatsEvent> f38652f = new PersistentConcurrentHashMap<>();

    /* renamed from: g */
    private final LinkedHashSetWithItemLimit<String> f38653g = new LinkedHashSetWithItemLimit<>(10);

    /* renamed from: h */
    private Map<String, C5634u> f38654h = new HashMap();

    /* renamed from: b */
    public AtomicLong f38651b = new AtomicLong(0);

    /* renamed from: k */
    private AtomicBoolean f38657k = new AtomicBoolean(false);

    /* renamed from: m */
    private final ExecutorService f38659m = Executors.newSingleThreadExecutor();

    public enum EventType {
        Network,
        Launch,
        Thread,
        Location,
        CaughtException,
        UserDataAccess,
        ActiveUser,
        BrandSafety,
        AdIntelligenceFill,
        ANR,
        UserSession,
        crash,
        redirect
    }

    /* renamed from: a */
    public static boolean m25201a() {
        return f38648p;
    }

    /* renamed from: a */
    public static void m25200a(boolean z) {
        f38648p = z;
    }

    /* renamed from: b */
    public static boolean m25205b() {
        return f38649q;
    }

    /* renamed from: b */
    public static void m25204b(boolean z) {
        synchronized (f38650r) {
            Logger.m26788d(f38644c, "setActiveMode to ", Boolean.valueOf(z));
            f38647n = z;
            f38646e = null;
        }
    }

    /* renamed from: c */
    public static StatsCollector m25206c() {
        StatsCollector statsCollector;
        if (!f38648p && !SafeDK.m25080b()) {
            Logger.m26788d(f38644c, "Reporter thread has not been initialized yet");
            return null;
        }
        synchronized (f38650r) {
            if (f38646e == null) {
                f38646e = new StatsCollector(C5651d.f40912a, C5649b.getInstance().isInBackground(), 5000, null, C5672n.m26951a(SafeDK.getInstance().m25140m()));
            }
            statsCollector = f38646e;
        }
        return statsCollector;
    }

    private StatsCollector(int interval, boolean isBackground, int maximumEventsSize, StatsReporter statsReporter, String processName) {
        this.f38660o = null;
        this.f38660o = f38645d + processName;
        Logger.m26788d(f38644c, "Initializing Stats collector");
        m25197a(interval, isBackground, statsReporter);
        if (f38647n) {
            C5649b.getInstance().registerBackgroundForegroundListener(this);
        }
    }

    /* renamed from: d */
    public void m25219d() {
        this.f38659m.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.1
            @Override // java.lang.Runnable
            public void run() {
                PersistentConcurrentHashMap persistentConcurrentHashMap;
                HashSet<StatsEvent> hashSet;
                String str;
                try {
                    Logger.m26788d(StatsCollector.f38644c, "Attempting to load Stats events from storage.");
                    try {
                        persistentConcurrentHashMap = new PersistentConcurrentHashMap(StatsCollector.this.f38660o);
                    } catch (Throwable th) {
                        Logger.m26788d(StatsCollector.f38644c, "Error loading events from storage file ", StatsCollector.this.f38660o, " : ", th.getMessage());
                        persistentConcurrentHashMap = new PersistentConcurrentHashMap();
                    }
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    if (StatsCollector.this.f38652f != null && StatsCollector.this.f38652f.size() > 0) {
                        synchronized (StatsCollector.f38650r) {
                            concurrentHashMap.putAll(StatsCollector.this.f38652f);
                        }
                        Logger.m26788d(StatsCollector.f38644c, "Stats repository contains ", Integer.valueOf(concurrentHashMap.size()), " items. they will be added to the stored ones.");
                    } else {
                        Logger.m26788d(StatsCollector.f38644c, "Stats repository does not contain previously accumulated events.");
                    }
                    for (V v : persistentConcurrentHashMap.values()) {
                        if (v instanceof BrandSafetyEvent) {
                            BrandSafetyEvent brandSafetyEvent = (BrandSafetyEvent) v;
                            if (brandSafetyEvent.m26608g() != null && !brandSafetyEvent.m26608g().toLowerCase().endsWith("imp")) {
                                Log.d(StatsCollector.f38644c, "brandSafetyEvent revenue event field check, field nullified,  original value = " + brandSafetyEvent.m26608g());
                                brandSafetyEvent.m26603a((String) null);
                            }
                        }
                    }
                    synchronized (StatsCollector.f38650r) {
                        StatsCollector.this.f38652f = persistentConcurrentHashMap;
                        hashSet = new HashSet(StatsCollector.this.f38652f.values());
                    }
                    Logger.m26788d(StatsCollector.f38644c, Integer.valueOf(StatsCollector.this.f38652f.size()), " events loaded from storage");
                    for (StatsEvent statsEvent : hashSet) {
                        if (statsEvent.mo26604b() != null) {
                            str = statsEvent.mo26604b();
                        } else {
                            str = null;
                        }
                        Logger.m26788d(StatsCollector.f38644c, "Setting event maturity, next_session, first_session (", Boolean.valueOf(SafeDK.getInstance().m25133e()), ") for stored event. key ", str);
                        statsEvent.m26633b(true);
                        statsEvent.m26635c(true);
                        statsEvent.m26631a(SafeDK.getInstance().m25133e());
                        if (!TextUtils.isEmpty(StatsCollector.this.f38652f.m26806b())) {
                            Logger.m26788d(StatsCollector.f38644c, "sdk_null_check sc added value", StatsCollector.this.f38652f.m26806b());
                        }
                    }
                    if (concurrentHashMap.size() > 0) {
                        for (StatsEvent statsEvent2 : concurrentHashMap.values()) {
                            Logger.m26788d(StatsCollector.f38644c, "adding previously accumulated event to the stats repository : ", statsEvent2.toString());
                            StatsCollector.this.m25218b(statsEvent2);
                        }
                    }
                    Logger.m26788d(StatsCollector.f38644c, "Completed Loading events from storage. ", Integer.valueOf(StatsCollector.this.f38652f.size()), " items loaded");
                    boolean unused = StatsCollector.f38649q = true;
                    if (StatsCollector.this.f38652f.size() > 0) {
                        Logger.m26788d(StatsCollector.f38644c, Integer.valueOf(StatsCollector.this.f38652f.size()), " event(s) will be reported");
                        StatsCollector.this.m25209d(true);
                    }
                    SafeDK.getInstance().m25139k();
                } catch (Throwable th2) {
                    Logger.m26788d(StatsCollector.f38644c, "Error loading events from storage : ", th2.getMessage(), th2);
                }
            }
        });
    }

    /* renamed from: e */
    public PersistentConcurrentHashMap<String, StatsEvent> m25220e() {
        return this.f38652f;
    }

    /* renamed from: a */
    public ConcurrentHashMap<String, StatsEvent> m25212a(EventType eventType) {
        Set<String> keySet;
        ConcurrentHashMap<String, StatsEvent> concurrentHashMap = new ConcurrentHashMap<>();
        synchronized (f38650r) {
            keySet = this.f38652f.keySet();
        }
        for (String str : keySet) {
            StatsEvent statsEvent = this.f38652f.get(str);
            if (statsEvent != null && statsEvent.mo26601a().equals(eventType)) {
                Logger.m26788d(f38644c, "Get events by type adding event with key ", str);
                concurrentHashMap.put(statsEvent.mo26604b(), statsEvent);
            }
        }
        return concurrentHashMap;
    }

    /* renamed from: f */
    public Map<String, C5634u> m25221f() {
        return this.f38654h;
    }

    /* renamed from: a */
    public boolean m25217a(String str, String str2) {
        if (this.f38654h != null && this.f38654h.containsKey(str) && this.f38654h.get(str).m26559c().equals(str2)) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private void m25198a(Context context, String str) {
        this.f38655i = context.getSharedPreferences(str, 0);
        this.f38655i.edit().clear().commit();
        Logger.m26788d(f38644c, "Old StatsRepository data cleared");
    }

    /* renamed from: a */
    public void m25213a(int i, boolean z, int i2, StatsReporter statsReporter) {
        m25197a(i, z, statsReporter);
        this.f38657k.set(true);
    }

    /* renamed from: a */
    private void m25197a(int i, boolean z, StatsReporter statsReporter) {
        f38643a = i;
        this.f38651b.set(C5672n.m26980b(System.currentTimeMillis()));
        this.f38656j = new AtomicBoolean(z);
        this.f38658l = statsReporter;
    }

    /* renamed from: a */
    public void m25214a(StatsEvent statsEvent) {
        m25203b(Collections.singletonList(statsEvent));
    }

    /* renamed from: a */
    public void m25216a(List<StatsEvent> list) {
        m25203b(list);
    }

    /* renamed from: b */
    private void m25203b(final List<StatsEvent> list) {
        if (f38647n) {
            this.f38659m.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Logger.printFullVerboseLog(StatsCollector.f38644c, "received stats safety event ", list, ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                        if (!StatsCollector.this.f38656j.get()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                StatsCollector.this.m25218b((StatsEvent) it.next());
                            }
                            StatsCollector.this.m25209d(false);
                            return;
                        }
                        for (StatsEvent statsEvent : list) {
                            if (statsEvent.mo26618a_() && !statsEvent.m26637k().equals(SafeDK.f38535a)) {
                                StatsCollector.this.m25218b(statsEvent);
                                StatsCollector.this.m25209d(true);
                            } else {
                                Logger.m26788d(StatsCollector.f38644c, "Saving bundle to disk : ", statsEvent.toString());
                                StatsCollector.this.m25218b(statsEvent);
                            }
                        }
                    } catch (Throwable th) {
                        Logger.m26790e(StatsCollector.f38644c, "Error adding event: ", th.getMessage(), th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        }
    }

    /* renamed from: b */
    void m25218b(StatsEvent statsEvent) {
        String mo26604b = statsEvent.mo26604b();
        m25211k();
        if (mo26604b != null) {
            if (this.f38652f.containsKey(mo26604b)) {
                StatsEvent statsEvent2 = this.f38652f.get(mo26604b);
                if (statsEvent2 != null) {
                    statsEvent2.m26632b(statsEvent);
                    synchronized (f38650r) {
                        this.f38652f.put(mo26604b, statsEvent2);
                    }
                    Logger.m26788d(f38644c, "Event ", mo26604b, " found. Aggregating. event = ", statsEvent2.mo26606d().toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                    return;
                }
                return;
            }
            if (!this.f38653g.contains(mo26604b)) {
                synchronized (f38650r) {
                    this.f38652f.put(mo26604b, statsEvent);
                }
                Logger.m26788d(f38644c, "Event ", mo26604b, " found. Adding. event = ", statsEvent.mo26606d().toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                return;
            }
            Logger.m26788d(f38644c, "Event ", mo26604b, " found. Already reported. event = ", statsEvent.mo26606d().toString(), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
            return;
        }
        Logger.m26788d(f38644c, "Event key is null, cannot add to events repository.");
    }

    /* renamed from: a */
    public void m25215a(String str) {
        StatsEvent remove;
        m25211k();
        if (str != null) {
            synchronized (f38650r) {
                remove = this.f38652f.remove(str);
            }
            if (remove != null) {
                Logger.m26788d(f38644c, "Event successfully removed from events repository, key=", str);
                return;
            } else {
                Logger.m26788d(f38644c, "Event to remove wasn't found in events repository, key=", str);
                return;
            }
        }
        Logger.m26788d(f38644c, "Event key is null, cannot remove from events repository.");
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: g */
    public void mo25222g() {
        if (f38647n) {
            Logger.m26788d(f38644c, "onBackground started");
            this.f38656j.set(true);
            this.f38659m.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.3
                @Override // java.lang.Runnable
                public void run() {
                    StatsCollector.this.m25209d(true);
                }
            });
        }
    }

    @Override // com.safedk.android.internal.InterfaceC5648a
    /* renamed from: h */
    public void mo25223h() {
        if (f38647n) {
            Logger.m26788d(f38644c, "onForeground started");
            this.f38656j.set(false);
            this.f38659m.execute(new Runnable() { // from class: com.safedk.android.analytics.StatsCollector.4
                @Override // java.lang.Runnable
                public void run() {
                    StatsCollector.this.m25209d(true);
                }
            });
        }
    }

    /* renamed from: i */
    public boolean m25224i() {
        return C5649b.getInstance().getForegroundActivity() == null || this.f38656j.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m25209d(boolean z) {
        try {
            synchronized (f38650r) {
                if (this.f38652f != null && this.f38652f.size() != 0) {
                    HashSet<StatsEvent> hashSet = new HashSet(this.f38652f.values());
                    Logger.m26788d(f38644c, "sendEvents started, persistImmatureEvents=", Boolean.valueOf(z), ", isOnUiThread = ", Boolean.valueOf(C5672n.m26997c()));
                    HashSet hashSet2 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        StatsEvent statsEvent = (StatsEvent) it.next();
                        Logger.printFullVerboseLog(f38644c, "sendEvents, key=", statsEvent.mo26604b(), ", mature=", Boolean.valueOf(statsEvent.mo26618a_()), ", event details ", statsEvent.toString());
                        if (!statsEvent.mo26618a_()) {
                            hashSet2.add(statsEvent);
                            it.remove();
                        }
                    }
                    if (hashSet.size() > 0) {
                        Logger.m26788d(f38644c, "sendEvents ", hashSet);
                    }
                    m25211k();
                    boolean isInBackground = C5649b.getInstance().isInBackground();
                    boolean m25224i = m25224i();
                    Logger.m26788d(f38644c, "foregroundActivity is null? ", Boolean.valueOf(isInBackground), ", is background? ", Boolean.valueOf(this.f38656j.get()));
                    ArrayList<Bundle> m25227a = this.f38658l.m25227a(hashSet);
                    if (m25227a.size() > 0 && !m25224i) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<Bundle> it2 = m25227a.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next().getString("event_id"));
                        }
                        Logger.m26788d(f38644c, "sendEvents sending the following events (", Integer.valueOf(m25227a.size()), ") : ", arrayList);
                        this.f38658l.m25228a(m25227a);
                        Iterator<Bundle> it3 = m25227a.iterator();
                        while (it3.hasNext()) {
                            Bundle next = it3.next();
                            if (SafeDK.getInstance().m25089A() != null && SafeDK.getInstance().m25089A().m25336i() != null) {
                                Logger.m26788d(f38644c, "eventIds removed ", next.getString("event_id"), " found banner eventId = ", Boolean.valueOf(SafeDK.getInstance().m25089A().m25336i().remove(next.getString("event_id"))));
                            }
                            if (next.containsKey(StatsEvent.f40761z) && next.getString(StatsEvent.f40761z).equals("impression")) {
                                Logger.m26788d(f38644c, "sendEvents removing brand safety event  ", next.getString("impression_id"));
                                synchronized (f38650r) {
                                    this.f38652f.remove(next.getString("impression_id"));
                                }
                            } else if (next.containsKey(StatsEvent.f40761z) && next.getString(StatsEvent.f40761z).equals(RedirectEvent.f40724b)) {
                                Logger.m26788d(f38644c, "sendEvents removing redirect event for key  ", RedirectEvent.m26615b(next), ", exists ? ", Boolean.valueOf(this.f38652f.containsKey(RedirectEvent.m26615b(next))));
                                synchronized (f38650r) {
                                    this.f38652f.remove(RedirectEvent.m26615b(next));
                                }
                            } else {
                                Logger.m26788d(f38644c, "sendEvents Cannot remove event from stats repository ", next.toString());
                            }
                        }
                        if (SafeDK.getInstance().m25089A() != null) {
                            Logger.m26788d(f38644c, "eventIds remaining : ", SafeDK.getInstance().m25089A().m25336i());
                        }
                    } else if (m25224i) {
                        Logger.m26788d(f38644c, "sendEvents will not report because the app is in the background");
                    }
                    if (z) {
                        Logger.m26788d(f38644c, "sendEvents persisting immature events");
                        if (hashSet2.size() > 0) {
                            Logger.m26788d(f38644c, Integer.valueOf(hashSet2.size()), " sendEvents events to save");
                            Iterator it4 = hashSet2.iterator();
                            while (it4.hasNext()) {
                                m25218b((StatsEvent) it4.next());
                            }
                            return;
                        }
                        return;
                    }
                    if (this.f38652f != null && hashSet != null && this.f38652f.size() > 0 && hashSet.size() > 0) {
                        Logger.m26788d(f38644c, "Before removing stats. repository size = ", Integer.valueOf(this.f38652f.size()), ", events (", Integer.valueOf(hashSet.size()), ") :", hashSet.toString());
                        for (StatsEvent statsEvent2 : hashSet) {
                            Logger.m26788d(f38644c, "event key is ", statsEvent2.mo26604b());
                            synchronized (f38650r) {
                                this.f38652f.remove(statsEvent2.mo26604b(), statsEvent2);
                            }
                            this.f38653g.add(statsEvent2.mo26604b());
                        }
                        Logger.m26788d(f38644c, "After removing stats events (", Integer.valueOf(this.f38652f.size()), ") :", this.f38652f);
                        return;
                    }
                    return;
                }
                Logger.m26788d(f38644c, "sendEvents no events to report, skipping");
            }
        } catch (Exception e) {
            Logger.m26788d(f38644c, "error sending event: ", e.getMessage(), e);
            new CrashReporter().caughtException(e);
        }
    }

    /* renamed from: k */
    private void m25211k() {
        if (this.f38658l == null) {
            Logger.m26788d(f38644c, "statsReporter is null, initializing");
            StatsReporter.m25225a();
            this.f38658l = StatsReporter.m25226b();
        }
    }
}
