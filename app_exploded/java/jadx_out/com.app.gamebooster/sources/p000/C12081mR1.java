package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: mR1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12081mR1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f52470f;

    /* renamed from: g */
    public final /* synthetic */ C11918lR1 f52471g;

    /* renamed from: h */
    public final /* synthetic */ long f52472h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12081mR1(C11918lR1 c11918lR1, long j, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f52471g = c11918lR1;
        this.f52472h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C12081mR1(this.f52471g, this.f52472h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C12081mR1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f52470f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC10183ao0 interfaceC10183ao0 = this.f52471g.f51565f;
            this.f52470f = 1;
            C10326bh1 c10326bh1 = (C10326bh1) interfaceC10183ao0;
            if (c10326bh1.m10694d("os__session_duration", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f52472h, ((C12324nv0) c10326bh1.f21934a).m32874d(), this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
