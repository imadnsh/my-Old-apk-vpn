package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Tt0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9718Tt0 extends P32 implements Function1 {

    /* renamed from: f */
    public int f15053f;

    /* renamed from: g */
    public final /* synthetic */ C10361bt0 f15054g;

    /* renamed from: h */
    public final /* synthetic */ C9986Ys0 f15055h;

    /* renamed from: i */
    public final /* synthetic */ C9502Pt0 f15056i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9718Tt0(C10361bt0 c10361bt0, C9986Ys0 c9986Ys0, C9502Pt0 c9502Pt0, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f15054g = c10361bt0;
        this.f15055h = c9986Ys0;
        this.f15056i = c9502Pt0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C9718Tt0(this.f15054g, this.f15055h, this.f15056i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C9718Tt0) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (p000.C9502Pt0.m5727v(r5, r3, r8, r7) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0036, code lost:
    
        if (p000.C9502Pt0.m5731z(r5, r3, r6, r7) == r0) goto L19;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f15053f
            r2 = 1
            Ys0 r3 = r7.f15055h
            r4 = 2
            Pt0 r5 = r7.f15056i
            bt0 r6 = r7.f15054g
            if (r1 == 0) goto L22
            if (r1 == r2) goto L1e
            if (r1 != r4) goto L16
            p000.AbstractC13426uh0.m34954S(r8)
            goto L44
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L39
        L22:
            p000.AbstractC13426uh0.m34954S(r8)
            boolean r8 = r3.f18873i
            if (r8 == 0) goto L2b
            r8 = 0
            goto L2e
        L2b:
            r3.f18873i = r2
            r8 = r2
        L2e:
            r6.f22085h = r8
            r7.f15053f = r2
            java.lang.Object r8 = p000.C9502Pt0.m5731z(r5, r3, r6, r7)
            if (r8 != r0) goto L39
            goto L43
        L39:
            java.util.ArrayList r8 = r6.f22083f
            r7.f15053f = r4
            java.lang.Object r8 = p000.C9502Pt0.m5727v(r5, r3, r8, r7)
            if (r8 != r0) goto L44
        L43:
            return r0
        L44:
            p000.C9502Pt0.m5729x(r5, r6)
            qt0 r8 = r6.f22084g
            java.util.ArrayList r0 = r6.f22082e
            r1 = 0
            if (r8 == 0) goto L61
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "InAppMessagesManager.logInAppMessagePreviewActions: Tags detected inside of the action click payload, ignoring because action came from IAM preview:: "
            r8.<init>(r2)
            qt0 r2 = r6.f22084g
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            p000.PS0.m5634a(r8, r1)
        L61:
            int r8 = r0.size()
            if (r8 <= 0) goto L78
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "InAppMessagesManager.logInAppMessagePreviewActions: Outcomes detected inside of the action click payload, ignoring because action came from IAM preview: "
            r8.<init>(r2)
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            p000.PS0.m5634a(r8, r1)
        L78:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9718Tt0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
