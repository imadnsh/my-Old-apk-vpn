package p000;

import java.util.Iterator;

/* renamed from: m0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7648m0 implements InterfaceC14014yF0 {
    /* renamed from: a */
    public abstract Object mo760a();

    /* renamed from: b */
    public abstract int mo761b(Object obj);

    /* renamed from: c */
    public abstract Iterator mo762c(Object obj);

    /* renamed from: d */
    public abstract int mo763d(Object obj);

    @Override // p000.InterfaceC14014yF0
    public Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        return m32346e(interfaceC0415GM);
    }

    /* renamed from: e */
    public final Object m32346e(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        Object mo760a = mo760a();
        int mo761b = mo761b(mo760a);
        InterfaceC7519kC mo2187c = interfaceC0415GM.mo2187c(getDescriptor());
        while (true) {
            int mo4084x = mo2187c.mo4084x(getDescriptor());
            if (mo4084x == -1) {
                mo2187c.mo2186b(getDescriptor());
                return mo766h(mo760a);
            }
            mo764f(mo2187c, mo4084x + mo761b, mo760a);
        }
    }

    /* renamed from: f */
    public abstract void mo764f(InterfaceC7519kC interfaceC7519kC, int i, Object obj);

    /* renamed from: g */
    public abstract Object mo765g(Object obj);

    /* renamed from: h */
    public abstract Object mo766h(Object obj);
}
