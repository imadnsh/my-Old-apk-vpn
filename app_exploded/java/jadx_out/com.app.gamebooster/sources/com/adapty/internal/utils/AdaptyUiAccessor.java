package com.adapty.internal.utils;

import com.adapty.utils.AdaptyLogLevel;
import com.google.android.gms.ads.RequestConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5611t;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.Ti2;
import p000.Uv2;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\\\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0082\b¢\u0006\u0004\b\u000f\u0010\u0010JS\u0010\u0011\u001a\u0004\u0018\u00010\u00012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0010\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\f2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016R!\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010!\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0011\u0010#\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0013\u0010%\u001a\u0004\u0018\u00010\u00078F¢\u0006\u0006\u001a\u0004\b$\u0010 ¨\u0006&"}, m32050d2 = {"Lcom/adapty/internal/utils/AdaptyUiAccessor;", "", "<init>", "()V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "sourceClass", "", "name", "obj", "getDeclaredFieldOrNull", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "", "parameterTypes", "args", "invokeDeclaredMethodIfExists", "(Ljava/lang/Class;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/Object;Ljava/util/Collection;)Ljava/lang/Object;", "invokeDeclaredMethod", "", "rawConfig", "LTi2;", "preloadMedia", "(Ljava/util/Map;)V", "adaptyUiConstClass$delegate", "Lkotlin/Lazy;", "getAdaptyUiConstClass", "()Ljava/lang/Class;", "adaptyUiConstClass", "adaptyUiClass$delegate", "getAdaptyUiClass", "adaptyUiClass", "getAdaptyUiVersion", "()Ljava/lang/String;", "adaptyUiVersion", "getBuilderVersion", "builderVersion", "getBuilderSchemaVersion", "builderSchemaVersion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUiAccessor {

    /* renamed from: adaptyUiConstClass$delegate, reason: from kotlin metadata */
    private final Lazy adaptyUiConstClass = AbstractC13019s81.m34078U(AdaptyUiAccessor$adaptyUiConstClass$2.INSTANCE);

    /* renamed from: adaptyUiClass$delegate, reason: from kotlin metadata */
    private final Lazy adaptyUiClass = AbstractC13019s81.m34078U(AdaptyUiAccessor$adaptyUiClass$2.INSTANCE);

    private final Class<?> getAdaptyUiClass() {
        return (Class) this.adaptyUiClass.getValue();
    }

    private final Class<?> getAdaptyUiConstClass() {
        return (Class) this.adaptyUiConstClass.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0016 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <T> T getDeclaredFieldOrNull(java.lang.Class<?> r2, java.lang.String r3, java.lang.Object r4) {
        /*
            r1 = this;
            r0 = 0
            if (r2 == 0) goto L13
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch: java.lang.Exception -> L12
            if (r2 == 0) goto L13
            r3 = 1
            r2.setAccessible(r3)     // Catch: java.lang.Exception -> L12
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Exception -> L12
            goto L14
        L12:
            return r0
        L13:
            r2 = r0
        L14:
            if (r2 != 0) goto L17
            return r0
        L17:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.utils.AdaptyUiAccessor.getDeclaredFieldOrNull(java.lang.Class, java.lang.String, java.lang.Object):java.lang.Object");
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
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, AbstractC0804Lz.m4594k("couldn't invoke method '", name, "': (", m31478a.getLocalizedMessage(), ")"), logger.getLogExecutor());
            }
            return null;
        }
    }

    public final String getAdaptyUiVersion() {
        return (String) getDeclaredFieldOrNull(getAdaptyUiConstClass(), C5611t.f40057f, getAdaptyUiConstClass());
    }

    public final String getBuilderSchemaVersion() {
        return (String) getDeclaredFieldOrNull(getAdaptyUiConstClass(), "CONFIGURATION_FORMAT_VERSION", getAdaptyUiConstClass());
    }

    public final String getBuilderVersion() {
        String str = (String) getDeclaredFieldOrNull(getAdaptyUiConstClass(), "BUILDER_VERSION", getAdaptyUiConstClass());
        return str == null ? "3" : str;
    }

    public final void preloadMedia(Map<String, ? extends Object> rawConfig) {
        Object m34972o;
        AbstractC10379bz0.m10865q(rawConfig, "rawConfig");
        try {
            Object declaredFieldOrNull = getDeclaredFieldOrNull(getAdaptyUiClass(), "INSTANCE", getAdaptyUiClass());
            if (declaredFieldOrNull != null) {
                try {
                    m34972o = (Ti2) invokeDeclaredMethod(getAdaptyUiClass(), Uv2.m7483R(Map.class), "preloadMedia", declaredFieldOrNull, Uv2.m7483R(rawConfig));
                } catch (Throwable th) {
                    m34972o = AbstractC13426uh0.m34972o(th);
                }
                Throwable m31478a = C11574jI1.m31478a(m34972o);
                if (m31478a != null) {
                    Logger logger = Logger.INSTANCE;
                    AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
                    if (logger.canLog(adaptyLogLevel.value)) {
                        logger.getLogExecutor().execute(new Logger$log$1(adaptyLogLevel, "couldn't invoke method 'preloadMedia': (" + m31478a.getLocalizedMessage() + ")"));
                    }
                    m34972o = null;
                }
            }
        } catch (Throwable unused) {
        }
    }
}
