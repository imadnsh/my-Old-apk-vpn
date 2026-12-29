package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Pb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C9466Pb1 extends P32 implements Function2 {

    /* renamed from: f */
    public String f11673f;

    /* renamed from: g */
    public boolean f11674g;

    /* renamed from: h */
    public int f11675h;

    /* renamed from: i */
    public final /* synthetic */ String f11676i;

    /* renamed from: j */
    public final /* synthetic */ boolean f11677j;

    /* renamed from: k */
    public final /* synthetic */ boolean f11678k;

    /* renamed from: l */
    public final /* synthetic */ C12920rb1 f11679l;

    /* renamed from: m */
    public final /* synthetic */ int f11680m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9466Pb1(String str, boolean z, boolean z2, C12920rb1 c12920rb1, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f11676i = str;
        this.f11677j = z;
        this.f11678k = z2;
        this.f11679l = c12920rb1;
        this.f11680m = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9466Pb1(this.f11676i, this.f11677j, this.f11678k, this.f11679l, this.f11680m, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9466Pb1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0088  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r9.f11675h
            boolean r2 = r9.f11677j
            rb1 r3 = r9.f11679l
            r4 = 0
            java.lang.String r5 = r9.f11676i
            r6 = 1
            if (r1 == 0) goto L20
            if (r1 != r6) goto L18
            boolean r0 = r9.f11674g
            java.lang.String r1 = r9.f11673f
            p000.AbstractC13426uh0.m34954S(r10)
            goto L4c
        L18:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L20:
            p000.AbstractC13426uh0.m34954S(r10)
            r10 = 0
            if (r5 == 0) goto L66
            java.lang.String r1 = "os_group_undefined"
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L31
            java.lang.String r7 = "group_id IS NULL"
            goto L37
        L31:
            java.lang.String[] r10 = new java.lang.String[r6]
            r10[r4] = r5
            java.lang.String r7 = "group_id = ?"
        L37:
            if (r2 != 0) goto L76
            boolean r8 = r9.f11678k
            if (r8 != 0) goto L76
            r9.f11673f = r7
            r9.f11674g = r1
            r9.f11675h = r6
            java.lang.Object r10 = r3.m33842c(r5, r4, r9)
            if (r10 != r0) goto L4a
            return r0
        L4a:
            r0 = r1
            r1 = r7
        L4c:
            java.lang.String r10 = java.lang.String.valueOf(r10)
            java.lang.String r7 = " AND android_notification_id = ?"
            java.lang.String r7 = p000.AbstractC0804Lz.m4593j(r1, r7)
            if (r0 == 0) goto L5e
            java.lang.String[] r0 = new java.lang.String[r6]
            r0[r4] = r10
        L5c:
            r10 = r0
            goto L76
        L5e:
            r0 = 2
            java.lang.String[] r0 = new java.lang.String[r0]
            r0[r4] = r5
            r0[r6] = r10
            goto L5c
        L66:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "android_notification_id = "
            r0.<init>(r1)
            int r1 = r9.f11680m
            r0.append(r1)
            java.lang.String r7 = r0.toString()
        L76:
            android.content.ContentValues r0 = new android.content.ContentValues
            r0.<init>()
            if (r2 == 0) goto L88
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r6)
            java.lang.String r2 = "dismissed"
            r0.put(r2, r1)
            goto L92
        L88:
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r6)
            java.lang.String r2 = "opened"
            r0.put(r2, r1)
        L92:
            km0 r1 = r3.f56228c
            LK r1 = (p000.C0760LK) r1
            Ec1 r1 = r1.m4331a()
            java.lang.String r2 = "notification"
            r1.m1923C(r2, r0, r7, r10)
            Zl0 r10 = r3.f56230e
            Ml r10 = (p000.C0854Ml) r10
            r10.m4776b()
            Ti2 r10 = p000.Ti2.f14964a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9466Pb1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
