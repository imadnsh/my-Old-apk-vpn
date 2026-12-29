package com.adapty.internal.crossplatform.p005ui;

import android.content.Context;
import android.view.View;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.SerializationHelper;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiDialog;
import com.adapty.internal.crossplatform.p005ui.CrossplatformUiHelper;
import com.adapty.internal.utils.LibraryGroupInternalsKt;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.p007ui.AdaptyFlowView;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C5383v8;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10188ap2;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC7626li;
import p000.AbstractC8432xM;
import p000.InterfaceC13449uo2;
import p000.InterfaceC9040He0;
import p000.Ti2;
import p000.V31;

@Metadata(m32049d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u000fJ#\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u000fJ\u0015\u0010 \u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000b¢\u0006\u0004\b(\u0010)JU\u00102\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010/\u001a\u00020\u00062\"\b\u0002\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u000100¢\u0006\u0004\b2\u00103JU\u00102\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\"2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010\u00012\u0006\u0010/\u001a\u00020\u00062\"\b\u0002\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u000100¢\u0006\u0004\b2\u00104J\u001f\u00109\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u00020\u00192\u0006\u00107\u001a\u000206¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b;\u0010<J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\"¢\u0006\u0004\b;\u0010'JE\u0010>\u001a\u0002062\u0006\u00105\u001a\u00020\u00192.\b\u0002\u00101\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b00\u0018\u00010=¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020@H\u0002¢\u0006\u0004\bA\u0010BJ\u001f\u0010G\u001a\u00020\u00062\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bG\u0010HJ\u001f\u0010M\u001a\u00020\u00062\u0006\u0010J\u001a\u00020I2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u0010\u000fJc\u0010W\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\"2\u0006\u0010Q\u001a\u00020P2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010R2\u0006\u0010V\u001a\u00020U2\u0006\u0010/\u001a\u00020\u00062\"\b\u0002\u00101\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b\u0018\u000100H\u0002¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010YR \u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00190Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R,\u0010^\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00140]0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010\\R \u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020@0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\\R,\u0010`\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020E0=0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010\\R,\u0010a\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020K0=0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010\\R\"\u0010b\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bb\u0010d\"\u0004\be\u0010fR\"\u0010g\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010c\u001a\u0004\bg\u0010d\"\u0004\bh\u0010fR0\u0010k\u001a\u0010\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020\u000b\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR$\u0010r\u001a\u0004\u0018\u00010q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010y¨\u0006z"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "", "Lcom/adapty/internal/crossplatform/SerializationHelper;", "serializationHelper", "<init>", "(Lcom/adapty/internal/crossplatform/SerializationHelper;)V", "", "eventId", "", "granted", "detail", "LTi2;", "resolvePermission", "(Ljava/lang/String;ZLjava/lang/String;)V", "resolveObserverPurchaseStart", "(Ljava/lang/String;)V", "resolveObserverPurchaseFinish", "resolveObserverRestoreStart", "resolveObserverRestoreFinish", "key", "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;", "callback", "addPendingDismissCallback", "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V", "removePendingDismissCallback", "Lcom/adapty/internal/crossplatform/ui/FlowUiData;", "getData", "(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/FlowUiData;", "data", "putData", "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V", "removeData", "hasData", "(Ljava/lang/String;)Z", "Lcom/adapty/ui/AdaptyFlowView;", "getCurrentView", "()Lcom/adapty/ui/AdaptyFlowView;", AdaptyUiEventListener.VIEW, "setCurrentView", "(Lcom/adapty/ui/AdaptyFlowView;)V", "clearCurrentView", "()V", "Lcom/adapty/internal/crossplatform/ui/FlowView;", "flowView", "Luo2;", "viewModelStoreOwner", "args", "id", "Lkotlin/Function3;", "platformViewOnEvent", "setupFlowView", "(Lcom/adapty/internal/crossplatform/ui/FlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V", "(Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V", "currentData", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;", "eventListener", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "observerModeHandlerOrNull", "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;)Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "clearFlowView", "(Lcom/adapty/internal/crossplatform/ui/FlowView;)V", "Lkotlin/Pair;", "newFlowEventListener", "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;", "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;", "registerPermissionRequest", "(Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;)Ljava/lang/String;", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;", "onStartPurchase", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;", "onFinishPurchase", "registerObserverPurchase", "(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)Ljava/lang/String;", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;", "onStartRestore", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;", "onFinishRestore", "registerObserverRestore", "(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)Ljava/lang/String;", "invokePendingDismissCallbacks", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "viewConfig", "", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;", "createFlowViewArgs", "showFlowWithConfig", "(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V", "Lcom/adapty/internal/crossplatform/SerializationHelper;", "Ljava/util/concurrent/ConcurrentHashMap;", "cachedFlowUiData", "Ljava/util/concurrent/ConcurrentHashMap;", "", "pendingDismissCallbacks", "permissionCallbacks", "observerPurchaseCallbacks", "observerRestoreCallbacks", "isObserverMode", "Z", "()Z", "setObserverMode", "(Z)V", C5383v8.f38079m, "setShown", "Lkotlin/Function1;", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;", "uiEventsObserver", "Lkotlin/jvm/functions/Function1;", "getUiEventsObserver", "()Lkotlin/jvm/functions/Function1;", "setUiEventsObserver", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;", "onDialogActionListener", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;", "getOnDialogActionListener", "()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;", "setOnDialogActionListener", "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;)V", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FlowUiManager {
    private final ConcurrentHashMap<String, FlowUiData> cachedFlowUiData;
    private WeakReference<AdaptyFlowView> flowView;
    private boolean isObserverMode;
    private boolean isShown;
    private final ConcurrentHashMap<String, Pair<AdaptyUiObserverModeHandler.PurchaseStartCallback, AdaptyUiObserverModeHandler.PurchaseFinishCallback>> observerPurchaseCallbacks;
    private final ConcurrentHashMap<String, Pair<AdaptyUiObserverModeHandler.RestoreStartCallback, AdaptyUiObserverModeHandler.RestoreFinishCallback>> observerRestoreCallbacks;
    private AdaptyUiDialog.Listener onDialogActionListener;
    private final ConcurrentHashMap<String, List<CrossplatformUiHelper.Callback<Ti2>>> pendingDismissCallbacks;
    private final ConcurrentHashMap<String, AdaptyFlowEventListener.PermissionCallback> permissionCallbacks;
    private final SerializationHelper serializationHelper;
    private Function1 uiEventsObserver;

    public FlowUiManager(SerializationHelper serializationHelper) {
        AbstractC10379bz0.m10865q(serializationHelper, "serializationHelper");
        this.serializationHelper = serializationHelper;
        this.cachedFlowUiData = new ConcurrentHashMap<>();
        this.pendingDismissCallbacks = new ConcurrentHashMap<>();
        this.permissionCallbacks = new ConcurrentHashMap<>();
        this.observerPurchaseCallbacks = new ConcurrentHashMap<>();
        this.observerRestoreCallbacks = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokePendingDismissCallbacks(String key) {
        List<CrossplatformUiHelper.Callback<Ti2>> remove = this.pendingDismissCallbacks.remove(key);
        if (remove == null) {
            return;
        }
        synchronized (remove) {
            Iterator<T> it = remove.iterator();
            while (it.hasNext()) {
                ((CrossplatformUiHelper.Callback) it.next()).invoke(Ti2.f14964a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdaptyUiEventListener newFlowEventListener$default(FlowUiManager flowUiManager, FlowUiData flowUiData, Pair pair, int i, Object obj) {
        if ((i & 2) != 0) {
            pair = null;
        }
        return flowUiManager.newFlowEventListener(flowUiData, pair);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String registerObserverPurchase(AdaptyUiObserverModeHandler.PurchaseStartCallback onStartPurchase, AdaptyUiObserverModeHandler.PurchaseFinishCallback onFinishPurchase) {
        String m35719e = AbstractC8432xM.m35719e("randomUUID().toString()");
        this.observerPurchaseCallbacks.put(m35719e, new Pair<>(onStartPurchase, onFinishPurchase));
        return m35719e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String registerObserverRestore(AdaptyUiObserverModeHandler.RestoreStartCallback onStartRestore, AdaptyUiObserverModeHandler.RestoreFinishCallback onFinishRestore) {
        String m35719e = AbstractC8432xM.m35719e("randomUUID().toString()");
        this.observerRestoreCallbacks.put(m35719e, new Pair<>(onStartRestore, onFinishRestore));
        return m35719e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String registerPermissionRequest(AdaptyFlowEventListener.PermissionCallback callback) {
        String m35719e = AbstractC8432xM.m35719e("randomUUID().toString()");
        this.permissionCallbacks.put(m35719e, callback);
        return m35719e;
    }

    public static /* synthetic */ void setupFlowView$default(FlowUiManager flowUiManager, FlowView flowView, InterfaceC13449uo2 interfaceC13449uo2, Object obj, String str, InterfaceC9040He0 interfaceC9040He0, int i, Object obj2) {
        if ((i & 16) != 0) {
            interfaceC9040He0 = null;
        }
        flowUiManager.setupFlowView(flowView, interfaceC13449uo2, obj, str, interfaceC9040He0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showFlowWithConfig(AdaptyFlowView flowView, AdaptyUI.FlowConfiguration viewConfig, List<AdaptyPaywallProduct> products, CreateFlowViewArgs createFlowViewArgs, String id, InterfaceC9040He0 platformViewOnEvent) {
        FlowUiData flowUiData = new FlowUiData(viewConfig, products, createFlowViewArgs, new AdaptyUiFlowView(createFlowViewArgs.getFlow(), id, viewConfig.getLocalizationId()));
        AdaptyUiEventListener newFlowEventListener = newFlowEventListener(flowUiData, platformViewOnEvent != null ? new Pair<>(id, platformViewOnEvent) : null);
        ExtKt.show(flowView, viewConfig, products, newFlowEventListener, createFlowViewArgs.getCustomAssets(), createFlowViewArgs.getCustomTags(), createFlowViewArgs.getCustomTimers(), createFlowViewArgs.getEnableSafeAreaPaddings(), observerModeHandlerOrNull(flowUiData, newFlowEventListener));
    }

    public static /* synthetic */ void showFlowWithConfig$default(FlowUiManager flowUiManager, AdaptyFlowView adaptyFlowView, AdaptyUI.FlowConfiguration flowConfiguration, List list, CreateFlowViewArgs createFlowViewArgs, String str, InterfaceC9040He0 interfaceC9040He0, int i, Object obj) {
        if ((i & 32) != 0) {
            interfaceC9040He0 = null;
        }
        flowUiManager.showFlowWithConfig(adaptyFlowView, flowConfiguration, list, createFlowViewArgs, str, interfaceC9040He0);
    }

    public final void addPendingDismissCallback(String key, CrossplatformUiHelper.Callback<Ti2> callback) {
        List<CrossplatformUiHelper.Callback<Ti2>> putIfAbsent;
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(callback, "callback");
        ConcurrentHashMap<String, List<CrossplatformUiHelper.Callback<Ti2>>> concurrentHashMap = this.pendingDismissCallbacks;
        List<CrossplatformUiHelper.Callback<Ti2>> list = concurrentHashMap.get(key);
        if (list == null && (putIfAbsent = concurrentHashMap.putIfAbsent(key, (list = new ArrayList<>()))) != null) {
            list = putIfAbsent;
        }
        List<CrossplatformUiHelper.Callback<Ti2>> list2 = list;
        synchronized (list2) {
            list2.add(callback);
        }
    }

    public final void clearCurrentView() {
        WeakReference<AdaptyFlowView> weakReference = this.flowView;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    public final void clearFlowView(FlowView flowView) {
        AbstractC10379bz0.m10865q(flowView, "flowView");
        clearFlowView(flowView.getFlowView());
    }

    public final AdaptyFlowView getCurrentView() {
        WeakReference<AdaptyFlowView> weakReference = this.flowView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final FlowUiData getData(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.cachedFlowUiData.get(key);
    }

    public final AdaptyUiDialog.Listener getOnDialogActionListener() {
        return this.onDialogActionListener;
    }

    public final Function1 getUiEventsObserver() {
        return this.uiEventsObserver;
    }

    public final boolean hasData(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.cachedFlowUiData.get(key) != null;
    }

    /* renamed from: isObserverMode, reason: from getter */
    public final boolean getIsObserverMode() {
        return this.isObserverMode;
    }

    /* renamed from: isShown, reason: from getter */
    public final boolean getIsShown() {
        return this.isShown;
    }

    public final AdaptyUiEventListener newFlowEventListener(final FlowUiData currentData, final Pair<String, ? extends InterfaceC9040He0> platformViewOnEvent) {
        AbstractC10379bz0.m10865q(currentData, "currentData");
        return new AdaptyUiEventListener(platformViewOnEvent, this) { // from class: com.adapty.internal.crossplatform.ui.FlowUiManager$newFlowEventListener$1
            final /* synthetic */ Pair<String, InterfaceC9040He0> $platformViewOnEvent;
            final /* synthetic */ FlowUiManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(FlowUiData.this);
                this.$platformViewOnEvent = platformViewOnEvent;
                this.this$0 = this;
            }

            @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
            public AdaptyFlowEventListener.PurchaseParamsCallback.Companion onAwaitingPurchaseParams(AdaptyPaywallProduct product, Context context, AdaptyFlowEventListener.PurchaseParamsCallback onPurchaseParamsReceived) {
                AdaptyPurchaseParameters adaptyPurchaseParameters;
                AbstractC10379bz0.m10865q(product, "product");
                AbstractC10379bz0.m10865q(context, "context");
                AbstractC10379bz0.m10865q(onPurchaseParamsReceived, "onPurchaseParamsReceived");
                String adaptyProductId = product.getPayloadData().getAdaptyProductId();
                Map<String, AdaptyPurchaseParameters> productPurchaseParams = FlowUiData.this.getProductPurchaseParams();
                if (productPurchaseParams == null || (adaptyPurchaseParameters = productPurchaseParams.get(adaptyProductId)) == null) {
                    adaptyPurchaseParameters = AdaptyPurchaseParameters.Empty;
                }
                onPurchaseParamsReceived.invoke(adaptyPurchaseParameters);
                return AdaptyFlowEventListener.PurchaseParamsCallback.INSTANCE;
            }

            @Override // com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener
            public void onEvent(AdaptyUiEvent event) {
                AbstractC10379bz0.m10865q(event, "event");
                Pair<String, InterfaceC9040He0> pair = this.$platformViewOnEvent;
                if (pair == null) {
                    Function1 uiEventsObserver = this.this$0.getUiEventsObserver();
                    if (uiEventsObserver != null) {
                        uiEventsObserver.invoke(event);
                        return;
                    }
                    return;
                }
                String str = (String) pair.f51157a;
                InterfaceC9040He0 interfaceC9040He0 = (InterfaceC9040He0) pair.f51158b;
                String id = event.getId();
                String json = this.this$0.serializationHelper.toJson(event.getData());
                AbstractC10379bz0.m10864p(json, "serializationHelper.toJson(event.data)");
                interfaceC9040He0.invoke(str, id, json);
            }

            @Override // com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener, com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
            public void onFlowClosed() {
                super.onFlowClosed();
                this.this$0.invokePendingDismissCallbacks(FlowUiData.this.getView().getId());
            }

            @Override // com.adapty.p007ui.listeners.AdaptyFlowDefaultEventListener, com.adapty.p007ui.listeners.AdaptyFlowEventListener
            public void onShowRequestPermission(String permission, Map<String, String> customArgs, AdaptyFlowEventListener.PermissionCallback callback, Context context) {
                String registerPermissionRequest;
                AbstractC10379bz0.m10865q(callback, "callback");
                AbstractC10379bz0.m10865q(context, "context");
                registerPermissionRequest = this.this$0.registerPermissionRequest(callback);
                Pair pair = new Pair(AdaptyUiEventListener.VIEW, FlowUiData.this.getView());
                Pair pair2 = new Pair("event_id", registerPermissionRequest);
                if (permission == null) {
                    permission = "";
                }
                Pair[] pairArr = (Pair[]) AbstractC7626li.m32302u0(new Pair[]{pair, pair2, new Pair(AdaptyUiEventListener.PERMISSION, permission), customArgs != null ? new Pair(AdaptyUiEventListener.CUSTOM_ARGS, customArgs) : null}).toArray(new Pair[0]);
                onEvent(new AdaptyUiEvent(AdaptyUiEventListener.FLOW_VIEW_DID_ASK_PERMISSION, (Pair<String, ? extends Object>[]) Arrays.copyOf(pairArr, pairArr.length)));
            }
        };
    }

    public final AdaptyUiObserverModeHandler observerModeHandlerOrNull(FlowUiData currentData, AdaptyUiEventListener eventListener) {
        AbstractC10379bz0.m10865q(currentData, "currentData");
        AbstractC10379bz0.m10865q(eventListener, "eventListener");
        if (this.isObserverMode) {
            return new FlowUiManager$observerModeHandlerOrNull$1(this, eventListener, currentData);
        }
        return null;
    }

    public final void putData(String key, FlowUiData data) {
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(data, "data");
        this.cachedFlowUiData.put(key, data);
    }

    public final void removeData(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        this.cachedFlowUiData.remove(key);
    }

    public final void removePendingDismissCallback(String key, CrossplatformUiHelper.Callback<Ti2> callback) {
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(callback, "callback");
        List<CrossplatformUiHelper.Callback<Ti2>> list = this.pendingDismissCallbacks.get(key);
        if (list != null) {
            synchronized (list) {
                list.remove(callback);
            }
        }
    }

    public final void resolveObserverPurchaseFinish(String eventId) {
        AdaptyUiObserverModeHandler.PurchaseFinishCallback purchaseFinishCallback;
        AbstractC10379bz0.m10865q(eventId, "eventId");
        Pair<AdaptyUiObserverModeHandler.PurchaseStartCallback, AdaptyUiObserverModeHandler.PurchaseFinishCallback> remove = this.observerPurchaseCallbacks.remove(eventId);
        if (remove == null || (purchaseFinishCallback = (AdaptyUiObserverModeHandler.PurchaseFinishCallback) remove.f51158b) == null) {
            return;
        }
        purchaseFinishCallback.invoke();
    }

    public final void resolveObserverPurchaseStart(String eventId) {
        AdaptyUiObserverModeHandler.PurchaseStartCallback purchaseStartCallback;
        AbstractC10379bz0.m10865q(eventId, "eventId");
        Pair<AdaptyUiObserverModeHandler.PurchaseStartCallback, AdaptyUiObserverModeHandler.PurchaseFinishCallback> pair = this.observerPurchaseCallbacks.get(eventId);
        if (pair == null || (purchaseStartCallback = (AdaptyUiObserverModeHandler.PurchaseStartCallback) pair.f51157a) == null) {
            return;
        }
        purchaseStartCallback.invoke();
    }

    public final void resolveObserverRestoreFinish(String eventId) {
        AdaptyUiObserverModeHandler.RestoreFinishCallback restoreFinishCallback;
        AbstractC10379bz0.m10865q(eventId, "eventId");
        Pair<AdaptyUiObserverModeHandler.RestoreStartCallback, AdaptyUiObserverModeHandler.RestoreFinishCallback> remove = this.observerRestoreCallbacks.remove(eventId);
        if (remove == null || (restoreFinishCallback = (AdaptyUiObserverModeHandler.RestoreFinishCallback) remove.f51158b) == null) {
            return;
        }
        restoreFinishCallback.invoke();
    }

    public final void resolveObserverRestoreStart(String eventId) {
        AdaptyUiObserverModeHandler.RestoreStartCallback restoreStartCallback;
        AbstractC10379bz0.m10865q(eventId, "eventId");
        Pair<AdaptyUiObserverModeHandler.RestoreStartCallback, AdaptyUiObserverModeHandler.RestoreFinishCallback> pair = this.observerRestoreCallbacks.get(eventId);
        if (pair == null || (restoreStartCallback = (AdaptyUiObserverModeHandler.RestoreStartCallback) pair.f51157a) == null) {
            return;
        }
        restoreStartCallback.invoke();
    }

    public final void resolvePermission(String eventId, boolean granted, String detail) {
        AbstractC10379bz0.m10865q(eventId, "eventId");
        AdaptyFlowEventListener.PermissionCallback remove = this.permissionCallbacks.remove(eventId);
        if (remove != null) {
            remove.invoke(granted, detail);
        }
    }

    public final void setCurrentView(AdaptyFlowView view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.flowView = new WeakReference<>(view);
    }

    public final void setObserverMode(boolean z) {
        this.isObserverMode = z;
    }

    public final void setOnDialogActionListener(AdaptyUiDialog.Listener listener) {
        this.onDialogActionListener = listener;
    }

    public final void setShown(boolean z) {
        this.isShown = z;
    }

    public final void setUiEventsObserver(Function1 function1) {
        this.uiEventsObserver = function1;
    }

    public final void setupFlowView(FlowView flowView, InterfaceC13449uo2 viewModelStoreOwner, Object args, String id, InterfaceC9040He0 platformViewOnEvent) {
        AbstractC10379bz0.m10865q(flowView, "flowView");
        AbstractC10379bz0.m10865q(id, "id");
        setupFlowView(flowView.getFlowView(), viewModelStoreOwner, args, id, platformViewOnEvent);
    }

    public static /* synthetic */ void setupFlowView$default(FlowUiManager flowUiManager, AdaptyFlowView adaptyFlowView, InterfaceC13449uo2 interfaceC13449uo2, Object obj, String str, InterfaceC9040He0 interfaceC9040He0, int i, Object obj2) {
        if ((i & 16) != 0) {
            interfaceC9040He0 = null;
        }
        flowUiManager.setupFlowView(adaptyFlowView, interfaceC13449uo2, obj, str, interfaceC9040He0);
    }

    public final void clearFlowView(AdaptyFlowView flowView) {
        AbstractC10379bz0.m10865q(flowView, "flowView");
        try {
            Method declaredMethod = AdaptyFlowView.class.getDeclaredMethod("getViewModel", null);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(flowView, null);
            FlowViewModel flowViewModel = invoke instanceof FlowViewModel ? (FlowViewModel) invoke : null;
            V31 dataState = flowViewModel != null ? flowViewModel.getDataState() : null;
            if (dataState != null) {
                dataState.setValue(null);
            }
        } catch (Throwable th) {
            AbstractC13426uh0.m34972o(th);
        }
        AbstractC10188ap2.m10473b(flowView, null);
    }

    public final void setupFlowView(final AdaptyFlowView flowView, final InterfaceC13449uo2 viewModelStoreOwner, final Object args, final String id, final InterfaceC9040He0 platformViewOnEvent) {
        AbstractC10379bz0.m10865q(flowView, "flowView");
        AbstractC10379bz0.m10865q(id, "id");
        if (flowView.getId() == -1) {
            flowView.setId(View.generateViewId());
        }
        if (!flowView.isAttachedToWindow()) {
            flowView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.adapty.internal.crossplatform.ui.FlowUiManager$setupFlowView$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    flowView.removeOnAttachStateChangeListener(this);
                    if (AbstractC10188ap2.m10472a(flowView) == null) {
                        AbstractC10188ap2.m10473b(flowView, viewModelStoreOwner);
                    }
                    Object obj = args;
                    Object obj2 = null;
                    String str = obj instanceof String ? (String) obj : null;
                    if (str != null) {
                        SerializationHelper serializationHelper = this.serializationHelper;
                        try {
                            if (str.length() <= 0) {
                                str = null;
                            }
                            if (str != null) {
                                obj2 = serializationHelper.fromJson(str, CreateFlowViewArgs.class);
                            }
                        } catch (Throwable unused) {
                        }
                        CreateFlowViewArgs createFlowViewArgs = (CreateFlowViewArgs) obj2;
                        if (createFlowViewArgs != null) {
                            AdaptyFlow flow = createFlowViewArgs.getFlow();
                            AdaptyUI.getFlowConfiguration$default(flow, createFlowViewArgs.getLocale(), null, new FlowUiManager$setupFlowView$1$1(createFlowViewArgs, flow, this, flowView, id, platformViewOnEvent), 4, null);
                            return;
                        }
                    }
                    LibraryGroupInternalsKt.log(AdaptyLogLevel.ERROR, new FlowUiManager$setupFlowView$1$createFlowViewArgs$2$1(args));
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
            return;
        }
        if (AbstractC10188ap2.m10472a(flowView) == null) {
            AbstractC10188ap2.m10473b(flowView, viewModelStoreOwner);
        }
        Object obj = null;
        String str = args instanceof String ? (String) args : null;
        if (str != null) {
            SerializationHelper serializationHelper = this.serializationHelper;
            try {
                if (str.length() <= 0) {
                    str = null;
                }
                if (str != null) {
                    obj = serializationHelper.fromJson(str, CreateFlowViewArgs.class);
                }
            } catch (Throwable unused) {
            }
            CreateFlowViewArgs createFlowViewArgs = (CreateFlowViewArgs) obj;
            if (createFlowViewArgs != null) {
                AdaptyFlow flow = createFlowViewArgs.getFlow();
                AdaptyUI.getFlowConfiguration$default(flow, createFlowViewArgs.getLocale(), null, new FlowUiManager$setupFlowView$1$1(createFlowViewArgs, flow, this, flowView, id, platformViewOnEvent), 4, null);
                return;
            }
        }
        LibraryGroupInternalsKt.log(AdaptyLogLevel.ERROR, new FlowUiManager$setupFlowView$1$createFlowViewArgs$2$1(args));
    }
}
