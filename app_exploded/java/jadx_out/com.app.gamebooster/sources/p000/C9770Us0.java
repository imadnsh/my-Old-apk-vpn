package p000;

import android.app.Activity;
import kotlin.jvm.functions.Function2;

/* renamed from: Us0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9770Us0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f15770f;

    /* renamed from: g */
    public final /* synthetic */ Vr2 f15771g;

    /* renamed from: h */
    public final /* synthetic */ Activity f15772h;

    /* renamed from: i */
    public final /* synthetic */ String f15773i;

    /* renamed from: j */
    public final /* synthetic */ C10525ct0 f15774j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9770Us0(Vr2 vr2, Activity activity, String str, C10525ct0 c10525ct0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f15771g = vr2;
        this.f15772h = activity;
        this.f15773i = str;
        this.f15774j = c10525ct0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9770Us0(this.f15771g, this.f15772h, this.f15773i, this.f15774j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9770Us0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f15770f;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                Vr2 vr2 = this.f15771g;
                Activity activity = this.f15772h;
                String str = this.f15773i;
                AbstractC10379bz0.m10864p(str, "$base64Str");
                boolean z = this.f15774j.f42871d;
                this.f15770f = 1;
                if (vr2.m7762i(activity, str, z, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
        } catch (Exception e) {
            if (e.getMessage() != null) {
                String message = e.getMessage();
                AbstractC10379bz0.m10862n(message);
                if (AbstractC13814x12.m35631y0(message, "No WebView installed", false)) {
                    PS0.m5636c("Error setting up WebView: ", e);
                }
            }
            throw e;
        }
        return Ti2.f14964a;
    }
}
