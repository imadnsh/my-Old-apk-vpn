package p000;

import java.util.HashSet;
import kotlin.jvm.functions.Function1;

/* renamed from: FY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0364FY extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ String f4298i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0364FY(String str) {
        super(1);
        this.f4298i = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC10379bz0.m10865q((InterfaceC12143mp0) obj, "it");
        String str = this.f4298i;
        AbstractC10379bz0.m10865q(str, "triggerId");
        PS0.m5634a("InAppMessagesManager.onTriggerCompleted: called with triggerId: ".concat(str), null);
        new HashSet().add(str);
        return Ti2.f14964a;
    }
}
