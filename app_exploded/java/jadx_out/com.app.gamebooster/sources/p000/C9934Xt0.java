package p000;

import com.onesignal.common.exceptions.BackendException;
import kotlin.jvm.functions.Function1;

/* renamed from: Xt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9934Xt0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f18058f;

    /* renamed from: g */
    public final /* synthetic */ C9502Pt0 f18059g;

    /* renamed from: h */
    public final /* synthetic */ String f18060h;

    /* renamed from: i */
    public final /* synthetic */ C9986Ys0 f18061i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9934Xt0(C9502Pt0 c9502Pt0, String str, C9986Ys0 c9986Ys0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f18059g = c9502Pt0;
        this.f18060h = str;
        this.f18061i = c9986Ys0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9934Xt0(this.f18059g, this.f18060h, this.f18061i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9934Xt0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f18058f;
        C9986Ys0 c9986Ys0 = this.f18061i;
        C9502Pt0 c9502Pt0 = this.f18059g;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC8732Bm0 interfaceC8732Bm0 = c9502Pt0.f11975l;
                String appId = ((C7791oD) c9502Pt0.f11967d.m32482a()).getAppId();
                String m30166a = ((AbstractC11369i22) ((C13654w22) c9502Pt0.f11970g).f59488e.m33467a()).m30166a();
                String str = this.f18060h;
                String str2 = c9986Ys0.f18865a;
                this.f18058f = 1;
                if (((C9446Os0) interfaceC8732Bm0).m5421k(appId, m30166a, str, str2, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            InterfaceC9218Km0 interfaceC9218Km0 = c9502Pt0.f11973j;
            ((C11987lr1) ((C11832ku0) interfaceC9218Km0).f51204a).m32331g("PREFS_OS_IMPRESSIONED_IAMS", c9502Pt0.f11989z);
        } catch (BackendException unused) {
            c9502Pt0.f11989z.remove(c9986Ys0.f18865a);
        }
        return Ti2.f14964a;
    }
}
