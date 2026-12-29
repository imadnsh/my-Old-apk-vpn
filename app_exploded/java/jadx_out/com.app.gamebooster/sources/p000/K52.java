package p000;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K52 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public C14217zZ1 f7630f;

    /* renamed from: g */
    public int f7631g;

    /* renamed from: h */
    public /* synthetic */ Object f7632h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC1218SG f7633i;

    /* renamed from: j */
    public final /* synthetic */ P32 f7634j;

    /* renamed from: k */
    public final /* synthetic */ Function1 f7635k;

    /* renamed from: l */
    public final /* synthetic */ C8851Dr1 f7636l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public K52(InterfaceC1218SG interfaceC1218SG, InterfaceC9040He0 interfaceC9040He0, Function1 function1, C8851Dr1 c8851Dr1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7633i = interfaceC1218SG;
        this.f7634j = (P32) interfaceC9040He0;
        this.f7635k = function1;
        this.f7636l = c8851Dr1;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        K52 k52 = new K52(this.f7633i, this.f7634j, this.f7635k, this.f7636l, interfaceC8489yF);
        k52.f7632h = obj;
        return k52;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((K52) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0077  */
    /* JADX WARN: Type inference failed for: r8v0, types: [He0, P32] */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.f7631g
            SG r2 = r10.f7633i
            r3 = 2
            r4 = 1
            Dr1 r5 = r10.f7636l
            r6 = 0
            if (r1 == 0) goto L2b
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r10.f7632h
            ZA0 r0 = (p000.ZA0) r0
            p000.AbstractC13426uh0.m34954S(r11)
            goto L73
        L19:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L21:
            zZ1 r1 = r10.f7630f
            java.lang.Object r4 = r10.f7632h
            ql r4 = (p000.InterfaceC7978ql) r4
            p000.AbstractC13426uh0.m34954S(r11)
            goto L50
        L2b:
            p000.AbstractC13426uh0.m34954S(r11)
            java.lang.Object r11 = r10.f7632h
            ql r11 = (p000.InterfaceC7978ql) r11
            uW r1 = p000.AbstractC10402c62.f22264a
            VG r1 = p000.EnumC1408VG.f16170d
            J52 r7 = new J52
            r7.<init>(r5, r6)
            zZ1 r1 = p000.AbstractC13263th0.m34687G(r2, r6, r1, r7, r4)
            r10.f7632h = r11
            r10.f7630f = r1
            r10.f7631g = r4
            r4 = 3
            java.lang.Object r4 = p000.AbstractC10402c62.m10986c(r11, r10, r4)
            if (r4 != r0) goto L4d
            goto L71
        L4d:
            r9 = r4
            r4 = r11
            r11 = r9
        L50:
            Up1 r11 = (p000.C9765Up1) r11
            r11.m7423a()
            uW r7 = p000.AbstractC10402c62.f22264a
            P32 r8 = r10.f7634j
            if (r8 == r7) goto L63
            G52 r7 = new G52
            r7.<init>(r8, r5, r11, r6)
            p000.AbstractC10402c62.m10989f(r2, r1, r7)
        L63:
            r10.f7632h = r1
            r10.f7630f = r6
            r10.f7631g = r3
            Np1 r11 = p000.EnumC9387Np1.f10456b
            java.lang.Object r11 = p000.AbstractC10402c62.m10991h(r4, r11, r10)
            if (r11 != r0) goto L72
        L71:
            return r0
        L72:
            r0 = r1
        L73:
            Up1 r11 = (p000.C9765Up1) r11
            if (r11 != 0) goto L80
            H52 r11 = new H52
            r11.<init>(r5, r6)
            p000.AbstractC10402c62.m10989f(r2, r0, r11)
            goto L97
        L80:
            r11.m7423a()
            I52 r1 = new I52
            r1.<init>(r5, r6)
            p000.AbstractC10402c62.m10989f(r2, r0, r1)
            long r0 = r11.f15746c
            sd1 r11 = new sd1
            r11.<init>(r0)
            kotlin.jvm.functions.Function1 r0 = r10.f7635k
            r0.invoke(r11)
        L97:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.K52.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
