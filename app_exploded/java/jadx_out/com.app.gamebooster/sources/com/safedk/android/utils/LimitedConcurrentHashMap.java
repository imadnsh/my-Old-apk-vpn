package com.safedk.android.utils;

import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class LimitedConcurrentHashMap<K, V> extends ConcurrentHashMap<K, V> {

    /* renamed from: a */
    public static final int f41104a = 15;

    /* renamed from: b */
    private static final String f41105b = "LimitedConcurrentHashMap";

    /* renamed from: c */
    private int f41106c;

    /* renamed from: d */
    private final ArrayDeque<K> f41107d;

    public LimitedConcurrentHashMap() {
        this(15);
    }

    public LimitedConcurrentHashMap(int maxSize) {
        this.f41106c = -1;
        this.f41107d = new ArrayDeque<>();
        if (maxSize > 0) {
            this.f41106c = maxSize;
        }
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized V put(K key, V value) {
        if (containsKey(key)) {
            this.f41107d.remove(key);
            this.f41107d.addLast(key);
            super.put(key, value);
            return value;
        }
        if (this.f41106c > 0 && this.f41107d.size() > 0 && size() == this.f41106c) {
            super.remove(this.f41107d.removeFirst());
        }
        this.f41107d.addLast(key);
        super.put(key, value);
        return value;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
    public synchronized V remove(Object obj) {
        this.f41107d.remove(obj);
        return (V) super.remove(obj);
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.Map, java.util.concurrent.ConcurrentMap
    public synchronized boolean remove(Object key, Object value) {
        this.f41107d.remove(key);
        return super.remove(key, value);
    }

    /* renamed from: a */
    public synchronized V m26782a() {
        return get(this.f41107d.getFirst());
    }

    /* renamed from: b */
    public int m26783b() {
        return this.f41106c;
    }

    @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap
    public String toString() {
        return "LimitedConcurrentHashMap size=" + size() + " map is: " + super.toString();
    }

    @Override // java.util.AbstractMap
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LimitedConcurrentHashMap<K, V> clone() {
        LimitedConcurrentHashMap<K, V> limitedConcurrentHashMap = new LimitedConcurrentHashMap<>(this.f41106c);
        limitedConcurrentHashMap.putAll(this);
        return limitedConcurrentHashMap;
    }
}
