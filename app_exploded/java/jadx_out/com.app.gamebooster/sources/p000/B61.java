package p000;

import kotlin.jvm.functions.Function2;
import okio.BufferedSource;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class B61 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ BufferedSource f848f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B61(BufferedSource bufferedSource, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f848f = bufferedSource;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new B61(this.f848f, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((B61) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        BufferedSource bufferedSource = this.f848f;
        if (bufferedSource.exhausted()) {
            return null;
        }
        return bufferedSource.getBuffer().readByteArray();
    }
}
