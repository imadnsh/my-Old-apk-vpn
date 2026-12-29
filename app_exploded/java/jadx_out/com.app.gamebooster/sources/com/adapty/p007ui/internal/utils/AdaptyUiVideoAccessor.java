package com.adapty.p007ui.internal.utils;

import android.content.Context;
import com.adapty.internal.p006di.DIObject;
import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.Uv2;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\\\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0082\b¢\u0006\u0004\b\r\u0010\u000eJS\u0010\u000f\u001a\u0004\u0018\u00010\u00012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ9\u0010\u0015\u001a.\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0011\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00120\u0011j\u0002`\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J?\u0010\u001d\u001a,\u0012&\u0012$\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001c0\u00110\u001a\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eR!\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R!\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"¨\u0006'"}, m32050d2 = {"Lcom/adapty/ui/internal/utils/AdaptyUiVideoAccessor;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "sourceClass", "", "parameterTypes", "", "name", "obj", "args", "invokeDeclaredMethodIfExists", "(Ljava/lang/Class;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/Object;Ljava/util/Collection;)Ljava/lang/Object;", "invokeDeclaredMethod", "Lkotlin/Function2;", "", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;", "Lcom/adapty/ui/internal/mapping/element/Assets;", "Lcom/adapty/ui/internal/ui/element/UIElement;", "createVideoMapperFnOrNull", "()Lkotlin/jvm/functions/Function2;", "Landroid/content/Context;", "context", "", "Lkotlin/Pair;", "LXD0;", "Lcom/adapty/internal/di/DIObject;", "provideDeps", "(Landroid/content/Context;)Ljava/lang/Iterable;", "videoElementMapperClass$delegate", "Lkotlin/Lazy;", "getVideoElementMapperClass", "()Ljava/lang/Class;", "videoElementMapperClass", "utilClass$delegate", "getUtilClass", "utilClass", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyUiVideoAccessor {

    /* renamed from: videoElementMapperClass$delegate, reason: from kotlin metadata */
    private final Lazy videoElementMapperClass = AbstractC13019s81.m34078U(AdaptyUiVideoAccessor$videoElementMapperClass$2.INSTANCE);

    /* renamed from: utilClass$delegate, reason: from kotlin metadata */
    private final Lazy utilClass = AbstractC13019s81.m34078U(AdaptyUiVideoAccessor$utilClass$2.INSTANCE);

    private final Class<?> getUtilClass() {
        return (Class) this.utilClass.getValue();
    }

    private final Class<?> getVideoElementMapperClass() {
        return (Class) this.videoElementMapperClass.getValue();
    }

    private final Object invokeDeclaredMethod(Class<?> sourceClass, Collection<? extends Class<?>> parameterTypes, String name, Object obj, Collection<? extends Object> args) {
        if (sourceClass == null) {
            return null;
        }
        Class[] clsArr = (Class[]) parameterTypes.toArray(new Class[0]);
        Method declaredMethod = sourceClass.getDeclaredMethod(name, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        if (declaredMethod == null) {
            return null;
        }
        declaredMethod.setAccessible(true);
        Object[] array = args.toArray(new Object[0]);
        return declaredMethod.invoke(obj, Arrays.copyOf(array, array.length));
    }

    private final <T> T invokeDeclaredMethodIfExists(Class<?> sourceClass, Collection<? extends Class<?>> parameterTypes, String name, Object obj, Collection<? extends Object> args) {
        try {
            invokeDeclaredMethod(sourceClass, parameterTypes, name, obj, args);
            AbstractC10379bz0.m10849c0();
            throw null;
        } catch (Throwable th) {
            T t = (T) AbstractC13426uh0.m34972o(th);
            Throwable m31478a = C11574jI1.m31478a(t);
            if (m31478a == null) {
                return t;
            }
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyUiVideoAccessor$invokeDeclaredMethodIfExists$2$1(name, m31478a));
            return null;
        }
    }

    public final Function2 createVideoMapperFnOrNull() {
        Object m34972o;
        Class<?> videoElementMapperClass;
        Object obj = null;
        try {
            videoElementMapperClass = getVideoElementMapperClass();
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (videoElementMapperClass == null) {
            return null;
        }
        m34972o = new AdaptyUiVideoAccessor$createVideoMapperFnOrNull$1$fn$1(videoElementMapperClass.getDeclaredMethod("toVideoElement", Map.class, Map.class));
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            obj = m34972o;
        } else {
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyUiVideoAccessor$createVideoMapperFnOrNull$2$1(m31478a));
        }
        return (Function2) obj;
    }

    public final Iterable<Pair<XD0, Map<String, DIObject<?>>>> provideDeps(Context context) {
        Object m34972o;
        Object invokeDeclaredMethod;
        AbstractC10379bz0.m10865q(context, "context");
        Class<?> utilClass = getUtilClass();
        Object obj = null;
        if (utilClass == null) {
            return null;
        }
        try {
            invokeDeclaredMethod = invokeDeclaredMethod(utilClass, Uv2.m7483R(Context.class), "providePlayerDeps", null, Uv2.m7483R(context));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (invokeDeclaredMethod == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.Iterable<kotlin.Pair<kotlin.reflect.KClass<*>, kotlin.collections.Map<kotlin.String?, com.adapty.internal.di.DIObject<*>>>>");
        }
        m34972o = (Iterable) invokeDeclaredMethod;
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            obj = m34972o;
        } else {
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyUiVideoAccessor$invokeDeclaredMethodIfExists$2$1("providePlayerDeps", m31478a));
        }
        return (Iterable) obj;
    }
}
