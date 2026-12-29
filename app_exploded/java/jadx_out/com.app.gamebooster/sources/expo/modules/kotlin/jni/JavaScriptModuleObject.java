package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0082 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;", "decorator", "LTi2;", "decorate", "(Lexpo/modules/kotlin/jni/decorators/JSDecoratorsBridgingObject;)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class JavaScriptModuleObject implements Destructible {

    /* renamed from: a */
    public final String f44519a;
    private final HybridData mHybridData;

    public JavaScriptModuleObject(JNIDeallocator jNIDeallocator, String str) {
        AbstractC10379bz0.m10865q(jNIDeallocator, "jniDeallocator");
        this.f44519a = str;
        this.mHybridData = initHybrid();
        jNIDeallocator.addReference(this);
    }

    private final native HybridData initHybrid();

    /* renamed from: a */
    public final boolean m29247a() {
        return this.mHybridData.isValid();
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* renamed from: c */
    public final void mo29234c() {
        this.mHybridData.resetNative();
    }

    public final native void decorate(JSDecoratorsBridgingObject decorator);

    public final void finalize() {
        mo29234c();
    }

    public final String toString() {
        return AbstractC8323vk.m35202m("JavaScriptModuleObject_", this.f44519a);
    }
}
