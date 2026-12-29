package p000;

import androidx.media3.common.C1848C;
import kotlin.jvm.functions.Function2;

/* renamed from: vS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13552vS0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f59063f;

    /* renamed from: g */
    public final /* synthetic */ C12410oS0 f59064g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13552vS0(C12410oS0 c12410oS0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f59064g = c12410oS0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C13552vS0(this.f59064g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C13552vS0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f59063f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        C13389uS0 c13389uS0 = new C13389uS0(this.f59064g, null);
        this.f59063f = 1;
        Object m1100m0 = C90.m1100m0(C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS, c13389uS0, this);
        return m1100m0 == enumC1281TG ? enumC1281TG : m1100m0;
    }
}
