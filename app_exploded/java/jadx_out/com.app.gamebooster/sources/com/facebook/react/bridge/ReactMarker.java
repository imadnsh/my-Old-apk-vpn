package com.facebook.react.bridge;

import android.os.SystemClock;
import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003678B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0003J9\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001bJ)\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0019\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u001fJ!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u001d\u0010 J)\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010!J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001d\u0010\"J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010#J!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u001d\u0010$J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u001d\u0010&J)\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001d\u0010\u001cJ3\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010%\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001d\u0010'J!\u0010(\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010%\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0004\b(\u0010)J \u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0016H\u0083 ¢\u0006\u0004\b,\u0010-R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0004028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u000b028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104¨\u00069"}, m32050d2 = {"Lcom/facebook/react/bridge/ReactMarker;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReactMarker$MarkerListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LTi2;", "addListener", "(Lcom/facebook/react/bridge/ReactMarker$MarkerListener;)V", "removeListener", "clearMarkerListeners", "Lcom/facebook/react/bridge/ReactMarker$FabricMarkerListener;", "addFabricListener", "(Lcom/facebook/react/bridge/ReactMarker$FabricMarkerListener;)V", "removeFabricListener", "clearFabricMarkerListeners", "Lcom/facebook/react/bridge/ReactMarkerConstants;", "name", "", "tag", "", "instanceKey", "", "timestamp", AnalyticsEventTypeAdapter.COUNTER, "logFabricMarker", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;IJI)V", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;IJ)V", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;I)V", "logMarker", "(Ljava/lang/String;)V", "(Ljava/lang/String;I)V", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;I)V", "(Lcom/facebook/react/bridge/ReactMarkerConstants;)V", "(Lcom/facebook/react/bridge/ReactMarkerConstants;I)V", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;)V", "time", "(Lcom/facebook/react/bridge/ReactMarkerConstants;J)V", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;ILjava/lang/Long;)V", "notifyNativeMarker", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/Long;)V", "markerName", "markerTime", "nativeLogMarker", "(Ljava/lang/String;J)V", "Ljava/util/Queue;", "Lcom/facebook/react/bridge/ReactMarker$ReactMarkerRecord;", "nativeReactMarkerQueue", "Ljava/util/Queue;", "", "listeners", "Ljava/util/List;", "fabricMarkerListeners", "ReactMarkerRecord", "MarkerListener", "FabricMarkerListener", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ReactMarker {
    public static final ReactMarker INSTANCE = new ReactMarker();
    private static final Queue<ReactMarkerRecord> nativeReactMarkerQueue = new ConcurrentLinkedQueue();
    private static final List<MarkerListener> listeners = new CopyOnWriteArrayList();
    private static final List<FabricMarkerListener> fabricMarkerListeners = new CopyOnWriteArrayList();

    @Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, m32050d2 = {"Lcom/facebook/react/bridge/ReactMarker$FabricMarkerListener;", "", "Lcom/facebook/react/bridge/ReactMarkerConstants;", "name", "", "tag", "", "instanceKey", "", "timestamp", "LTi2;", "logFabricMarker", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;IJ)V", AnalyticsEventTypeAdapter.COUNTER, "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;IJI)V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface FabricMarkerListener {
        void logFabricMarker(ReactMarkerConstants name, String tag, int instanceKey, long timestamp);

        default void logFabricMarker(ReactMarkerConstants name, String tag, int instanceKey, long timestamp, int counter) {
            AbstractC10379bz0.m10865q(name, "name");
            logFabricMarker(name, tag, instanceKey, timestamp);
        }
    }

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m32050d2 = {"Lcom/facebook/react/bridge/ReactMarker$MarkerListener;", "", "Lcom/facebook/react/bridge/ReactMarkerConstants;", "name", "", "tag", "", "instanceKey", "LTi2;", "logMarker", "(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;I)V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface MarkerListener {
        void logMarker(ReactMarkerConstants name, String tag, int instanceKey);
    }

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m32050d2 = {"Lcom/facebook/react/bridge/ReactMarker$ReactMarkerRecord;", "", "markerName", "", "markerTime", "", "<init>", "(Ljava/lang/String;J)V", "getMarkerName", "()Ljava/lang/String;", "getMarkerTime", "()J", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ReactMarkerRecord {
        private final String markerName;
        private final long markerTime;

        public ReactMarkerRecord(String str, long j) {
            AbstractC10379bz0.m10865q(str, "markerName");
            this.markerName = str;
            this.markerTime = j;
        }

        public final String getMarkerName() {
            return this.markerName;
        }

        public final long getMarkerTime() {
            return this.markerTime;
        }
    }

    private ReactMarker() {
    }

    @InterfaceC7539kV
    public static final void addFabricListener(FabricMarkerListener listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        List<FabricMarkerListener> list = fabricMarkerListeners;
        if (list.contains(listener)) {
            return;
        }
        list.add(listener);
    }

    @InterfaceC7539kV
    public static final void addListener(MarkerListener listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        List<MarkerListener> list = listeners;
        if (list.contains(listener)) {
            return;
        }
        list.add(listener);
    }

    @InterfaceC7539kV
    public static final void clearFabricMarkerListeners() {
        fabricMarkerListeners.clear();
    }

    @InterfaceC7539kV
    public static final void clearMarkerListeners() {
        listeners.clear();
    }

    @InterfaceC7539kV
    public static final void logFabricMarker(ReactMarkerConstants name, String tag, int instanceKey, long timestamp, int counter) {
        AbstractC10379bz0.m10865q(name, "name");
        Iterator<FabricMarkerListener> it = fabricMarkerListeners.iterator();
        while (it.hasNext()) {
            it.next().logFabricMarker(name, tag, instanceKey, timestamp, counter);
        }
    }

    @InterfaceC7539kV
    public static final void logMarker(String name) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, (String) null);
    }

    @InterfaceC7539kV
    private static final native void nativeLogMarker(String markerName, long markerTime);

    @InterfaceC7539kV
    private static final void notifyNativeMarker(ReactMarkerConstants name, Long time) {
        if (!name.getHasMatchingNameMarker()) {
            return;
        }
        long longValue = time != null ? time.longValue() : SystemClock.uptimeMillis();
        if (!ReactNativeJniCommonSoLoader.isInitialized()) {
            nativeReactMarkerQueue.add(new ReactMarkerRecord(name.name(), longValue));
            return;
        }
        nativeLogMarker(name.name(), longValue);
        while (true) {
            ReactMarkerRecord poll = nativeReactMarkerQueue.poll();
            if (poll == null) {
                return;
            } else {
                nativeLogMarker(poll.getMarkerName(), poll.getMarkerTime());
            }
        }
    }

    @InterfaceC7539kV
    public static final void removeFabricListener(FabricMarkerListener listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        fabricMarkerListeners.remove(listener);
    }

    @InterfaceC7539kV
    public static final void removeListener(MarkerListener listener) {
        AbstractC10379bz0.m10865q(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        listeners.remove(listener);
    }

    @InterfaceC7539kV
    public static final void logMarker(String name, int instanceKey) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, (String) null, instanceKey);
    }

    @InterfaceC7539kV
    public static final void logFabricMarker(ReactMarkerConstants name, String tag, int instanceKey, long timestamp) {
        AbstractC10379bz0.m10865q(name, "name");
        Iterator<FabricMarkerListener> it = fabricMarkerListeners.iterator();
        while (it.hasNext()) {
            it.next().logFabricMarker(name, tag, instanceKey, timestamp, 0);
        }
    }

    @InterfaceC7539kV
    public static final void logMarker(String name, String tag) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, tag, 0);
    }

    @InterfaceC7539kV
    public static final void logMarker(String name, String tag, int instanceKey) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(ReactMarkerConstants.valueOf(name), tag, instanceKey);
    }

    @InterfaceC7539kV
    public static final void logFabricMarker(ReactMarkerConstants name, String tag, int instanceKey) {
        AbstractC10379bz0.m10865q(name, "name");
        logFabricMarker(name, tag, instanceKey, SystemClock.uptimeMillis(), 0);
    }

    @InterfaceC7539kV
    public static final void logMarker(ReactMarkerConstants name) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, (String) null, 0);
    }

    @InterfaceC7539kV
    public static final void logMarker(ReactMarkerConstants name, int instanceKey) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, (String) null, instanceKey);
    }

    @InterfaceC7539kV
    public static final void logMarker(ReactMarkerConstants name, String tag) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, tag, 0);
    }

    @InterfaceC7539kV
    public static final void logMarker(ReactMarkerConstants name, long time) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, null, 0, Long.valueOf(time));
    }

    @InterfaceC7539kV
    public static final void logMarker(ReactMarkerConstants name, String tag, int instanceKey) {
        AbstractC10379bz0.m10865q(name, "name");
        logMarker(name, tag, instanceKey, null);
    }

    @InterfaceC7539kV
    public static final void logMarker(ReactMarkerConstants name, String tag, int instanceKey, Long time) {
        AbstractC10379bz0.m10865q(name, "name");
        logFabricMarker(name, tag, instanceKey);
        Iterator<MarkerListener> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().logMarker(name, tag, instanceKey);
        }
        notifyNativeMarker(name, time);
    }
}
