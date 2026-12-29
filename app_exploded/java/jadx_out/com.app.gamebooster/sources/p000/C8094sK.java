package p000;

import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* renamed from: sK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8094sK extends P32 implements Function1 {

    /* renamed from: f */
    public Serializable f56899f;

    /* renamed from: g */
    public int f56900g;

    /* renamed from: h */
    public final /* synthetic */ YE1 f56901h;

    /* renamed from: i */
    public final /* synthetic */ C0022AK f56902i;

    /* renamed from: j */
    public final /* synthetic */ WE1 f56903j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8094sK(YE1 ye1, C0022AK c0022ak, WE1 we1, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f56901h = ye1;
        this.f56902i = c0022ak;
        this.f56903j = we1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C8094sK(this.f56901h, this.f56902i, this.f56903j, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C8094sK) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r9 != r0) goto L30;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r8.f56900g
            WE1 r2 = r8.f56903j
            YE1 r3 = r8.f56901h
            r4 = 3
            r5 = 2
            AK r6 = r8.f56902i
            r7 = 1
            if (r1 == 0) goto L36
            if (r1 == r7) goto L2e
            if (r1 == r5) goto L26
            if (r1 != r4) goto L1e
            java.io.Serializable r0 = r8.f56899f
            r2 = r0
            WE1 r2 = (p000.WE1) r2
            p000.AbstractC13426uh0.m34954S(r9)
            goto L6d
        L1e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L26:
            java.io.Serializable r1 = r8.f56899f
            WE1 r1 = (p000.WE1) r1
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: androidx.datastore.core.CorruptionException -> L60
            goto L57
        L2e:
            java.io.Serializable r1 = r8.f56899f
            YE1 r1 = (p000.YE1) r1
            p000.AbstractC13426uh0.m34954S(r9)     // Catch: androidx.datastore.core.CorruptionException -> L60
            goto L45
        L36:
            p000.AbstractC13426uh0.m34954S(r9)
            r8.f56899f = r3     // Catch: androidx.datastore.core.CorruptionException -> L60
            r8.f56900g = r7     // Catch: androidx.datastore.core.CorruptionException -> L60
            java.lang.Object r9 = r6.m145i(r8)     // Catch: androidx.datastore.core.CorruptionException -> L60
            if (r9 != r0) goto L44
            goto L6c
        L44:
            r1 = r3
        L45:
            r1.f18428a = r9     // Catch: androidx.datastore.core.CorruptionException -> L60
            VU1 r9 = r6.m143g()     // Catch: androidx.datastore.core.CorruptionException -> L60
            r8.f56899f = r2     // Catch: androidx.datastore.core.CorruptionException -> L60
            r8.f56900g = r5     // Catch: androidx.datastore.core.CorruptionException -> L60
            java.lang.Integer r9 = r9.m7631a()     // Catch: androidx.datastore.core.CorruptionException -> L60
            if (r9 != r0) goto L56
            goto L6c
        L56:
            r1 = r2
        L57:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: androidx.datastore.core.CorruptionException -> L60
            int r9 = r9.intValue()     // Catch: androidx.datastore.core.CorruptionException -> L60
            r1.f16818a = r9     // Catch: androidx.datastore.core.CorruptionException -> L60
            goto L75
        L60:
            java.lang.Object r9 = r3.f18428a
            r8.f56899f = r2
            r8.f56900g = r4
            java.lang.Object r9 = r6.m146j(r9, r7, r8)
            if (r9 != r0) goto L6d
        L6c:
            return r0
        L6d:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r2.f16818a = r9
        L75:
            Ti2 r9 = p000.Ti2.f14964a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8094sK.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
