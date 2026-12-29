package com.ironsource;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C13157t00;

/* renamed from: com.ironsource.b2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4909b2 {

    /* renamed from: a */
    private final Map<String, String> f34529a;

    /* JADX WARN: Multi-variable type inference failed */
    public C4909b2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final Map<String, String> m21175a() {
        return this.f34529a;
    }

    /* renamed from: b */
    public final Map<String, String> m21176b() {
        return this.f34529a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4909b2) && AbstractC10379bz0.m10859k(this.f34529a, ((C4909b2) obj).f34529a);
    }

    public int hashCode() {
        return this.f34529a.hashCode();
    }

    public String toString() {
        return "ApplicationExternalSettings(mediationTypes=" + this.f34529a + ")";
    }

    public C4909b2(Map<String, String> map) {
        AbstractC10379bz0.m10865q(map, "mediationTypes");
        this.f34529a = map;
    }

    /* renamed from: a */
    public final C4909b2 m21174a(Map<String, String> map) {
        AbstractC10379bz0.m10865q(map, "mediationTypes");
        return new C4909b2(map);
    }

    public /* synthetic */ C4909b2(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C13157t00.f57499a : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C4909b2 m21173a(C4909b2 c4909b2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = c4909b2.f34529a;
        }
        return c4909b2.m21174a(map);
    }
}
