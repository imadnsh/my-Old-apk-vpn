package p000;

import java.util.Iterator;

/* renamed from: qz */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7995qz extends AbstractC7648m0 {

    /* renamed from: a */
    public final InterfaceC14014yF0 f55877a;

    public AbstractC7995qz(InterfaceC14014yF0 interfaceC14014yF0) {
        this.f55877a = interfaceC14014yF0;
    }

    @Override // p000.AbstractC7648m0
    /* renamed from: f */
    public void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj) {
        mo5716i(i, obj, interfaceC7519kC.mo2209z(getDescriptor(), i, this.f55877a, null));
    }

    /* renamed from: i */
    public abstract void mo5716i(int i, Object obj, Object obj2);

    @Override // p000.InterfaceC14014yF0
    public void serialize(I00 i00, Object obj) {
        AbstractC10379bz0.m10865q(i00, "encoder");
        int mo763d = mo763d(obj);
        AQ1 descriptor = getDescriptor();
        InterfaceC7592lC mo3403t = i00.mo3403t(descriptor, mo763d);
        Iterator mo762c = mo762c(obj);
        for (int i = 0; i < mo763d; i++) {
            mo3403t.mo3512k(getDescriptor(), i, this.f55877a, mo762c.next());
        }
        mo3403t.mo3508b(descriptor);
    }
}
