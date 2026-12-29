package com.adapty.internal.crossplatform.p005ui;

import android.content.Context;
import com.adapty.internal.crossplatform.AdaptyCallHandler;
import com.adapty.internal.crossplatform.AdaptyImmutableMapTypeAdapterFactory;
import com.adapty.internal.crossplatform.CrossplatformHelper;
import com.adapty.internal.crossplatform.FileLocationTransformer;
import com.adapty.internal.crossplatform.RetryLazyVal;
import com.adapty.internal.crossplatform.SerializationHelper;
import com.adapty.internal.crossplatform.UrlHandler;
import com.adapty.internal.crossplatform.p005ui.DIObject;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.InterfaceC13254te0;
import p000.OM0;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0007\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0082\b¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u000f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r\"\u0004\b\u0000\u0010\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011\"\u0006\b\u0000\u0010\u0004\u0018\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0080\b¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0080\b¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010%\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\u00192\u001a\u0010\u001d\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0000¢\u0006\u0004\b#\u0010$Rb\u0010)\u001aJ\u0012\b\u0012\u0006\u0012\u0002\b\u00030'\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r0&j$\u0012\b\u0012\u0006\u0012\u0002\b\u00030'\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\r`(8@X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/Dependencies;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "named", "injectInternal", "(Ljava/lang/String;)Ljava/lang/Object;", "Lkotlin/Function0;", "initializer", "Lcom/adapty/internal/crossplatform/ui/DIObject$InitType;", "initType", "", "Lcom/adapty/internal/crossplatform/ui/DIObject;", "singleVariantDiObject", "(Lte0;Lcom/adapty/internal/crossplatform/ui/DIObject$InitType;)Ljava/util/Map;", "Lkotlin/Lazy;", "inject$crossplatform_release", "(Ljava/lang/String;)Lkotlin/Lazy;", "inject", "Lcom/adapty/internal/crossplatform/RetryLazyVal;", "safeInject$crossplatform_release", "(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/RetryLazyVal;", "safeInject", "Landroid/content/Context;", "appContext", "", "Lcom/adapty/internal/crossplatform/EventCallback;", "onNewEvent", "Lcom/adapty/internal/crossplatform/FileLocationTransformer;", "transformFileLocation", "", "isPresentationEmbedded", "LTi2;", "init$crossplatform_release", "(Landroid/content/Context;Ljava/util/Map;Lcom/adapty/internal/crossplatform/FileLocationTransformer;Z)V", "init", "Ljava/util/HashMap;", "Ljava/lang/Class;", "Lkotlin/collections/HashMap;", AdaptyImmutableMapTypeAdapterFactory.MAP, "Ljava/util/HashMap;", "getMap$crossplatform_release", "()Ljava/util/HashMap;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Dependencies {
    public static final Dependencies INSTANCE = new Dependencies();
    private static final HashMap<Class<?>, Map<String, DIObject<?>>> map = new HashMap<>();

    private Dependencies() {
    }

    public static Lazy inject$crossplatform_release$default(Dependencies dependencies, String str, int i, Object obj) {
        OM0 om0 = OM0.f10861a;
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    private final <T> T injectInternal(String named) {
        getMap$crossplatform_release();
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static Object injectInternal$default(Dependencies dependencies, String str, int i, Object obj) {
        dependencies.getMap$crossplatform_release();
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public static RetryLazyVal safeInject$crossplatform_release$default(Dependencies dependencies, String str, int i, Object obj) {
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    private final <T> Map<String, DIObject<T>> singleVariantDiObject(InterfaceC13254te0 initializer, DIObject.InitType initType) {
        return AbstractC11112gW0.m29787f0(new Pair(null, new DIObject(initializer, initType)));
    }

    public static /* synthetic */ Map singleVariantDiObject$default(Dependencies dependencies, InterfaceC13254te0 interfaceC13254te0, DIObject.InitType initType, int i, Object obj) {
        if ((i & 2) != 0) {
            initType = DIObject.InitType.SINGLETON;
        }
        return dependencies.singleVariantDiObject(interfaceC13254te0, initType);
    }

    public final /* synthetic */ HashMap getMap$crossplatform_release() {
        return map;
    }

    public final void init$crossplatform_release(Context appContext, Map onNewEvent, FileLocationTransformer transformFileLocation, boolean isPresentationEmbedded) {
        AbstractC10379bz0.m10865q(appContext, "appContext");
        AbstractC10379bz0.m10865q(onNewEvent, "onNewEvent");
        AbstractC10379bz0.m10865q(transformFileLocation, "transformFileLocation");
        AbstractC10949fW0.m29443p0(map, Uv2.m7484S(new Pair(FlowUiManager.class, singleVariantDiObject$default(this, Dependencies$init$1.INSTANCE, null, 2, null)), new Pair(OnboardingUiManager.class, singleVariantDiObject$default(this, Dependencies$init$2.INSTANCE, null, 2, null)), new Pair(CrossplatformHelper.class, singleVariantDiObject$default(this, Dependencies$init$3.INSTANCE, null, 2, null)), new Pair(SerializationHelper.class, singleVariantDiObject$default(this, new Dependencies$init$4(transformFileLocation), null, 2, null)), new Pair(AdaptyCallHandler.class, singleVariantDiObject$default(this, new Dependencies$init$5(appContext, onNewEvent, transformFileLocation), null, 2, null)), new Pair(UrlHandler.class, singleVariantDiObject$default(this, Dependencies$init$6.INSTANCE, null, 2, null)), new Pair(CrossplatformUiHelper.class, singleVariantDiObject$default(this, new Dependencies$init$7(isPresentationEmbedded), null, 2, null))));
    }

    public final <T> Lazy inject$crossplatform_release(String named) {
        OM0 om0 = OM0.f10861a;
        AbstractC10379bz0.m10849c0();
        throw null;
    }

    public final <T> RetryLazyVal<T> safeInject$crossplatform_release(String named) {
        AbstractC10379bz0.m10849c0();
        throw null;
    }
}
