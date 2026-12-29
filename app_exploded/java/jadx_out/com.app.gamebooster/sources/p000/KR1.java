package p000;

import androidx.glance.session.SessionWorker;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KR1 extends P32 implements Function1 {

    /* renamed from: f */
    public final /* synthetic */ C9413Ob2 f7921f;

    /* renamed from: g */
    public final /* synthetic */ SessionWorker f7922g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KR1(InterfaceC8489yF interfaceC8489yF, C9413Ob2 c9413Ob2, SessionWorker sessionWorker) {
        super(1, interfaceC8489yF);
        this.f7921f = c9413Ob2;
        this.f7922g = sessionWorker;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new KR1(interfaceC8489yF, this.f7921f, this.f7922g);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KR1 kr1 = (KR1) create((InterfaceC8489yF) obj);
        Ti2 ti2 = Ti2.f14964a;
        kr1.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        this.f7921f.m5282b(this.f7922g.f21147c.f8782c);
        return Ti2.f14964a;
    }
}
