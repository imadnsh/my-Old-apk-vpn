package kotlin;

import com.vungle.ads.internal.protos.Sdk;
import java.io.Serializable;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, m32050d2 = {"Lkotlin/Pair;", "A", "B", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "kotlin-stdlib"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class Pair<A, B> implements Serializable {

    /* renamed from: a */
    public final Object f51157a;

    /* renamed from: b */
    public final Object f51158b;

    public Pair(Object obj, Object obj2) {
        this.f51157a = obj;
        this.f51158b = obj2;
    }

    /* renamed from: a */
    public static Pair m32056a(Pair pair, String str) {
        Object obj = pair.f51158b;
        pair.getClass();
        return new Pair(str, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return AbstractC10379bz0.m10859k(this.f51157a, pair.f51157a) && AbstractC10379bz0.m10859k(this.f51158b, pair.f51158b);
    }

    public final int hashCode() {
        Object obj = this.f51157a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f51158b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f51157a + ", " + this.f51158b + ')';
    }
}
