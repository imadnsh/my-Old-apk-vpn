package p000;

import kotlinx.serialization.SerializationException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Ve2 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public final InterfaceC14014yF0 f16390a;

    /* renamed from: b */
    public final InterfaceC14014yF0 f16391b;

    /* renamed from: c */
    public final InterfaceC14014yF0 f16392c;

    /* renamed from: d */
    public final CQ1 f16393d = AbstractC9028Gz0.m2845C("kotlin.Triple", new AQ1[0], new C11441iX1(this, 9));

    public Ve2(InterfaceC14014yF0 interfaceC14014yF0, InterfaceC14014yF0 interfaceC14014yF02, InterfaceC14014yF0 interfaceC14014yF03) {
        this.f16390a = interfaceC14014yF0;
        this.f16391b = interfaceC14014yF02;
        this.f16392c = interfaceC14014yF03;
    }

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        CQ1 cq1 = this.f16393d;
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(cq1);
        Object obj = AbstractC12937rh0.f56337m;
        Object obj2 = obj;
        Object obj3 = obj2;
        Object obj4 = obj3;
        while (true) {
            int mo4084x = mo2187c.mo4084x(cq1);
            if (mo4084x == -1) {
                mo2187c.mo2186b(cq1);
                if (obj2 == obj) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (obj3 == obj) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (obj4 != obj) {
                    return new Ue2(obj2, obj3, obj4);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (mo4084x == 0) {
                obj2 = mo2187c.mo2209z(cq1, 0, this.f16390a, null);
            } else if (mo4084x == 1) {
                obj3 = mo2187c.mo2209z(cq1, 1, this.f16391b, null);
            } else {
                if (mo4084x != 2) {
                    throw new SerializationException(AbstractC9327Mm1.m4805l(mo4084x, "Unexpected index "));
                }
                obj4 = mo2187c.mo2209z(cq1, 2, this.f16392c, null);
            }
        }
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return this.f16393d;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        Ue2 ue2 = (Ue2) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(ue2, "value");
        CQ1 cq1 = this.f16393d;
        InterfaceC7592lC mo3397c = i00.mo3397c(cq1);
        mo3397c.mo3512k(cq1, 0, this.f16390a, ue2.f15615a);
        mo3397c.mo3512k(cq1, 1, this.f16391b, ue2.f15616b);
        mo3397c.mo3512k(cq1, 2, this.f16392c, ue2.f15617c);
        mo3397c.mo3508b(cq1);
    }
}
