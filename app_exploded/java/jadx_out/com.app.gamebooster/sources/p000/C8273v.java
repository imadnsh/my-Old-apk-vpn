package p000;

/* renamed from: v */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8273v extends AbstractC14237zg1 {

    /* renamed from: a */
    public static final C8273v f58774a = new C8273v();

    @Override // p000.AbstractC14237zg1
    /* renamed from: a */
    public final Object mo331a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // p000.AbstractC14237zg1
    /* renamed from: b */
    public final boolean mo332b() {
        return false;
    }

    @Override // p000.AbstractC14237zg1
    /* renamed from: c */
    public final Object mo333c(InterfaceC11861l32 interfaceC11861l32) {
        Object obj = interfaceC11861l32.get();
        Cg2.m1354z(obj, "use Optional.orNull() instead of a Supplier that returns null");
        return obj;
    }

    @Override // p000.AbstractC14237zg1
    /* renamed from: d */
    public final Object mo334d() {
        return null;
    }

    @Override // p000.AbstractC14237zg1
    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p000.AbstractC14237zg1
    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
