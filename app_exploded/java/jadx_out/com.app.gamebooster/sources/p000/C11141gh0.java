package p000;

import io.sentry.android.core.AbstractC6925S;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* renamed from: gh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11141gh0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45764f;

    /* renamed from: g */
    public final /* synthetic */ C11630jh0 f45765g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11141gh0(C11630jh0 c11630jh0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45765g = c11630jh0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11141gh0(this.f45765g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11141gh0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f45764f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C11630jh0 c11630jh0 = this.f45765g;
                C0784Lg c0784Lg = new C0784Lg(c11630jh0.f50233b);
                this.f45764f = 1;
                if (C11630jh0.m31732a(c11630jh0, c0784Lg, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        } catch (ClosedSendChannelException e) {
            return new Integer(AbstractC6925S.m30752i("GlanceRemoteViewService", "Error when trying to start session for list items", e));
        }
    }
}
