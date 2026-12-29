package com.unity3d.ads.core.data.datasource;

import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.services.core.properties.ApplicationContextProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C10207aw0;
import p000.C11411iI1;
import p000.C11537j41;
import p000.InterfaceC1218SG;
import p000.InterfaceC7640lu;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0096B¢\u0006\u0004\b\u0012\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m32050d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidInstallReferrerDataSource;", "Lcom/unity3d/ads/core/data/datasource/InstallReferrerDataSource;", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "contextProvider", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "LSG;", "scope", "<init>", "(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;LSG;)V", "Law0;", RemoteConfigComponent.FETCH_FILE_NAME, "(LyF;)Ljava/lang/Object;", "Llu;", "continuation", "LTi2;", "onError", "(Llu;)V", "invoke", "Lcom/unity3d/services/core/properties/ApplicationContextProvider;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "LSG;", "Lkotlinx/coroutines/sync/Mutex;", "fetchMutex", "Lkotlinx/coroutines/sync/Mutex;", "cachedReferrer", "Law0;", "", "fetched", "Z", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidInstallReferrerDataSource implements InstallReferrerDataSource {
    private static final long TIME_OUT_MS = 500;
    private volatile C10207aw0 cachedReferrer;
    private final ApplicationContextProvider contextProvider;
    private final Mutex fetchMutex;
    private volatile boolean fetched;
    private final InterfaceC1218SG scope;
    private final SendDiagnosticEvent sendDiagnosticEvent;

    public AndroidInstallReferrerDataSource(ApplicationContextProvider applicationContextProvider, SendDiagnosticEvent sendDiagnosticEvent, InterfaceC1218SG interfaceC1218SG) {
        AbstractC10379bz0.m10865q(applicationContextProvider, "contextProvider");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "scope");
        this.contextProvider = applicationContextProvider;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scope = interfaceC1218SG;
        this.fetchMutex = new C11537j41();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetch(p000.InterfaceC8489yF r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$1
            if (r2 == 0) goto L17
            r2 = r1
            com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$1 r2 = (com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$1 r2 = new com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L34
            if (r4 != r6) goto L2c
            p000.AbstractC13426uh0.m34954S(r1)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            goto L53
        L2c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L34:
            p000.AbstractC13426uh0.m34954S(r1)
            YX r1 = p000.C1691ZX.f19391b     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            dY r1 = p000.EnumC6439dY.f43421d     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            r7 = 500(0x1f4, double:2.47E-321)
            long r7 = p000.Y51.m8414U(r7, r1)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$2 r1 = new com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$fetch$2     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            r1.<init>(r0, r5)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            r2.label = r6     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            long r6 = p000.FB1.m2137I0(r7)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            java.lang.Object r1 = p000.C90.m1098l0(r6, r1, r2)     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            if (r1 != r3) goto L53
            return r3
        L53:
            aw0 r1 = (p000.C10207aw0) r1     // Catch: kotlinx.coroutines.TimeoutCancellationException -> L56
            return r1
        L56:
            HG r1 = r2.getContext()
            p000.AbstractC13426uh0.m34977v(r1)
            com.unity3d.ads.core.domain.SendDiagnosticEvent r6 = r0.sendDiagnosticEvent
            r15 = 254(0xfe, float:3.56E-43)
            r16 = 0
            java.lang.String r7 = "install_referral_fetch_timed_out"
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource.fetch(yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError(InterfaceC7640lu continuation) {
        Object m34972o;
        try {
            continuation.resumeWith(null);
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            return;
        }
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "install_referral_fetch_failed", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, TelnetCommand.DONT, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x005c, code lost:
    
        if (r8.m31419e(r0) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063 A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #1 {all -> 0x007b, blocks: (B:26:0x005f, B:28:0x0063), top: B:25:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlinx.coroutines.sync.Mutex] */
    @Override // com.unity3d.ads.core.data.datasource.InstallReferrerDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$1 r0 = (com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$1 r0 = new com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource$invoke$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r1 = r0.L$1
            com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource r1 = (com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource) r1
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.Mutex r0 = (kotlinx.coroutines.sync.Mutex) r0
            p000.AbstractC13426uh0.m34954S(r8)     // Catch: java.lang.Throwable -> L33
            goto L74
        L33:
            r8 = move-exception
            goto L89
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3d:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.sync.Mutex r2 = (kotlinx.coroutines.sync.Mutex) r2
            p000.AbstractC13426uh0.m34954S(r8)
            r8 = r2
            goto L5f
        L46:
            p000.AbstractC13426uh0.m34954S(r8)
            boolean r8 = r7.fetched
            if (r8 == 0) goto L50
            aw0 r8 = r7.cachedReferrer
            return r8
        L50:
            kotlinx.coroutines.sync.Mutex r8 = r7.fetchMutex
            r0.L$0 = r8
            r0.label = r4
            j41 r8 = (p000.C11537j41) r8
            java.lang.Object r2 = r8.m31419e(r0)
            if (r2 != r1) goto L5f
            goto L6f
        L5f:
            boolean r2 = r7.fetched     // Catch: java.lang.Throwable -> L7b
            if (r2 != 0) goto L80
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L7b
            r0.L$1 = r7     // Catch: java.lang.Throwable -> L7b
            r0.label = r3     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r0 = r7.fetch(r0)     // Catch: java.lang.Throwable -> L7b
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            r1 = r0
            r0 = r8
            r8 = r1
            r1 = r7
        L74:
            aw0 r8 = (p000.C10207aw0) r8     // Catch: java.lang.Throwable -> L33
            r1.cachedReferrer = r8     // Catch: java.lang.Throwable -> L33
            r7.fetched = r4     // Catch: java.lang.Throwable -> L33
            goto L81
        L7b:
            r0 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
            goto L89
        L80:
            r0 = r8
        L81:
            aw0 r8 = r7.cachedReferrer     // Catch: java.lang.Throwable -> L33
            j41 r0 = (p000.C11537j41) r0
            r0.m31421g(r5)
            return r8
        L89:
            j41 r0 = (p000.C11537j41) r0
            r0.m31421g(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.data.datasource.AndroidInstallReferrerDataSource.invoke(yF):java.lang.Object");
    }
}
