package com.safedk.android.utils;

import android.support.annotation.NonNull;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class SimpleConcurrentHashSet<T> extends ConcurrentHashMap<T, Boolean> {

    /* renamed from: a */
    private static final Boolean f41130a = Boolean.TRUE;

    /* renamed from: a */
    public boolean m26810a(T t) {
        return put(t, f41130a) == null;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean remove(@NonNull Object obj) {
        return Boolean.valueOf(remove(obj, f41130a));
    }

    @Override // java.util.concurrent.ConcurrentHashMap
    public boolean contains(@NonNull Object key) {
        return super.containsKey(key);
    }

    /* renamed from: a */
    public Iterator<T> m26809a() {
        return keySet().iterator();
    }

    /* renamed from: b */
    public static <T> SimpleConcurrentHashSet<T> m26808b() {
        return new SimpleConcurrentHashSet<>();
    }

    /* renamed from: a */
    public boolean m26811a(Collection<? extends T> collection) {
        Iterator<? extends T> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (m26810a((SimpleConcurrentHashSet<T>) it.next())) {
                z = true;
            }
        }
        return z;
    }
}
