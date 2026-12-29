package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: ij1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11474ij1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f47281f;

    /* renamed from: g */
    public /* synthetic */ Object f47282g;

    /* renamed from: h */
    public final /* synthetic */ long f47283h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11474ij1(long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f47283h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11474ij1 c11474ij1 = new C11474ij1(this.f47283h, interfaceC8489yF);
        c11474ij1.f47282g = obj;
        return c11474ij1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11474ij1) create((A90) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0041, code lost:
    
        if (p000.FB1.m2152Y(r7.f47283h, r7) == r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if (r0.emit(r2, r7) == r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0041 -> B:11:0x0020). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f47282g
            A90 r0 = (p000.A90) r0
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r7.f47281f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1d
            if (r2 == r4) goto L19
            if (r2 != r3) goto L11
            goto L1d
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L37
        L1d:
            p000.AbstractC13426uh0.m34954S(r8)
        L20:
            HG r8 = r7.get$context()
            boolean r8 = p000.AbstractC13426uh0.m34939C(r8)
            Ti2 r2 = p000.Ti2.f14964a
            if (r8 == 0) goto L44
            r7.f47282g = r0
            r7.f47281f = r4
            java.lang.Object r8 = r0.emit(r2, r7)
            if (r8 != r1) goto L37
            goto L43
        L37:
            r7.f47282g = r0
            r7.f47281f = r3
            long r5 = r7.f47283h
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r7)
            if (r8 != r1) goto L20
        L43:
            return r1
        L44:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11474ij1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
