package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L72 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ float f8444i;

    /* renamed from: j */
    public final /* synthetic */ V31 f8445j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L72(float f, V31 v31) {
        super(1);
        this.f8444i = f;
        this.f8445j = v31;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = ((C12417oV1) obj).f54032a;
        float m33005d = C12417oV1.m33005d(j);
        float f = this.f8444i;
        float f2 = m33005d * f;
        float m33003b = C12417oV1.m33003b(j) * f;
        V31 v31 = this.f8445j;
        if (C12417oV1.m33005d(((C12417oV1) v31.getValue()).f54032a) != f2 || C12417oV1.m33003b(((C12417oV1) v31.getValue()).f54032a) != m33003b) {
            v31.setValue(new C12417oV1(AbstractC14007yB2.m36032i(f2, m33003b)));
        }
        return Ti2.f14964a;
    }
}
