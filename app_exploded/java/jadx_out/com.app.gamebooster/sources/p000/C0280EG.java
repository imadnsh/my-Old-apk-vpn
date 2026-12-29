package p000;

import android.content.BroadcastReceiver;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: EG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0280EG extends P32 implements Function2 {

    /* renamed from: f */
    public int f3259f;

    /* renamed from: g */
    public /* synthetic */ Object f3260g;

    /* renamed from: h */
    public final /* synthetic */ P32 f3261h;

    /* renamed from: i */
    public final /* synthetic */ C8224uF f3262i;

    /* renamed from: j */
    public final /* synthetic */ BroadcastReceiver.PendingResult f3263j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0280EG(Function2 function2, C8224uF c8224uF, BroadcastReceiver.PendingResult pendingResult, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3261h = (P32) function2;
        this.f3262i = c8224uF;
        this.f3263j = pendingResult;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0280EG c0280eg = new C0280EG(this.f3261h, this.f3262i, this.f3263j, interfaceC8489yF);
        c0280eg.f3260g = obj;
        return c0280eg;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0280EG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f3259f;
        BroadcastReceiver.PendingResult pendingResult = this.f3263j;
        C8224uF c8224uF = this.f3262i;
        try {
            try {
                if (i != 0) {
                    try {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC13426uh0.m34954S(obj);
                    } finally {
                        AbstractC1676ZI.m8932k(c8224uF, null);
                    }
                } else {
                    AbstractC13426uh0.m34954S(obj);
                    InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f3260g;
                    ?? r1 = this.f3261h;
                    this.f3259f = 1;
                    if (r1.invoke(interfaceC1218SG, this) == enumC1281TG) {
                        return enumC1281TG;
                    }
                }
            } catch (CancellationException e) {
                throw e;
            } catch (Throwable th) {
                AbstractC6925S.m30752i("GlanceAppWidget", "BroadcastReceiver execution failed", th);
            }
            return Ti2.f14964a;
        } finally {
            try {
                pendingResult.finish();
            } catch (IllegalStateException e2) {
                AbstractC6925S.m30752i("GlanceAppWidget", "Error thrown when trying to finish broadcast", e2);
            }
        }
    }
}
