package com.unity3d.ads.core.domain;

import android.graphics.Bitmap;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;
import p000.AbstractC13032sC2;
import p000.AbstractC13263th0;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C11227h92;
import p000.C11537j41;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 92\u00020\u0001:\u00019BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010 \u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b \u0010!J(\u0010%\u001a\u00020$2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001fH\u0086@¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010)R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010*R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010+R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00100\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010*R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/WebViewScreenCapture;", "", "LKG;", "ioDispatcher", "mainDispatcher", "Lcom/unity3d/ads/core/domain/AndroidViewCapturer;", "viewCapturer", "Lcom/unity3d/ads/core/domain/AndroidScreenshotUploader;", "uploader", "", "cacheTtlMs", "Lkotlin/Function0;", "elapsedRealtimeMs", "LSG;", "backgroundScope", "<init>", "(LKG;LKG;Lcom/unity3d/ads/core/domain/AndroidViewCapturer;Lcom/unity3d/ads/core/domain/AndroidScreenshotUploader;JLte0;LSG;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "Landroid/view/View;", "resolveTargetView", "(Lcom/unity3d/ads/core/data/model/AdObject;LyF;)Ljava/lang/Object;", "targetView", "Landroid/graphics/Bitmap;", "getOrCapture", "(Landroid/view/View;LyF;)Ljava/lang/Object;", "LTi2;", "scheduleEviction", "()V", "", "threshold", "", "getBlackPixelPercentage", "(Lcom/unity3d/ads/core/data/model/AdObject;ILyF;)Ljava/lang/Object;", "quality", "samplingRate", "", "captureScreenshot", "(Lcom/unity3d/ads/core/data/model/AdObject;IDLyF;)Ljava/lang/Object;", "LKG;", "Lcom/unity3d/ads/core/domain/AndroidViewCapturer;", "Lcom/unity3d/ads/core/domain/AndroidScreenshotUploader;", "J", "Lte0;", "LSG;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "cachedBitmap", "Landroid/graphics/Bitmap;", "Ljava/lang/ref/WeakReference;", "cachedViewRef", "Ljava/lang/ref/WeakReference;", "cacheTimestamp", "LZA0;", "evictionJob", "LZA0;", "Companion", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WebViewScreenCapture {
    public static final long CACHE_TTL_MS = 2000;
    public static final int DEFAULT_QUALITY = 50;
    public static final double DEFAULT_SAMPLING_RATE = 1.0d;
    public static final int DEFAULT_THRESHOLD = 10;
    public static final int PNG_QUALITY = 100;
    private final InterfaceC1218SG backgroundScope;
    private long cacheTimestamp;
    private final long cacheTtlMs;
    private Bitmap cachedBitmap;
    private WeakReference<View> cachedViewRef;
    private final InterfaceC13254te0 elapsedRealtimeMs;
    private ZA0 evictionJob;
    private final AbstractC0685KG ioDispatcher;
    private final AbstractC0685KG mainDispatcher;
    private final Mutex mutex;
    private final AndroidScreenshotUploader uploader;
    private final AndroidViewCapturer viewCapturer;

    public WebViewScreenCapture(AbstractC0685KG abstractC0685KG, AbstractC0685KG abstractC0685KG2, AndroidViewCapturer androidViewCapturer, AndroidScreenshotUploader androidScreenshotUploader, long j, InterfaceC13254te0 interfaceC13254te0, InterfaceC1218SG interfaceC1218SG) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "ioDispatcher");
        AbstractC10379bz0.m10865q(abstractC0685KG2, "mainDispatcher");
        AbstractC10379bz0.m10865q(androidViewCapturer, "viewCapturer");
        AbstractC10379bz0.m10865q(androidScreenshotUploader, "uploader");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "elapsedRealtimeMs");
        AbstractC10379bz0.m10865q(interfaceC1218SG, "backgroundScope");
        this.ioDispatcher = abstractC0685KG;
        this.mainDispatcher = abstractC0685KG2;
        this.viewCapturer = androidViewCapturer;
        this.uploader = androidScreenshotUploader;
        this.cacheTtlMs = j;
        this.elapsedRealtimeMs = interfaceC13254te0;
        this.backgroundScope = interfaceC1218SG;
        this.mutex = new C11537j41();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0060, code lost:
    
        if (r15.m31419e(r0) == r1) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:25:0x0063, B:27:0x0073, B:29:0x0077, B:31:0x0086, B:37:0x0096), top: B:24:0x0063 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Type inference failed for: r14v11, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOrCapture(android.view.View r14, p000.InterfaceC8489yF r15) {
        /*
            Method dump skipped, instructions count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.WebViewScreenCapture.getOrCapture(android.view.View, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object resolveTargetView(com.unity3d.ads.core.data.model.AdObject r6, p000.InterfaceC8489yF r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1
            if (r0 == 0) goto L13
            r0 = r7
            com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1 r0 = (com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1 r0 = new com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r7)
            goto L43
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p000.AbstractC13426uh0.m34954S(r7)
            KG r7 = r5.mainDispatcher
            com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2 r2 = new com.unity3d.ads.core.domain.WebViewScreenCapture$resolveTargetView$2
            r4 = 0
            r2.<init>(r6, r4)
            r0.label = r3
            java.lang.Object r7 = p000.AbstractC13263th0.m34711c0(r7, r2, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            java.lang.String r6 = "withContext(...)"
            p000.AbstractC10379bz0.m10864p(r7, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.WebViewScreenCapture.resolveTargetView(com.unity3d.ads.core.data.model.AdObject, yF):java.lang.Object");
    }

    private final void scheduleEviction() {
        ZA0 za0 = this.evictionJob;
        if (za0 != null) {
            za0.mo8854c(null);
        }
        this.evictionJob = AbstractC13263th0.m34687G(this.backgroundScope, null, null, new WebViewScreenCapture$scheduleEviction$1(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object captureScreenshot(com.unity3d.ads.core.data.model.AdObject r13, int r14, double r15, p000.InterfaceC8489yF r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1
            if (r1 == 0) goto L15
            r1 = r0
            com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1 r1 = (com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1 r1 = new com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$1
            r1.<init>(r12, r0)
        L1a:
            java.lang.Object r0 = r1.result
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.label
            r9 = 0
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L48
            if (r3 == r5) goto L39
            if (r3 != r4) goto L31
            double r2 = r1.D$0
            int r1 = r1.I$0
            p000.AbstractC13426uh0.m34954S(r0)
            goto L72
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L39:
            double r7 = r1.D$0
            int r3 = r1.I$0
            java.lang.Object r10 = r1.L$0
            com.unity3d.ads.core.domain.WebViewScreenCapture r10 = (com.unity3d.ads.core.domain.WebViewScreenCapture) r10
            p000.AbstractC13426uh0.m34954S(r0)
            r11 = r3
            r3 = r0
            r0 = r11
            goto L5d
        L48:
            p000.AbstractC13426uh0.m34954S(r0)
            r1.L$0 = r12
            r1.I$0 = r14
            r7 = r15
            r1.D$0 = r7
            r1.label = r5
            java.lang.Object r3 = r12.resolveTargetView(r13, r1)
            if (r3 != r2) goto L5b
            goto L6d
        L5b:
            r10 = r12
            r0 = r14
        L5d:
            android.view.View r3 = (android.view.View) r3
            r1.L$0 = r9
            r1.I$0 = r0
            r1.D$0 = r7
            r1.label = r4
            java.lang.Object r1 = r10.getOrCapture(r3, r1)
            if (r1 != r2) goto L6e
        L6d:
            return r2
        L6e:
            r2 = r1
            r1 = r0
            r0 = r2
            r2 = r7
        L72:
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            java.lang.String r4 = "toString(...)"
            java.lang.String r7 = p000.AbstractC8432xM.m35719e(r4)
            r4 = 100
            if (r1 < r4) goto L80
        L7e:
            r4 = r5
            goto L82
        L80:
            r5 = 0
            goto L7e
        L82:
            SG r10 = r12.backgroundScope
            r5 = r1
            r1 = r2
            r3 = r0
            com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2 r0 = new com.unity3d.ads.core.domain.WebViewScreenCapture$captureScreenshot$2
            r8 = 0
            r6 = r12
            r0.<init>(r1, r3, r4, r5, r6, r7, r8)
            r1 = 3
            p000.AbstractC13263th0.m34687G(r10, r9, r9, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.WebViewScreenCapture.captureScreenshot(com.unity3d.ads.core.data.model.AdObject, int, double, yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getBlackPixelPercentage(com.unity3d.ads.core.data.model.AdObject r8, int r9, p000.InterfaceC8489yF r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1
            if (r0 == 0) goto L13
            r0 = r10
            com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1 r0 = (com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1 r0 = new com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L46
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L36
            if (r2 != r4) goto L2e
            p000.AbstractC13426uh0.m34954S(r10)
            return r10
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            int r8 = r0.I$0
            p000.AbstractC13426uh0.m34954S(r10)
            goto L67
        L3c:
            int r9 = r0.I$0
            java.lang.Object r8 = r0.L$0
            com.unity3d.ads.core.domain.WebViewScreenCapture r8 = (com.unity3d.ads.core.domain.WebViewScreenCapture) r8
            p000.AbstractC13426uh0.m34954S(r10)
            goto L57
        L46:
            p000.AbstractC13426uh0.m34954S(r10)
            r0.L$0 = r7
            r0.I$0 = r9
            r0.label = r6
            java.lang.Object r10 = r7.resolveTargetView(r8, r0)
            if (r10 != r1) goto L56
            goto L78
        L56:
            r8 = r7
        L57:
            android.view.View r10 = (android.view.View) r10
            r0.L$0 = r3
            r0.I$0 = r9
            r0.label = r5
            java.lang.Object r10 = r8.getOrCapture(r10, r0)
            if (r10 != r1) goto L66
            goto L78
        L66:
            r8 = r9
        L67:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            KG r9 = r7.ioDispatcher
            com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2 r2 = new com.unity3d.ads.core.domain.WebViewScreenCapture$getBlackPixelPercentage$2
            r2.<init>(r10, r8, r3)
            r0.label = r4
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r9, r2, r0)
            if (r8 != r1) goto L79
        L78:
            return r1
        L79:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.WebViewScreenCapture.getBlackPixelPercentage(com.unity3d.ads.core.data.model.AdObject, int, yF):java.lang.Object");
    }

    public WebViewScreenCapture(AbstractC0685KG abstractC0685KG, AbstractC0685KG abstractC0685KG2, AndroidViewCapturer androidViewCapturer, AndroidScreenshotUploader androidScreenshotUploader, long j, InterfaceC13254te0 interfaceC13254te0, InterfaceC1218SG interfaceC1218SG, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0685KG, abstractC0685KG2, androidViewCapturer, androidScreenshotUploader, (i & 16) != 0 ? 2000L : j, (i & 32) != 0 ? new C11227h92(8) : interfaceC13254te0, (i & 64) != 0 ? AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), abstractC0685KG)) : interfaceC1218SG);
    }
}
