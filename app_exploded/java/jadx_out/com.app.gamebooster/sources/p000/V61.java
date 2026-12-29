package p000;

import android.content.Context;
import com.app.gamebooster.turbomodule.widget.NativeWidgetModule;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V61 extends P32 implements Function2 {

    /* renamed from: f */
    public int f16039f;

    /* renamed from: g */
    public final /* synthetic */ NativeWidgetModule f16040g;

    /* renamed from: h */
    public final /* synthetic */ Context f16041h;

    /* renamed from: i */
    public final /* synthetic */ Js2 f16042i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V61(NativeWidgetModule nativeWidgetModule, Context context, Js2 js2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f16040g = nativeWidgetModule;
        this.f16041h = context;
        this.f16042i = js2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new V61(this.f16040g, this.f16041h, this.f16042i, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((V61) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b0, code lost:
    
        if (r11 == r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b2, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x002a, code lost:
    
        if (r11 == r0) goto L43;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r10.f16039f
            com.app.gamebooster.turbomodule.widget.NativeWidgetModule r2 = r10.f16040g
            android.content.Context r3 = r10.f16041h
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L15
            p000.AbstractC13426uh0.m34954S(r11)
            goto Lb3
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1d:
            p000.AbstractC13426uh0.m34954S(r11)
            goto L2e
        L21:
            p000.AbstractC13426uh0.m34954S(r11)
            r10.f16039f = r5
            java.lang.Object r11 = com.app.gamebooster.turbomodule.widget.NativeWidgetModule.access$refreshAllWidgets(r2, r3, r10)
            if (r11 != r0) goto L2e
            goto Lb2
        L2e:
            Js2 r11 = r10.f16042i
            java.util.List r11 = r11.f7483c
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r1 = 0
        L39:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto La8
            java.lang.Object r6 = r11.next()
            Ns2 r6 = (p000.Ns2) r6
            java.lang.String r7 = r6.f10503c
            boolean r7 = p000.AbstractC13814x12.m35599K0(r7)
            if (r7 != 0) goto L39
            java.lang.String r7 = r6.f10501a
            java.io.File r7 = p000.Ss2.m6800b(r3, r7)
            boolean r8 = r7.exists()
            if (r8 != 0) goto L39
            java.net.URL r8 = new java.net.URL     // Catch: java.lang.Throwable -> L93
            java.lang.String r6 = r6.f10503c     // Catch: java.lang.Throwable -> L93
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L93
            java.net.URLConnection r6 = r8.openConnection()     // Catch: java.lang.Throwable -> L93
            java.lang.String r8 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            p000.AbstractC10379bz0.m10863o(r6, r8)     // Catch: java.lang.Throwable -> L93
            java.net.HttpURLConnection r6 = (java.net.HttpURLConnection) r6     // Catch: java.lang.Throwable -> L93
            r8 = 15000(0x3a98, float:2.102E-41)
            r6.setConnectTimeout(r8)     // Catch: java.lang.Throwable -> L93
            r6.setReadTimeout(r8)     // Catch: java.lang.Throwable -> L93
            java.io.InputStream r8 = r6.getInputStream()     // Catch: java.lang.Throwable -> L93
            java.io.FileOutputStream r9 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L95
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L95
            java.io.FileOutputStream r7 = io.sentry.config.AbstractC7152a.m31041k(r9, r7)     // Catch: java.lang.Throwable -> L95
            p000.AbstractC10379bz0.m10862n(r8)     // Catch: java.lang.Throwable -> L97
            r9 = 8192(0x2000, float:1.14794E-41)
            p000.FB1.m2148T(r8, r7, r9)     // Catch: java.lang.Throwable -> L97
            r7.close()     // Catch: java.lang.Throwable -> L95
            r8.close()     // Catch: java.lang.Throwable -> L93
            r6.disconnect()     // Catch: java.lang.Throwable -> L93
            r1 = r5
            goto L39
        L93:
            r6 = move-exception
            goto La4
        L95:
            r6 = move-exception
            goto L9e
        L97:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L99
        L99:
            r9 = move-exception
            p000.AbstractC8978Ga2.m2713q(r7, r6)     // Catch: java.lang.Throwable -> L95
            throw r9     // Catch: java.lang.Throwable -> L95
        L9e:
            throw r6     // Catch: java.lang.Throwable -> L9f
        L9f:
            r7 = move-exception
            p000.AbstractC8978Ga2.m2713q(r8, r6)     // Catch: java.lang.Throwable -> L93
            throw r7     // Catch: java.lang.Throwable -> L93
        La4:
            p000.AbstractC13426uh0.m34972o(r6)
            goto L39
        La8:
            if (r1 == 0) goto Lb3
            r10.f16039f = r4
            java.lang.Object r11 = com.app.gamebooster.turbomodule.widget.NativeWidgetModule.access$refreshAllWidgets(r2, r3, r10)
            if (r11 != r0) goto Lb3
        Lb2:
            return r0
        Lb3:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.V61.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
