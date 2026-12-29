package com.adapty.p007ui.internal.script;

import android.content.Context;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.sync.Mutex;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.AbstractC13977y12;
import p000.AbstractC1676ZI;
import p000.AbstractC8323vk;
import p000.C11537j41;
import p000.C13676wA0;
import p000.C9696Ti0;
import p000.CA0;
import p000.EnumC1281TG;
import p000.InterfaceC8489yF;
import p000.Ti2;
import p000.ZA0;

@Metadata(m32049d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 I2\u00020\u0001:\u0001IB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJM\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\"\u0010\u0012\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0013\u0010\u001e\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\b \u0010\u001fJ\u001d\u0010\"\u001a\u0004\u0018\u00010\u00112\u0006\u0010!\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u001b\u0010%\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b%\u0010#J\u0013\u0010&\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0004\b&\u0010\u001fJ#\u0010)\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b,\u0010#J\u001d\u0010-\u001a\u0004\u0018\u00010\u00112\u0006\u0010'\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0004\b-\u0010#J\r\u0010.\u001a\u00020\u0017¢\u0006\u0004\b.\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u000b078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010@\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR=\u0010C\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010B8\u0006@\u0006X\u0086\u000eø\u0001\u0000¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006J"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSEngineAndroidx;", "Lcom/adapty/ui/internal/script/JSEngine;", "Landroid/content/Context;", "context", "Lcom/adapty/ui/internal/script/JSActionBridge;", "jsActionBridge", "LTi0;", "gson", "<init>", "(Landroid/content/Context;Lcom/adapty/ui/internal/script/JSActionBridge;LTi0;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "operationName", BuildConfig.FLAVOR, "Lkotlin/Function2;", "LwA0;", "LyF;", "", "block", "withSandboxRecovery", "(Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;", "", "failedGeneration", "LTi2;", "reinitializeSandbox", "(JLyF;)Ljava/lang/Object;", "tearDownIsolate", "()V", "tearDown", "startPollLoop", "setupGlobalBridge", "(LyF;)Ljava/lang/Object;", "initialize", "jsExpr", "execute", "(Ljava/lang/String;LyF;)Ljava/lang/Object;", "script", "loadScript", "reset", "name", "value", "put", "(Ljava/lang/String;Ljava/lang/Object;LyF;)Ljava/lang/Object;", "", "has", "get", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "Landroid/content/Context;", "Lcom/adapty/ui/internal/script/JSActionBridge;", "LTi0;", "LCA0;", "jsSandbox", "LCA0;", "jsIsolate", "LwA0;", "", "addedInterfaces", "Ljava/util/Set;", "LZA0;", "pollJob", "LZA0;", "Lkotlinx/coroutines/sync/Mutex;", "reinitMutex", "Lkotlinx/coroutines/sync/Mutex;", "sandboxGeneration", "J", "Lkotlin/Function1;", "onSandboxDied", "Lkotlin/jvm/functions/Function1;", "getOnSandboxDied", "()Lkotlin/jvm/functions/Function1;", "setOnSandboxDied", "(Lkotlin/jvm/functions/Function1;)V", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JSEngineAndroidx implements JSEngine {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Mutex sandboxMutex = new C11537j41();
    private static long sharedGeneration;
    private static CA0 sharedSandbox;
    private final Set<String> addedInterfaces;
    private final Context context;
    private final C9696Ti0 gson;
    private final JSActionBridge jsActionBridge;
    private C13676wA0 jsIsolate;
    private CA0 jsSandbox;
    private Function1 onSandboxDied;
    private ZA0 pollJob;
    private final Mutex reinitMutex;
    private long sandboxGeneration;

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ/\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSEngineAndroidx$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lkotlin/Pair;", "LCA0;", "", "acquireSandbox", "(Landroid/content/Context;LyF;)Ljava/lang/Object;", "failedGeneration", "reconnectSandbox", "(Landroid/content/Context;JLyF;)Ljava/lang/Object;", "Lkotlinx/coroutines/sync/Mutex;", "sandboxMutex", "Lkotlinx/coroutines/sync/Mutex;", "sharedGeneration", "J", "sharedSandbox", "LCA0;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x005c, code lost:
        
            if (r9.m31419e(r0) == r1) goto L33;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #1 {all -> 0x007d, blocks: (B:25:0x005f, B:27:0x0065, B:30:0x007f), top: B:24:0x005f }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[Catch: all -> 0x007d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x007d, blocks: (B:25:0x005f, B:27:0x0065, B:30:0x007f), top: B:24:0x005f }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        /* JADX WARN: Type inference failed for: r8v14, types: [kotlinx.coroutines.sync.Mutex] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object acquireSandbox(android.content.Context r8, p000.InterfaceC8489yF r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.adapty.p007ui.internal.script.JSEngineAndroidx$Companion$acquireSandbox$1
                if (r0 == 0) goto L13
                r0 = r9
                com.adapty.ui.internal.script.JSEngineAndroidx$Companion$acquireSandbox$1 r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx$Companion$acquireSandbox$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.adapty.ui.internal.script.JSEngineAndroidx$Companion$acquireSandbox$1 r0 = new com.adapty.ui.internal.script.JSEngineAndroidx$Companion$acquireSandbox$1
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.result
                TG r1 = p000.EnumC1281TG.f14601a
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L49
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r8 = r0.L$0
                kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
                p000.AbstractC13426uh0.m34954S(r9)     // Catch: java.lang.Throwable -> L30
                goto L93
            L30:
                r9 = move-exception
                goto Lac
            L33:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3b:
                java.lang.Object r8 = r0.L$1
                kotlinx.coroutines.sync.Mutex r8 = (kotlinx.coroutines.sync.Mutex) r8
                java.lang.Object r2 = r0.L$0
                android.content.Context r2 = (android.content.Context) r2
                p000.AbstractC13426uh0.m34954S(r9)
                r9 = r8
                r8 = r2
                goto L5f
            L49:
                p000.AbstractC13426uh0.m34954S(r9)
                kotlinx.coroutines.sync.Mutex r9 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSandboxMutex$cp()
                r0.L$0 = r8
                r0.L$1 = r9
                r0.label = r4
                j41 r9 = (p000.C11537j41) r9
                java.lang.Object r2 = r9.m31419e(r0)
                if (r2 != r1) goto L5f
                goto L8f
            L5f:
                CA0 r2 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedSandbox$cp()     // Catch: java.lang.Throwable -> L7d
                if (r2 == 0) goto L7f
                long r0 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedGeneration$cp()     // Catch: java.lang.Throwable -> L7d
                java.lang.Long r8 = new java.lang.Long     // Catch: java.lang.Throwable -> L7d
                r8.<init>(r0)     // Catch: java.lang.Throwable -> L7d
                kotlin.Pair r0 = new kotlin.Pair     // Catch: java.lang.Throwable -> L7d
                r0.<init>(r2, r8)     // Catch: java.lang.Throwable -> L7d
                j41 r9 = (p000.C11537j41) r9
                r9.m31421g(r5)
                return r0
            L79:
                r6 = r9
                r9 = r8
                r8 = r6
                goto Lac
            L7d:
                r8 = move-exception
                goto L79
            L7f:
                yt r8 = p000.CA0.m1115c(r8)     // Catch: java.lang.Throwable -> L7d
                r0.L$0 = r9     // Catch: java.lang.Throwable -> L7d
                r0.L$1 = r5     // Catch: java.lang.Throwable -> L7d
                r0.label = r3     // Catch: java.lang.Throwable -> L7d
                java.lang.Object r8 = com.adapty.p007ui.internal.script.ListenableFutureAwaitKt.await(r8, r0)     // Catch: java.lang.Throwable -> L7d
                if (r8 != r1) goto L90
            L8f:
                return r1
            L90:
                r6 = r9
                r9 = r8
                r8 = r6
            L93:
                CA0 r9 = (p000.CA0) r9     // Catch: java.lang.Throwable -> L30
                com.adapty.p007ui.internal.script.JSEngineAndroidx.access$setSharedSandbox$cp(r9)     // Catch: java.lang.Throwable -> L30
                long r0 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedGeneration$cp()     // Catch: java.lang.Throwable -> L30
                java.lang.Long r2 = new java.lang.Long     // Catch: java.lang.Throwable -> L30
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L30
                kotlin.Pair r0 = new kotlin.Pair     // Catch: java.lang.Throwable -> L30
                r0.<init>(r9, r2)     // Catch: java.lang.Throwable -> L30
                j41 r8 = (p000.C11537j41) r8
                r8.m31421g(r5)
                return r0
            Lac:
                j41 r8 = (p000.C11537j41) r8
                r8.m31421g(r5)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx.Companion.acquireSandbox(android.content.Context, yF):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00a9, code lost:
        
            if (r12 != r1) goto L38;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:12:0x002b, B:13:0x00ac, B:20:0x0063, B:22:0x006b, B:24:0x0071, B:27:0x009b, B:31:0x0085, B:33:0x008b, B:35:0x008e), top: B:7:0x0021 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0085 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object reconnectSandbox(android.content.Context r9, long r10, p000.InterfaceC8489yF r12) {
            /*
                r8 = this;
                boolean r0 = r12 instanceof com.adapty.p007ui.internal.script.JSEngineAndroidx$Companion$reconnectSandbox$1
                if (r0 == 0) goto L13
                r0 = r12
                com.adapty.ui.internal.script.JSEngineAndroidx$Companion$reconnectSandbox$1 r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx$Companion$reconnectSandbox$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.adapty.ui.internal.script.JSEngineAndroidx$Companion$reconnectSandbox$1 r0 = new com.adapty.ui.internal.script.JSEngineAndroidx$Companion$reconnectSandbox$1
                r0.<init>(r8, r12)
            L18:
                java.lang.Object r12 = r0.result
                TG r1 = p000.EnumC1281TG.f14601a
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L49
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r9 = r0.L$0
                kotlinx.coroutines.sync.Mutex r9 = (kotlinx.coroutines.sync.Mutex) r9
                p000.AbstractC13426uh0.m34954S(r12)     // Catch: java.lang.Throwable -> L30
                goto Lac
            L30:
                r10 = move-exception
                goto Lc5
            L33:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3b:
                long r10 = r0.J$0
                java.lang.Object r9 = r0.L$1
                kotlinx.coroutines.sync.Mutex r9 = (kotlinx.coroutines.sync.Mutex) r9
                java.lang.Object r2 = r0.L$0
                android.content.Context r2 = (android.content.Context) r2
                p000.AbstractC13426uh0.m34954S(r12)
                goto L63
            L49:
                p000.AbstractC13426uh0.m34954S(r12)
                kotlinx.coroutines.sync.Mutex r12 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSandboxMutex$cp()
                r0.L$0 = r9
                r0.L$1 = r12
                r0.J$0 = r10
                r0.label = r4
                j41 r12 = (p000.C11537j41) r12
                java.lang.Object r2 = r12.m31419e(r0)
                if (r2 != r1) goto L61
                goto Lab
            L61:
                r2 = r9
                r9 = r12
            L63:
                long r6 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedGeneration$cp()     // Catch: java.lang.Throwable -> L30
                int r10 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
                if (r10 == 0) goto L85
                CA0 r10 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedSandbox$cp()     // Catch: java.lang.Throwable -> L30
                if (r10 == 0) goto L9b
                long r11 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedGeneration$cp()     // Catch: java.lang.Throwable -> L30
                java.lang.Long r0 = new java.lang.Long     // Catch: java.lang.Throwable -> L30
                r0.<init>(r11)     // Catch: java.lang.Throwable -> L30
                kotlin.Pair r11 = new kotlin.Pair     // Catch: java.lang.Throwable -> L30
                r11.<init>(r10, r0)     // Catch: java.lang.Throwable -> L30
                j41 r9 = (p000.C11537j41) r9
                r9.m31421g(r5)
                return r11
            L85:
                CA0 r10 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedSandbox$cp()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L8e
                if (r10 == 0) goto L8e
                r10.close()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L8e
            L8e:
                com.adapty.p007ui.internal.script.JSEngineAndroidx.access$setSharedSandbox$cp(r5)     // Catch: java.lang.Throwable -> L30
                long r10 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedGeneration$cp()     // Catch: java.lang.Throwable -> L30
                r6 = 1
                long r10 = r10 + r6
                com.adapty.p007ui.internal.script.JSEngineAndroidx.access$setSharedGeneration$cp(r10)     // Catch: java.lang.Throwable -> L30
            L9b:
                yt r10 = p000.CA0.m1115c(r2)     // Catch: java.lang.Throwable -> L30
                r0.L$0 = r9     // Catch: java.lang.Throwable -> L30
                r0.L$1 = r5     // Catch: java.lang.Throwable -> L30
                r0.label = r3     // Catch: java.lang.Throwable -> L30
                java.lang.Object r12 = com.adapty.p007ui.internal.script.ListenableFutureAwaitKt.await(r10, r0)     // Catch: java.lang.Throwable -> L30
                if (r12 != r1) goto Lac
            Lab:
                return r1
            Lac:
                CA0 r12 = (p000.CA0) r12     // Catch: java.lang.Throwable -> L30
                com.adapty.p007ui.internal.script.JSEngineAndroidx.access$setSharedSandbox$cp(r12)     // Catch: java.lang.Throwable -> L30
                long r10 = com.adapty.p007ui.internal.script.JSEngineAndroidx.access$getSharedGeneration$cp()     // Catch: java.lang.Throwable -> L30
                java.lang.Long r0 = new java.lang.Long     // Catch: java.lang.Throwable -> L30
                r0.<init>(r10)     // Catch: java.lang.Throwable -> L30
                kotlin.Pair r10 = new kotlin.Pair     // Catch: java.lang.Throwable -> L30
                r10.<init>(r12, r0)     // Catch: java.lang.Throwable -> L30
                j41 r9 = (p000.C11537j41) r9
                r9.m31421g(r5)
                return r10
            Lc5:
                j41 r9 = (p000.C11537j41) r9
                r9.m31421g(r5)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx.Companion.reconnectSandbox(android.content.Context, long, yF):java.lang.Object");
        }

        private Companion() {
        }
    }

    public JSEngineAndroidx(Context context, JSActionBridge jSActionBridge, C9696Ti0 c9696Ti0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(jSActionBridge, "jsActionBridge");
        AbstractC10379bz0.m10865q(c9696Ti0, "gson");
        this.context = context;
        this.jsActionBridge = jSActionBridge;
        this.gson = c9696Ti0;
        this.addedInterfaces = new LinkedHashSet();
        this.reinitMutex = new C11537j41();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:3|(7:5|6|7|(1:(1:(1:(1:(6:13|14|15|16|17|18)(2:27|28))(8:29|30|31|(1:33)|37|16|17|18))(4:38|39|40|(2:42|35)(7:43|31|(0)|37|16|17|18)))(1:44))(3:56|(1:58)|35)|45|46|(2:48|49)(4:50|51|52|(2:54|35)(3:55|40|(0)(0)))))|7|(0)(0)|45|46|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f7, code lost:
    
        if (r0.invoke(r2) == r3) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x005b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x005c, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed A[Catch: all -> 0x0057, Exception -> 0x005b, TRY_LEAVE, TryCatch #1 {Exception -> 0x005b, blocks: (B:30:0x0052, B:31:0x00e6, B:33:0x00ed, B:39:0x0067, B:40:0x00c0, B:52:0x00ae), top: B:7:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object reinitializeSandbox(long r18, p000.InterfaceC8489yF r20) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx.reinitializeSandbox(long, yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object setupGlobalBridge(InterfaceC8489yF interfaceC8489yF) {
        ListenableFuture m35329g;
        Object await;
        C13676wA0 c13676wA0 = this.jsIsolate;
        return (c13676wA0 == null || (m35329g = c13676wA0.m35329g("// RPC transport: an outgoing queue plus a single host waiter so the\n// host can long-poll (__nextRpc) instead of busy-polling, avoiding a\n// continuous 50ms IPC round-trip to the out-of-process sandbox.\nconst __rpcQueue = [];\nlet __rpcWaiter = null;\nfunction postToHost(rpc) {\n  const msg = (typeof rpc === 'string') ? rpc : JSON.stringify(rpc);\n  if (__rpcWaiter) {\n    const resolve = __rpcWaiter;\n    __rpcWaiter = null;\n    resolve(msg);\n  } else {\n    __rpcQueue.push(msg);\n  }\n}\n// Host long-polls this: resolves with the next message as soon as one\n// is available — immediately if queued, otherwise when postToHost fires.\nfunction __nextRpc() {\n  if (__rpcQueue.length > 0) {\n    return Promise.resolve(__rpcQueue.shift());\n  }\n  return new Promise((resolve) => { __rpcWaiter = resolve; });\n}\n\n// Promise storage for async replies from host\nconst _pendingPromises = {};\nlet _promiseIdCounter = 0;\n\n// Host will call this to resolve/reject JS promises\nfunction _resolveJsPromise(promiseId, result, error) {\n  const promise = _pendingPromises[promiseId];\n  if (!promise) return;\n  if (error) {\n    try { promise.reject(new Error(error)); } catch(e) { /* ignore */ }\n  } else {\n    try { promise.resolve(result); } catch(e) { /* ignore */ }\n  }\n  delete _pendingPromises[promiseId];\n}\n\nfunction logMessageFromJS(message, level) {\n  const rpc = { method: 'logMessageFromJS', params: [message, level] };\n  postToHost(rpc);\n}")) == null || (await = ListenableFutureAwaitKt.await(m35329g, interfaceC8489yF)) != EnumC1281TG.f14601a) ? Ti2.f14964a : await;
    }

    private final void startPollLoop() {
        ZA0 za0 = this.pollJob;
        if (za0 != null) {
            za0.mo8854c(null);
        }
        this.pollJob = AbstractC13263th0.m34687G(AbstractC1676ZI.m8923b(AbstractC0624JU.f7176a), null, null, new JSEngineAndroidx$startPollLoop$1(this, null), 3);
    }

    private final void tearDown() {
        tearDownIsolate();
        this.jsSandbox = null;
    }

    private final void tearDownIsolate() {
        ZA0 za0 = this.pollJob;
        if (za0 != null) {
            za0.mo8854c(null);
        }
        this.pollJob = null;
        try {
            C13676wA0 c13676wA0 = this.jsIsolate;
            if (c13676wA0 != null) {
                c13676wA0.close();
            }
        } catch (Exception unused) {
        }
        this.jsIsolate = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object withSandboxRecovery(java.lang.String r8, T r9, kotlin.jvm.functions.Function2 r10, p000.InterfaceC8489yF r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.adapty.p007ui.internal.script.JSEngineAndroidx$withSandboxRecovery$1
            if (r0 == 0) goto L13
            r0 = r11
            com.adapty.ui.internal.script.JSEngineAndroidx$withSandboxRecovery$1 r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx$withSandboxRecovery$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineAndroidx$withSandboxRecovery$1 r0 = new com.adapty.ui.internal.script.JSEngineAndroidx$withSandboxRecovery$1
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r8 = r0.L$0
            p000.AbstractC13426uh0.m34954S(r11)
            goto L8a
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            long r8 = r0.J$0
            java.lang.Object r10 = r0.L$2
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r4 = r0.L$0
            com.adapty.ui.internal.script.JSEngineAndroidx r4 = (com.adapty.p007ui.internal.script.JSEngineAndroidx) r4
            p000.AbstractC13426uh0.m34954S(r11)     // Catch: java.lang.Exception -> L44 java.util.concurrent.CancellationException -> L49
            return r11
        L44:
            r11 = move-exception
            r5 = r8
            r9 = r10
            r8 = r2
            goto L69
        L49:
            r8 = move-exception
            goto L97
        L4b:
            p000.AbstractC13426uh0.m34954S(r11)
            wA0 r11 = r7.jsIsolate
            if (r11 != 0) goto L53
            return r9
        L53:
            long r5 = r7.sandboxGeneration
            r0.L$0 = r7     // Catch: java.util.concurrent.CancellationException -> L49 java.lang.Exception -> L67
            r0.L$1 = r8     // Catch: java.util.concurrent.CancellationException -> L49 java.lang.Exception -> L67
            r0.L$2 = r9     // Catch: java.util.concurrent.CancellationException -> L49 java.lang.Exception -> L67
            r0.J$0 = r5     // Catch: java.util.concurrent.CancellationException -> L49 java.lang.Exception -> L67
            r0.label = r4     // Catch: java.util.concurrent.CancellationException -> L49 java.lang.Exception -> L67
            java.lang.Object r8 = r10.invoke(r11, r0)     // Catch: java.util.concurrent.CancellationException -> L49 java.lang.Exception -> L67
            if (r8 != r1) goto L66
            goto L88
        L66:
            return r8
        L67:
            r11 = move-exception
            r4 = r7
        L69:
            boolean r10 = com.adapty.p007ui.internal.script.JSEngineAndroidxKt.isSandboxDead(r11)
            if (r10 == 0) goto L8c
            com.adapty.utils.AdaptyLogLevel r10 = com.adapty.utils.AdaptyLogLevel.WARN
            com.adapty.ui.internal.script.JSEngineAndroidx$withSandboxRecovery$2 r2 = new com.adapty.ui.internal.script.JSEngineAndroidx$withSandboxRecovery$2
            r2.<init>(r8, r11)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r10, r2)
            r0.L$0 = r9
            r8 = 0
            r0.L$1 = r8
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r8 = r4.reinitializeSandbox(r5, r0)
            if (r8 != r1) goto L89
        L88:
            return r1
        L89:
            r8 = r9
        L8a:
            r9 = r8
            goto L96
        L8c:
            com.adapty.utils.AdaptyLogLevel r10 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.ui.internal.script.JSEngineAndroidx$withSandboxRecovery$3 r0 = new com.adapty.ui.internal.script.JSEngineAndroidx$withSandboxRecovery$3
            r0.<init>(r8, r11)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r10, r0)
        L96:
            return r9
        L97:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx.withSandboxRecovery(java.lang.String, java.lang.Object, kotlin.jvm.functions.Function2, yF):java.lang.Object");
    }

    public final void close() {
        tearDown();
    }

    @Override // com.adapty.p007ui.internal.script.JSEngine
    public Object execute(String str, InterfaceC8489yF interfaceC8489yF) {
        return withSandboxRecovery("execute", null, new JSEngineAndroidx$execute$2(AbstractC13977y12.m35973e0("\n            (async function() {\n                try {\n                    const result = await (0, eval)(" + this.gson.m7080j(str) + ");\n                    return JSON.stringify(result);\n                } catch (e) {\n                    return JSON.stringify({ \"__adapty_js_error__\": e.toString() });\n                }\n            })();\n        "), this, null), interfaceC8489yF);
    }

    @Override // com.adapty.p007ui.internal.script.JSEngine
    public Object get(String str, InterfaceC8489yF interfaceC8489yF) {
        JSPathUtils jSPathUtils = JSPathUtils.INSTANCE;
        return withSandboxRecovery(AbstractC8323vk.m35203n("get('", str, "')"), null, new JSEngineAndroidx$get$2(jSPathUtils.generateGetJsonScript(jSPathUtils.parsePath(str)), this, null), interfaceC8489yF);
    }

    public final Function1 getOnSandboxDied() {
        return this.onSandboxDied;
    }

    @Override // com.adapty.p007ui.internal.script.JSEngine
    public Object has(String str, InterfaceC8489yF interfaceC8489yF) {
        JSPathUtils jSPathUtils = JSPathUtils.INSTANCE;
        return withSandboxRecovery(AbstractC8323vk.m35203n("has('", str, "')"), Boolean.FALSE, new JSEngineAndroidx$has$2(jSPathUtils.generateHasScript(jSPathUtils.parsePath(str)), null), interfaceC8489yF);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object initialize(p000.InterfaceC8489yF r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.adapty.p007ui.internal.script.JSEngineAndroidx$initialize$1
            if (r0 == 0) goto L13
            r0 = r8
            com.adapty.ui.internal.script.JSEngineAndroidx$initialize$1 r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx$initialize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineAndroidx$initialize$1 r0 = new com.adapty.ui.internal.script.JSEngineAndroidx$initialize$1
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSEngineAndroidx r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx) r0
            p000.AbstractC13426uh0.m34954S(r8)
            goto L75
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L36:
            java.lang.Object r2 = r0.L$0
            com.adapty.ui.internal.script.JSEngineAndroidx r2 = (com.adapty.p007ui.internal.script.JSEngineAndroidx) r2
            p000.AbstractC13426uh0.m34954S(r8)
            goto L51
        L3e:
            p000.AbstractC13426uh0.m34954S(r8)
            com.adapty.ui.internal.script.JSEngineAndroidx$Companion r8 = com.adapty.p007ui.internal.script.JSEngineAndroidx.INSTANCE
            android.content.Context r2 = r7.context
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = r8.acquireSandbox(r2, r0)
            if (r8 != r1) goto L50
            goto L73
        L50:
            r2 = r7
        L51:
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r4 = r8.f51157a
            CA0 r4 = (p000.CA0) r4
            java.lang.Object r8 = r8.f51158b
            java.lang.Number r8 = (java.lang.Number) r8
            long r5 = r8.longValue()
            r2.jsSandbox = r4
            r2.sandboxGeneration = r5
            wA0 r8 = r4.m1116e()
            r2.jsIsolate = r8
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = r2.setupGlobalBridge(r0)
            if (r8 != r1) goto L74
        L73:
            return r1
        L74:
            r0 = r2
        L75:
            r0.startPollLoop()
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx.initialize(yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadScript(java.lang.String r9, p000.InterfaceC8489yF r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.adapty.p007ui.internal.script.JSEngineAndroidx$loadScript$1
            if (r0 == 0) goto L13
            r0 = r10
            com.adapty.ui.internal.script.JSEngineAndroidx$loadScript$1 r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx$loadScript$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineAndroidx$loadScript$1 r0 = new com.adapty.ui.internal.script.JSEngineAndroidx$loadScript$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p000.AbstractC13426uh0.m34954S(r10)
            goto L7f
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            long r5 = r0.J$0
            java.lang.Object r9 = r0.L$0
            com.adapty.ui.internal.script.JSEngineAndroidx r9 = (com.adapty.p007ui.internal.script.JSEngineAndroidx) r9
            p000.AbstractC13426uh0.m34954S(r10)     // Catch: java.lang.Exception -> L3e
            goto L7f
        L3e:
            r10 = move-exception
            goto L63
        L40:
            p000.AbstractC13426uh0.m34954S(r10)
            wA0 r10 = r8.jsIsolate
            if (r10 != 0) goto L48
            return r3
        L48:
            long r6 = r8.sandboxGeneration
            com.google.common.util.concurrent.ListenableFuture r9 = r10.m35329g(r9)     // Catch: java.lang.Exception -> L60
            java.lang.String r10 = "isolate.evaluateJavaScriptAsync(script)"
            p000.AbstractC10379bz0.m10864p(r9, r10)     // Catch: java.lang.Exception -> L60
            r0.L$0 = r8     // Catch: java.lang.Exception -> L60
            r0.J$0 = r6     // Catch: java.lang.Exception -> L60
            r0.label = r5     // Catch: java.lang.Exception -> L60
            java.lang.Object r9 = com.adapty.p007ui.internal.script.ListenableFutureAwaitKt.await(r9, r0)     // Catch: java.lang.Exception -> L60
            if (r9 != r1) goto L7f
            goto L7e
        L60:
            r10 = move-exception
            r9 = r8
            r5 = r6
        L63:
            boolean r2 = com.adapty.p007ui.internal.script.JSEngineAndroidxKt.isSandboxDead(r10)
            if (r2 == 0) goto L80
            com.adapty.utils.AdaptyLogLevel r2 = com.adapty.utils.AdaptyLogLevel.WARN
            com.adapty.ui.internal.script.JSEngineAndroidx$loadScript$2 r7 = new com.adapty.ui.internal.script.JSEngineAndroidx$loadScript$2
            r7.<init>(r10)
            com.adapty.p007ui.internal.utils.UtilsKt.log(r2, r7)
            r10 = 0
            r0.L$0 = r10
            r0.label = r4
            java.lang.Object r9 = r9.reinitializeSandbox(r5, r0)
            if (r9 != r1) goto L7f
        L7e:
            return r1
        L7f:
            return r3
        L80:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx.loadScript(java.lang.String, yF):java.lang.Object");
    }

    @Override // com.adapty.p007ui.internal.script.JSEngine
    public Object put(String str, Object obj, InterfaceC8489yF interfaceC8489yF) {
        String m7080j;
        boolean z = obj instanceof Number ? true : obj instanceof Boolean;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            m7080j = obj.toString();
        } else {
            if (!(obj instanceof String ? true : obj instanceof Map ? true : obj instanceof List)) {
                UtilsKt.log(AdaptyLogLevel.WARN, new JSEngineAndroidx$put$scriptValue$1(obj));
                return ti2;
            }
            m7080j = this.gson.m7080j(obj);
        }
        JSPathUtils jSPathUtils = JSPathUtils.INSTANCE;
        List<PathComponent> parsePath = jSPathUtils.parsePath(str);
        AbstractC10379bz0.m10864p(m7080j, "scriptValue");
        Object withSandboxRecovery = withSandboxRecovery(AbstractC8323vk.m35203n("put('", str, "')"), ti2, new JSEngineAndroidx$put$2(jSPathUtils.generateSetValueScript(parsePath, m7080j), null), interfaceC8489yF);
        return withSandboxRecovery == EnumC1281TG.f14601a ? withSandboxRecovery : ti2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.adapty.p007ui.internal.script.JSEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object reset(p000.InterfaceC8489yF r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.adapty.p007ui.internal.script.JSEngineAndroidx$reset$1
            if (r0 == 0) goto L13
            r0 = r7
            com.adapty.ui.internal.script.JSEngineAndroidx$reset$1 r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx$reset$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.ui.internal.script.JSEngineAndroidx$reset$1 r0 = new com.adapty.ui.internal.script.JSEngineAndroidx$reset$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p000.AbstractC13426uh0.m34954S(r7)
            goto L6a
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L34:
            java.lang.Object r0 = r0.L$0
            com.adapty.ui.internal.script.JSEngineAndroidx r0 = (com.adapty.p007ui.internal.script.JSEngineAndroidx) r0
            p000.AbstractC13426uh0.m34954S(r7)
            goto L5d
        L3c:
            p000.AbstractC13426uh0.m34954S(r7)
            r6.tearDownIsolate()
            java.util.Set<java.lang.String> r7 = r6.addedInterfaces
            r7.clear()
            CA0 r7 = r6.jsSandbox
            if (r7 == 0) goto L61
            wA0 r7 = r7.m1116e()
            r6.jsIsolate = r7
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = r6.setupGlobalBridge(r0)
            if (r7 != r1) goto L5c
            goto L69
        L5c:
            r0 = r6
        L5d:
            r0.startPollLoop()
            return r3
        L61:
            r0.label = r4
            java.lang.Object r7 = r6.initialize(r0)
            if (r7 != r1) goto L6a
        L69:
            return r1
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.script.JSEngineAndroidx.reset(yF):java.lang.Object");
    }

    public final void setOnSandboxDied(Function1 function1) {
        this.onSandboxDied = function1;
    }
}
