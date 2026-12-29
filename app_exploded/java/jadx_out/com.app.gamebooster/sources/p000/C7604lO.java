package p000;

import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: lO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7604lO extends P32 implements Function2 {

    /* renamed from: f */
    public VE1 f51530f;

    /* renamed from: g */
    public C7482jd f51531g;

    /* renamed from: h */
    public int f51532h;

    /* renamed from: i */
    public final /* synthetic */ float f51533i;

    /* renamed from: j */
    public final /* synthetic */ C7672mO f51534j;

    /* renamed from: k */
    public final /* synthetic */ FN1 f51535k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7604lO(float f, C7672mO c7672mO, FN1 fn1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f51533i = f;
        this.f51534j = c7672mO;
        this.f51535k = fn1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7604lO(this.f51533i, this.f51534j, this.f51535k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7604lO) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        float f;
        VE1 ve1;
        C7482jd c7482jd;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f51532h;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            f = this.f51533i;
            if (Math.abs(f) > 1.0f) {
                ve1 = new VE1();
                ve1.f16160a = f;
                VE1 ve12 = new VE1();
                C7482jd m4371a = LV1.m4371a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, 28);
                try {
                    C7672mO c7672mO = this.f51534j;
                    C7529kM c7529kM = c7672mO.f52449a;
                    C0567Ib c0567Ib = new C0567Ib(ve12, this.f51535k, ve1, c7672mO);
                    this.f51530f = ve1;
                    this.f51531g = m4371a;
                    this.f51532h = 1;
                    if (AbstractC6490eM.m29065h(m4371a, c7529kM, false, c0567Ib, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                } catch (CancellationException unused) {
                    c7482jd = m4371a;
                    ve1.f16160a = ((Number) c7482jd.m31637b()).floatValue();
                    f = ve1.f16160a;
                    return new Float(f);
                }
            }
            return new Float(f);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c7482jd = this.f51531g;
        ve1 = this.f51530f;
        try {
            AbstractC13426uh0.m34954S(obj);
        } catch (CancellationException unused2) {
            ve1.f16160a = ((Number) c7482jd.m31637b()).floatValue();
            f = ve1.f16160a;
            return new Float(f);
        }
        f = ve1.f16160a;
        return new Float(f);
    }
}
