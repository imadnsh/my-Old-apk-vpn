package com.facebook.react.devsupport;

import android.os.Handler;
import android.os.Looper;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.facebook.jni.HybridData;
import com.facebook.soloader.SoLoader;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Closeable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import p000.AbstractC10379bz0;
import p000.InterfaceC7539kV;
import p000.InterfaceC9380Nm0;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0003\r\u000e\u000fJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0096 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002H\u0096 ¢\u0006\u0004\b\u0005\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096 ¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m32050d2 = {"Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection;", "LNm0;", "LTi2;", "connect", "()V", "closeQuietly", "", "event", "sendEventToAllConnections", "(Ljava/lang/String;)V", "Lcom/facebook/jni/HybridData;", "mHybridData", "Lcom/facebook/jni/HybridData;", "WebSocketDelegate", "IWebSocket", "DelegateImpl", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CxxInspectorPackagerConnection implements InterfaceC9380Nm0 {

    @InterfaceC7539kV
    private final HybridData mHybridData;

    public static final class DelegateImpl {

        /* renamed from: a */
        public final OkHttpClient f26765a;

        /* renamed from: b */
        public final Handler f26766b;

        public DelegateImpl() {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.f26765a = builder.connectTimeout(10L, timeUnit).writeTimeout(10L, timeUnit).readTimeout(0L, TimeUnit.MINUTES).build();
            this.f26766b = new Handler(Looper.getMainLooper());
        }

        @InterfaceC7539kV
        public final IWebSocket connectWebSocket(String str, WebSocketDelegate webSocketDelegate) {
            AbstractC10379bz0.m10865q(webSocketDelegate, "delegate");
            if (str == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            return new C2929a(this.f26765a.newWebSocket(new Request.Builder().url(str).build(), new C2932d(this, webSocketDelegate)));
        }

        @InterfaceC7539kV
        public final void scheduleCallback(Runnable runnable, long j) {
            AbstractC10379bz0.m10865q(runnable, "runnable");
            this.f26766b.postDelayed(runnable, j);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bc\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m32050d2 = {"Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection$IWebSocket;", "Ljava/io/Closeable;", "", "message", "LTi2;", "send", "(Ljava/lang/String;)V", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "()V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface IWebSocket extends Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        void close();

        void send(String message);
    }

    @InterfaceC7539kV
    @Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0086 ¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nH\u0086 ¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m32050d2 = {"Lcom/facebook/react/devsupport/CxxInspectorPackagerConnection$WebSocketDelegate;", "Ljava/io/Closeable;", "Lcom/facebook/jni/HybridData;", "mHybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "posixCode", "", "error", "LTi2;", "didFailWithError", "(Ljava/lang/Integer;Ljava/lang/String;)V", "message", "didReceiveMessage", "(Ljava/lang/String;)V", "didOpen", "()V", "didClose", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class WebSocketDelegate implements Closeable {

        /* renamed from: a */
        public final HybridData f26767a;

        @InterfaceC7539kV
        public WebSocketDelegate(HybridData hybridData) {
            AbstractC10379bz0.m10865q(hybridData, "mHybridData");
            this.f26767a = hybridData;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f26767a.resetNative();
        }

        public final native void didClose();

        public final native void didFailWithError(Integer posixCode, String error);

        public final native void didOpen();

        public final native void didReceiveMessage(String message);
    }

    static {
        SoLoader.m16276m("react_devsupportjni");
    }

    public CxxInspectorPackagerConnection(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str3, "packageName");
        this.mHybridData = initHybrid(str, str2, str3, new DelegateImpl());
    }

    private static final native HybridData initHybrid(String str, String str2, String str3, DelegateImpl delegateImpl);

    @Override // p000.InterfaceC9380Nm0
    public native void closeQuietly();

    public native void connect();

    @Override // p000.InterfaceC9380Nm0
    public native void sendEventToAllConnections(String event);
}
