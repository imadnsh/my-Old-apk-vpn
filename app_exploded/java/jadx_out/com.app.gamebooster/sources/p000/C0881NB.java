package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: NB */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0881NB extends P32 implements Function2 {

    /* renamed from: f */
    public boolean f9968f;

    /* renamed from: g */
    public int f9969g;

    /* renamed from: h */
    public /* synthetic */ float f9970h;

    /* renamed from: i */
    public final /* synthetic */ ScrollCaptureCallbackC0947OB f9971i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0881NB(ScrollCaptureCallbackC0947OB scrollCaptureCallbackC0947OB, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f9971i = scrollCaptureCallbackC0947OB;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0881NB c0881nb = new C0881NB(this.f9971i, interfaceC8489yF);
        c0881nb.f9970h = ((Number) obj).floatValue();
        return c0881nb;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0881NB) create(Float.valueOf(((Number) obj).floatValue()), (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        boolean z;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f9969g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            float f = this.f9970h;
            ScrollCaptureCallbackC0947OB scrollCaptureCallbackC0947OB = this.f9971i;
            Object m5135g = scrollCaptureCallbackC0947OB.f10715a.f12459d.f7900a.m5135g(JP1.f7109e);
            if (m5135g == null) {
                m5135g = null;
            }
            Function2 function2 = (Function2) m5135g;
            if (function2 == null) {
                throw AbstractC0804Lz.m4600q("Required value was null.");
            }
            boolean z2 = ((C12728qN1) scrollCaptureCallbackC0947OB.f10715a.f12459d.m4117d(UP1.f15430v)).f55499c;
            if (z2) {
                f = -f;
            }
            C13089sd1 c13089sd1 = new C13089sd1((Float.floatToRawIntBits(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
            this.f9968f = z2;
            this.f9969g = 1;
            obj = function2.invoke(c13089sd1, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
            z = z2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = this.f9968f;
            AbstractC13426uh0.m34954S(obj);
        }
        long j = ((C13089sd1) obj).f57104a;
        return new Float(z ? -Float.intBitsToFloat((int) (j & 4294967295L)) : Float.intBitsToFloat((int) (j & 4294967295L)));
    }
}
