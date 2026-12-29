package p000;

/* renamed from: q60, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12686q60 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: i */
    public final /* synthetic */ C13338u60 f55309i;

    /* renamed from: j */
    public final /* synthetic */ Z50 f55310j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12686q60(C13338u60 c13338u60, Z50 z50) {
        super(0);
        this.f55309i = c13338u60;
        this.f55310j = z50;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        Boolean bool = (Boolean) this.f55309i.f58199b.get(this.f55310j);
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
