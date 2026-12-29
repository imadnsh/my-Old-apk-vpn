package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Kl2 extends YY0 {

    /* renamed from: d */
    public static final Kl2 f8185d = new Kl2("must have no value parameters", 0);

    /* renamed from: e */
    public static final Kl2 f8186e = new Kl2("must have a single value parameter", 1);

    /* renamed from: c */
    public final /* synthetic */ int f8187c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Kl2(String str, int i) {
        super(str, 1);
        this.f8187c = i;
    }

    @Override // p000.InterfaceC6726hw
    /* renamed from: b */
    public final boolean mo3887b(C12369oA0 c12369oA0) {
        switch (this.f8187c) {
            case 0:
                return c12369oA0.mo1413z().isEmpty();
            default:
                return c12369oA0.mo1413z().size() == 1;
        }
    }
}
