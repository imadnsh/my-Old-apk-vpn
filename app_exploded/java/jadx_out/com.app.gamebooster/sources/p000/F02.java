package p000;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F02 extends AbstractC10302bZ0 {

    /* renamed from: f */
    public static final /* synthetic */ InterfaceC12711qF0[] f3907f;

    /* renamed from: b */
    public final C1553XR f3908b;

    /* renamed from: c */
    public final boolean f3909c;

    /* renamed from: d */
    public final C13550vR0 f3910d;

    /* renamed from: e */
    public final C13550vR0 f3911e;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(F02.class, "functions", "getFunctions()Ljava/util/List;", 0);
        JF1 jf1 = IF1.f6249a;
        f3907f = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(F02.class, "properties", "getProperties()Ljava/util/List;", 0, jf1)};
    }

    public F02(C14038yR0 c14038yR0, C1553XR c1553xr, boolean z) {
        AbstractC10379bz0.m10865q(c14038yR0, "storageManager");
        this.f3908b = c1553xr;
        this.f3909c = z;
        EnumC7707mx enumC7707mx = EnumC7707mx.f52833a;
        this.f3910d = new C13550vR0(c14038yR0, new E02(this, 0));
        this.f3911e = new C13550vR0(c14038yR0, new E02(this, 1));
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: b */
    public final Collection mo1496b(C12352o41 c12352o41, T81 t81) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        List list = (List) R81.m6211I(this.f3911e, f3907f[1]);
        C13887xW1 c13887xW1 = new C13887xW1();
        for (Object obj : list) {
            if (AbstractC10379bz0.m10859k(((InterfaceC14276zt1) obj).getName(), c12352o41)) {
                c13887xW1.add(obj);
            }
        }
        return c13887xW1;
    }

    @Override // p000.AbstractC10302bZ0, p000.InterfaceC10139aZ0
    /* renamed from: c */
    public final Collection mo1497c(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        List list = (List) R81.m6211I(this.f3910d, f3907f[0]);
        C13887xW1 c13887xW1 = new C13887xW1();
        for (Object obj : list) {
            if (AbstractC10379bz0.m10859k(((AU1) obj).getName(), c12352o41)) {
                c13887xW1.add(obj);
            }
        }
        return c13887xW1;
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: d */
    public final Collection mo387d(C8501yR c8501yR, Function1 function1) {
        AbstractC10379bz0.m10865q(c8501yR, "kindFilter");
        InterfaceC12711qF0[] interfaceC12711qF0Arr = f3907f;
        return AbstractC8207tz.m34810f1((List) R81.m6211I(this.f3911e, interfaceC12711qF0Arr[1]), (List) R81.m6211I(this.f3910d, interfaceC12711qF0Arr[0]));
    }

    @Override // p000.AbstractC10302bZ0, p000.GH1
    /* renamed from: e */
    public final InterfaceC8602zx mo388e(C12352o41 c12352o41, InterfaceC10945fU0 interfaceC10945fU0) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        AbstractC10379bz0.m10865q(interfaceC10945fU0, FirebaseAnalytics.Param.LOCATION);
        return null;
    }
}
