package com.applovin.impl;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* renamed from: com.applovin.impl.t1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2811t1 {

    /* renamed from: b */
    private final String f25970b;

    /* renamed from: c */
    private final Map f25971c;

    /* renamed from: a */
    private final String f25969a = UUID.randomUUID().toString();

    /* renamed from: d */
    private final long f25972d = System.currentTimeMillis();

    public C2811t1(String str, Map map) {
        this.f25970b = str;
        this.f25971c = map;
    }

    /* renamed from: a */
    public long m15091a() {
        return this.f25972d;
    }

    /* renamed from: b */
    public String m15092b() {
        return this.f25969a;
    }

    /* renamed from: c */
    public String m15093c() {
        return this.f25970b;
    }

    /* renamed from: d */
    public Map m15094d() {
        return this.f25971c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2811t1 c2811t1 = (C2811t1) obj;
        if (this.f25972d == c2811t1.f25972d && Objects.equals(this.f25970b, c2811t1.f25970b) && Objects.equals(this.f25971c, c2811t1.f25971c)) {
            return Objects.equals(this.f25969a, c2811t1.f25969a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f25970b;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f25971c;
        int hashCode2 = (hashCode + (map != null ? map.hashCode() : 0)) * 31;
        long j = this.f25972d;
        int i = (hashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.f25969a;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Event{name='" + this.f25970b + "', id='" + this.f25969a + "', creationTimestampMillis=" + this.f25972d + ", parameters=" + this.f25971c + '}';
    }
}
