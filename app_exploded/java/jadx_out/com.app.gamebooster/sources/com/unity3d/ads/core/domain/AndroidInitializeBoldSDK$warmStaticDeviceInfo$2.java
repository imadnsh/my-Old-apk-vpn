package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$warmStaticDeviceInfo$2", m28806f = "AndroidInitializeBoldSDK.kt", m28807l = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidInitializeBoldSDK$warmStaticDeviceInfo$2 extends P32 implements Function2 {
    long J$0;
    int label;
    final /* synthetic */ AndroidInitializeBoldSDK this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidInitializeBoldSDK$warmStaticDeviceInfo$2(AndroidInitializeBoldSDK androidInitializeBoldSDK, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidInitializeBoldSDK;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidInitializeBoldSDK$warmStaticDeviceInfo$2(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidInitializeBoldSDK$warmStaticDeviceInfo$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r14.label
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            long r1 = r14.J$0
            p000.AbstractC13426uh0.m34954S(r15)     // Catch: java.lang.Throwable -> Lf java.util.concurrent.CancellationException -> L12
            goto L4f
        Lf:
            r0 = move-exception
            r15 = r0
            goto L4b
        L12:
            r0 = move-exception
            r15 = r0
            goto L7e
        L15:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1d:
            p000.AbstractC13426uh0.m34954S(r15)
            long r3 = p000.P11.m5486a()
            com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r15 = r14.this$0
            com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource r1 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getStaticDeviceInfoDataSource$p(r15)     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            com.unity3d.ads.core.data.repository.SessionRepository r15 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getSessionRepository$p(r15)     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            g51 r15 = r15.getNativeConfiguration()     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            ky0 r15 = r15.m29723p()     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            java.lang.String r5 = "getAdditionalStorePackagesList(...)"
            p000.AbstractC10379bz0.m10864p(r15, r5)     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            r14.J$0 = r3     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            r14.label = r2     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            java.lang.Object r15 = r1.fetch(r15, r14)     // Catch: java.util.concurrent.CancellationException -> L12 java.lang.Throwable -> L48
            if (r15 != r0) goto L46
            return r0
        L46:
            r1 = r3
            goto L4f
        L48:
            r0 = move-exception
            r15 = r0
            r1 = r3
        L4b:
            iI1 r15 = p000.AbstractC13426uh0.m34972o(r15)
        L4f:
            boolean r15 = r15 instanceof p000.C11411iI1
            Ti2 r0 = p000.Ti2.f14964a
            if (r15 == 0) goto L60
            com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r15 = r14.this$0
            java.util.concurrent.atomic.AtomicBoolean r15 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getWarmStarted$p(r15)
            r1 = 0
            r15.set(r1)
            return r0
        L60:
            com.unity3d.ads.core.domain.AndroidInitializeBoldSDK r15 = r14.this$0
            com.unity3d.ads.core.domain.SendDiagnosticEvent r3 = com.unity3d.ads.core.domain.AndroidInitializeBoldSDK.access$getSendDiagnosticEvent$p(r15)
            double r1 = p000.AbstractC0804Lz.m4585b(r1)
            java.lang.Double r5 = new java.lang.Double
            r5.<init>(r1)
            r12 = 252(0xfc, float:3.53E-43)
            r13 = 0
            java.lang.String r4 = "native_static_device_info_build_time"
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L7e:
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidInitializeBoldSDK$warmStaticDeviceInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
