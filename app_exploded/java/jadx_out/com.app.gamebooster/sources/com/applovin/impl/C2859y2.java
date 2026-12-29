package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.impl.y2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2859y2 implements Comparable {

    /* renamed from: a */
    private final String f26372a;

    /* renamed from: b */
    private final String f26373b;

    /* renamed from: c */
    private final boolean f26374c;

    /* renamed from: d */
    private final C2606i3 f26375d;

    public C2859y2(String str, String str2, boolean z, C2606i3 c2606i3) {
        this.f26372a = str;
        this.f26373b = str2;
        this.f26374c = z;
        this.f26375d = c2606i3;
    }

    /* renamed from: a */
    public String m15772a() {
        return this.f26373b;
    }

    /* renamed from: b */
    public List m15773b() {
        List m12595l = this.f26375d.m12595l();
        return (m12595l == null || m12595l.isEmpty()) ? Collections.singletonList(this.f26372a) : m12595l;
    }

    /* renamed from: c */
    public String m15774c() {
        return this.f26372a;
    }

    /* renamed from: d */
    public C2606i3 m15775d() {
        return this.f26375d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2859y2 c2859y2 = (C2859y2) obj;
            String str = this.f26372a;
            if (str == null ? c2859y2.f26372a != null : !str.equals(c2859y2.f26372a)) {
                return false;
            }
            String str2 = this.f26373b;
            if (str2 == null ? c2859y2.f26373b != null : !str2.equals(c2859y2.f26373b)) {
                return false;
            }
            if (this.f26374c == c2859y2.f26374c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f26372a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f26373b;
        return ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f26374c ? 1 : 0);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2859y2 c2859y2) {
        return this.f26373b.compareToIgnoreCase(c2859y2.f26373b);
    }
}
