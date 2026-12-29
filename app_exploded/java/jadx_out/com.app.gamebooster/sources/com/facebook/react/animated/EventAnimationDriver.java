package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.C13766wl2;
import p000.InterfaceC7607lR;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0013J'\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u001dR\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0016\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\t\u0010!¨\u0006\""}, m32050d2 = {"Lcom/facebook/react/animated/EventAnimationDriver;", "Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;", "", C5126m4.i.f35978m0, "", "viewTag", "", "eventPath", "Lwl2;", "valueNode", "<init>", "(Ljava/lang/String;ILjava/util/List;Lwl2;)V", "targetTag", "Lcom/facebook/react/bridge/WritableMap;", "params", "LTi2;", "receiveEvent", "(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "surfaceId", "(IILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V", "Lcom/facebook/react/bridge/WritableArray;", "touches", "changedIndices", "receiveTouches", "(Ljava/lang/String;Lcom/facebook/react/bridge/WritableArray;Lcom/facebook/react/bridge/WritableArray;)V", "", "canCoalesceEvent", "customCoalesceKey", "category", "(IILjava/lang/String;ZILcom/facebook/react/bridge/WritableMap;I)V", "Ljava/lang/String;", "I", "Ljava/util/List;", "Lwl2;", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EventAnimationDriver implements RCTModernEventEmitter {
    public String eventName;
    private final List<String> eventPath;
    public C13766wl2 valueNode;
    public int viewTag;

    public EventAnimationDriver(String str, int i, List<String> list, C13766wl2 c13766wl2) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35978m0);
        AbstractC10379bz0.m10865q(list, "eventPath");
        AbstractC10379bz0.m10865q(c13766wl2, "valueNode");
        this.eventName = str;
        this.viewTag = i;
        this.eventPath = list;
        this.valueNode = c13766wl2;
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    @InterfaceC7607lR
    public void receiveEvent(int targetTag, String eventName, WritableMap params) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        receiveEvent(-1, targetTag, eventName, params);
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    @InterfaceC7607lR
    public void receiveTouches(String eventName, WritableArray touches, WritableArray changedIndices) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        AbstractC10379bz0.m10865q(touches, "touches");
        AbstractC10379bz0.m10865q(changedIndices, "changedIndices");
        throw new UnsupportedOperationException("receiveTouches is not support by native animated events");
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int surfaceId, int targetTag, String eventName, WritableMap params) {
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        receiveEvent(surfaceId, targetTag, eventName, false, 0, params, 2);
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int surfaceId, int targetTag, String eventName, boolean canCoalesceEvent, int customCoalesceKey, WritableMap params, int category) {
        ReadableMap map;
        AbstractC10379bz0.m10865q(eventName, C5126m4.i.f35978m0);
        if (params != null) {
            int size = this.eventPath.size() - 1;
            ReadableArray readableArray = null;
            for (int i = 0; i < size; i++) {
                if (params != null) {
                    String str = this.eventPath.get(i);
                    ReadableType type = params.getType(str);
                    if (type == ReadableType.Map) {
                        map = params.getMap(str);
                        params = map;
                        readableArray = null;
                    } else {
                        if (type != ReadableType.Array) {
                            throw new UnexpectedNativeTypeException("Unexpected type " + type + " for key '" + str + "'");
                        }
                        readableArray = params.getArray(str);
                        params = null;
                    }
                } else {
                    int parseInt = Integer.parseInt(this.eventPath.get(i));
                    ReadableType type2 = readableArray != null ? readableArray.getType(parseInt) : null;
                    if (type2 == ReadableType.Map) {
                        map = readableArray.getMap(parseInt);
                        params = map;
                        readableArray = null;
                    } else {
                        if (type2 != ReadableType.Array) {
                            throw new UnexpectedNativeTypeException("Unexpected type " + type2 + " for index '" + parseInt + "'");
                        }
                        readableArray = readableArray.getArray(parseInt);
                        params = null;
                    }
                }
            }
            String str2 = (String) AbstractC8323vk.m35197h(1, this.eventPath);
            if (params != null) {
                this.valueNode.f59943e = params.getDouble(str2);
                return;
            }
            this.valueNode.f59943e = readableArray != null ? readableArray.getDouble(Integer.parseInt(str2)) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            return;
        }
        throw new IllegalArgumentException("Native animated events must have event data.");
    }
}
