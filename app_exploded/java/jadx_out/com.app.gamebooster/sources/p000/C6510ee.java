package p000;

/* renamed from: ee */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6510ee implements InterfaceC6642ge {

    /* renamed from: a */
    public final long f44274a;

    /* renamed from: b */
    public final long f44275b;

    public C6510ee(long j, long j2) {
        this.f44274a = j;
        this.f44275b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6510ee)) {
            return false;
        }
        C6510ee c6510ee = (C6510ee) obj;
        return this.f44274a == c6510ee.f44274a && this.f44275b == c6510ee.f44275b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f44275b) + (Long.hashCode(this.f44274a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FrozenProcess(actualSleepMs=");
        sb.append(this.f44274a);
        sb.append(", expectedSleepMs=");
        return AbstractC8432xM.m35721g(sb, this.f44275b, ')');
    }
}
