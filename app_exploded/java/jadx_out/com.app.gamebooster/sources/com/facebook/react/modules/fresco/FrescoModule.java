package com.facebook.react.modules.fresco;

import android.content.Context;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10075a61;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC12602pe0;
import p000.AbstractC13498v50;
import p000.AbstractC14207zU1;
import p000.AbstractC8978Ga2;
import p000.C0496HT;
import p000.C0941O5;
import p000.C10510co1;
import p000.C12438oe0;
import p000.C13750wg1;
import p000.C13945xr0;
import p000.C14107yr0;
import p000.C14269zr0;
import p000.C7841or;
import p000.C8104sU;
import p000.C8688Ar0;
import p000.InterfaceC13840xA1;
import p000.U81;

@InterfaceC13840xA1(name = FrescoModule.NAME, needsEagerInit = true)
@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0017\u0018\u0000 #2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001$B)\b\u0007\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fB1\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, m32050d2 = {"Lcom/facebook/react/modules/fresco/FrescoModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/turbomodule/core/interfaces/TurboModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "", "clearOnDestroy", "Lzr0;", "imagePipelineConfig", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;ZLzr0;)V", "Lxr0;", "imagePipeline", "hasBeenInitializedExternally", "(Lcom/facebook/react/bridge/ReactApplicationContext;Lxr0;ZZ)V", "LTi2;", "initialize", "()V", "", "getName", "()Ljava/lang/String;", "clearSensitiveData", "onHostResume", "onHostPause", "onHostDestroy", "invalidate", "Z", "config", "Lzr0;", "pipeline", "Lxr0;", "getImagePipeline", "()Lxr0;", "Companion", "oe0", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class FrescoModule extends ReactContextBaseJavaModule implements LifecycleEventListener, TurboModule {
    public static final C12438oe0 Companion = new C12438oe0();
    public static final String NAME = "FrescoModule";
    private static boolean hasBeenInitialized;
    private final boolean clearOnDestroy;
    private C14269zr0 config;
    private C13945xr0 pipeline;

    public FrescoModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, false, null, 6, null);
    }

    public static final C14107yr0 getDefaultConfigBuilder(ReactContext reactContext) {
        Companion.getClass();
        return C12438oe0.m33029a(reactContext);
    }

    private final C13945xr0 getImagePipeline() {
        if (this.pipeline == null) {
            C8688Ar0 c8688Ar0 = C8688Ar0.f552p;
            AbstractC8978Ga2.m2708n(c8688Ar0, "ImagePipelineFactory was not initialized!");
            this.pipeline = c8688Ar0.m328e();
        }
        return this.pipeline;
    }

    public static final boolean hasBeenInitialized() {
        Companion.getClass();
        return hasBeenInitialized;
    }

    public void clearSensitiveData() {
        C13945xr0 imagePipeline = getImagePipeline();
        if (imagePipeline != null) {
            C0496HT c0496ht = new C0496HT(26);
            imagePipeline.f60694f.mo8973a(c0496ht);
            imagePipeline.f60695g.mo8973a(c0496ht);
            Object obj = imagePipeline.f60691c.get();
            AbstractC10379bz0.m10864p(obj, "get(...)");
            C8104sU c8104sU = (C8104sU) obj;
            c8104sU.m34241b().m33087a();
            c8104sU.m34242c().m33087a();
            Iterator it = c8104sU.m34240a().entrySet().iterator();
            while (it.hasNext()) {
                ((C7841or) ((Map.Entry) it.next()).getValue()).m33087a();
            }
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void initialize() {
        boolean z;
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        AbstractC10379bz0.m10864p(reactApplicationContext, "getReactApplicationContext(...)");
        reactApplicationContext.addLifecycleEventListener(this);
        Companion.getClass();
        if (!hasBeenInitialized) {
            C14269zr0 c14269zr0 = this.config;
            if (c14269zr0 == null) {
                c14269zr0 = new C14269zr0(C12438oe0.m33029a(reactApplicationContext));
            }
            U81 u81 = new U81(20);
            Context applicationContext = reactApplicationContext.getApplicationContext();
            C0941O5 c0941o5 = new C0941O5(u81);
            AbstractC12602pe0.m33331F();
            if (AbstractC11621je0.f50166b) {
                AbstractC13498v50.m35069o(AbstractC11621je0.class, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
            } else {
                AbstractC11621je0.f50166b = true;
            }
            synchronized (AbstractC10075a61.class) {
                z = AbstractC10075a61.f19809a != null;
            }
            if (!z) {
                AbstractC12602pe0.m33331F();
                try {
                    try {
                        try {
                            Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, applicationContext);
                        } catch (NoSuchMethodException unused) {
                            AbstractC10075a61.m9157U(new C13750wg1());
                        } catch (InvocationTargetException unused2) {
                            AbstractC10075a61.m9157U(new C13750wg1());
                        }
                    } catch (ClassNotFoundException unused3) {
                        AbstractC10075a61.m9157U(new C13750wg1());
                    } catch (IllegalAccessException unused4) {
                        AbstractC10075a61.m9157U(new C13750wg1());
                    }
                } finally {
                    AbstractC12602pe0.m33331F();
                }
            }
            Context applicationContext2 = applicationContext.getApplicationContext();
            synchronized (C8688Ar0.class) {
                try {
                    if (C8688Ar0.f552p != null) {
                        AbstractC13498v50.m35069o(C8688Ar0.class, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
                    }
                    C8688Ar0.f552p = new C8688Ar0(c14269zr0);
                } finally {
                }
            }
            AbstractC12602pe0.m33331F();
            AbstractC11621je0.f50165a = new C10510co1(applicationContext2, c0941o5);
            int i = AbstractC14207zU1.f61849h;
            AbstractC12602pe0.m33331F();
            AbstractC12602pe0.m33331F();
            hasBeenInitialized = true;
        } else if (this.config != null) {
            AbstractC13498v50.m35073s("ReactNative", "Fresco has already been initialized with a different config. The new Fresco configuration will be ignored!");
        }
        this.config = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        C13945xr0 imagePipeline;
        Companion.getClass();
        if (hasBeenInitialized && this.clearOnDestroy && (imagePipeline = getImagePipeline()) != null) {
            C0496HT c0496ht = new C0496HT(26);
            imagePipeline.f60694f.mo8973a(c0496ht);
            imagePipeline.f60695g.mo8973a(c0496ht);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C13945xr0 c13945xr0) {
        this(reactApplicationContext, c13945xr0, false, false, 12, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C13945xr0 c13945xr0, boolean z) {
        this(reactApplicationContext, c13945xr0, z, false, 8, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z) {
        this(reactApplicationContext, z, null, 4, null);
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, boolean z, C14269zr0 c14269zr0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i & 2) != 0 ? true : z, (i & 4) != 0 ? null : c14269zr0);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z, C14269zr0 c14269zr0) {
        super(reactApplicationContext);
        this.clearOnDestroy = z;
        this.config = c14269zr0;
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, C13945xr0 c13945xr0, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, c13945xr0, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C13945xr0 c13945xr0, boolean z, boolean z2) {
        this(reactApplicationContext, z, null, 4, null);
        this.pipeline = c13945xr0;
        if (z2) {
            hasBeenInitialized = true;
        }
    }
}
