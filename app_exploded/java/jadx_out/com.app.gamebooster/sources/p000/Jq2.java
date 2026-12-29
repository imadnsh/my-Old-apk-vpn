package p000;

import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Jq2 extends P32 implements Function1 {

    /* renamed from: f */
    public int f7454f;

    /* renamed from: g */
    public final /* synthetic */ Nq2 f7455g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jq2(Nq2 nq2, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f7455g = nq2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new Jq2(this.f7455g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((Jq2) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (r7 == p000.EnumC1281TG.f14601a) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r7 == p000.EnumC1281TG.f14601a) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062 A[RETURN] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.f7454f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p000.AbstractC13426uh0.m34954S(r7)
            return r2
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            p000.AbstractC13426uh0.m34954S(r7)
            Nq2 r7 = r6.f7455g
            r6.f7454f = r3
            java.lang.String r1 = "Softrouter service"
            r3 = 0
            P61 r4 = r7.f10470b     // Catch: java.lang.Exception -> L2a
            o30 r4 = r4.f11345a     // Catch: java.lang.Exception -> L2a
            java.lang.String r4 = com.app.gamebooster.Utils.getSimpleStatistics()     // Catch: java.lang.Exception -> L2a
            goto L31
        L2a:
            r4 = move-exception
            java.lang.String r5 = "getSimpleStatistics() error"
            io.sentry.android.core.AbstractC6925S.m30752i(r1, r5, r4)
            r4 = r3
        L31:
            if (r4 == 0) goto L57
            int r5 = r4.length()
            if (r5 != 0) goto L3a
            goto L57
        L3a:
            JU1 r1 = p000.Uv2.m7491Z(r4)     // Catch: org.json.JSONException -> L50
            KG r4 = r7.f10475g
            Kq2 r5 = new Kq2
            r5.<init>(r7, r1, r3)
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r4, r5, r6)
            TG r1 = p000.EnumC1281TG.f14601a
            if (r7 != r1) goto L4e
            goto L5f
        L4e:
            r7 = r2
            goto L5f
        L50:
            r7 = move-exception
            java.lang.String r3 = "Failed to parse simple statistics JSON"
            io.sentry.android.core.AbstractC6925S.m30752i(r1, r3, r7)
            goto L4e
        L57:
            java.lang.Object r7 = r7.m5043e(r6)
            TG r1 = p000.EnumC1281TG.f14601a
            if (r7 != r1) goto L4e
        L5f:
            if (r7 != r0) goto L62
            return r0
        L62:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Jq2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
