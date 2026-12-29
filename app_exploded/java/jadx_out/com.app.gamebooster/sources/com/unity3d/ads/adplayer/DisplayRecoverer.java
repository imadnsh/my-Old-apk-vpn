package com.unity3d.ads.adplayer;

import android.content.Context;
import android.content.Intent;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import org.apache.commons.net.ftp.FTPReply;
import org.json.JSONObject;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8264us;
import p000.C11574jI1;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.S31;
import p000.Ti2;
import p000.W90;

@Metadata(m32049d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 @2\u00020\u0001:\u0001@BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001c0&2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010,\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0018\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b/\u0010\u0017J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/DisplayRecoverer;", "", "", "opportunityId", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/FocusRepository;", "focusRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Landroid/content/Context;", "context", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "orientationRepository", "Lcom/unity3d/ads/adplayer/AndroidShowOptions;", "showOptions", "<init>", "(Ljava/lang/String;Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/FocusRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Landroid/content/Context;Lcom/unity3d/ads/core/data/repository/OrientationRepository;Lcom/unity3d/ads/adplayer/AndroidShowOptions;)V", "", "taskRemoved", "attemptDisplayRecovery", "(ZLyF;)Ljava/lang/Object;", "", "maxBackgroundAgeMs", "()J", "reason", "LTi2;", C5126m4.g.f35853e, "(Ljava/lang/String;)V", "providedContext", "", "intentFlags", "Landroid/content/Intent;", "getIntent", "(Landroid/content/Context;I)Landroid/content/Intent;", "startContext", "LjI1;", "launchDisplay-IoAF18A", "(Landroid/content/Context;)Ljava/lang/Object;", "launchDisplay", "LSG;", "scope", "start", "(LSG;)V", "sdkAlreadyDestroyed", "handleExternalDestroy", "stop", "()V", "Ljava/lang/String;", "Lcom/unity3d/ads/core/data/model/AdObject;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/FocusRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Landroid/content/Context;", "Lcom/unity3d/ads/core/data/repository/OrientationRepository;", "Lcom/unity3d/ads/adplayer/AndroidShowOptions;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "incidentInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicLong;", "displayHiddenAtMs", "Ljava/util/concurrent/atomic/AtomicLong;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DisplayRecoverer {
    public static final long DEFAULT_MAX_BACKGROUND_AGE_MS = 30000;
    public static final String EXTRA_RECOVERY_REATTACH = "isRecoveryReattach";
    private static final long RECOVERY_TIMEOUT_MS = 5000;
    private final AdObject adObject;
    private final Context context;
    private final AtomicLong displayHiddenAtMs;
    private final FocusRepository focusRepository;
    private final AtomicBoolean incidentInProgress;
    private final String opportunityId;
    private final OrientationRepository orientationRepository;
    private final SendDiagnosticEvent sendDiagnosticEvent;
    private final SessionRepository sessionRepository;
    private final AndroidShowOptions showOptions;

    public DisplayRecoverer(String str, AdObject adObject, SessionRepository sessionRepository, FocusRepository focusRepository, SendDiagnosticEvent sendDiagnosticEvent, Context context, OrientationRepository orientationRepository, AndroidShowOptions androidShowOptions) {
        AbstractC10379bz0.m10865q(str, "opportunityId");
        AbstractC10379bz0.m10865q(sessionRepository, "sessionRepository");
        AbstractC10379bz0.m10865q(focusRepository, "focusRepository");
        AbstractC10379bz0.m10865q(sendDiagnosticEvent, "sendDiagnosticEvent");
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(orientationRepository, "orientationRepository");
        AbstractC10379bz0.m10865q(androidShowOptions, "showOptions");
        this.opportunityId = str;
        this.adObject = adObject;
        this.sessionRepository = sessionRepository;
        this.focusRepository = focusRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.context = context;
        this.orientationRepository = orientationRepository;
        this.showOptions = androidShowOptions;
        this.incidentInProgress = new AtomicBoolean(false);
        this.displayHiddenAtMs = new AtomicLong(0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c5, code lost:
    
        if (r1 == r3) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008d, code lost:
    
        if (r1 == r3) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object attemptDisplayRecovery(boolean r22, p000.InterfaceC8489yF r23) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer.attemptDisplayRecovery(boolean, yF):java.lang.Object");
    }

    private final void fail(String reason) {
        SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, "native_show_display_recovery_failure", (Double) null, AbstractC0804Lz.m4599p("reason", reason), (Map) null, this.adObject, (Integer) null, (AbstractC8264us) null, (MediationInfo) null, FTPReply.SECURITY_DATA_EXCHANGE_COMPLETE, (Object) null);
    }

    private final Intent getIntent(Context providedContext, int intentFlags) {
        Intent intent = new Intent(providedContext, (Class<?>) FullScreenWebViewDisplay.class);
        intent.putExtra("opportunityId", this.opportunityId);
        Map<String, Object> unityAdsShowOptions = this.showOptions.getUnityAdsShowOptions();
        if (unityAdsShowOptions != null) {
            intent.putExtra("showOptions", new JSONObject(unityAdsShowOptions).toString());
        }
        intent.addFlags(intentFlags);
        intent.putExtra(C5126m4.i.f35979n, ((Number) this.orientationRepository.getResumedActivityOrientation().getValue()).intValue());
        intent.putExtra(EXTRA_RECOVERY_REATTACH, true);
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: launchDisplay-IoAF18A, reason: not valid java name */
    public final Object m36805launchDisplayIoAF18A(Context startContext) {
        Object m34972o;
        Object obj = Ti2.f14964a;
        int m29715I = this.sessionRepository.getNativeConfiguration().m29715I();
        Integer valueOf = Integer.valueOf(m29715I);
        if (m29715I == 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 268500992;
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(startContext, getIntent(startContext, intValue));
            m34972o = obj;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            return m34972o;
        }
        try {
        } catch (Throwable th2) {
            obj = AbstractC13426uh0.m34972o(th2);
        }
        if (intValue == 268500992) {
            throw m31478a;
        }
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(startContext, getIntent(startContext, 268500992));
        return obj;
    }

    private final long maxBackgroundAgeMs() {
        int m28720x = this.sessionRepository.getFeatureFlags().m28720x();
        Integer valueOf = Integer.valueOf(m28720x);
        if (m28720x == 0) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : DEFAULT_MAX_BACKGROUND_AGE_MS;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
        p0.startActivity(p1);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|1|(2:3|(11:5|6|7|(1:(1:10)(2:25|26))(2:27|(2:29|30)(7:31|(2:33|(1:35))|24|(1:15)|16|17|(2:19|20)(1:22)))|11|(5:13|(0)|16|17|(0)(0))|24|(0)|16|17|(0)(0)))|40|6|7|(0)(0)|11|(0)|24|(0)|16|17|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x002e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x002c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        r0 = p000.AbstractC13426uh0.m34972o(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007a A[Catch: all -> 0x002c, CancellationException -> 0x002e, TryCatch #2 {CancellationException -> 0x002e, all -> 0x002c, blocks: (B:10:0x0028, B:11:0x006e, B:15:0x007a, B:16:0x0081, B:31:0x0046, B:33:0x0065), top: B:7:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleExternalDestroy(boolean r19, p000.InterfaceC8489yF r20) {
        /*
            r18 = this;
            r1 = r18
            r0 = r20
            boolean r2 = r0 instanceof com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1
            if (r2 == 0) goto L17
            r2 = r0
            com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1 r2 = (com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1 r2 = new com.unity3d.ads.adplayer.DisplayRecoverer$handleExternalDestroy$1
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.result
            TG r3 = p000.EnumC1281TG.f14601a
            int r4 = r2.label
            r5 = 0
            r6 = 1
            if (r4 == 0) goto L38
            if (r4 != r6) goto L30
            p000.AbstractC13426uh0.m34954S(r0)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            goto L6e
        L2c:
            r0 = move-exception
            goto L86
        L2e:
            r0 = move-exception
            goto L92
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L38:
            p000.AbstractC13426uh0.m34954S(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.incidentInProgress
            boolean r0 = r0.compareAndSet(r5, r6)
            if (r0 != 0) goto L46
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L46:
            com.unity3d.ads.core.domain.SendDiagnosticEvent r7 = access$getSendDiagnosticEvent$p(r1)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            java.lang.String r8 = "native_show_display_external_destroy"
            com.unity3d.ads.core.data.model.AdObject r12 = access$getAdObject$p(r1)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            r16 = 238(0xee, float:3.34E-43)
            r17 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            com.unity3d.ads.core.domain.SendDiagnosticEvent.DefaultImpls.invoke$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            com.unity3d.ads.adplayer.AdTaskRemovalDetectionService$Companion r0 = com.unity3d.ads.adplayer.AdTaskRemovalDetectionService.INSTANCE     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            boolean r0 = r0.consumeTaskRemoved()     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            if (r19 != 0) goto L77
            r2.label = r6     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            java.lang.Object r0 = access$attemptDisplayRecovery(r1, r0, r2)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            if (r0 != r3) goto L6e
            return r3
        L6e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            if (r0 == 0) goto L77
            goto L78
        L77:
            r6 = r5
        L78:
            if (r6 == 0) goto L81
            java.util.concurrent.atomic.AtomicBoolean r0 = access$getIncidentInProgress$p(r1)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            r0.set(r5)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
        L81:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Throwable -> L2c java.util.concurrent.CancellationException -> L2e
            goto L8a
        L86:
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r0)
        L8a:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r3 = r0 instanceof p000.C11411iI1
            if (r3 == 0) goto L91
            r0 = r2
        L91:
            return r0
        L92:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer.handleExternalDestroy(boolean, yF):java.lang.Object");
    }

    public final void start(InterfaceC1218SG scope) {
        AbstractC10379bz0.m10865q(scope, "scope");
        final S31 displayMessages = AndroidFullscreenWebViewAdPlayer.INSTANCE.getDisplayMessages();
        final InterfaceC13999y90 interfaceC13999y90 = new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2 */
            public static final class C57162<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2", m28806f = "DisplayRecoverer.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C57162.this.emit(null, this);
                    }
                }

                public C57162(A90 a90) {
                    this.$this_unsafeFlow = a90;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, p000.InterfaceC8489yF r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1.C57162.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2$1 r0 = (com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1.C57162.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2$1 r0 = new com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r6)
                        goto L41
                    L27:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r6)
                        A90 r6 = r4.$this_unsafeFlow
                        boolean r2 = r5 instanceof com.unity3d.ads.adplayer.DisplayMessage.VisibilityChanged
                        if (r2 == 0) goto L41
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L41
                        return r1
                    L41:
                        Ti2 r5 = p000.Ti2.f14964a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filterIsInstance$1.C57162.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57162(a90), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
        C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2 */
            public static final class C57152<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ DisplayRecoverer this$0;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2", m28806f = "DisplayRecoverer.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C57152.this.emit(null, this);
                    }
                }

                public C57152(A90 a90, DisplayRecoverer displayRecoverer) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = displayRecoverer;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1.C57152.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2$1 r0 = (com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1.C57152.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2$1 r0 = new com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r7)
                        goto L50
                    L27:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r7)
                        A90 r7 = r5.$this_unsafeFlow
                        r2 = r6
                        com.unity3d.ads.adplayer.DisplayMessage$VisibilityChanged r2 = (com.unity3d.ads.adplayer.DisplayMessage.VisibilityChanged) r2
                        java.lang.String r2 = r2.getOpportunityId()
                        com.unity3d.ads.adplayer.DisplayRecoverer r4 = r5.this$0
                        java.lang.String r4 = com.unity3d.ads.adplayer.DisplayRecoverer.access$getOpportunityId$p(r4)
                        boolean r2 = p000.AbstractC10379bz0.m10859k(r2, r4)
                        if (r2 == 0) goto L50
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L50
                        return r1
                    L50:
                        Ti2 r6 = p000.Ti2.f14964a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.DisplayRecoverer$start$$inlined$filter$1.C57152.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C57152(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new DisplayRecoverer$start$2(this, null), 2), scope);
    }

    public final void stop() {
        AdTaskRemovalDetectionService.INSTANCE.stop(this.context);
    }
}
