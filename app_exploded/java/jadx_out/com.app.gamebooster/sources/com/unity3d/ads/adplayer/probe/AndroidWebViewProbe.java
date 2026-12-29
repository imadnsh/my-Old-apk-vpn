package com.unity3d.ads.adplayer.probe;

import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC1218SG;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018¨\u0006\u0019"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/probe/AndroidWebViewProbe;", "Lcom/unity3d/ads/adplayer/probe/WebViewProbe;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "LSG;", "sdkScope", "LKG;", "mainDispatcher", "ioDispatcher", "Lcom/unity3d/ads/core/log/Logger;", "logger", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LSG;LKG;LKG;Lcom/unity3d/ads/core/log/Logger;)V", "LTi2;", "runProbe", "(LyF;)Ljava/lang/Object;", "invoke", "()V", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "LSG;", "LKG;", "Lcom/unity3d/ads/core/log/Logger;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidWebViewProbe implements WebViewProbe {
    private final ApplicationContextProvider contextProvider;
    private final AbstractC0685KG ioDispatcher;
    private final Logger logger;
    private final AbstractC0685KG mainDispatcher;
    private final InterfaceC1218SG sdkScope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidWebViewProbe(ApplicationContextProvider applicationContextProvider, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC1218SG interfaceC1218SG, AbstractC0685KG abstractC0685KG, AbstractC0685KG abstractC0685KG2, Logger logger) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "sdkScope");
        AbstractC10379bz0.m10865q(abstractC0685KG, "mainDispatcher");
        AbstractC10379bz0.m10865q(abstractC0685KG2, "ioDispatcher");
        AbstractC10379bz0.m10865q(logger, "logger");
        this.contextProvider = applicationContextProvider;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.sdkScope = interfaceC1218SG;
        this.mainDispatcher = abstractC0685KG;
        this.ioDispatcher = abstractC0685KG2;
        this.logger = logger;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|(9:88|(1:(1:(7:92|93|94|95|(1:60)|(1:62)|33)(2:99|100))(7:101|102|103|104|(1:28)|(2:30|31)|33))(4:109|110|111|112)|108|50|51|(1:55)|56|(4:58|(0)|(0)|33)|66)(4:8|9|10|(3:77|78|79)(8:12|14|15|16|17|18|(1:20)|66))|21|22|(1:24)(1:35)|25))|118|6|(0)(0)|21|22|(0)(0)|25|(2:(0)|(1:40))) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0106, code lost:
    
        if (p000.AbstractC13263th0.m34711c0(r6, r8, r2) != r3) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ee, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ef, code lost:
    
        r10 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00eb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ec, code lost:
    
        r14 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e1 A[Catch: all -> 0x00eb, CancellationException -> 0x00ee, TryCatch #13 {CancellationException -> 0x00ee, all -> 0x00eb, blocks: (B:22:0x00dd, B:24:0x00e1, B:25:0x00f4), top: B:21:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012d A[Catch: all -> 0x013c, TryCatch #13 {all -> 0x013c, blocks: (B:51:0x0125, B:53:0x012d, B:55:0x0133, B:56:0x013f), top: B:50:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0076  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object runProbe(p000.InterfaceC8489yF r17) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.probe.AndroidWebViewProbe.runProbe(yF):java.lang.Object");
    }

    @Override // com.unity3d.ads.adplayer.probe.WebViewProbe
    public void invoke() {
        AbstractC13263th0.m34687G(this.sdkScope, this.mainDispatcher, null, new AndroidWebViewProbe$invoke$1(this, null), 2);
    }
}
