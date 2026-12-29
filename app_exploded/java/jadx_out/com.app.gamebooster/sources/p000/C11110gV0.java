package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: gV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11110gV0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f45624f;

    /* renamed from: g */
    public final /* synthetic */ C11273hV0 f45625g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11110gV0(C11273hV0 c11273hV0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f45625g = c11273hV0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C11110gV0(this.f45625g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((C11110gV0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
        return EnumC1281TG.f14601a;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0030 -> B:8:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004d -> B:6:0x0050). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.f45624f
            r2 = 2
            r3 = 1
            hV0 r4 = r7.f45625g
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p000.AbstractC13426uh0.m34954S(r8)
            goto L50
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L2e
        L1e:
            p000.AbstractC13426uh0.m34954S(r8)
        L21:
            jr r8 = r4.f46325k
            if (r8 == 0) goto L2e
            r7.f45624f = r3
            java.lang.Object r8 = r8.mo129d(r7)
            if (r8 != r0) goto L2e
            goto L4f
        L2e:
            wo1 r8 = r4.f46320f
            if (r8 == 0) goto L21
            SB0 r8 = new SB0
            r1 = 13
            r8.<init>(r1)
            r7.f45624f = r2
            HG r1 = r7.get$context()
            N11 r1 = p000.IK1.m3480e0(r1)
            Ih0 r5 = new Ih0
            r6 = 2
            r5.<init>(r8, r6)
            java.lang.Object r8 = r1.mo4880i(r5, r7)
            if (r8 != r0) goto L50
        L4f:
            return r0
        L50:
            wo1 r8 = r4.f46320f
            if (r8 == 0) goto L21
            yo1 r8 = (p000.C14099yo1) r8
            r8.m36218d()
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11110gV0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
