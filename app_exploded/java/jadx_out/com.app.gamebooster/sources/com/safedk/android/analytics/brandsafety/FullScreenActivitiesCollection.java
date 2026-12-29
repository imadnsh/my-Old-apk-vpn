package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.support.annotation.NonNull;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class FullScreenActivitiesCollection extends ConcurrentHashMap<String, WeakReference<Activity>> {

    /* renamed from: b */
    private static final String f38958b = "FullScreenActivitiesCollection";

    /* renamed from: a */
    Set<WeakReference<Activity>> f38959a = Collections.synchronizedSet(new LinkedHashSet());

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized WeakReference<Activity> put(@NonNull String str, @NonNull WeakReference<Activity> weakReference) {
        WeakReference<Activity> weakReference2;
        Logger.m26788d(f38958b, "put activity = ", weakReference.get(), " activities : ", keySet());
        weakReference2 = (WeakReference) super.put(str, weakReference);
        if (weakReference2 != null) {
            this.f38959a.remove(weakReference2);
        }
        this.f38959a.add(weakReference);
        return weakReference2;
    }

    /* renamed from: a */
    public synchronized Activity m25521a(String str) {
        Logger.m26788d(f38958b, "get by activity address, viewAddress = ", str);
        if (str == null) {
            Logger.m26788d(f38958b, "get by activity address, view is null, exiting");
            return null;
        }
        Iterator<String> it = keySet().iterator();
        while (it.hasNext()) {
            WeakReference<Activity> weakReference = get(it.next());
            Logger.m26788d(f38958b, "get by activity address, activity address :  ", weakReference);
            if (weakReference != null && weakReference.get() != null && weakReference.get().toString().endsWith(str)) {
                Logger.m26788d(f38958b, "get by activity address, found by ", str);
                return weakReference.get();
            }
        }
        return null;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap
    public synchronized String toString() {
        StringBuilder sb;
        sb = new StringBuilder();
        for (String str : keySet()) {
            WeakReference weakReference = (WeakReference) get(str);
            sb.append(str);
            sb.append(" - ");
            sb.append((weakReference == null || weakReference.get() == null) ? "NA" : "alive");
        }
        return sb.toString();
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized WeakReference<Activity> remove(@NonNull Object obj) {
        Logger.m26788d(f38958b, "remove key = ", obj, " activities : ", keySet());
        this.f38959a.remove(get(obj));
        return (WeakReference) super.remove(obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized boolean remove(Object key, Object value) {
        Logger.m26788d(f38958b, "remove activity = ", value, " activities : ", keySet());
        this.f38959a.remove(value);
        return super.remove(key, value);
    }

    /* renamed from: b */
    public synchronized WeakReference<Activity> m25525b(String str) {
        Logger.m26788d(f38958b, "get activity ref by sdk , viewAddress = ", str);
        if (str == null) {
            Logger.m26788d(f38958b, "get activity ref by sdk, sdk package is null, exiting");
            return null;
        }
        m25520b();
        for (WeakReference<Activity> weakReference : this.f38959a) {
            if (weakReference != null && weakReference.get() != null && SdksMapping.getSdkPackageByClass(weakReference.get().getClass().getName()).equals(str)) {
                Logger.m26788d(f38958b, "get activity ref by sdk, activity found :  ", weakReference.get().toString(), ", activity class name = ", weakReference.get().getClass().getName());
                return weakReference;
            }
        }
        return null;
    }

    /* renamed from: b */
    private synchronized void m25520b() {
        Iterator<Map.Entry<String, WeakReference<Activity>>> it = entrySet().iterator();
        while (it.hasNext()) {
            WeakReference<Activity> value = it.next().getValue();
            if (value == null || value.get() == null) {
                this.f38959a.remove(value);
                it.remove();
            }
        }
    }

    /* renamed from: a */
    synchronized String m25522a() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append("{ items: ");
        sb.append(keySet());
        sb.append(", by order: [");
        Iterator<WeakReference<Activity>> it = this.f38959a.iterator();
        while (it.hasNext()) {
            sb.append(it.next().get());
            sb.append(", ");
        }
        sb.append("] }");
        return sb.toString();
    }
}
