package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V32 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16014f;

    /* renamed from: g */
    public final /* synthetic */ long f16015g;

    /* renamed from: h */
    public final /* synthetic */ X32 f16016h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V32(long j, X32 x32, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16015g = j;
        this.f16016h = x32;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new V32(this.f16015g, this.f16016h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((V32) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (p000.FB1.m2152Y(8, r10) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002b, code lost:
    
        if (p000.FB1.m2152Y(r4 - 8, r10) == r0) goto L15;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.f16014f
            r2 = 8
            long r4 = r10.f16015g
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L20
            if (r1 == r7) goto L1c
            if (r1 != r6) goto L14
            p000.AbstractC13426uh0.m34954S(r11)
            goto L37
        L14:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1c:
            p000.AbstractC13426uh0.m34954S(r11)
            goto L2e
        L20:
            p000.AbstractC13426uh0.m34954S(r11)
            long r8 = r4 - r2
            r10.f16014f = r7
            java.lang.Object r11 = p000.FB1.m2152Y(r8, r10)
            if (r11 != r0) goto L2e
            goto L36
        L2e:
            r10.f16014f = r6
            java.lang.Object r11 = p000.FB1.m2152Y(r2, r10)
            if (r11 != r0) goto L37
        L36:
            return r0
        L37:
            X32 r11 = r10.f16016h
            nu r11 = r11.f17383c
            if (r11 == 0) goto L49
            androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r0 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
            r0.<init>(r4)
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r0)
            r11.resumeWith(r0)
        L49:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.V32.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
