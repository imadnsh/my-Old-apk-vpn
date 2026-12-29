package p000;

import java.util.LinkedHashMap;

/* renamed from: oh0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12447oh0 implements InterfaceC7661mD {

    /* renamed from: a */
    public static final C12447oh0 f54207a = new C12447oh0();

    /* renamed from: b */
    public static final C11537j41 f54208b = new C11537j41();

    /* renamed from: c */
    public static final LinkedHashMap f54209c = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33054a(android.content.Context r5, p000.InterfaceC12611ph0 r6, java.lang.String r7, p000.AbstractC0017AF r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof p000.C11793kh0
            if (r0 == 0) goto L13
            r0 = r8
            kh0 r0 = (p000.C11793kh0) r0
            int r1 = r0.f51069l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51069l = r1
            goto L18
        L13:
            kh0 r0 = new kh0
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f51067j
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f51069l
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            j41 r5 = r0.f51066i
            java.lang.String r7 = r0.f51065h
            ph0 r6 = r0.f51064g
            android.content.Context r0 = r0.f51063f
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = r5
            r5 = r0
            goto L4f
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            p000.AbstractC13426uh0.m34954S(r8)
            r0.f51063f = r5
            r0.f51064g = r6
            r0.f51065h = r7
            j41 r8 = p000.C12447oh0.f54208b
            r0.f51066i = r8
            r0.f51069l = r3
            java.lang.Object r0 = r8.m31419e(r0)
            if (r0 != r1) goto L4f
            return r1
        L4f:
            r0 = 0
            java.util.LinkedHashMap r1 = p000.C12447oh0.f54209c     // Catch: java.lang.Throwable -> L62
            r1.remove(r7)     // Catch: java.lang.Throwable -> L62
            java.io.File r5 = r6.mo10636a(r5, r7)     // Catch: java.lang.Throwable -> L62
            r5.delete()     // Catch: java.lang.Throwable -> L62
            r8.m31421g(r0)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L62:
            r5 = move-exception
            r8.m31421g(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12447oh0.m33054a(android.content.Context, ph0, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x006a, code lost:
    
        if (r10.m31419e(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {all -> 0x0090, blocks: (B:26:0x006d, B:28:0x0075), top: B:25:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33055b(android.content.Context r7, p000.InterfaceC12611ph0 r8, java.lang.String r9, p000.AbstractC0017AF r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof p000.C11956lh0
            if (r0 == 0) goto L13
            r0 = r10
            lh0 r0 = (p000.C11956lh0) r0
            int r1 = r0.f51734l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51734l = r1
            goto L18
        L13:
            lh0 r0 = new lh0
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f51732j
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f51734l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L57
            if (r2 == r4) goto L42
            if (r2 != r3) goto L3a
            java.io.Serializable r7 = r0.f51730h
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r8 = r0.f51729g
            kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
            java.lang.Object r9 = r0.f51728f
            java.lang.String r9 = (java.lang.String) r9
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.lang.Throwable -> L37
            goto L89
        L37:
            r7 = move-exception
            goto La1
        L3a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L42:
            j41 r7 = r0.f51731i
            java.io.Serializable r8 = r0.f51730h
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.f51729g
            ph0 r8 = (p000.InterfaceC12611ph0) r8
            java.lang.Object r2 = r0.f51728f
            android.content.Context r2 = (android.content.Context) r2
            p000.AbstractC13426uh0.m34954S(r10)
            r10 = r7
            r7 = r2
            goto L6d
        L57:
            p000.AbstractC13426uh0.m34954S(r10)
            r0.f51728f = r7
            r0.f51729g = r8
            r0.f51730h = r9
            j41 r10 = p000.C12447oh0.f54208b
            r0.f51731i = r10
            r0.f51734l = r4
            java.lang.Object r2 = r10.m31419e(r0)
            if (r2 != r1) goto L6d
            goto L85
        L6d:
            java.util.LinkedHashMap r2 = p000.C12447oh0.f54209c     // Catch: java.lang.Throwable -> L90
            java.lang.Object r4 = r2.get(r9)     // Catch: java.lang.Throwable -> L90
            if (r4 != 0) goto L93
            r0.f51728f = r9     // Catch: java.lang.Throwable -> L90
            r0.f51729g = r10     // Catch: java.lang.Throwable -> L90
            r0.f51730h = r2     // Catch: java.lang.Throwable -> L90
            r0.f51731i = r5     // Catch: java.lang.Throwable -> L90
            r0.f51734l = r3     // Catch: java.lang.Throwable -> L90
            java.lang.Object r7 = r8.mo10637b(r7, r9)     // Catch: java.lang.Throwable -> L90
            if (r7 != r1) goto L86
        L85:
            return r1
        L86:
            r8 = r10
            r10 = r7
            r7 = r2
        L89:
            r4 = r10
            TJ r4 = (p000.InterfaceC1284TJ) r4     // Catch: java.lang.Throwable -> L37
            r7.put(r9, r4)     // Catch: java.lang.Throwable -> L37
            goto L94
        L90:
            r7 = move-exception
            r8 = r10
            goto La1
        L93:
            r8 = r10
        L94:
            java.lang.String r7 = "null cannot be cast to non-null type androidx.datastore.core.DataStore<T of androidx.glance.state.GlanceState.getDataStore$lambda$2>"
            p000.AbstractC10379bz0.m10863o(r4, r7)     // Catch: java.lang.Throwable -> L37
            TJ r4 = (p000.InterfaceC1284TJ) r4     // Catch: java.lang.Throwable -> L37
            j41 r8 = (p000.C11537j41) r8
            r8.m31421g(r5)
            return r4
        La1:
            j41 r8 = (p000.C11537j41) r8
            r8.m31421g(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12447oh0.m33055b(android.content.Context, ph0, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:
    
        if (r9 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33056c(android.content.Context r6, p000.InterfaceC12611ph0 r7, java.lang.String r8, p000.AbstractC0017AF r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof p000.C12119mh0
            if (r0 == 0) goto L13
            r0 = r9
            mh0 r0 = (p000.C12119mh0) r0
            int r1 = r0.f52626h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f52626h = r1
            goto L18
        L13:
            mh0 r0 = new mh0
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.f52624f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f52626h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r9)
            return r9
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            p000.AbstractC13426uh0.m34954S(r9)
            goto L42
        L36:
            p000.AbstractC13426uh0.m34954S(r9)
            r0.f52626h = r4
            java.lang.Object r9 = r5.m33055b(r6, r7, r8, r0)
            if (r9 != r1) goto L42
            goto L50
        L42:
            TJ r9 = (p000.InterfaceC1284TJ) r9
            y90 r6 = r9.getData()
            r0.f52626h = r3
            java.lang.Object r6 = p000.C90.m1051C(r6, r0)
            if (r6 != r1) goto L51
        L50:
            return r1
        L51:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12447oh0.m33056c(android.content.Context, ph0, java.lang.String, AF):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (r10 == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m33057d(android.content.Context r6, p000.C10272bK0 r7, java.lang.String r8, p000.WI0 r9, p000.AbstractC0017AF r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof p000.C12282nh0
            if (r0 == 0) goto L13
            r0 = r10
            nh0 r0 = (p000.C12282nh0) r0
            int r1 = r0.f53385i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53385i = r1
            goto L18
        L13:
            nh0 r0 = new nh0
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.f53383g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f53385i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p000.AbstractC13426uh0.m34954S(r10)
            return r10
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            WI0 r9 = r0.f53382f
            p000.AbstractC13426uh0.m34954S(r10)
            goto L46
        L38:
            p000.AbstractC13426uh0.m34954S(r10)
            r0.f53382f = r9
            r0.f53385i = r4
            java.lang.Object r10 = r5.m33055b(r6, r7, r8, r0)
            if (r10 != r1) goto L46
            goto L53
        L46:
            TJ r10 = (p000.InterfaceC1284TJ) r10
            r6 = 0
            r0.f53382f = r6
            r0.f53385i = r3
            java.lang.Object r6 = r10.mo142a(r9, r0)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12447oh0.m33057d(android.content.Context, bK0, java.lang.String, WI0, AF):java.lang.Object");
    }
}
