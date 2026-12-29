package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: GY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0435GY extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ String f5053i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0435GY(String str) {
        super(1);
        this.f5053i = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC12143mp0 interfaceC12143mp0 = (InterfaceC12143mp0) obj;
        AbstractC10379bz0.m10865q(interfaceC12143mp0, "it");
        C9502Pt0 c9502Pt0 = (C9502Pt0) interfaceC12143mp0;
        String str = this.f5053i;
        AbstractC10379bz0.m10865q(str, "triggerId");
        PS0.m5634a("InAppMessagesManager.onTriggerConditionChanged()", null);
        c9502Pt0.m5735F(Uv2.m7483R(str), false);
        LV1.m4384h0(new C10364bu0(c9502Pt0, null), false);
        return Ti2.f14964a;
    }
}
