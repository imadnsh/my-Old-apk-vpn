package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: hj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11311hj1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f46544f;

    /* renamed from: g */
    public /* synthetic */ Object f46545g;

    /* renamed from: h */
    public final /* synthetic */ C11637jj1 f46546h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11311hj1(C11637jj1 c11637jj1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f46546h = c11637jj1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11311hj1 c11311hj1 = new C11311hj1(this.f46546h, interfaceC8489yF);
        c11311hj1.f46545g = obj;
        return c11311hj1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11311hj1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x013b, code lost:
    
        if (r13 < 0) goto L61;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11311hj1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
