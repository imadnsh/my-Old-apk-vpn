package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Zk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10024Zk0 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f19553i;

    /* renamed from: j */
    public final /* synthetic */ C10174al0[] f19554j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10024Zk0(C10174al0[] c10174al0Arr, int i) {
        super(2);
        this.f19553i = i;
        this.f19554j = c10174al0Arr;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19553i) {
            case 0:
                return Float.valueOf(R81.m6232h((AbstractC10674do1) obj, true, this.f19554j, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(R81.m6232h((AbstractC10674do1) obj, false, this.f19554j, ((Number) obj2).floatValue()));
        }
    }
}
