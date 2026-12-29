package com.horcrux.svg;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;

/* renamed from: com.horcrux.svg.W */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC3117W implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f27467a;

    /* renamed from: b */
    public final /* synthetic */ ReadableMap f27468b;

    /* renamed from: c */
    public final /* synthetic */ Callback f27469c;

    /* renamed from: d */
    public final /* synthetic */ int f27470d;

    public RunnableC3117W(int i, ReadableMap readableMap, Callback callback, int i2) {
        this.f27467a = i;
        this.f27468b = readableMap;
        this.f27469c = callback;
        this.f27470d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f27467a;
        SvgView svgViewByTag = SvgViewManager.getSvgViewByTag(i);
        if (svgViewByTag == null) {
            SvgViewManager.runWhenViewIsAvailable(i, new RunnableC3116V(this, 0));
            return;
        }
        if (svgViewByTag.notRendered()) {
            svgViewByTag.setToDataUrlTask(new RunnableC3116V(this, 1));
            return;
        }
        Callback callback = this.f27469c;
        ReadableMap readableMap = this.f27468b;
        if (readableMap != null) {
            callback.invoke(svgViewByTag.toDataURL(readableMap.getInt("width"), readableMap.getInt("height")));
        } else {
            callback.invoke(svgViewByTag.toDataURL());
        }
    }
}
