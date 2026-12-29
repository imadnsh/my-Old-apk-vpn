package p000;

/* renamed from: SA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1212SA {

    /* renamed from: a */
    public final Object f13721a;

    /* renamed from: b */
    public final InterfaceC6526eu f13722b;

    /* renamed from: c */
    public final InterfaceC9040He0 f13723c;

    /* renamed from: d */
    public final Object f13724d;

    /* renamed from: e */
    public final Throwable f13725e;

    public C1212SA(Object obj, InterfaceC6526eu interfaceC6526eu, InterfaceC9040He0 interfaceC9040He0, Object obj2, Throwable th) {
        this.f13721a = obj;
        this.f13722b = interfaceC6526eu;
        this.f13723c = interfaceC9040He0;
        this.f13724d = obj2;
        this.f13725e = th;
    }

    /* renamed from: a */
    public static C1212SA m6669a(C1212SA c1212sa, InterfaceC6526eu interfaceC6526eu, Throwable th, int i) {
        Object obj = c1212sa.f13721a;
        if ((i & 2) != 0) {
            interfaceC6526eu = c1212sa.f13722b;
        }
        InterfaceC6526eu interfaceC6526eu2 = interfaceC6526eu;
        InterfaceC9040He0 interfaceC9040He0 = c1212sa.f13723c;
        Object obj2 = c1212sa.f13724d;
        if ((i & 16) != 0) {
            th = c1212sa.f13725e;
        }
        c1212sa.getClass();
        return new C1212SA(obj, interfaceC6526eu2, interfaceC9040He0, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1212SA)) {
            return false;
        }
        C1212SA c1212sa = (C1212SA) obj;
        return AbstractC10379bz0.m10859k(this.f13721a, c1212sa.f13721a) && AbstractC10379bz0.m10859k(this.f13722b, c1212sa.f13722b) && AbstractC10379bz0.m10859k(this.f13723c, c1212sa.f13723c) && AbstractC10379bz0.m10859k(this.f13724d, c1212sa.f13724d) && AbstractC10379bz0.m10859k(this.f13725e, c1212sa.f13725e);
    }

    public final int hashCode() {
        Object obj = this.f13721a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC6526eu interfaceC6526eu = this.f13722b;
        int hashCode2 = (hashCode + (interfaceC6526eu == null ? 0 : interfaceC6526eu.hashCode())) * 31;
        InterfaceC9040He0 interfaceC9040He0 = this.f13723c;
        int hashCode3 = (hashCode2 + (interfaceC9040He0 == null ? 0 : interfaceC9040He0.hashCode())) * 31;
        Object obj2 = this.f13724d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f13725e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f13721a + ", cancelHandler=" + this.f13722b + ", onCancellation=" + this.f13723c + ", idempotentResume=" + this.f13724d + ", cancelCause=" + this.f13725e + ')';
    }

    public /* synthetic */ C1212SA(Object obj, InterfaceC6526eu interfaceC6526eu, InterfaceC9040He0 interfaceC9040He0, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : interfaceC6526eu, (i & 4) != 0 ? null : interfaceC9040He0, (Object) null, (i & 16) != 0 ? null : th);
    }
}
