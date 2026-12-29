package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.ironsource.C5126m4;

/* renamed from: mX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7681mX extends AbstractC10552d20 {

    /* renamed from: a */
    public final /* synthetic */ int f52505a = 1;

    /* renamed from: b */
    public final int f52506b;

    public C7681mX(int i, int i2) {
        super(i);
        this.f52506b = i2;
    }

    @Override // p000.AbstractC10552d20
    public boolean canCoalesce() {
        switch (this.f52505a) {
            case 1:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    @Override // p000.AbstractC10552d20
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        switch (this.f52505a) {
            case 1:
                AbstractC10379bz0.m10865q(rCTEventEmitter, "rctEventEmitter");
                int viewTag = getViewTag();
                String internal_getEventNameCompat = internal_getEventNameCompat();
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putInt(C5126m4.i.f35940O, this.f52506b);
                rCTEventEmitter.receiveEvent(viewTag, internal_getEventNameCompat, createMap);
                break;
            default:
                super.dispatch(rCTEventEmitter);
                break;
        }
    }

    @Override // p000.AbstractC10552d20
    public WritableMap getEventData() {
        switch (this.f52505a) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putInt("drawerState", this.f52506b);
                return createMap;
            default:
                return super.getEventData();
        }
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        switch (this.f52505a) {
            case 0:
                return "topDrawerStateChanged";
            default:
                return "topPageSelected";
        }
    }

    public C7681mX(int i, int i2, int i3) {
        super(i, i2);
        this.f52506b = i3;
    }
}
