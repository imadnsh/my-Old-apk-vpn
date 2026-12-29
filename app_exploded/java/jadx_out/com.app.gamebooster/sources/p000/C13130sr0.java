package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* renamed from: sr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13130sr0 extends AbstractC7759nm {

    /* renamed from: a */
    public final /* synthetic */ int f57275a;

    /* renamed from: b */
    public final /* synthetic */ Promise f57276b;

    public /* synthetic */ C13130sr0(int i, Promise promise) {
        this.f57275a = i;
        this.f57276b = promise;
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: d */
    public final void mo16839d(InterfaceC0890NJ interfaceC0890NJ) {
        switch (this.f57275a) {
            case 0:
                this.f57276b.reject("E_GET_SIZE_FAILURE", ((AbstractC8140t0) interfaceC0890NJ).m34530c());
                break;
            default:
                this.f57276b.reject("E_GET_SIZE_FAILURE", ((AbstractC8140t0) interfaceC0890NJ).m34530c());
                break;
        }
    }

    @Override // p000.AbstractC7759nm
    /* renamed from: e */
    public final void mo16840e(AbstractC8140t0 abstractC8140t0) {
        C0025AN c0025an;
        switch (this.f57275a) {
            case 0:
                if (abstractC8140t0.m34533f()) {
                    c0025an = (C0025AN) abstractC8140t0.getResult();
                    Promise promise = this.f57276b;
                    try {
                        if (c0025an == null) {
                            promise.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        try {
                            InterfaceC1458Vy interfaceC1458Vy = (InterfaceC1458Vy) c0025an.m169p();
                            WritableMap createMap = Arguments.createMap();
                            AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap);
                            readableMapBuilder.put("width", interfaceC1458Vy.getWidth());
                            readableMapBuilder.put("height", interfaceC1458Vy.getHeight());
                            promise.resolve(createMap);
                        } catch (Exception e) {
                            promise.reject("E_GET_SIZE_FAILURE", e);
                        }
                        return;
                    } finally {
                    }
                }
                return;
            default:
                if (abstractC8140t0.m34533f()) {
                    c0025an = (C0025AN) abstractC8140t0.getResult();
                    Promise promise2 = this.f57276b;
                    try {
                        if (c0025an == null) {
                            promise2.reject("E_GET_SIZE_FAILURE", "Failed to get the size of the image");
                            return;
                        }
                        try {
                            InterfaceC1458Vy interfaceC1458Vy2 = (InterfaceC1458Vy) c0025an.m169p();
                            WritableMap createMap2 = Arguments.createMap();
                            AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                            ReadableMapBuilder readableMapBuilder2 = new ReadableMapBuilder(createMap2);
                            readableMapBuilder2.put("width", interfaceC1458Vy2.getWidth());
                            readableMapBuilder2.put("height", interfaceC1458Vy2.getHeight());
                            promise2.resolve(createMap2);
                        } catch (Exception e2) {
                            promise2.reject("E_GET_SIZE_FAILURE", e2);
                        }
                        return;
                    } finally {
                    }
                }
                return;
        }
    }
}
