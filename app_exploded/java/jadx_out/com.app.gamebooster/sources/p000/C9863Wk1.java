package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: Wk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9863Wk1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f17161f;

    /* renamed from: g */
    public final /* synthetic */ AbstractC9917Xk1 f17162g;

    /* renamed from: h */
    public final /* synthetic */ int f17163h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9863Wk1(AbstractC9917Xk1 abstractC9917Xk1, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f17162g = abstractC9917Xk1;
        this.f17163h = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9863Wk1(this.f17162g, this.f17163h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9863Wk1) create((FN1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f17161f;
        AbstractC9917Xk1 abstractC9917Xk1 = this.f17162g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f17161f = 1;
            if (abstractC9917Xk1.m8255i(this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        double d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (-0.5d > d || d > 0.5d) {
            AbstractC13634vw0.m35244a("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5");
        }
        abstractC9917Xk1.m8264u(abstractC9917Xk1.m8256k(this.f17163h), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true);
        return Ti2.f14964a;
    }
}
