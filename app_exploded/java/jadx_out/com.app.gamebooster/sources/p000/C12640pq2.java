package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: pq2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12640pq2 extends P32 implements Function2 {

    /* renamed from: f */
    public C6523er f55124f;

    /* renamed from: g */
    public int f55125g;

    /* renamed from: h */
    public final /* synthetic */ Nq2 f55126h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12640pq2(Nq2 nq2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f55126h = nq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C12640pq2(this.f55126h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C12640pq2) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002e -> B:5:0x0031). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f55125g
            Nq2 r2 = r7.f55126h
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 != r3) goto L11
            er r1 = r7.f55124f
            p000.AbstractC13426uh0.m34954S(r8)
            goto L31
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            p000.AbstractC13426uh0.m34954S(r8)
            jr r8 = r2.f10477i
            r8.getClass()
            er r1 = new er
            r1.<init>(r8)
        L26:
            r7.f55124f = r1
            r7.f55125g = r3
            java.lang.Object r8 = r1.m29205a(r7)
            if (r8 != r0) goto L31
            return r0
        L31:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L5e
            java.lang.Object r8 = r1.m29206c()
            xq2 r8 = (p000.InterfaceC13944xq2) r8
            p000.Nq2.m5040b(r2, r8)     // Catch: java.lang.Exception -> L43
            goto L26
        L43:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to handle "
            r5.<init>(r6)
            r5.append(r8)
            java.lang.String r8 = r5.toString()
            java.lang.String r5 = "Softrouter service"
            int r8 = io.sentry.android.core.AbstractC6925S.m30752i(r5, r8, r4)
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r8)
            goto L26
        L5e:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12640pq2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
