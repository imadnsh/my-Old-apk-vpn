package p000;

/* renamed from: ak1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10172ak1 implements InterfaceC1387Uw {

    /* renamed from: a */
    public final Class f20306a;

    public C10172ak1(Class cls) {
        AbstractC10379bz0.m10865q(cls, "jClass");
        this.f20306a = cls;
    }

    @Override // p000.InterfaceC1387Uw
    /* renamed from: a */
    public final Class mo6978a() {
        return this.f20306a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10172ak1) {
            return AbstractC10379bz0.m10859k(this.f20306a, ((C10172ak1) obj).f20306a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20306a.hashCode();
    }

    public final String toString() {
        return this.f20306a + " (Kotlin reflection is not available)";
    }
}
