package p000;

import expo.modules.fetch.NativeResponse;
import kotlin.jvm.functions.Function2;
import okhttp3.Response;

/* renamed from: z61, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14153z61 extends P32 implements Function2 {

    /* renamed from: f */
    public Throwable f61629f;

    /* renamed from: g */
    public int f61630g;

    /* renamed from: h */
    public final /* synthetic */ Response f61631h;

    /* renamed from: i */
    public final /* synthetic */ NativeResponse f61632i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14153z61(Response response, NativeResponse nativeResponse, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61631h = response;
        this.f61632i = nativeResponse;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C14153z61(this.f61631h, this.f61632i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14153z61) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r10, r1, r9) == r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0096, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        if (expo.modules.fetch.NativeResponse.m29226c(r8, r10, r9) == r0) goto L33;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r9.f61630g
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 3
            r4 = 2
            r5 = 1
            okhttp3.Response r6 = r9.f61631h
            r7 = 0
            expo.modules.fetch.NativeResponse r8 = r9.f61632i
            if (r1 == 0) goto L2f
            if (r1 == r5) goto L29
            if (r1 == r4) goto L25
            if (r1 == r3) goto L1e
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            java.lang.Throwable r0 = r9.f61629f
            p000.AbstractC13426uh0.m34954S(r10)
            goto L98
        L25:
            p000.AbstractC13426uh0.m34954S(r10)
            goto L60
        L29:
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.lang.Throwable -> L2d
            goto L48
        L2d:
            r10 = move-exception
            goto L7d
        L2f:
            p000.AbstractC13426uh0.m34954S(r10)
            okhttp3.ResponseBody r10 = r6.body()
            if (r10 == 0) goto L99
            okio.BufferedSource r10 = r10.getSource()
            if (r10 != 0) goto L3f
            goto L99
        L3f:
            r9.f61630g = r5     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r10 = expo.modules.fetch.NativeResponse.m29226c(r8, r10, r9)     // Catch: java.lang.Throwable -> L2d
            if (r10 != r0) goto L48
            goto L96
        L48:
            r91 r10 = p000.C12859r91.f55981a
            AP r1 = p000.AbstractC0624JU.f7176a
            IO r1 = p000.ExecutorC0554IO.f6345b
            HG r10 = r10.plus(r1)
            y61 r1 = new y61
            r1.<init>(r6, r7)
            r9.f61630g = r4
            java.lang.Object r10 = p000.AbstractC13263th0.m34711c0(r10, r1, r9)
            if (r10 != r0) goto L60
            goto L96
        L60:
            fI1 r10 = r8.m29228d()
            fI1 r0 = p000.EnumC10922fI1.f44876f
            r1 = 0
            if (r10 != r0) goto L70
            java.lang.String r10 = "didComplete"
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r8.m29253b(r10, r0)
        L70:
            fI1 r10 = p000.EnumC10922fI1.f44875e
            r8.m29230f(r10)
            java.lang.String r10 = "readyForJSFinalization"
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r8.m29253b(r10, r0)
            return r2
        L7d:
            r91 r1 = p000.C12859r91.f55981a
            AP r2 = p000.AbstractC0624JU.f7176a
            IO r2 = p000.ExecutorC0554IO.f6345b
            HG r1 = r1.plus(r2)
            y61 r2 = new y61
            r2.<init>(r6, r7)
            r9.f61629f = r10
            r9.f61630g = r3
            java.lang.Object r1 = p000.AbstractC13263th0.m34711c0(r1, r2, r9)
            if (r1 != r0) goto L97
        L96:
            return r0
        L97:
            r0 = r10
        L98:
            throw r0
        L99:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C14153z61.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
