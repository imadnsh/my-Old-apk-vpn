package com.applovin.impl;

import java.util.Map;

/* renamed from: com.applovin.impl.t4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2814t4 {

    /* renamed from: a */
    private final String f25995a;

    /* renamed from: b */
    private Map f25996b;

    private C2814t4(String str, Map map) {
        this.f25995a = str;
        this.f25996b = map;
    }

    /* renamed from: a */
    public static C2814t4 m15131a(String str) {
        return m15132a(str, null);
    }

    /* renamed from: b */
    public String m15134b() {
        return this.f25995a;
    }

    public String toString() {
        return "PendingReward{result='" + this.f25995a + "'params='" + this.f25996b + "'}";
    }

    /* renamed from: a */
    public static C2814t4 m15132a(String str, Map map) {
        return new C2814t4(str, map);
    }

    /* renamed from: a */
    public Map m15133a() {
        return this.f25996b;
    }
}
