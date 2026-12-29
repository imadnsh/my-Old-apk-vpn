package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class Q10 implements InterfaceC10139aZ0 {

    /* renamed from: b */
    public final String f12151b;

    public Q10(R10 r10, String... strArr) {
        AbstractC10379bz0.m10865q(strArr, "formatParams");
        String str = r10.f12859a;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        this.f12151b = String.format(str, Arrays.copyOf(copyOf, copyOf.length));
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: a */
    public Set mo386a() {
        return C13972y00.f60869a;
    }

    @Override // p000.GH1
    /* renamed from: d */
    public Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        return C12994s00.f56619a;
    }

    @Override // p000.GH1
    /* renamed from: e */
    public InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        G10[] g10Arr = G10.f4731a;
        return new F10(C12352o41.m32910g(String.format("<Error class: %s>", Arrays.copyOf(new Object[]{c12352o41}, 1))));
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: f */
    public Set mo389f() {
        return C13972y00.f60869a;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: g */
    public Set mo390g() {
        return C13972y00.f60869a;
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public Set mo1497c(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        F10 f10 = X10.f17361c;
        AbstractC10379bz0.m10865q(f10, "containingDeclaration");
        C1305Td c1305Td = W81.f16751c;
        G10[] g10Arr = G10.f4731a;
        H10 h10 = new H10(f10, null, c1305Td, C12352o41.m32910g("<Error function>"), 1, IX1.f6443j9);
        T10 m8101c = X10.m8101c(W10.f16653e, new String[0]);
        N01 n01 = N01.f9827d;
        C0621JR c0621jr = AbstractC0696KR.f7910e;
        C12994s00 c12994s00 = C12994s00.f56619a;
        h10.mo187M0(null, null, c12994s00, c12994s00, c12994s00, m8101c, n01, c0621jr);
        return AbstractC13019s81.m34095f0(h10);
    }

    @Override // p000.InterfaceC10139aZ0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Set mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return X10.f17364f;
    }

    public String toString() {
        return GD0.m2531m(new StringBuilder("ErrorScope{"), this.f12151b, '}');
    }
}
