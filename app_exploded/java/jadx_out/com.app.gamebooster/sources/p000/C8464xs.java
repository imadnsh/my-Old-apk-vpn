package p000;

import java.util.Arrays;

/* renamed from: xs */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8464xs {

    /* renamed from: c */
    public static final C13497v42 f60699c = AbstractC13019s81.m34078U(new C8475y2(14));

    /* renamed from: a */
    public final int f60700a;

    /* renamed from: b */
    public final int f60701b;

    public C8464xs(int i, int i2) {
        this.f60700a = i;
        this.f60701b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C8464xs.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        C8464xs c8464xs = (C8464xs) obj;
        return this.f60700a == c8464xs.f60700a && this.f60701b == c8464xs.f60701b;
    }

    public final int hashCode() {
        return (this.f60700a * 31) + this.f60701b;
    }

    public final String toString() {
        return String.format(null, "%s-%s", Arrays.copyOf(new Object[]{TA1.m6946d(this.f60700a), TA1.m6946d(this.f60701b)}, 2));
    }
}
