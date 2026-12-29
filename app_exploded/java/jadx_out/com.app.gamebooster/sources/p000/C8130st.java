package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: st */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8130st extends C8467xv {

    /* renamed from: f */
    public final P32 f57291f;

    /* JADX WARN: Multi-variable type inference failed */
    public C8130st(Function2 function2, InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        super(function2, interfaceC0481HG, i, enumC6392cr);
        this.f57291f = (P32) function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // p000.C8467xv, p000.AbstractC8398wv
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo927e(p000.InterfaceC14273zs1 r5, p000.InterfaceC8489yF r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p000.C8066rt
            if (r0 == 0) goto L13
            r0 = r6
            rt r0 = (p000.C8066rt) r0
            int r1 = r0.f56513i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56513i = r1
            goto L1a
        L13:
            rt r0 = new rt
            AF r6 = (p000.AbstractC0017AF) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.f56511g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f56513i
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            zs1 r5 = r0.f56510f
            p000.AbstractC13426uh0.m34954S(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p000.AbstractC13426uh0.m34954S(r6)
            r0.f56510f = r5
            r0.f56513i = r3
            java.lang.Object r6 = super.mo927e(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            ws1 r5 = (p000.C13786ws1) r5
            jr r5 = r5.f59996d
            boolean r5 = r5.m31810y()
            if (r5 == 0) goto L4e
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L4e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8130st.mo927e(zs1, yF):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.C8467xv, p000.AbstractC8398wv
    /* renamed from: f */
    public final AbstractC8398wv mo928f(InterfaceC0481HG interfaceC0481HG, int i, EnumC6392cr enumC6392cr) {
        return new C8130st(this.f57291f, interfaceC0481HG, i, enumC6392cr);
    }
}
