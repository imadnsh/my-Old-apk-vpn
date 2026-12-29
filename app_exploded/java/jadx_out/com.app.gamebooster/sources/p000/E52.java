package p000;

import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class E52 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public long f3135f;

    /* renamed from: g */
    public int f3136g;

    /* renamed from: h */
    public /* synthetic */ Object f3137h;

    /* renamed from: i */
    public final /* synthetic */ C9765Up1 f3138i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E52(C9765Up1 c9765Up1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f3138i = c9765Up1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        E52 e52 = new E52(this.f3138i, interfaceC8489yF);
        e52.f3137h = obj;
        return e52;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((E52) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0041 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x003f -> B:5:0x0042). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f3136g
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f3135f
            java.lang.Object r1 = r7.f3137h
            ql r1 = (p000.InterfaceC7978ql) r1
            p000.AbstractC13426uh0.m34954S(r8)
            goto L42
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            p000.AbstractC13426uh0.m34954S(r8)
            java.lang.Object r8 = r7.f3137h
            ql r8 = (p000.InterfaceC7978ql) r8
            Up1 r1 = r7.f3138i
            long r3 = r1.f15745b
            X32 r8 = (p000.X32) r8
            Bn2 r1 = r8.m8121m()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L34:
            r7.f3137h = r1
            r7.f3135f = r3
            r7.f3136g = r2
            r8 = 3
            java.lang.Object r8 = p000.AbstractC10402c62.m10986c(r1, r7, r8)
            if (r8 != r0) goto L42
            return r0
        L42:
            Up1 r8 = (p000.C9765Up1) r8
            long r5 = r8.f15745b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L34
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.E52.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
