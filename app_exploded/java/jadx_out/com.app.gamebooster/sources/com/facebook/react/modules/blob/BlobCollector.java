package com.facebook.react.modules.blob;

import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.soloader.SoLoader;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J \u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0082 ¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m32050d2 = {"Lcom/facebook/react/modules/blob/BlobCollector;", "", "blobModule", "", "jsContext", "LTi2;", "nativeInstall", "(Ljava/lang/Object;J)V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BlobCollector {

    /* renamed from: a */
    public static final BlobCollector f26785a = new BlobCollector();

    static {
        SoLoader.m16276m("reactnativeblob");
    }

    /* renamed from: a */
    public static void m16194a(ReactApplicationContext reactApplicationContext, BlobModule blobModule) {
        JavaScriptContextHolder javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder();
        if (javaScriptContextHolder == null || javaScriptContextHolder.getContext() == 0) {
            return;
        }
        f26785a.nativeInstall(blobModule, javaScriptContextHolder.getContext());
    }

    private final native void nativeInstall(Object blobModule, long jsContext);
}
