package com.horcrux.svg.events;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import p000.AbstractC10379bz0;
import p000.AbstractC10552d20;
import p000.EnumC10036Zq0;
import p000.RH1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SvgLoadEvent extends AbstractC10552d20 {
    public static final String EVENT_NAME = "topLoad";
    private final float height;
    private final String uri;
    private final float width;

    public SvgLoadEvent(int i, int i2, ReactContext reactContext, String str, float f, float f2) {
        super(i, i2);
        AbstractC10379bz0.m10865q(reactContext, "context");
        AbstractC10379bz0.m10865q((28 & 16) != 0 ? EnumC10036Zq0.f19621a : null, "cacheControl");
        try {
            if (Uri.parse(str).getScheme() == null) {
                RH1.m6322b(reactContext, str);
            }
        } catch (NullPointerException unused) {
            RH1.m6322b(reactContext, str);
        }
        this.uri = str;
        this.width = f;
        this.height = f2;
    }

    @Override // p000.AbstractC10552d20
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        rCTEventEmitter.receiveEvent(getViewTag(), getEventName(), getEventData());
    }

    @Override // p000.AbstractC10552d20
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // p000.AbstractC10552d20
    public WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("width", this.width);
        createMap.putDouble("height", this.height);
        createMap.putString("uri", this.uri);
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putMap("source", createMap);
        return createMap2;
    }

    @Override // p000.AbstractC10552d20
    public String getEventName() {
        return EVENT_NAME;
    }
}
