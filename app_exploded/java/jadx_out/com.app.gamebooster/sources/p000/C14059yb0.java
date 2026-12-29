package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;

/* renamed from: yb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C14059yb0 extends AbstractC10552d20 {

    /* renamed from: a */
    public final /* synthetic */ int f61285a;

    /* renamed from: b */
    public final String f61286b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C14059yb0(String str, int i, int i2, int i3, boolean z) {
        super(i, i2);
        this.f61285a = i3;
        this.f61286b = str;
    }

    @Override // p000.AbstractC10552d20
    public boolean canCoalesce() {
        switch (this.f61285a) {
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    @Override // p000.AbstractC10552d20
    public void dispatch(RCTEventEmitter rCTEventEmitter) {
        switch (this.f61285a) {
            case 1:
                AbstractC10379bz0.m10865q(rCTEventEmitter, "rctEventEmitter");
                int viewTag = getViewTag();
                String internal_getEventNameCompat = internal_getEventNameCompat();
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putString("pageScrollState", this.f61286b);
                rCTEventEmitter.receiveEvent(viewTag, internal_getEventNameCompat, createMap);
                break;
            default:
                super.dispatch(rCTEventEmitter);
                break;
        }
    }

    @Override // p000.AbstractC10552d20
    public short getCoalescingKey() {
        switch (this.f61285a) {
            case 0:
                return (short) 0;
            case 5:
                return (short) 0;
            case 6:
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    @Override // p000.AbstractC10552d20
    public WritableMap getEventData() {
        switch (this.f61285a) {
            case 0:
                WritableMap createMap = Arguments.createMap();
                createMap.putString("text", this.f61286b);
                return createMap;
            case 1:
            default:
                return super.getEventData();
            case 2:
                WritableMap createMap2 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                createMap2.putInt("target", getViewTag());
                createMap2.putString("text", this.f61286b);
                return createMap2;
            case 3:
                WritableMap createMap3 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
                createMap3.putString("key", this.f61286b);
                return createMap3;
            case 4:
                WritableMap createMap4 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap4, "createMap(...)");
                createMap4.putInt("target", getViewTag());
                createMap4.putString("text", this.f61286b);
                return createMap4;
            case 5:
                WritableMap createMap5 = Arguments.createMap();
                createMap5.putString("text", this.f61286b);
                return createMap5;
            case 6:
                WritableMap createMap6 = Arguments.createMap();
                createMap6.putString("text", this.f61286b);
                return createMap6;
        }
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        switch (this.f61285a) {
            case 0:
                return "topFocusedInputTextChanged";
            case 1:
                return "topPageScrollStateChanged";
            case 2:
                return "topEndEditing";
            case 3:
                return "topKeyPress";
            case 4:
                return "topSubmitEditing";
            case 5:
                return "topChangeText";
            default:
                return "topSearchButtonPress";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14059yb0(int i, int i2, String str, int i3) {
        super(i, i2);
        this.f61285a = i3;
        switch (i3) {
            case 3:
                AbstractC10379bz0.m10865q(str, "key");
                super(i, i2);
                this.f61286b = str;
                break;
            default:
                AbstractC10379bz0.m10865q(str, "text");
                this.f61286b = str;
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14059yb0(int i, String str) {
        super(i);
        this.f61285a = 1;
        this.f61286b = str;
    }
}
