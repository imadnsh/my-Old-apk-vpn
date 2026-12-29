package com.facebook.react.bridge;

import com.facebook.jni.HybridData;
import com.ironsource.C3415H2;
import com.ironsource.C5126m4;
import com.ironsource.C5383v8;
import com.unity3d.services.core.p020di.ServiceProvider;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13498v50;
import p000.AbstractC7626li;
import p000.C12994s00;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0004\u0010\u0011\u0012\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082 ¢\u0006\u0002\u0010\tJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m32050d2 = {"Lcom/facebook/react/bridge/Inspector;", "", "mHybridData", "Lcom/facebook/jni/HybridData;", "<init>", "(Lcom/facebook/jni/HybridData;)V", "getPagesNative", "", "Lcom/facebook/react/bridge/Inspector$Page;", "()[Lcom/facebook/react/bridge/Inspector$Page;", "connectNative", "Lcom/facebook/react/bridge/Inspector$LocalConnection;", "pageId", "", ServiceProvider.NAMED_REMOTE, "Lcom/facebook/react/bridge/Inspector$RemoteConnection;", "Page", "RemoteConnection", "LocalConnection", "Companion", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Inspector {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final HybridData mHybridData;

    @Metadata(m32049d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\t\u0010\r\u001a\u00020\u000eH\u0083 ¨\u0006\u000f"}, m32050d2 = {"Lcom/facebook/react/bridge/Inspector$Companion;", "", "<init>", "()V", "getPages", "", "Lcom/facebook/react/bridge/Inspector$Page;", "connect", "Lcom/facebook/react/bridge/Inspector$LocalConnection;", "pageId", "", ServiceProvider.NAMED_REMOTE, "Lcom/facebook/react/bridge/Inspector$RemoteConnection;", C3415H2.f28555p, "Lcom/facebook/react/bridge/Inspector;", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Inspector instance() {
            return Inspector.instance();
        }

        public final LocalConnection connect(int pageId, RemoteConnection remote) {
            AbstractC10379bz0.m10865q(remote, ServiceProvider.NAMED_REMOTE);
            try {
                LocalConnection connectNative = instance().connectNative(pageId, remote);
                if (connectNative != null) {
                    return connectNative;
                }
                throw new IllegalStateException("Can't open failed connection");
            } catch (UnsatisfiedLinkError e) {
                AbstractC13498v50.m35063i("ReactNative", "Inspector doesn't work in open source yet", e);
                throw new RuntimeException(e);
            }
        }

        public final List<Page> getPages() {
            try {
                return AbstractC7626li.m32278P0(instance().getPagesNative());
            } catch (UnsatisfiedLinkError e) {
                AbstractC13498v50.m35063i("ReactNative", "Inspector doesn't work in open source yet", e);
                return C12994s00.f56619a;
            }
        }

        private Companion() {
        }
    }

    @InterfaceC7539kV
    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086 ¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0086 ¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, m32050d2 = {"Lcom/facebook/react/bridge/Inspector$LocalConnection;", "", "Lcom/facebook/jni/HybridData;", "mHybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "message", "LTi2;", C5383v8.f38076j, "(Ljava/lang/String;)V", "disconnect", "()V", "Lcom/facebook/jni/HybridData;", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class LocalConnection {
        private final HybridData mHybridData;

        private LocalConnection(HybridData hybridData) {
            this.mHybridData = hybridData;
        }

        public final native void disconnect();

        public final native void sendMessage(String message);
    }

    @InterfaceC7539kV
    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\t\u001a\u00020\u0003J\u0006\u0010\n\u001a\u00020\u0005J\u0006\u0010\u000b\u001a\u00020\u0005J\b\u0010\f\u001a\u00020\u0005H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m32050d2 = {"Lcom/facebook/react/bridge/Inspector$Page;", "", "id", "", C5126m4.i.f35925G0, "", "vm", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getId", "getTitle", "getVM", "toString", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Page {
        private final int id;
        private final String title;
        private final String vm;

        private Page(int i, String str, String str2) {
            this.id = i;
            this.title = str;
            this.vm = str2;
        }

        public final int getId() {
            return this.id;
        }

        public final String getTitle() {
            return this.title;
        }

        /* renamed from: getVM, reason: from getter */
        public final String getVm() {
            return this.vm;
        }

        public String toString() {
            return "Page{id=" + this.id + ", title='" + this.title + "'}";
        }
    }

    @InterfaceC7539kV
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m32050d2 = {"Lcom/facebook/react/bridge/Inspector$RemoteConnection;", "", "", "message", "LTi2;", "onMessage", "(Ljava/lang/String;)V", "onDisconnect", "()V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface RemoteConnection {
        @InterfaceC7539kV
        void onDisconnect();

        @InterfaceC7539kV
        void onMessage(String message);
    }

    static {
        BridgeSoLoader.staticInit();
    }

    private Inspector(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static final LocalConnection connect(int i, RemoteConnection remoteConnection) {
        return INSTANCE.connect(i, remoteConnection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native LocalConnection connectNative(int pageId, RemoteConnection remote);

    public static final List<Page> getPages() {
        return INSTANCE.getPages();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native Page[] getPagesNative();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native Inspector instance();
}
