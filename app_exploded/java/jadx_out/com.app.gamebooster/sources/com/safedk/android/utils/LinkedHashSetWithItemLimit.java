package com.safedk.android.utils;

import java.util.LinkedHashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class LinkedHashSetWithItemLimit<T> extends LinkedHashSet<T> {

    /* renamed from: a */
    private static final String f41108a = "LinkedHashSetWithItemLimit";

    /* renamed from: b */
    private long f41109b;

    public LinkedHashSetWithItemLimit(long maxSize) {
        this.f41109b = maxSize;
        Logger.m26788d(f41108a, "LinkedHashSetWithItemLimit created. maxSize = ", Long.valueOf(maxSize));
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public synchronized boolean add(T item) {
        if (size() >= this.f41109b) {
            m26785a();
        }
        return super.add(item);
    }

    /* renamed from: a */
    private void m26785a() {
        if (size() > 0) {
            remove(iterator().next());
        }
    }
}
