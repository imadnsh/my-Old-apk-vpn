package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: E7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0271E7 extends P32 implements Function1 {

    /* renamed from: f */
    public int f3139f;

    /* renamed from: g */
    public final /* synthetic */ C0335F7 f3140g;

    /* renamed from: h */
    public final /* synthetic */ float f3141h;

    /* renamed from: i */
    public final /* synthetic */ boolean f3142i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0271E7(C0335F7 c0335f7, float f, boolean z, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f3140g = c0335f7;
        this.f3141h = f;
        this.f3142i = z;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0271E7(this.f3140g, this.f3141h, this.f3142i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0271E7) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0093, code lost:
    
        if (r15.m4755e(r14, r0) == r2) goto L34;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0271E7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
