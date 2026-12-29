package p000;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: x91, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13837x91 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f60173a;

    /* renamed from: b */
    public final C1320Ts f60174b;

    public /* synthetic */ C13837x91(C1320Ts c1320Ts, int i) {
        this.f60173a = i;
        this.f60174b = c1320Ts;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f60173a) {
            case 0:
                C9576Rc0 c9576Rc0 = (C9576Rc0) obj;
                AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
                return new C13320u00((InterfaceC12998s11) this.f60174b.f15039c, c9576Rc0, 0);
            default:
                C14000y91 c14000y91 = (C14000y91) obj;
                AbstractC10379bz0.m10865q(c14000y91, "<destruct>");
                C7576kx c7576kx = c14000y91.f60948a;
                List list = c14000y91.f60949b;
                if (c7576kx.f51277c) {
                    throw new UnsupportedOperationException("Unresolved local class: " + c7576kx);
                }
                C7576kx m32098e = c7576kx.m32098e();
                C1320Ts c1320Ts = this.f60174b;
                InterfaceC7927px m7121W = m32098e != null ? c1320Ts.m7121W(m32098e, AbstractC8207tz.m34792N0(list)) : (InterfaceC7927px) ((C13061sR0) c1320Ts.f15040d).invoke(c7576kx.f51275a);
                boolean m32100g = c7576kx.m32100g();
                C14038yR0 c14038yR0 = (C14038yR0) c1320Ts.f15038b;
                C12352o41 m32099f = c7576kx.m32099f();
                Integer num = (Integer) AbstractC8207tz.m34797S0(list);
                return new C14162z91(c14038yR0, m7121W, m32099f, m32100g, num != null ? num.intValue() : 0);
        }
    }
}
