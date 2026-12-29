package p000;

import com.app.gamebooster.turbomodule.dnsoptimizer.NativeDnsOptimizerModule;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J51 extends P32 implements Function2 {

    /* renamed from: f */
    public final /* synthetic */ NativeDnsOptimizerModule f6836f;

    /* renamed from: g */
    public final /* synthetic */ Function1 f6837g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J51(NativeDnsOptimizerModule nativeDnsOptimizerModule, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6836f = nativeDnsOptimizerModule;
        this.f6837g = function1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new J51(this.f6836f, this.f6837g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        J51 j51 = (J51) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        j51.invokeSuspend(ti2);
        return ti2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r5 != 254) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r5 > 31) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b4, code lost:
    
        if ((r14 & 192) != 128) goto L49;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.J51.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
