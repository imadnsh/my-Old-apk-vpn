package p000;

import java.util.List;

/* renamed from: wF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8356wF implements InterfaceC14014yF0 {

    /* renamed from: a */
    public final XD0 f59610a;

    /* renamed from: b */
    public final List f59611b;

    /* renamed from: c */
    public final C7663mF f59612c;

    public C8356wF(XD0 xd0, InterfaceC14014yF0[] interfaceC14014yF0Arr) {
        AbstractC10379bz0.m10865q(xd0, "serializableClass");
        this.f59610a = xd0;
        this.f59611b = AbstractC7626li.m32282a0(interfaceC14014yF0Arr);
        this.f59612c = new C7663mF(AbstractC9028Gz0.m2846D("kotlinx.serialization.ContextualSerializer", FQ1.f4232f, new AQ1[0], new C0301Eb(this)), xd0);
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C14084yj1 mo2562a = interfaceC0415GM.mo2562a();
        List list = this.f59611b;
        XD0 xd0 = this.f59610a;
        mo2562a.m36207j(xd0, list);
        Uv2.m7511j0(xd0);
        throw null;
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return this.f59612c;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(obj, "value");
        C14084yj1 mo3396a = i00.mo3396a();
        List list = this.f59611b;
        XD0 xd0 = this.f59610a;
        mo3396a.m36207j(xd0, list);
        Uv2.m7511j0(xd0);
        throw null;
    }
}
