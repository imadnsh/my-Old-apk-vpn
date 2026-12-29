package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Im2 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f6599i;

    /* renamed from: j */
    public final /* synthetic */ C10174al0[] f6600j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Im2(C10174al0[] c10174al0Arr, int i) {
        super(2);
        this.f6599i = i;
        this.f6600j = c10174al0Arr;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6599i) {
            case 0:
                return Float.valueOf(R81.m6232h((AbstractC10674do1) obj, true, this.f6600j, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(R81.m6232h((AbstractC10674do1) obj, false, this.f6600j, ((Number) obj2).floatValue()));
        }
    }
}
