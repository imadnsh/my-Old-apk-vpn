package com.safedk.android.utils;

import android.content.SharedPreferences;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.safedk.android.analytics.brandsafety.RedirectData;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.analytics.events.base.StatsEvent;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.security.InvalidParameterException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class PersistentConcurrentHashMap<K, V> extends ConcurrentHashMap<K, V> {

    /* renamed from: a */
    private static final String f41122a = "SafeDKCache";

    /* renamed from: b */
    private static final String f41123b = "PersistentConcurrentHashMap";

    /* renamed from: c */
    private static final List<PersistentConcurrentHashMap<?, ?>> f41124c = new ArrayList();
    private static final long serialVersionUID = 7611795083821185660L;

    /* renamed from: d */
    private volatile String f41125d;

    /* renamed from: g */
    private volatile LinkedHashSet<K> f41128g;

    /* renamed from: e */
    private volatile String f41126e = "";

    /* renamed from: f */
    private volatile int f41127f = -1;

    /* renamed from: h */
    private volatile AtomicBoolean f41129h = new AtomicBoolean(false);

    /* renamed from: a */
    public static void m26799a() {
        ArrayList<PersistentConcurrentHashMap> arrayList;
        long currentTimeMillis = System.currentTimeMillis();
        Logger.m26788d(f41123b, "save all maps...");
        synchronized (f41124c) {
            arrayList = new ArrayList(f41124c);
        }
        for (PersistentConcurrentHashMap persistentConcurrentHashMap : arrayList) {
            if (persistentConcurrentHashMap.f41129h.get()) {
                Logger.m26788d(f41123b, "save all maps, map key=", persistentConcurrentHashMap.f41125d, ", size before filtering=", Integer.valueOf(persistentConcurrentHashMap.size()));
                C5663e.m26853a(persistentConcurrentHashMap, persistentConcurrentHashMap.f41125d);
                Logger.m26788d(f41123b, "save all maps, map key=", persistentConcurrentHashMap.f41125d, ", size after filtering=", Integer.valueOf(persistentConcurrentHashMap.size()));
                persistentConcurrentHashMap.m26803f();
            }
        }
        Logger.m26788d(f41123b, "save all maps done in ", Long.valueOf(System.currentTimeMillis() - currentTimeMillis), " ms");
    }

    /* renamed from: a */
    public void m26805a(String str) {
        this.f41126e += C5626m.f40461ad + str;
        Logger.m26788d(f41123b, "sdk_null_check added value ", str);
    }

    /* renamed from: b */
    public String m26806b() {
        return this.f41126e;
    }

    public PersistentConcurrentHashMap(String sharePrefsKey) {
        m26800a(sharePrefsKey, -1);
    }

    public PersistentConcurrentHashMap(String sharePrefsKey, int capacityLimit) {
        m26800a(sharePrefsKey, capacityLimit);
    }

    /* renamed from: a */
    private synchronized void m26800a(String str, int i) {
        if (str != null) {
            try {
                if (!str.isEmpty()) {
                    synchronized (f41124c) {
                        f41124c.add(this);
                    }
                    this.f41125d = str;
                    this.f41127f = i;
                    if (i > -1) {
                        this.f41128g = new LinkedHashSet<>(i, 1.0f);
                        Logger.m26788d(f41123b, "PersistentConcurrentHashMap filename = ", m26802e(), ", capacity limit = ", Integer.valueOf(i));
                    }
                    Logger.m26788d(f41123b, "PersistentConcurrentHashMap instance created, filename = ", m26802e());
                    m26804g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        throw new InvalidParameterException("argument sharePrefsKey cannot be empty");
    }

    public PersistentConcurrentHashMap() {
    }

    /* renamed from: c */
    public synchronized K m26807c() {
        if (this.f41128g != null) {
            Iterator<K> it = this.f41128g.iterator();
            if (it.hasNext()) {
                return it.next();
            }
        }
        return null;
    }

    private PersistentConcurrentHashMap(int initialCapacity) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    private PersistentConcurrentHashMap(Map m) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    private PersistentConcurrentHashMap(int initialCapacity, float loadFactor) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    private PersistentConcurrentHashMap(int initialCapacity, float loadFactor, int concurrencyLevel) throws InvalidObjectException {
        throw new InvalidObjectException("This constructor is intentionally inaccessible");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized void putAll(Map map) {
        Logger.m26794v(f41123b, "putAll started");
        for (K k : map.keySet()) {
            put(k, map.get(k));
            if (this.f41128g != null) {
                this.f41128g.add(k);
            }
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized V put(K key, V value) {
        if (keySet().contains(key)) {
            super.remove(key);
            if (this.f41128g != null) {
                this.f41128g.remove(key);
            }
            Logger.m26788d(f41123b, "put filename = ", m26802e(), ", removed existing key ", key);
        }
        super.put(key, value);
        m26801d();
        if (this.f41128g != null) {
            this.f41128g.add(key);
        }
        Logger.m26788d(f41123b, "put filename = ", m26802e(), ", added key ", key);
        this.f41129h.set(true);
        return value;
    }

    /* renamed from: d */
    private synchronized void m26801d() {
        if (this.f41127f > -1 && size() > this.f41127f) {
            K m26807c = m26807c();
            if (m26807c != null) {
                remove(m26807c);
                Logger.m26788d(f41123b, "remove oldest entry if necessary, filename = ", m26802e(), ", removed key ", m26807c);
            } else {
                Logger.m26788d(f41123b, "remove oldest entry if necessary, filename = ", m26802e(), ", first item is null");
            }
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized boolean remove(Object key, Object value) {
        if (key == null) {
            return false;
        }
        boolean remove = super.remove(key, value);
        if (this.f41128g != null) {
            this.f41128g.remove(key);
        }
        if (remove) {
            Logger.m26788d(f41123b, "remove filename = ", m26802e(), ", removed key ", key);
            this.f41129h.set(true);
        }
        return remove;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        V v = (V) super.remove(obj);
        if (this.f41128g != null) {
            this.f41128g.remove(obj);
        }
        if (v != null) {
            Logger.m26794v(f41123b, "remove filename=", m26802e(), ", removed key ", obj);
            this.f41129h.set(true);
        }
        return v;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized boolean replace(K key, V oldValue, V newValue) {
        boolean replace;
        replace = super.replace(key, oldValue, newValue);
        if (replace) {
            Logger.m26788d(f41123b, "replace filename = ", m26802e(), ", replace key ", key.toString());
            this.f41129h.set(true);
        }
        return replace;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized V replace(K k, V v) {
        V v2;
        v2 = (V) super.replace(k, v);
        if (v2 != null) {
            Logger.m26788d(f41123b, "replace filename = ", m26802e(), ", replace key ", k.toString());
            this.f41129h.set(true);
        }
        return v2;
    }

    /* renamed from: e */
    private String m26802e() {
        return "SafeDKCache_" + this.f41125d;
    }

    /* renamed from: f */
    private void m26803f() {
        try {
            SharedPreferences sharedPreferences = SafeDK.getInstance().m25140m().getSharedPreferences(m26802e(), 0);
            if (sharedPreferences != null) {
                if (this.f41129h.get()) {
                    String m26876a = C5667i.m26876a(this);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (sharedPreferences.contains(this.f41125d)) {
                        edit.remove(this.f41125d).apply();
                    }
                    edit.putString(this.f41125d, m26876a);
                    edit.apply();
                    Object[] objArr = new Object[6];
                    objArr[0] = "Map saved, key=";
                    objArr[1] = m26802e();
                    objArr[2] = ", size=";
                    objArr[3] = Integer.valueOf(size());
                    objArr[4] = ", content length=";
                    objArr[5] = m26876a != null ? Integer.valueOf(m26876a.length()) : "null";
                    Logger.m26794v(f41123b, objArr);
                    this.f41129h.set(false);
                    return;
                }
                return;
            }
            Logger.m26788d(f41123b, "saveMap cannot get share prefs object");
        } catch (Exception e) {
            Logger.m26788d(f41123b, "Exception while saving map data", e);
        }
    }

    /* renamed from: g */
    private void m26804g() {
        Logger.m26788d(f41123b, "loadMap started, map key=", m26802e());
        try {
            SharedPreferences sharedPreferences = SafeDK.getInstance().m25140m().getSharedPreferences(m26802e(), 0);
            new ConcurrentHashMap();
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString(this.f41125d, null);
                if (string != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C5667i.m26875a(string);
                    Logger.m26788d(f41123b, "loadMap (", m26802e(), ") content length = ", Integer.valueOf(string.length()), ", concurrentHashMap size = ", Integer.valueOf(concurrentHashMap.size()));
                    for (Map.Entry<K, V> entry : concurrentHashMap.entrySet()) {
                        if (entry.getValue() instanceof CreativeInfo) {
                            CreativeInfo creativeInfo = (CreativeInfo) entry.getValue();
                            if (creativeInfo.m26347ab() != null && creativeInfo.m26347ab().before(new Timestamp(currentTimeMillis))) {
                                Logger.m26788d(f41123b, "loadMap (", m26802e(), ") remove expired item: ", creativeInfo.m26346aa());
                            } else {
                                creativeInfo.m26340a(C5626m.f40467c, new C5626m.a[0]);
                                creativeInfo.m26349ad();
                                put(entry.getKey(), entry.getValue());
                                if (this.f41128g != null) {
                                    this.f41128g.add(entry.getKey());
                                }
                            }
                        } else if (entry.getValue() instanceof List) {
                            List list = (List) entry.getValue();
                            if (!list.isEmpty() && (list.get(0) instanceof CreativeInfo)) {
                                CreativeInfo creativeInfo2 = (CreativeInfo) list.get(0);
                                if (creativeInfo2.m26347ab() != null && creativeInfo2.m26347ab().before(new Timestamp(currentTimeMillis))) {
                                    Logger.m26788d(f41123b, "loadMap (", m26802e(), ") remove expired item: ", creativeInfo2.m26346aa(), ", prefetch time: ", Long.valueOf(creativeInfo2.m26352ag()), ", expiration time: ", creativeInfo2.m26347ab());
                                } else {
                                    creativeInfo2.m26340a(C5626m.f40467c, new C5626m.a[0]);
                                    creativeInfo2.m26349ad();
                                    put(entry.getKey(), entry.getValue());
                                    if (this.f41128g != null) {
                                        this.f41128g.add(entry.getKey());
                                    }
                                }
                            }
                        } else if (entry.getValue() instanceof Boolean) {
                            put(entry.getKey(), entry.getValue());
                            if (this.f41128g != null) {
                                this.f41128g.add(entry.getKey());
                            }
                        } else if (entry.getValue() instanceof StatsEvent) {
                            put(entry.getKey(), entry.getValue());
                            if (this.f41128g != null) {
                                this.f41128g.add(entry.getKey());
                            }
                        } else if (entry.getValue() instanceof RedirectData) {
                            Logger.m26788d(f41123b, "loadMap item key: ", entry.getKey(), ", value: ", entry.getValue());
                            put(entry.getKey(), entry.getValue());
                            if (this.f41128g != null) {
                                this.f41128g.add(entry.getKey());
                            }
                        }
                    }
                } else {
                    Logger.m26788d(f41123b, "loadMap map is empty");
                }
                Logger.m26788d(f41123b, "loadMap loaded map ", m26802e(), " : ", Integer.valueOf(size()), " items");
                m26803f();
            }
        } catch (InvalidClassException e) {
            Logger.m26788d(f41123b, "loadMap Exception loading Map from file : ", m26802e(), e);
            this.f41129h.set(true);
        } catch (IllegalArgumentException e2) {
            Logger.m26788d(f41123b, "loadMap Data mismatch exception loading Map from file : ", m26802e(), e2);
            this.f41129h.set(true);
        } catch (Throwable th) {
            Logger.m26790e(f41123b, "loadMap Error loading Map from file : ", m26802e(), th);
            this.f41129h.set(true);
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized void clear() {
        super.clear();
        this.f41129h.set(true);
    }
}
