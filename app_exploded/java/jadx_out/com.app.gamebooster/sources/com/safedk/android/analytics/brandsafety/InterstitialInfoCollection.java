package com.safedk.android.analytics.brandsafety;

import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class InterstitialInfoCollection extends ConcurrentHashMap<String, C5628o> {

    /* renamed from: a */
    private static final String f39010a = "InterstitialInfoCollection";

    /* renamed from: a */
    public List<C5628o> m25617a(String str) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<String> it = keySet().iterator();
            while (it.hasNext()) {
                C5628o c5628o = get(it.next());
                if (c5628o != null && !c5628o.f39154U && c5628o.m25735c() != null && c5628o.m25735c().equals(str)) {
                    arrayList.add(c5628o);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public C5628o m25616a(String str, boolean z) {
        Logger.m26788d(f39010a, "get by view address, viewAddress = ", str);
        if (str == null) {
            Logger.m26788d(f39010a, "get by view address, view is null, exiting");
            return null;
        }
        if (str.contains("@")) {
            str = str.substring(str.indexOf(64) + 1);
            Logger.m26788d(f39010a, "get by view address, viewAddress cut to ", str);
        }
        synchronized (this) {
            Iterator<String> it = keySet().iterator();
            while (it.hasNext()) {
                C5628o c5628o = get(it.next());
                if (c5628o != null) {
                    if (z && c5628o.f39154U) {
                        Logger.m26788d(f39010a, "get by view address - skipping ad that was already finished with event id - ", c5628o.m25761w());
                    } else {
                        Logger.m26788d(f39010a, "get by view address, searching by viewAddress ", str, ", view hierarchy : ", c5628o.m25762x(), " is ad finished? ", Boolean.valueOf(c5628o.f39154U));
                        if (c5628o.f39145K != null && c5628o.f39145K.equals(str)) {
                            Logger.m26788d(f39010a, "get by view address, found. viewAddress = ", str, " with event id: ", c5628o.m25761w());
                            return c5628o;
                        }
                        if (c5628o.m25762x() != null && c5628o.m25762x().contains(str)) {
                            Logger.m26788d(f39010a, "get by view address, found in views hierarchy . viewAddress = ", str, " with event id: ", c5628o.m25761w());
                            return c5628o;
                        }
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: b */
    public C5628o m25619b(String str) {
        Logger.m26788d(f39010a, "get by activity address, viewAddress = ", str);
        if (str == null) {
            Logger.m26788d(f39010a, "get by activity address, view is null, exiting");
            return null;
        }
        synchronized (this) {
            Iterator<String> it = keySet().iterator();
            while (it.hasNext()) {
                C5628o c5628o = get(it.next());
                if (c5628o != null && c5628o.f40510ad != null && c5628o.f40510ad.endsWith(str)) {
                    Logger.m26788d(f39010a, "get by activity address, found by ", c5628o.f40510ad);
                    return c5628o;
                }
            }
            return null;
        }
    }

    /* renamed from: c */
    public boolean m25622c(String str) {
        Logger.m26788d(f39010a, "contains activity address, viewAddress = ", str, ", keys = ", keySet());
        if (str == null) {
            Logger.m26788d(f39010a, "contains activity address, view is null, exiting");
            return false;
        }
        synchronized (this) {
            Iterator<String> it = keySet().iterator();
            while (it.hasNext()) {
                C5628o c5628o = get(it.next());
                if (c5628o != null && c5628o.f40510ad != null && c5628o.f40510ad.endsWith(str)) {
                    Logger.m26788d(f39010a, "contains activity address, found by ", c5628o.f40510ad);
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: d */
    public C5628o m25623d(String str) {
        if (str == null) {
            Logger.m26788d(f39010a, "get by eventId, eventId is null, exiting");
            return null;
        }
        if (!containsKey(str)) {
            return null;
        }
        Logger.m26788d(f39010a, "get by eventId, found by eventId ", str);
        return get(str);
    }

    /* renamed from: e */
    public C5628o m25624e(String str) {
        if (str == null) {
            Logger.m26788d(f39010a, "get by adId, adId is null, exiting");
            return null;
        }
        synchronized (this) {
            Iterator<String> it = keySet().iterator();
            while (it.hasNext()) {
                C5628o c5628o = get(it.next());
                if (c5628o != null && c5628o.m25748j() != null && c5628o.m25748j().m26313L().equals(str)) {
                    Logger.m26788d(f39010a, "get by adId, found by adid ", str);
                    return c5628o;
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public boolean m25618a() {
        boolean z = true;
        for (C5628o c5628o : values()) {
            if (!z || !c5628o.f40524ar) {
                z = false;
            } else {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: b */
    public String m25620b() {
        HashSet hashSet = new HashSet();
        synchronized (this) {
            Iterator<C5628o> it = values().iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().m25735c());
            }
        }
        return hashSet.toString();
    }

    /* renamed from: a */
    protected int m25615a(boolean z) {
        int i;
        if (!z) {
            return size();
        }
        synchronized (this) {
            i = 0;
            for (C5628o c5628o : values()) {
                if (c5628o != null && c5628o.f40523aq == null) {
                    i++;
                }
            }
        }
        return i;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public int size() {
        return super.size();
    }

    /* renamed from: c */
    public synchronized List<C5628o> m25621c() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C5628o c5628o : values()) {
            if (c5628o != null && c5628o.f40523aq == null) {
                arrayList.add(c5628o);
            }
        }
        return arrayList;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("InterstitialInfoCollection : ");
        synchronized (this) {
            for (C5628o c5628o : values()) {
                sb.append("[ ");
                if (c5628o != null) {
                    if (c5628o.f39167v != null) {
                        sb.append("maxSdk=");
                        sb.append(c5628o.f39167v);
                    }
                    if (c5628o.f39146L != null) {
                        sb.append(",eventId=");
                        sb.append(c5628o.f39146L);
                    }
                    if (c5628o.f40523aq != null && c5628o.f40523aq.get() != null) {
                        sb.append(",interstitialActivity=");
                        sb.append(c5628o.f40523aq.get().toString());
                    }
                    if (c5628o.f39145K != null) {
                        sb.append(",viewAddress=");
                        sb.append(c5628o.f39145K);
                    }
                    sb.append(",isAdFinished=");
                    sb.append(c5628o.f39154U);
                }
                sb.append(" ] ");
            }
        }
        return sb.toString();
    }
}
