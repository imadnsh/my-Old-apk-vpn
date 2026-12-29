package p000;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* renamed from: ze1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14231ze1 extends P32 implements Function1 {

    /* renamed from: f */
    public int f61920f;

    /* renamed from: g */
    public final /* synthetic */ C13581ve1 f61921g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14231ze1(C13581ve1 c13581ve1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f61921g = c13581ve1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C14231ze1(this.f61921g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C14231ze1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61920f;
        C13581ve1 c13581ve1 = this.f61921g;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C13581ve1.m35181a(c13581ve1, "before-upload");
                this.f61920f = 1;
                if (C13581ve1.m35182b(c13581ve1, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            C13581ve1.m35181a(c13581ve1, "after-cleanup");
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th) {
            GD0.m2539u(th, new StringBuilder("OneSignal: Crash uploader failed to start: "), th);
        }
        return Ti2.f14964a;
    }
}
