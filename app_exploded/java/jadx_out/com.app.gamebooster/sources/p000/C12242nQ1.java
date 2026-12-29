package p000;

import io.sentry.android.core.AbstractC6925S;
import kotlin.jvm.functions.Function2;

/* renamed from: nQ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12242nQ1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f53203f;

    /* renamed from: g */
    public final /* synthetic */ C12407oQ1 f53204g;

    /* renamed from: h */
    public final /* synthetic */ X51 f53205h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12242nQ1(C12407oQ1 c12407oQ1, X51 x51, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53204g = c12407oQ1;
        this.f53205h = x51;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12242nQ1(this.f53204g, this.f53205h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12242nQ1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53203f;
        C12407oQ1 c12407oQ1 = this.f53204g;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            long j = c12407oQ1.f53989e;
            C12079mQ1 c12079mQ1 = new C12079mQ1(c12407oQ1, null);
            this.f53203f = 1;
            obj = C90.m1100m0(j, c12079mQ1, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        X51 x51 = this.f53205h;
        if (obj != null) {
            c12407oQ1.f53988d.invoke(x51);
        } else {
            new Integer(AbstractC6925S.m30769z("NativeCoreInit", "Sentry not enabled; dropped report " + x51));
        }
        return Ti2.f14964a;
    }
}
