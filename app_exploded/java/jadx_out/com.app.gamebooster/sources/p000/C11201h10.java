package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: h10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11201h10 extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ int f45988i;

    /* renamed from: j */
    public final /* synthetic */ boolean f45989j;

    /* renamed from: k */
    public final /* synthetic */ Object f45990k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11201h10(boolean z, Object obj, int i) {
        super(1);
        this.f45988i = i;
        this.f45989j = z;
        this.f45990k = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f45988i;
        Object obj2 = this.f45990k;
        boolean z = this.f45989j;
        Ti2 ti2 = Ti2.f14964a;
        switch (i) {
            case 0:
                ((BI1) ((InterfaceC13592vi0) obj)).m501k(!z && ((Boolean) ((InterfaceC13254te0) obj2).invoke()).booleanValue());
                break;
            default:
                YP1 yp1 = (YP1) obj;
                if (!z) {
                    InterfaceC12711qF0[] interfaceC12711qF0Arr = WP1.f16935a;
                    yp1.mo100a(UP1.f15417i, ti2);
                }
                TV1 tv1 = new TV1((C10297bW1) obj2, 1);
                InterfaceC12711qF0[] interfaceC12711qF0Arr2 = WP1.f16935a;
                yp1.mo100a(JP1.f7113i, new C8543z2(null, tv1));
                break;
        }
        return ti2;
    }
}
