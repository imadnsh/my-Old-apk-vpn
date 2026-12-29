package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Hy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9081Hy1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f6117f;

    /* renamed from: g */
    public final /* synthetic */ C9513Py1 f6118g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9081Hy1(C9513Py1 c9513Py1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6118g = c9513Py1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9081Hy1(this.f6118g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9081Hy1) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x002a, code lost:
    
        if (r2 == r0) goto L25;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r11.f6117f
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 2
            r4 = 1
            Py1 r7 = r11.f6118g
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            p000.AbstractC13426uh0.m34954S(r12)
            return r2
        L14:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1c:
            p000.AbstractC13426uh0.m34954S(r12)
            goto L2d
        L20:
            p000.AbstractC13426uh0.m34954S(r12)
            int r12 = p000.C9513Py1.f12072q
            r7.m5789b()
            r11.f6117f = r4
            if (r2 != r0) goto L2d
            goto L9a
        L2d:
            QA r12 = r7.f12081n
            r12.m32623T(r2)
            boolean r12 = r7.isWideColorGamutEnabled()
            if (r12 == 0) goto L41
            com.app.gamebooster.MainActivity r12 = r7.f12073f
            android.view.Window r12 = r12.getWindow()
            r12.setColorMode(r4)
        L41:
            android.os.Bundle r6 = r7.composeLaunchOptions()
            boolean r12 = p000.HA1.f5544a
            if (r12 == 0) goto L5c
            hz1 r12 = new hz1
            android.app.Activity r1 = r7.getPlainActivity()
            Gz1 r5 = r7.getReactHost()
            zy1 r8 = r7.f12074g
            r8.getMainComponentName()
            r12.<init>(r1, r5, r6)
            goto L73
        L5c:
            android.app.Activity r8 = r7.getPlainActivity()
            UA1 r9 = r7.getReactNativeHost()
            zy1 r12 = r7.f12074g
            r12.getMainComponentName()
            boolean r10 = r7.isFabricEnabled()
            yy1 r5 = new yy1
            r5.<init>(r6, r7, r8, r9, r10)
            r12 = r5
        L73:
            java.lang.Class<zy1> r1 = p000.C14291zy1.class
            java.lang.String r5 = "e"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r5)
            r1.setAccessible(r4)
            zy1 r4 = r7.f12074g
            r1.set(r4, r12)
            zy1 r12 = r7.f12074g
            java.lang.String r12 = r12.getMainComponentName()
            if (r12 == 0) goto L9b
            zy1 r12 = r7.f12074g
            java.lang.String r12 = r12.getMainComponentName()
            r11.f6117f = r3
            r1 = 0
            java.lang.Object r12 = p000.C9513Py1.m5787a(r7, r12, r1, r11)
            if (r12 != r0) goto L9b
        L9a:
            return r0
        L9b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9081Hy1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
