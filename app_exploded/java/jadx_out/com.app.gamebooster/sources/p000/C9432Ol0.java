package p000;

import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function1;

/* renamed from: Ol0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9432Ol0 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C9986Ys0 f11116i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9432Ol0(C9986Ys0 c9986Ys0) {
        super(1);
        this.f11116i = c9986Ys0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC8840Dm0 interfaceC8840Dm0 = (InterfaceC8840Dm0) obj;
        AbstractC10379bz0.m10865q(interfaceC8840Dm0, "it");
        C9502Pt0 c9502Pt0 = (C9502Pt0) interfaceC8840Dm0;
        LinkedHashSet linkedHashSet = c9502Pt0.f11989z;
        C9986Ys0 c9986Ys0 = this.f11116i;
        AbstractC10379bz0.m10865q(c9986Ys0, "message");
        String str = c9986Ys0.f18865a;
        F20 f20 = c9502Pt0.f11985v;
        if (f20.m2067c()) {
            f20.m2066b(new C9880Wt0(c9986Ys0));
        } else {
            PS0.m5639f("InAppMessagesManager.onMessageWasDisplayed: inAppMessageLifecycleHandler is null");
        }
        if (!c9986Ys0.f18875k && !linkedHashSet.contains(str)) {
            linkedHashSet.add(str);
            C9878Ws0 c9878Ws0 = C9878Ws0.f17219a;
            InterfaceC9974Ym0 interfaceC9974Ym0 = c9502Pt0.f11980q;
            c9878Ws0.getClass();
            String m8019a = C9878Ws0.m8019a(c9986Ys0, interfaceC9974Ym0);
            if (m8019a != null) {
                LV1.m4384h0(new C9934Xt0(c9502Pt0, m8019a, c9986Ys0, null), true);
            }
        }
        return Ti2.f14964a;
    }
}
