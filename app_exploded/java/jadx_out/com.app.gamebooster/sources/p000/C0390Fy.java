package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function2;

/* renamed from: Fy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0390Fy extends P32 implements Function2 {

    /* renamed from: f */
    public int f4663f;

    /* renamed from: g */
    public final /* synthetic */ C0803Ly f4664g;

    /* renamed from: h */
    public final /* synthetic */ long f4665h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0390Fy(C0803Ly c0803Ly, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f4664g = c0803Ly;
        this.f4665h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0390Fy(this.f4664g, this.f4665h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0390Fy) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f4663f;
        Ti2 ti2 = Ti2.f14964a;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0803Ly c0803Ly = this.f4664g;
            float f = c0803Ly.f9055f;
            long j = this.f4665h;
            c0803Ly.f9055f = C13089sd1.m34279d(j) + f;
            float m34280e = C13089sd1.m34280e(j) + c0803Ly.f9056g;
            c0803Ly.f9056g = m34280e;
            C0335F7 c0335f7 = c0803Ly.f9052c;
            long j2 = c0803Ly.f9057h;
            float f2 = m34280e - ((int) (4294967295L & j2));
            float f3 = c0803Ly.f9055f - ((int) (j2 >> 32));
            float f4 = AbstractC13573vb2.f59183a;
            float atan2 = ((float) Math.atan2(f2, f3)) - 1.5707964f;
            if (atan2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                atan2 += 6.2831855f;
            }
            this.f4663f = 1;
            C11048g41 c11048g41 = c0335f7.f3997e;
            Z31 z31 = Z31.f18971b;
            C0271E7 c0271e7 = new C0271E7(c0335f7, atan2, false, null);
            c11048g41.getClass();
            Object m8934m = AbstractC1676ZI.m8934m(new C10559d41(z31, c11048g41, c0271e7, null), this);
            if (m8934m != enumC1281TG) {
                m8934m = ti2;
            }
            if (m8934m == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return ti2;
    }
}
