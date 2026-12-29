package p000;

import com.facebook.react.bridge.WritableMap;
import com.ironsource.C5266r2;

/* renamed from: sy1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13152sy1 extends AbstractC10552d20 {

    /* renamed from: a */
    public final /* synthetic */ int f57398a;

    /* renamed from: b */
    public final WritableMap f57399b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C13152sy1(int i, int i2, WritableMap writableMap, int i3, boolean z) {
        super(i, i2);
        this.f57398a = i3;
        this.f57399b = writableMap;
    }

    @Override // p000.AbstractC10552d20
    public boolean canCoalesce() {
        switch (this.f57398a) {
            case 1:
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                return false;
            case 6:
                return false;
            case 7:
                return false;
            case 8:
                return false;
            case 9:
                return false;
            case 10:
                return false;
            case 11:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    @Override // p000.AbstractC10552d20
    public short getCoalescingKey() {
        switch (this.f57398a) {
            case 1:
                return (short) 0;
            case 2:
                return (short) 0;
            case 3:
                return (short) 0;
            case 4:
                return (short) 0;
            case 5:
                return (short) 0;
            case 6:
                return (short) 0;
            case 7:
                return (short) 0;
            case 8:
                return (short) 0;
            case 9:
                return (short) 0;
            case 10:
                return (short) 0;
            case 11:
                return (short) 0;
            default:
                return super.getCoalescingKey();
        }
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        switch (this.f57398a) {
        }
        return this.f57399b;
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        switch (this.f57398a) {
            case 0:
                return "topAccessibilityAction";
            case 1:
                return "topLoadingSubResourceError";
            case 2:
                return "topCustomMenuSelection";
            case 3:
                return "topHttpError";
            case 4:
                return "topLoadingError";
            case 5:
                return "topLoadingFinish";
            case 6:
                return "topLoadingProgress";
            case 7:
                return "topLoadingStart";
            case 8:
                return "topMessage";
            case 9:
                return "topOpenWindow";
            case 10:
                return "topRenderProcessGone";
            default:
                return "topShouldStartLoadWithRequest";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13152sy1(int i, int i2, WritableMap writableMap, int i3) {
        super(i, i2);
        this.f57398a = i3;
        switch (i3) {
            case 2:
                AbstractC10379bz0.m10865q(writableMap, "mEventData");
                super(i, i2);
                this.f57399b = writableMap;
                break;
            case 11:
                super(i, i2);
                this.f57399b = writableMap;
                writableMap.putString("navigationType", C5266r2.f37146d);
                writableMap.putBoolean("isTopFrame", true);
                break;
            default:
                this.f57399b = writableMap;
                break;
        }
    }
}
