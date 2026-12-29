package com.safedk.android.analytics.events;

import java.util.Comparator;

/* renamed from: com.safedk.android.analytics.events.b */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5641b implements Comparator<C5640a> {
    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(C5640a c5640a, C5640a c5640a2) {
        if (c5640a.m26624c() > c5640a2.m26624c()) {
            return 1;
        }
        if (c5640a.m26624c() < c5640a2.m26624c()) {
            return -1;
        }
        return 0;
    }
}
