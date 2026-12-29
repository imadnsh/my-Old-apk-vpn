package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;

/* renamed from: com.ironsource.dh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4962dh {

    /* renamed from: a */
    private final List<AbstractC3286A> f34900a;

    /* JADX WARN: Multi-variable type inference failed */
    public C4962dh(List<? extends AbstractC3286A> list) {
        AbstractC10379bz0.m10865q(list, C5142d.f36193k);
        this.f34900a = list;
    }

    /* renamed from: a */
    public final List<AbstractC3286A> m21550a() {
        return this.f34900a;
    }

    /* renamed from: b */
    public final List<AbstractC3286A> m21551b() {
        return this.f34900a;
    }

    /* renamed from: c */
    public final int m21552c() {
        return this.f34900a.size();
    }

    /* renamed from: d */
    public final String m21553d() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC3286A abstractC3286A : this.f34900a) {
            arrayList.add(m21548a(abstractC3286A.m17548h(), abstractC3286A.m17557r()));
        }
        return AbstractC8207tz.m34802X0(arrayList, ",", null, null, null, 62);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4962dh) && AbstractC10379bz0.m10859k(this.f34900a, ((C4962dh) obj).f34900a);
    }

    public int hashCode() {
        return this.f34900a.hashCode();
    }

    public String toString() {
        return "WaterfallInstances(instances=" + this.f34900a + ")";
    }

    /* renamed from: a */
    public final C4962dh m21549a(List<? extends AbstractC3286A> list) {
        AbstractC10379bz0.m10865q(list, C5142d.f36193k);
        return new C4962dh(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ C4962dh m21547a(C4962dh c4962dh, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = c4962dh.f34900a;
        }
        return c4962dh.m21549a(list);
    }

    /* renamed from: a */
    private final String m21548a(C3415H2 c3415h2, int i) {
        return String.format("%s%s", Arrays.copyOf(new Object[]{Integer.valueOf(i), c3415h2.m18508c()}, 2));
    }
}
