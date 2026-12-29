package com.google.android.gms.common.data;

import java.util.ArrayList;
import java.util.Iterator;
import p000.C12481os0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FreezableUtils {
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> arrayList) {
        C12481os0 c12481os0 = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            c12481os0.add(arrayList.get(i).freeze());
        }
        return c12481os0;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> iterable) {
        C12481os0 c12481os0 = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            c12481os0.add(it.next().freeze());
        }
        return c12481os0;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] eArr) {
        C12481os0 c12481os0 = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e : eArr) {
            c12481os0.add(e.freeze());
        }
        return c12481os0;
    }
}
