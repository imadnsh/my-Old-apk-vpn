package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: hH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6683hH extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C7665mH f46203i;

    /* renamed from: j */
    public final /* synthetic */ long f46204j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6683hH(C7665mH c7665mH, long j) {
        super(1);
        this.f46203i = c7665mH;
        this.f46204j = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C6618gH c6618gH = (C6618gH) obj;
        AbstractC10379bz0.m10865q(c6618gH, "entry");
        C7597lH.f51452a.getClass();
        Long m32186a = C7597lH.m32186a(c6618gH, this.f46203i);
        return "name=" + c6618gH.f45494a + " bytes=" + c6618gH.f45496c + " ageMs=" + (m32186a != null ? Long.valueOf(this.f46204j - m32186a.longValue()) : "unknown");
    }
}
