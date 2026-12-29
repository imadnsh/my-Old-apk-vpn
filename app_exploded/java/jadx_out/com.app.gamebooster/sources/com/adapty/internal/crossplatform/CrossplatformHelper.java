package com.adapty.internal.crossplatform;

import android.app.Application;
import android.content.Context;
import com.adapty.internal.crossplatform.p005ui.Dependencies;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.utils.FileLocation;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.C1058Ps;
import p000.OM0;

@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001b¨\u0006\u001d"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/CrossplatformHelper;", "", "Lcom/adapty/internal/crossplatform/AdaptyCallHandler;", "callHandler", "<init>", "(Lcom/adapty/internal/crossplatform/AdaptyCallHandler;)V", "Lcom/adapty/internal/crossplatform/ActivityProvider;", "activity", "LTi2;", "setActivity", "(Lcom/adapty/internal/crossplatform/ActivityProvider;)V", "argument", "", "methodName", "Lcom/adapty/internal/crossplatform/ResultCallback;", "onResult", "onMethodCall", "(Ljava/lang/Object;Ljava/lang/String;Lcom/adapty/internal/crossplatform/ResultCallback;)V", "release", "()V", "frameworkPluginInstance", "(Ljava/lang/Object;)V", "url", "Lcom/adapty/models/AdaptyWebPresentation;", "presentation", "openUrl", "(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V", "Lcom/adapty/internal/crossplatform/AdaptyCallHandler;", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CrossplatformHelper {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);
    private static MetaInfo meta;
    private static final Lazy shared$delegate;
    private final AdaptyCallHandler callHandler;

    @Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0013H\u0007J:\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0013H\u0007J8\u0010\u001d\u001a\u00020\u00132\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR!\u0010\u000b\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/CrossplatformHelper$Companion;", "", "()V", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "meta", "Lcom/adapty/internal/crossplatform/MetaInfo;", "getMeta$crossplatform_release", "()Lcom/adapty/internal/crossplatform/MetaInfo;", "setMeta$crossplatform_release", "(Lcom/adapty/internal/crossplatform/MetaInfo;)V", "shared", "Lcom/adapty/internal/crossplatform/CrossplatformHelper;", "getShared$annotations", "getShared", "()Lcom/adapty/internal/crossplatform/CrossplatformHelper;", "shared$delegate", "Lkotlin/Lazy;", "init", "", "context", "Landroid/content/Context;", "onNewEvent", "Lcom/adapty/internal/crossplatform/EventCallback;", "", "transformFileLocation", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "isPresentationEmbedded", "frameworkPluginInstance", "initInternal", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getShared$annotations() {
        }

        public static /* synthetic */ boolean init$default(Companion companion, Context context, EventCallback eventCallback, FileLocationTransformer fileLocationTransformer, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                fileLocationTransformer = new C1058Ps(24);
            }
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.init(context, (EventCallback<String>) eventCallback, fileLocationTransformer, z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final FileLocation init$lambda$0(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            return FileLocation.INSTANCE.fromAsset(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final FileLocation init$lambda$1(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            return FileLocation.INSTANCE.fromAsset(str);
        }

        private final boolean initInternal(Object frameworkPluginInstance, Context context, EventCallback<String> onNewEvent, FileLocationTransformer transformFileLocation, boolean isPresentationEmbedded) {
            if (!CrossplatformHelper.isInitialized.compareAndSet(false, true)) {
                getShared().callHandler.getOnNewEvent().put(frameworkPluginInstance != null ? frameworkPluginInstance.toString() : null, onNewEvent);
                return false;
            }
            Dependencies dependencies = Dependencies.INSTANCE;
            Context context2 = context instanceof Application ? (Application) context : null;
            if (context2 == null) {
                context2 = context.getApplicationContext();
            }
            AbstractC10379bz0.m10864p(context2, "context as? Application …ontext.applicationContext");
            dependencies.init$crossplatform_release(context2, AbstractC10949fW0.m29439l0(new Pair(frameworkPluginInstance != null ? frameworkPluginInstance.toString() : null, onNewEvent)), transformFileLocation, isPresentationEmbedded);
            return true;
        }

        public final MetaInfo getMeta$crossplatform_release() {
            return CrossplatformHelper.meta;
        }

        public final CrossplatformHelper getShared() {
            return (CrossplatformHelper) CrossplatformHelper.shared$delegate.getValue();
        }

        public final boolean init(Context context, EventCallback<String> eventCallback) {
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(eventCallback, "onNewEvent");
            return init$default(this, context, eventCallback, null, false, 12, null);
        }

        public final void setMeta$crossplatform_release(MetaInfo metaInfo) {
            CrossplatformHelper.meta = metaInfo;
        }

        private Companion() {
        }

        public final boolean init(Context context, EventCallback<String> eventCallback, FileLocationTransformer fileLocationTransformer) {
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(eventCallback, "onNewEvent");
            AbstractC10379bz0.m10865q(fileLocationTransformer, "transformFileLocation");
            return init$default(this, context, eventCallback, fileLocationTransformer, false, 8, null);
        }

        public static /* synthetic */ boolean init$default(Companion companion, Object obj, Context context, EventCallback eventCallback, FileLocationTransformer fileLocationTransformer, boolean z, int i, Object obj2) {
            if ((i & 8) != 0) {
                fileLocationTransformer = new C1058Ps(25);
            }
            FileLocationTransformer fileLocationTransformer2 = fileLocationTransformer;
            if ((i & 16) != 0) {
                z = false;
            }
            return companion.init(obj, context, eventCallback, fileLocationTransformer2, z);
        }

        public final boolean init(Object obj, Context context, EventCallback<String> eventCallback) {
            AbstractC10379bz0.m10865q(obj, "frameworkPluginInstance");
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(eventCallback, "onNewEvent");
            return init$default(this, obj, context, eventCallback, null, false, 24, null);
        }

        public final boolean init(Object obj, Context context, EventCallback<String> eventCallback, FileLocationTransformer fileLocationTransformer) {
            AbstractC10379bz0.m10865q(obj, "frameworkPluginInstance");
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(eventCallback, "onNewEvent");
            AbstractC10379bz0.m10865q(fileLocationTransformer, "transformFileLocation");
            return init$default(this, obj, context, eventCallback, fileLocationTransformer, false, 16, null);
        }

        public final boolean init(Context context, EventCallback<String> onNewEvent, FileLocationTransformer transformFileLocation, boolean isPresentationEmbedded) {
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(onNewEvent, "onNewEvent");
            AbstractC10379bz0.m10865q(transformFileLocation, "transformFileLocation");
            return initInternal(null, context, onNewEvent, transformFileLocation, isPresentationEmbedded);
        }

        public final boolean init(Object frameworkPluginInstance, Context context, EventCallback<String> onNewEvent, FileLocationTransformer transformFileLocation, boolean isPresentationEmbedded) {
            AbstractC10379bz0.m10865q(frameworkPluginInstance, "frameworkPluginInstance");
            AbstractC10379bz0.m10865q(context, "context");
            AbstractC10379bz0.m10865q(onNewEvent, "onNewEvent");
            AbstractC10379bz0.m10865q(transformFileLocation, "transformFileLocation");
            return initInternal(frameworkPluginInstance, context, onNewEvent, transformFileLocation, isPresentationEmbedded);
        }
    }

    static {
        Dependencies dependencies = Dependencies.INSTANCE;
        shared$delegate = AbstractC13019s81.m34079V(OM0.f10863c, new C2078x40b80a21(null));
    }

    public CrossplatformHelper(AdaptyCallHandler adaptyCallHandler) {
        AbstractC10379bz0.m10865q(adaptyCallHandler, "callHandler");
        this.callHandler = adaptyCallHandler;
    }

    public static final CrossplatformHelper getShared() {
        return INSTANCE.getShared();
    }

    public static final boolean init(Context context, EventCallback<String> eventCallback) {
        return INSTANCE.init(context, eventCallback);
    }

    public static /* synthetic */ void onMethodCall$default(CrossplatformHelper crossplatformHelper, Object obj, String str, ResultCallback resultCallback, int i, Object obj2) {
        if ((i & 2) != 0) {
            str = null;
        }
        crossplatformHelper.onMethodCall(obj, str, resultCallback);
    }

    public final void onMethodCall(Object obj, ResultCallback<String> resultCallback) {
        AbstractC10379bz0.m10865q(resultCallback, "onResult");
        onMethodCall$default(this, obj, null, resultCallback, 2, null);
    }

    public final void openUrl(String url, AdaptyWebPresentation presentation) {
        AbstractC10379bz0.m10865q(url, "url");
        AbstractC10379bz0.m10865q(presentation, "presentation");
        this.callHandler.handleOpenUrl(url, presentation);
    }

    public final void release() {
        this.callHandler.getOnNewEvent().clear();
    }

    public final void setActivity(ActivityProvider activity) {
        AdaptyCallHandler adaptyCallHandler = this.callHandler;
        if (activity == null) {
            activity = ActivityProvider.INSTANCE.getEmpty();
        }
        adaptyCallHandler.setActivity(activity);
    }

    public static final boolean init(Context context, EventCallback<String> eventCallback, FileLocationTransformer fileLocationTransformer) {
        return INSTANCE.init(context, eventCallback, fileLocationTransformer);
    }

    public final void onMethodCall(Object argument, String methodName, ResultCallback<String> onResult) {
        AbstractC10379bz0.m10865q(onResult, "onResult");
        this.callHandler.onMethodCall(argument, methodName, onResult);
    }

    public final void release(Object frameworkPluginInstance) {
        AbstractC10379bz0.m10865q(frameworkPluginInstance, "frameworkPluginInstance");
        this.callHandler.getOnNewEvent().remove(frameworkPluginInstance.toString());
    }

    public static final boolean init(Context context, EventCallback<String> eventCallback, FileLocationTransformer fileLocationTransformer, boolean z) {
        return INSTANCE.init(context, eventCallback, fileLocationTransformer, z);
    }

    public static final boolean init(Object obj, Context context, EventCallback<String> eventCallback) {
        return INSTANCE.init(obj, context, eventCallback);
    }

    public static final boolean init(Object obj, Context context, EventCallback<String> eventCallback, FileLocationTransformer fileLocationTransformer) {
        return INSTANCE.init(obj, context, eventCallback, fileLocationTransformer);
    }

    public static final boolean init(Object obj, Context context, EventCallback<String> eventCallback, FileLocationTransformer fileLocationTransformer, boolean z) {
        return INSTANCE.init(obj, context, eventCallback, fileLocationTransformer, z);
    }
}
