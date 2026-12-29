package p000;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class JF1 {
    /* renamed from: a */
    public InterfaceC13198tE0 mo3767a(AbstractC10156af0 abstractC10156af0) {
        return abstractC10156af0;
    }

    /* renamed from: b */
    public XD0 mo3768b(Class cls) {
        return new C7993qx(cls);
    }

    /* renamed from: c */
    public InterfaceC12217nE0 mo3769c(Class cls) {
        return new C10172ak1(cls);
    }

    /* renamed from: d */
    public InterfaceC14176zF0 mo3770d(InterfaceC14176zF0 interfaceC14176zF0) {
        Lg2 lg2 = (Lg2) interfaceC14176zF0;
        InterfaceC11728kE0 mo492f = interfaceC14176zF0.mo492f();
        List mo493j = interfaceC14176zF0.mo493j();
        lg2.getClass();
        return new Lg2(mo492f, mo493j, lg2.f8810c | 2);
    }

    /* renamed from: e */
    public EE0 mo3771e(J31 j31) {
        return j31;
    }

    /* renamed from: f */
    public IE0 mo3772f(L31 l31) {
        return l31;
    }

    /* renamed from: g */
    public InterfaceC10425cF0 mo3773g(C12721qK0 c12721qK0) {
        return c12721qK0;
    }

    /* renamed from: h */
    public InterfaceC11241hF0 mo3774h(AbstractC8909Et1 abstractC8909Et1) {
        return abstractC8909Et1;
    }

    /* renamed from: i */
    public InterfaceC12056mF0 mo3775i(C9017Gt1 c9017Gt1) {
        return c9017Gt1;
    }

    /* renamed from: j */
    public String mo3776j(InterfaceC9526Qe0 interfaceC9526Qe0) {
        String obj = interfaceC9526Qe0.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }

    /* renamed from: k */
    public String mo3777k(EI0 ei0) {
        return mo3776j(ei0);
    }

    /* renamed from: l */
    public InterfaceC14176zF0 mo3778l(XD0 xd0, List list, boolean z) {
        AbstractC10379bz0.m10865q(xd0, "classifier");
        AbstractC10379bz0.m10865q(list, "arguments");
        return new Lg2(xd0, list, z ? 1 : 0);
    }
}
