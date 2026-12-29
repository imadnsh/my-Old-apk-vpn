package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class P01 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ T01 f11305i;

    /* renamed from: j */
    public final /* synthetic */ String f11306j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P01(T01 t01, String str) {
        super(1);
        this.f11305i = t01;
        this.f11306j = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC10386c11 abstractC10386c11 = (AbstractC10386c11) obj;
        AbstractC10379bz0.m10865q(abstractC10386c11, "it");
        T01 t01 = this.f11305i;
        AbstractC10379bz0.m10865q(t01, "args");
        String str = this.f11306j;
        AbstractC10379bz0.m10865q(str, "tag");
        abstractC10386c11.m10933h();
        abstractC10386c11.f22225c.m2065a(new C10060a11(t01, str));
        return Ti2.f14964a;
    }
}
