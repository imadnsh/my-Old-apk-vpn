package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SD1 extends P32 implements Function2 {

    /* renamed from: f */
    public WX0 f13750f;

    /* renamed from: g */
    public int f13751g;

    /* renamed from: h */
    public /* synthetic */ Object f13752h;

    /* renamed from: i */
    public final /* synthetic */ VD1 f13753i;

    /* renamed from: j */
    public final /* synthetic */ UD1 f13754j;

    /* renamed from: k */
    public final /* synthetic */ N11 f13755k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SD1(VD1 vd1, UD1 ud1, N11 n11, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f13753i = vd1;
        this.f13754j = ud1;
        this.f13755k = n11;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        SD1 sd1 = new SD1(this.f13753i, this.f13754j, this.f13755k, interfaceC8489yF);
        sd1.f13752h = obj;
        return sd1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SD1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.SD1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
