package p000;

/* renamed from: nH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C12223nH0 extends AbstractC13693wH0 {

    /* renamed from: a */
    public final String f53090a;

    public C12223nH0(String str) {
        AbstractC10379bz0.m10865q(str, "className");
        this.f53090a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C12223nH0) && AbstractC10379bz0.m10859k(this.f53090a, ((C12223nH0) obj).f53090a);
    }

    public final int hashCode() {
        return this.f53090a.hashCode();
    }

    public final String toString() {
        return GD0.m2531m(new StringBuilder("KClassValue("), this.f53090a, ')');
    }
}
