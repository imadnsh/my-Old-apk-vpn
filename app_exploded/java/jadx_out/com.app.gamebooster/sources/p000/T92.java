package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class T92 {
    /* renamed from: a */
    public static final void m6942a(S92 s92, int i, AbstractC10552d20 abstractC10552d20) {
        AbstractC10379bz0.m10863o(s92, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher m4412z = LV1.m4412z(s92, i);
        if (m4412z != null) {
            m4412z.mo85g(abstractC10552d20);
        }
    }

    /* renamed from: b */
    public static final void m6943b(S92 s92, String str, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContext;
        DeviceEventManagerModule.RCTDeviceEventEmitter rCTDeviceEventEmitter;
        AbstractC10379bz0.m10865q(str, "event");
        if (s92 == null || (reactApplicationContext = s92.f13719a) == null || (rCTDeviceEventEmitter = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)) == null) {
            return;
        }
        rCTDeviceEventEmitter.emit(str, writableMap);
    }

    /* renamed from: c */
    public static final void m6944c(S92 s92, int i) {
        WritableArray createArray = Arguments.createArray();
        AbstractC10379bz0.m10864p(createArray, "createArray(...)");
        createArray.pushInt(new int[]{i}[0]);
        WritableMap createMap = Arguments.createMap();
        AbstractC10379bz0.m10864p(createMap, "createMap(...)");
        createMap.putArray("tags", createArray);
        m6943b(s92, "onUserDrivenAnimationEnded", createMap);
    }
}
