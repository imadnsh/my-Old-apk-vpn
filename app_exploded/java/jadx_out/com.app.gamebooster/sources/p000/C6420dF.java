package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;

/* renamed from: dF */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6420dF extends AbstractC10552d20 {

    /* renamed from: a */
    public final /* synthetic */ int f43253a;

    /* renamed from: b */
    public final int f43254b;

    /* renamed from: c */
    public final int f43255c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6420dF(int i, int i2, int i3, int i4, int i5) {
        super(i, i2);
        this.f43253a = i5;
        this.f43254b = i3;
        this.f43255c = i4;
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        switch (this.f43253a) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putDouble("width", AbstractC13263th0.m34702W(this.f43254b));
                createMap.putDouble("height", AbstractC13263th0.m34702W(this.f43255c));
                return createMap;
            default:
                WritableMap createMap2 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(createMap2);
                readableMapBuilder.put("start", this.f43254b);
                readableMapBuilder.put("end", this.f43255c);
                WritableMap createMap3 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
                createMap3.putMap("selection", createMap2);
                return createMap3;
        }
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        switch (this.f43253a) {
            case 0:
                return "topContentSizeChange";
            default:
                return "topSelectionChange";
        }
    }
}
