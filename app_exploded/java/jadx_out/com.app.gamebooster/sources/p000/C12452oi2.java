package p000;

/* renamed from: oi2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12452oi2 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C12452oi2 f54233a = new C12452oi2();

    /* renamed from: b */
    public static final C12493ow0 f54234b = QF0.m5969a(QT0.f12489a, "kotlin.ULong");

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return new C11798ki2(interfaceC0415GM.mo2196k(f54234b).mo2198m());
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f54234b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        long j = ((C11798ki2) obj).f51079a;
        AbstractC10379bz0.m10865q(i00, "encoder");
        i00.mo3400i(f54234b).mo3402r(j);
    }
}
