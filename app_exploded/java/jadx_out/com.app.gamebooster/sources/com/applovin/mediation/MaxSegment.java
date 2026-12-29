package com.applovin.mediation;

import com.applovin.impl.sdk.C2803p;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MaxSegment {

    /* renamed from: a */
    private final int f26447a;

    /* renamed from: b */
    private final List f26448b;

    public MaxSegment(int i, List<Integer> list) {
        this.f26447a = i;
        this.f26448b = list;
        m15882a(i);
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            m15882a(it.next().intValue());
        }
    }

    /* renamed from: a */
    private void m15882a(int i) {
        if (i >= 0) {
            return;
        }
        C2803p.m15046h("MaxSegment", "Please ensure that the segment value entered is a non-negative number in the range of [0, 2147483647]: " + i);
    }

    public int getKey() {
        return this.f26447a;
    }

    public List<Integer> getValues() {
        return this.f26448b;
    }

    public String toString() {
        return "MaxSegment{key=" + this.f26447a + ", values=" + this.f26448b + '}';
    }
}
