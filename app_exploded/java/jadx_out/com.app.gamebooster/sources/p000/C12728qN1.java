package p000;

/* renamed from: qN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12728qN1 {

    /* renamed from: a */
    public final InterfaceC13254te0 f55497a;

    /* renamed from: b */
    public final InterfaceC13254te0 f55498b;

    /* renamed from: c */
    public final boolean f55499c;

    public C12728qN1(InterfaceC13254te0 interfaceC13254te0, InterfaceC13254te0 interfaceC13254te02, boolean z) {
        this.f55497a = interfaceC13254te0;
        this.f55498b = interfaceC13254te02;
        this.f55499c = z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScrollAxisRange(value=");
        sb.append(((Number) this.f55497a.invoke()).floatValue());
        sb.append(", maxValue=");
        sb.append(((Number) this.f55498b.invoke()).floatValue());
        sb.append(", reverseScrolling=");
        return GD0.m2532n(sb, this.f55499c, ')');
    }
}
