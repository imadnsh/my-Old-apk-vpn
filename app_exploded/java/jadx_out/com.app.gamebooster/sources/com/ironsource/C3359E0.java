package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.E0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3359E0 {

    /* renamed from: a */
    private final String f28321a;

    /* renamed from: b */
    private final List<NetworkSettings> f28322b;

    /* renamed from: c */
    private final C3387Fa f28323c;

    /* JADX WARN: Multi-variable type inference failed */
    public C3359E0(String str, List<? extends NetworkSettings> list, C3387Fa c3387Fa) {
        AbstractC10379bz0.m10865q(list, "providerList");
        AbstractC10379bz0.m10865q(c3387Fa, "publisherDataHolder");
        this.f28321a = str;
        this.f28322b = list;
        this.f28323c = c3387Fa;
    }

    /* renamed from: a */
    public final String m18172a() {
        return this.f28321a;
    }

    /* renamed from: b */
    public final List<NetworkSettings> m18173b() {
        return this.f28322b;
    }

    /* renamed from: c */
    public final C3387Fa m18174c() {
        return this.f28323c;
    }

    /* renamed from: d */
    public final List<NetworkSettings> m18175d() {
        return this.f28322b;
    }

    /* renamed from: e */
    public final C3387Fa m18176e() {
        return this.f28323c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3359E0)) {
            return false;
        }
        C3359E0 c3359e0 = (C3359E0) obj;
        return AbstractC10379bz0.m10859k(this.f28321a, c3359e0.f28321a) && AbstractC10379bz0.m10859k(this.f28322b, c3359e0.f28322b) && AbstractC10379bz0.m10859k(this.f28323c, c3359e0.f28323c);
    }

    /* renamed from: f */
    public final String m18177f() {
        return this.f28321a;
    }

    public int hashCode() {
        String str = this.f28321a;
        return this.f28323c.hashCode() + AbstractC13186t92.m34586d((str == null ? 0 : str.hashCode()) * 31, 31, this.f28322b);
    }

    public String toString() {
        return "AdUnitCommonData(userId=" + this.f28321a + ", providerList=" + this.f28322b + ", publisherDataHolder=" + this.f28323c + ")";
    }

    /* renamed from: a */
    public final C3359E0 m18171a(String str, List<? extends NetworkSettings> list, C3387Fa c3387Fa) {
        AbstractC10379bz0.m10865q(list, "providerList");
        AbstractC10379bz0.m10865q(c3387Fa, "publisherDataHolder");
        return new C3359E0(str, list, c3387Fa);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C3359E0 m18170a(C3359E0 c3359e0, String str, List list, C3387Fa c3387Fa, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c3359e0.f28321a;
        }
        if ((i & 2) != 0) {
            list = c3359e0.f28322b;
        }
        if ((i & 4) != 0) {
            c3387Fa = c3359e0.f28323c;
        }
        return c3359e0.m18171a(str, list, c3387Fa);
    }
}
