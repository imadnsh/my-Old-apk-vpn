package p000;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class X10 {

    /* renamed from: a */
    public static final X10 f17359a = new X10();

    /* renamed from: b */
    public static final J10 f17360b = J10.f6804a;

    /* renamed from: c */
    public static final F10 f17361c;

    /* renamed from: d */
    public static final T10 f17362d;

    /* renamed from: e */
    public static final T10 f17363e;

    /* renamed from: f */
    public static final Set f17364f;

    static {
        G10[] g10Arr = G10.f4731a;
        f17361c = new F10(C12352o41.m32910g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{"unknown class"}, 1))));
        f17362d = m8101c(W10.f16656h, new String[0]);
        f17363e = m8101c(W10.f16669u, new String[0]);
        f17364f = AbstractC13019s81.m34095f0(new N10());
    }

    /* renamed from: a */
    public static final Q10 m8099a(R10 r10, boolean z, String... strArr) {
        AbstractC10379bz0.m10865q(strArr, "formatParams");
        if (!z) {
            return new Q10(r10, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        AbstractC10379bz0.m10865q(strArr2, "formatParams");
        return new C13244ta2(r10, (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    /* renamed from: b */
    public static final Q10 m8100b(R10 r10, String... strArr) {
        return m8099a(r10, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* renamed from: c */
    public static final T10 m8101c(W10 w10, String... strArr) {
        AbstractC10379bz0.m10865q(w10, "kind");
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        AbstractC10379bz0.m10865q(strArr2, "formatParams");
        return m8103e(w10, C12994s00.f56619a, m8102d(w10, (String[]) Arrays.copyOf(strArr2, strArr2.length)), (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    /* renamed from: d */
    public static V10 m8102d(W10 w10, String... strArr) {
        AbstractC10379bz0.m10865q(w10, "kind");
        AbstractC10379bz0.m10865q(strArr, "formatParams");
        return new V10(w10, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* renamed from: e */
    public static T10 m8103e(W10 w10, List list, InterfaceC11466ig2 interfaceC11466ig2, String... strArr) {
        AbstractC10379bz0.m10865q(w10, "kind");
        AbstractC10379bz0.m10865q(strArr, "formatParams");
        return new T10(interfaceC11466ig2, m8100b(R10.f12856e, interfaceC11466ig2.toString()), w10, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* renamed from: f */
    public static final boolean m8104f(InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7602lM != null) {
            return (interfaceC7602lM instanceof F10) || (interfaceC7602lM.mo521f() instanceof F10) || interfaceC7602lM == f17360b;
        }
        return false;
    }
}
