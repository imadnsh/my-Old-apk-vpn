package p000;

import java.io.Serializable;

/* renamed from: iI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11411iI1 implements Serializable {

    /* renamed from: a */
    public final Throwable f47040a;

    public C11411iI1(Throwable th) {
        AbstractC10379bz0.m10865q(th, "exception");
        this.f47040a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11411iI1) {
            return AbstractC10379bz0.m10859k(this.f47040a, ((C11411iI1) obj).f47040a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47040a.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f47040a + ')';
    }
}
