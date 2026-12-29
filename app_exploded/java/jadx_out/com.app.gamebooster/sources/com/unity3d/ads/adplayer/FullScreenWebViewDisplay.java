package com.unity3d.ads.adplayer;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import com.ironsource.C5126m4;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import com.unity3d.ads.adplayer.AdTaskRemovalDetectionService;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.JSONObjectExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.p020di.IServiceComponent;
import com.unity3d.services.core.p020di.IServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import org.json.JSONObject;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0810M4;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC10853et2;
import p000.AbstractC13019s81;
import p000.AbstractC13100sh0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.AbstractC1676ZI;
import p000.AbstractC9309Md1;
import p000.C0204D4;
import p000.C0301Eb;
import p000.C0496HT;
import p000.C0673K4;
import p000.C11206h22;
import p000.C11411iI1;
import p000.C14213zX1;
import p000.C7770nu;
import p000.C90;
import p000.C9741Ud1;
import p000.EnumC1281TG;
import p000.IF1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.OM0;
import p000.Rt2;
import p000.Ti2;
import p000.Tt2;
import p000.Ut2;
import p000.Vt2;
import p000.W90;

@Metadata(m32049d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u0010\u0010\u0018\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010'R&\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010)\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010.\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001d\u00109\u001a\u0004\u0018\u0001058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00101\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010=R\u001b\u0010C\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00101\u001a\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00101\u001a\u0004\bE\u0010FR\"\u0010J\u001a\u0010\u0012\f\u0012\n I*\u0004\u0018\u00010\u001c0\u001c0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006N²\u0006\f\u0010M\u001a\u00020L8\nX\u008a\u0084\u0002"}, m32050d2 = {"Lcom/unity3d/ads/adplayer/FullScreenWebViewDisplay;", "Landroidx/activity/ComponentActivity;", "Lcom/unity3d/services/core/di/IServiceComponent;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "LTi2;", "onCreate", "(Landroid/os/Bundle;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", C5126m4.i.f36000x0, C5126m4.i.f35998w0, "onDestroy", "hasFocus", "onWindowFocusChanged", "(Z)V", "finishBySdk", "listenToAdPlayerEvents", "(LyF;)Ljava/lang/Object;", "", "opportunityId", "Landroid/content/Intent;", "intent", HandleInvocationsFromAdViewer.KEY_USE_ACTIVITY_FOR_RESULT, "openUrl", "(Ljava/lang/String;Landroid/content/Intent;Z)V", "Landroid/webkit/WebView;", "webView", "loadWebView", "(Landroid/webkit/WebView;)V", "hideSystemNavBar", "updateTaskRemovalDetection", "Ljava/lang/String;", "", "", "showOptions", "Ljava/util/Map;", DisplayRecoverer.EXTRA_RECOVERY_REATTACH, "Z", "finishRequestedBySdk", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent$delegate", "Lkotlin/Lazy;", "getSendDiagnosticEvent", "()Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject$delegate", "getAdObject", "()Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "dispatchers$delegate", "getDispatchers", "()Lcom/unity3d/services/core/domain/ISDKDispatchers;", "dispatchers", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository$delegate", "getSessionRepository", "()Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "recoverFullscreenDisplayEnabled$delegate", "getRecoverFullscreenDisplayEnabled", "()Z", "recoverFullscreenDisplayEnabled", "LM4;", "kotlin.jvm.PlatformType", "startForResult", "LM4;", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "adRepository", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FullScreenWebViewDisplay extends ComponentActivity implements IServiceComponent {

    /* renamed from: adObject$delegate, reason: from kotlin metadata */
    private final Lazy adObject;

    /* renamed from: dispatchers$delegate, reason: from kotlin metadata */
    private final Lazy dispatchers;
    private boolean finishRequestedBySdk;
    private boolean isRecoveryReattach;
    private String opportunityId = "";

    /* renamed from: recoverFullscreenDisplayEnabled$delegate, reason: from kotlin metadata */
    private final Lazy recoverFullscreenDisplayEnabled;

    /* renamed from: sendDiagnosticEvent$delegate, reason: from kotlin metadata */
    private final Lazy sendDiagnosticEvent;

    /* renamed from: sessionRepository$delegate, reason: from kotlin metadata */
    private final Lazy sessionRepository;
    private Map<String, ? extends Object> showOptions;
    private final AbstractC0810M4 startForResult;

    public FullScreenWebViewDisplay() {
        final String str = "";
        OM0 om0 = OM0.f10863c;
        this.sendDiagnosticEvent = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.domain.SendDiagnosticEvent, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final SendDiagnosticEvent invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(SendDiagnosticEvent.class));
            }
        });
        final int i = 0;
        this.adObject = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: qe0

            /* renamed from: b */
            public final /* synthetic */ FullScreenWebViewDisplay f55698b;

            {
                this.f55698b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                AdObject adObject_delegate$lambda$2;
                boolean recoverFullscreenDisplayEnabled_delegate$lambda$3;
                switch (i) {
                    case 0:
                        adObject_delegate$lambda$2 = FullScreenWebViewDisplay.adObject_delegate$lambda$2(this.f55698b);
                        return adObject_delegate$lambda$2;
                    default:
                        recoverFullscreenDisplayEnabled_delegate$lambda$3 = FullScreenWebViewDisplay.recoverFullscreenDisplayEnabled_delegate$lambda$3(this.f55698b);
                        return Boolean.valueOf(recoverFullscreenDisplayEnabled_delegate$lambda$3);
                }
            }
        });
        this.dispatchers = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.services.core.domain.ISDKDispatchers, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final ISDKDispatchers invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(ISDKDispatchers.class));
            }
        });
        this.sessionRepository = AbstractC13019s81.m34079V(om0, new InterfaceC13254te0() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.repository.SessionRepository, java.lang.Object] */
            @Override // p000.InterfaceC13254te0
            public final SessionRepository invoke() {
                IServiceComponent iServiceComponent = IServiceComponent.this;
                return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(SessionRepository.class));
            }
        });
        final int i2 = 1;
        this.recoverFullscreenDisplayEnabled = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: qe0

            /* renamed from: b */
            public final /* synthetic */ FullScreenWebViewDisplay f55698b;

            {
                this.f55698b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                AdObject adObject_delegate$lambda$2;
                boolean recoverFullscreenDisplayEnabled_delegate$lambda$3;
                switch (i2) {
                    case 0:
                        adObject_delegate$lambda$2 = FullScreenWebViewDisplay.adObject_delegate$lambda$2(this.f55698b);
                        return adObject_delegate$lambda$2;
                    default:
                        recoverFullscreenDisplayEnabled_delegate$lambda$3 = FullScreenWebViewDisplay.recoverFullscreenDisplayEnabled_delegate$lambda$3(this.f55698b);
                        return Boolean.valueOf(recoverFullscreenDisplayEnabled_delegate$lambda$3);
                }
            }
        });
        AbstractC0810M4 registerForActivityResult = registerForActivityResult(new C0673K4(2), new C0496HT(23));
        AbstractC10379bz0.m10864p(registerForActivityResult, "registerForActivityResult(...)");
        this.startForResult = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdObject adObject_delegate$lambda$2(final FullScreenWebViewDisplay fullScreenWebViewDisplay) {
        Object m34972o;
        final String str = "";
        try {
            AdRepository adObject_delegate$lambda$2$lambda$0 = adObject_delegate$lambda$2$lambda$0(AbstractC13019s81.m34079V(OM0.f10863c, new InterfaceC13254te0() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$adObject_delegate$lambda$2$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v3, types: [com.unity3d.ads.core.data.repository.AdRepository, java.lang.Object] */
                @Override // p000.InterfaceC13254te0
                public final AdRepository invoke() {
                    IServiceComponent iServiceComponent = IServiceComponent.this;
                    return iServiceComponent.getServiceProvider().getRegistry().getService(str, IF1.f6249a.mo3768b(AdRepository.class));
                }
            }));
            UUID fromString = UUID.fromString(fullScreenWebViewDisplay.opportunityId);
            AbstractC10379bz0.m10864p(fromString, "fromString(...)");
            m34972o = adObject_delegate$lambda$2$lambda$0.getAd(ProtobufExtensionsKt.toByteString(fromString));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (AdObject) m34972o;
    }

    private static final AdRepository adObject_delegate$lambda$2$lambda$0(Lazy lazy) {
        return (AdRepository) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishBySdk() {
        this.finishRequestedBySdk = true;
        finish();
    }

    private final AdObject getAdObject() {
        return (AdObject) this.adObject.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ISDKDispatchers getDispatchers() {
        return (ISDKDispatchers) this.dispatchers.getValue();
    }

    private final boolean getRecoverFullscreenDisplayEnabled() {
        return ((Boolean) this.recoverFullscreenDisplayEnabled.getValue()).booleanValue();
    }

    private final SendDiagnosticEvent getSendDiagnosticEvent() {
        return (SendDiagnosticEvent) this.sendDiagnosticEvent.getValue();
    }

    private final SessionRepository getSessionRepository() {
        return (SessionRepository) this.sessionRepository.getValue();
    }

    private final void hideSystemNavBar() {
        Window window = getWindow();
        C14213zX1 c14213zX1 = new C14213zX1(getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        Vt2 ut2 = i >= 35 ? new Ut2(window, c14213zX1) : i >= 30 ? new Tt2(window, c14213zX1) : new Rt2(window, c14213zX1);
        ut2.mo6489i(2);
        ut2.mo6493n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object listenToAdPlayerEvents(InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        final C11206h22 c11206h22 = new C11206h22(AndroidFullscreenWebViewAdPlayer.INSTANCE.getDisplayMessages(), new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this, c7770nu, null));
        C90.m1066R(new W90(new InterfaceC13999y90() { // from class: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1

            @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
            /* renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ FullScreenWebViewDisplay this$0;

                @InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2", m28806f = "FullScreenWebViewDisplay.kt", m28807l = {50}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2$1, reason: invalid class name */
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
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90, FullScreenWebViewDisplay fullScreenWebViewDisplay) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = fullScreenWebViewDisplay;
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
                        boolean r0 = r7 instanceof com.unity3d.ads.adplayer.C5720x93a7ebd5.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2$1 r0 = (com.unity3d.ads.adplayer.C5720x93a7ebd5.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2$1 r0 = new com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$lambda$10$$inlined$filter$1$2$1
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
                        com.unity3d.ads.adplayer.DisplayMessage r2 = (com.unity3d.ads.adplayer.DisplayMessage) r2
                        java.lang.String r2 = r2.getOpportunityId()
                        com.unity3d.ads.adplayer.FullScreenWebViewDisplay r4 = r5.this$0
                        java.lang.String r4 = com.unity3d.ads.adplayer.FullScreenWebViewDisplay.access$getOpportunityId$p(r4)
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
                    throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.C5720x93a7ebd5.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF2) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, this), interfaceC8489yF2);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3(this, null), 2), C90.m1062N(this));
        Object m32862s = c7770nu.m32862s();
        return m32862s == EnumC1281TG.f14601a ? m32862s : Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadWebView(WebView webView) {
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getMain()), null, null, new FullScreenWebViewDisplay$loadWebView$1(webView, this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 onCreate$lambda$8(AbstractC9309Md1 abstractC9309Md1) {
        AbstractC10379bz0.m10865q(abstractC9309Md1, "$this$addCallback");
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openUrl(String opportunityId, Intent intent, boolean useActivityForResult) {
        Object m34972o;
        try {
            if (useActivityForResult) {
                this.startForResult.mo4619a(intent);
            } else {
                intent.addFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this, intent);
            }
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        AbstractC13263th0.m34687G(C90.m1062N(this), getDispatchers().getDefault(), null, new FullScreenWebViewDisplay$openUrl$1(opportunityId, !(m34972o instanceof C11411iI1), null), 2);
    }

    public static /* synthetic */ void openUrl$default(FullScreenWebViewDisplay fullScreenWebViewDisplay, String str, Intent intent, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        fullScreenWebViewDisplay.openUrl(str, intent, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recoverFullscreenDisplayEnabled_delegate$lambda$3(FullScreenWebViewDisplay fullScreenWebViewDisplay) {
        return fullScreenWebViewDisplay.getSessionRepository().getFeatureFlags().m28719w();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.unity3d.ads");
        p0.startActivity(p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startForResult$lambda$12(C0204D4 c0204d4) {
    }

    private final void updateTaskRemovalDetection(boolean hasFocus) {
        if (getRecoverFullscreenDisplayEnabled()) {
            if (hasFocus) {
                AdTaskRemovalDetectionService.Companion companion = AdTaskRemovalDetectionService.INSTANCE;
                Context applicationContext = getApplicationContext();
                AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
                companion.stop(applicationContext);
                return;
            }
            AdTaskRemovalDetectionService.Companion companion2 = AdTaskRemovalDetectionService.INSTANCE;
            Context applicationContext2 = getApplicationContext();
            AbstractC10379bz0.m10864p(applicationContext2, "getApplicationContext(...)");
            companion2.start(applicationContext2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.activityOnTouch(this, "com.unity3d.ads", me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.unity3d.services.core.p020di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        InterfaceC1218SG scope;
        Object m34972o;
        Map<String, ? extends Object> map;
        super.onCreate(savedInstanceState);
        AbstractC10853et2.m29216b(getWindow(), false);
        hideSystemNavBar();
        String stringExtra = getIntent().getStringExtra("opportunityId");
        if (stringExtra == null) {
            stringExtra = "not_provided";
        }
        this.opportunityId = stringExtra;
        if (stringExtra.equals("not_provided")) {
            setResult(0);
            AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getDefault()), null, null, new FullScreenWebViewDisplay$onCreate$1(this, null), 3);
            finishBySdk();
            return;
        }
        AdObject adObject = getAdObject();
        AdPlayer adPlayer = adObject != null ? adObject.getAdPlayer() : null;
        if (adPlayer == null || (scope = adPlayer.getScope()) == null || !AbstractC1676ZI.m8906F(scope)) {
            setResult(0);
            AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getDefault()), null, null, new FullScreenWebViewDisplay$onCreate$2(this, null), 3);
            finishBySdk();
            return;
        }
        boolean hasExtra = getIntent().hasExtra(C5126m4.i.f35979n);
        Boolean valueOf = Boolean.valueOf(hasExtra);
        if (!hasExtra) {
            valueOf = null;
        }
        if (valueOf != null) {
            setRequestedOrientation(getIntent().getIntExtra(C5126m4.i.f35979n, -1));
        }
        String stringExtra2 = getIntent().getStringExtra("showOptions");
        if (stringExtra2 != null) {
            try {
                m34972o = JSONObjectExtensionsKt.toBuiltInMap(new JSONObject(stringExtra2));
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            if (m34972o instanceof C11411iI1) {
                m34972o = null;
            }
            map = (Map) m34972o;
        } else {
            map = null;
        }
        this.showOptions = map;
        boolean booleanExtra = getIntent().getBooleanExtra(DisplayRecoverer.EXTRA_RECOVERY_REATTACH, false);
        this.isRecoveryReattach = booleanExtra;
        if (booleanExtra) {
            AbstractC13263th0.m34687G(C90.m1062N(this), null, null, new FullScreenWebViewDisplay$onCreate$6(AbstractC13426uh0.m34980y(adPlayer.getScope().getCoroutineContext()), this, null), 3);
        }
        AbstractC13263th0.m34687G(C90.m1062N(this), null, null, new FullScreenWebViewDisplay$onCreate$7(this, null), 3);
        C9741Ud1 onBackPressedDispatcher = getOnBackPressedDispatcher();
        AbstractC10379bz0.m10864p(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        AbstractC13100sh0.m34365m(onBackPressedDispatcher, this, new C0301Eb(26));
    }

    @Override // android.app.Activity
    public void onDestroy() {
        if (isFinishing()) {
            AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getDefault()), null, null, new FullScreenWebViewDisplay$onDestroy$1(this, null), 3);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return keyCode == 4;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getDefault()), null, null, new FullScreenWebViewDisplay$onPause$1(this, null), 3);
        if (isFinishing()) {
            AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getDefault()), null, null, new FullScreenWebViewDisplay$onPause$2(this, null), 3);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getDefault()), null, null, new FullScreenWebViewDisplay$onResume$1(this, null), 3);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            hideSystemNavBar();
        }
        updateTaskRemovalDetection(hasFocus);
        AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(getDispatchers().getDefault()), null, null, new FullScreenWebViewDisplay$onWindowFocusChanged$1(this, hasFocus, null), 3);
    }
}
