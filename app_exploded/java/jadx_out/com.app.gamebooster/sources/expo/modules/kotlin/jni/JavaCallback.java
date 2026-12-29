package expo.modules.kotlin.jni;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC1217SF;
import p000.Y81;

@Metadata(m32049d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u0007\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\fH\u0082 ¢\u0006\u0004\b\u0007\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0007\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0010H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0013J \u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0016J&\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0017H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0019H\u0082 ¢\u0006\u0004\b\u0007\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001bH\u0082 ¢\u0006\u0004\b\u0007\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001dH\u0082 ¢\u0006\u0004\b\u0007\u0010\u001eJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0007\u0010!J\u0018\u0010#\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\"H\u0082 ¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020%H\u0082 ¢\u0006\u0004\b&\u0010'J\u0018\u0010)\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020(H\u0082 ¢\u0006\u0004\b)\u0010*J\u0018\u0010,\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020+H\u0082 ¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.¨\u0006/"}, m32050d2 = {"Lexpo/modules/kotlin/jni/JavaCallback;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "mHybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "LTi2;", "invokeNative", "()V", "", "result", "(I)V", "", "(Z)V", "", "(D)V", "", "(F)V", "", "(Ljava/lang/String;)V", "", "", "(Ljava/util/Collection;)V", "", "(Ljava/util/Map;)V", "Lcom/facebook/react/bridge/WritableNativeArray;", "(Lcom/facebook/react/bridge/WritableNativeArray;)V", "Lcom/facebook/react/bridge/WritableNativeMap;", "(Lcom/facebook/react/bridge/WritableNativeMap;)V", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "(Lexpo/modules/kotlin/sharedobjects/SharedObject;)V", BackendInternalErrorDeserializer.CODE, "errorMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "", "invokeIntArray", "([I)V", "", "invokeLongArray", "([J)V", "", "invokeFloatArray", "([F)V", "", "invokeDoubleArray", "([D)V", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class JavaCallback implements Destructible {
    private final HybridData mHybridData;

    public JavaCallback(HybridData hybridData) {
        AbstractC10379bz0.m10865q(hybridData, "mHybridData");
        this.mHybridData = hybridData;
    }

    private final native void invokeDoubleArray(double[] result);

    private final native void invokeFloatArray(float[] result);

    private final native void invokeIntArray(int[] result);

    private final native void invokeLongArray(long[] result);

    private final native void invokeNative();

    private final native void invokeNative(double result);

    private final native void invokeNative(float result);

    private final native void invokeNative(int result);

    private final native void invokeNative(WritableNativeArray result);

    private final native void invokeNative(WritableNativeMap result);

    private final native void invokeNative(SharedObject result);

    private final native void invokeNative(String result);

    private final native void invokeNative(String code, String errorMessage);

    private final native void invokeNative(Collection<? extends Object> result);

    private final native void invokeNative(Map<String, ? extends Object> result);

    private final native void invokeNative(boolean result);

    /* renamed from: a */
    public final void m29239a() {
        try {
            invokeNative();
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }

    /* renamed from: b */
    public final void m29240b(double d) {
        try {
            invokeNative(d);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* renamed from: c */
    public final void mo29234c() {
        this.mHybridData.resetNative();
    }

    /* renamed from: d */
    public final void m29241d(float f) {
        try {
            invokeNative(f);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }

    /* renamed from: e */
    public final void m29242e(int i) {
        try {
            invokeNative(i);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }

    /* renamed from: f */
    public final void m29243f(Object obj) {
        try {
            Object m8445p = Y81.m8445p(2, obj);
            if (m8445p == null) {
                invokeNative();
                return;
            }
            if (m8445p instanceof Integer) {
                invokeNative(((Number) m8445p).intValue());
                return;
            }
            if (m8445p instanceof Boolean) {
                invokeNative(((Boolean) m8445p).booleanValue());
                return;
            }
            if (m8445p instanceof Double) {
                invokeNative(((Number) m8445p).doubleValue());
                return;
            }
            if (m8445p instanceof Float) {
                invokeNative(((Number) m8445p).floatValue());
                return;
            }
            if (m8445p instanceof String) {
                invokeNative((String) m8445p);
                return;
            }
            if (m8445p instanceof Collection) {
                invokeNative((Collection<? extends Object>) m8445p);
                return;
            }
            if (m8445p instanceof Map) {
                invokeNative((Map<String, ? extends Object>) m8445p);
                return;
            }
            if (m8445p instanceof WritableNativeArray) {
                invokeNative((WritableNativeArray) m8445p);
                return;
            }
            if (m8445p instanceof WritableNativeMap) {
                invokeNative((WritableNativeMap) m8445p);
                return;
            }
            if (m8445p instanceof SharedObject) {
                invokeNative((SharedObject) m8445p);
                return;
            }
            if (m8445p instanceof int[]) {
                invokeIntArray((int[]) m8445p);
                return;
            }
            if (m8445p instanceof long[]) {
                invokeLongArray((long[]) m8445p);
                return;
            }
            if (m8445p instanceof float[]) {
                invokeFloatArray((float[]) m8445p);
            } else {
                if (m8445p instanceof double[]) {
                    invokeDoubleArray((double[]) m8445p);
                    return;
                }
                throw new UnexpectedException("Unknown type: " + m8445p.getClass());
            }
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }

    public final void finalize() {
        mo29234c();
    }

    /* renamed from: g */
    public final void m29244g(String str) {
        AbstractC10379bz0.m10865q(str, "result");
        try {
            invokeNative(str);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }

    /* renamed from: h */
    public final void m29245h(String str, String str2) {
        AbstractC10379bz0.m10865q(str, BackendInternalErrorDeserializer.CODE);
        try {
            invokeNative(str, str2);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }

    /* renamed from: i */
    public final void m29246i(boolean z) {
        try {
            invokeNative(z);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC1217SF.f13761a.m6923p("Invalidated JavaCallback was invoked", th);
        }
    }
}
