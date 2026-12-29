package com.horcrux.svg.events;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import p000.AbstractC10552d20;
import p000.AbstractC13263th0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class SvgOnLayoutEvent extends AbstractC10552d20 {
    public static final String EVENT_NAME = "topSvgLayout";
    public int height;
    public int width;

    /* renamed from: x */
    public int f27515x;

    /* renamed from: y */
    public int f27516y;

    public SvgOnLayoutEvent(int i, int i2, int i3, int i4, int i5, int i6) {
        super(i, i2);
        this.f27515x = i3;
        this.f27516y = i4;
        this.width = i5;
        this.height = i6;
    }

    @Override // p000.AbstractC10552d20
    public short getCoalescingKey() {
        return (short) 0;
    }

    @Override // p000.AbstractC10552d20
    public WritableMap getEventData() {
        WritableMap createMap = Arguments.createMap();
        createMap.putDouble("x", AbstractC13263th0.m34702W(this.f27515x));
        createMap.putDouble("y", AbstractC13263th0.m34702W(this.f27516y));
        createMap.putDouble("width", AbstractC13263th0.m34702W(this.width));
        createMap.putDouble("height", AbstractC13263th0.m34702W(this.height));
        WritableMap createMap2 = Arguments.createMap();
        createMap2.putMap("layout", createMap);
        createMap2.putInt("target", getViewTag());
        return createMap2;
    }

    @Override // p000.AbstractC10552d20
    public String getEventName() {
        return EVENT_NAME;
    }
}
