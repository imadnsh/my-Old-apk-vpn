package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: mr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12150mr1 extends P32 implements Function1 {

    /* renamed from: f */
    public long f52792f;

    /* renamed from: g */
    public int f52793g;

    /* renamed from: h */
    public final /* synthetic */ C11987lr1 f52794h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12150mr1(C11987lr1 c11987lr1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f52794h = c11987lr1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C12150mr1(this.f52794h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((C12150mr1) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0121, code lost:
    
        if (p000.FB1.m2152Y(r5, r12) == r0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0127, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0136, code lost:
    
        if (r13.f14158a.mo129d(r12) == r0) goto L75;
     */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0136 -> B:8:0x0035). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12150mr1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
