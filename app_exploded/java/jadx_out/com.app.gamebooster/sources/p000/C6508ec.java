package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: ec */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6508ec extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f44262i = 0;

    /* renamed from: j */
    public final /* synthetic */ C10645de2 f44263j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC11202h11 f44264k;

    /* renamed from: l */
    public final /* synthetic */ Function1 f44265l;

    /* renamed from: m */
    public final /* synthetic */ C8352wB f44266m;

    /* renamed from: n */
    public final /* synthetic */ int f44267n;

    /* renamed from: o */
    public final /* synthetic */ Object f44268o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6508ec(C10645de2 c10645de2, InterfaceC11202h11 interfaceC11202h11, C11952lf2 c11952lf2, Function1 function1, C8352wB c8352wB, int i) {
        super(2);
        this.f44263j = c10645de2;
        this.f44264k = interfaceC11202h11;
        this.f44268o = c11952lf2;
        this.f44265l = function1;
        this.f44266m = c8352wB;
        this.f44267n = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44262i) {
            case 0:
                ((Number) obj2).intValue();
                Function1 function1 = (Function1) this.f44268o;
                AbstractC6575fc.m29489a(this.f44263j, this.f44264k, this.f44265l, function1, this.f44266m, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f44267n | 1));
                break;
            default:
                ((Number) obj2).intValue();
                C11952lf2 c11952lf2 = (C11952lf2) this.f44268o;
                C90.m1077b(this.f44263j, this.f44264k, c11952lf2, this.f44265l, this.f44266m, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f44267n | 1));
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6508ec(C10645de2 c10645de2, InterfaceC11202h11 interfaceC11202h11, Function1 function1, Function1 function12, C8352wB c8352wB, int i) {
        super(2);
        this.f44263j = c10645de2;
        this.f44264k = interfaceC11202h11;
        this.f44265l = function1;
        this.f44268o = function12;
        this.f44266m = c8352wB;
        this.f44267n = i;
    }
}
