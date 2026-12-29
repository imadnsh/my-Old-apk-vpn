package p000;

import android.content.Context;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;

/* renamed from: bh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10325bh0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f21931f;

    /* renamed from: g */
    public final /* synthetic */ Context f21932g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC10488ch0 f21933h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10325bh0(Context context, AbstractC10488ch0 abstractC10488ch0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21932g = context;
        this.f21933h = abstractC10488ch0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C10325bh0(this.f21932g, this.f21933h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10325bh0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f21931f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                Context context = this.f21932g;
                AbstractC10488ch0 abstractC10488ch0 = this.f21933h;
                C9800Vg0 c9800Vg0 = new C9800Vg0(context);
                AbstractC9260Lg0 mo11123b = abstractC10488ch0.mo11123b();
                this.f21931f = 1;
                if (c9800Vg0.m7728c(abstractC10488ch0, mo11123b, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (CancellationException unused) {
        } catch (Throwable th) {
            AbstractC6925S.m30752i("GlanceAppWidget", "Error in Glance App Widget", th);
        }
        return Ti2.f14964a;
    }
}
