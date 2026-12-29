package p000;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TB0 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final TB0 f14540a = new TB0();

    /* renamed from: b */
    public static final CQ1 f14541b = AbstractC9028Gz0.m2846D("kotlinx.serialization.json.JsonElement", C11006fq1.f45230g, new AQ1[0], new SB0(0));

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return QF0.m5982n(interfaceC0415GM).mo3752g();
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f14541b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        OB0 ob0 = (OB0) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(ob0, "value");
        QF0.m5983o(i00);
        if (ob0 instanceof AbstractC11723kC0) {
            i00.mo3405v(C12375oC0.f53832a, ob0);
        } else if (ob0 instanceof C10908fC0) {
            i00.mo3405v(C11397iC0.f46982a, ob0);
        } else {
            if (!(ob0 instanceof C14005yB0)) {
                throw new NoWhenBranchMatchedException();
            }
            i00.mo3405v(BB0.f899a, ob0);
        }
    }
}
