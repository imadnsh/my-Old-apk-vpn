package p000;

import com.ironsource.C3383F6;
import kotlin.jvm.functions.Function1;

/* renamed from: a9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class C1733a9 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f19857a;

    /* renamed from: b */
    public final /* synthetic */ long f19858b;

    public /* synthetic */ C1733a9(long j, int i) {
        this.f19857a = i;
        this.f19858b = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C7770nu c7770nu;
        Object m34972o;
        Ti2 m18302a;
        switch (this.f19857a) {
            case 0:
                C0659Js c0659Js = (C0659Js) obj;
                float intBitsToFloat = Float.intBitsToFloat((int) (c0659Js.f7475a.mo3686b() >> 32)) / 2.0f;
                return c0659Js.m3918a(new C1400V8(intBitsToFloat, Cg2.m1295I(c0659Js, intBitsToFloat), new C1054Po(this.f19858b, 5), 0));
            case 1:
                long j = this.f19858b;
                C0859Mq c0859Mq = (C0859Mq) obj;
                Function1 function1 = c0859Mq.f9678b;
                if (function1 != null && (c7770nu = c0859Mq.f9677a) != null) {
                    try {
                        m34972o = function1.invoke(Long.valueOf(j));
                    } catch (Throwable th) {
                        m34972o = AbstractC13426uh0.m34972o(th);
                    }
                    c7770nu.resumeWith(m34972o);
                }
                return Ti2.f14964a;
            case 2:
                ((YP1) obj).mo100a(CP1.f1858c, new BP1(EnumC11473ij0.f47277a, this.f19858b, AP1.f213b, true));
                return Ti2.f14964a;
            default:
                m18302a = C3383F6.m18302a(this.f19858b, (C3383F6) obj);
                return m18302a;
        }
    }
}
