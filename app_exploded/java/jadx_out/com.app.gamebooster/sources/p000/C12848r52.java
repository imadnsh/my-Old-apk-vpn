package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;

/* renamed from: r52, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12848r52 extends AbstractC10552d20 implements InterfaceC13170t41 {

    /* renamed from: b */
    public static final C9695Th1 f55936b = new C9695Th1();

    /* renamed from: c */
    public static final C10021Zi1 f55937c;

    /* renamed from: d */
    public static final C14084yj1 f55938d;

    /* renamed from: e */
    public static final C9701Tk1 f55939e;

    /* renamed from: a */
    public final /* synthetic */ int f55940a;

    static {
        int i = 7;
        f55937c = new C10021Zi1(i);
        f55938d = new C14084yj1(i);
        f55939e = new C9701Tk1(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12848r52(int i, int i2, int i3) {
        super(i, i2);
        this.f55940a = i3;
    }

    @Override // p000.AbstractC10552d20
    public boolean canCoalesce() {
        switch (this.f55940a) {
            case 4:
                return false;
            case 7:
                return false;
            case 26:
                return false;
            default:
                return super.canCoalesce();
        }
    }

    @Override // p000.AbstractC10552d20
    public short getCoalescingKey() {
        switch (this.f55940a) {
            case 0:
                return (short) 0;
            case 1:
                return (short) 0;
            case 2:
                return (short) 0;
            case 3:
                return (short) 0;
            case 4:
            case 5:
            case 6:
            case 7:
            case 11:
            case 12:
            case 13:
            case 23:
            case 24:
            default:
                return super.getCoalescingKey();
            case 8:
                return (short) 0;
            case 9:
                return (short) 0;
            case 10:
                return (short) 0;
            case 14:
                return (short) 0;
            case 15:
                return (short) 0;
            case 16:
                return (short) 0;
            case 17:
                return (short) 0;
            case 18:
                return (short) 0;
            case 19:
                return (short) 0;
            case 20:
                return (short) 0;
            case 21:
                return (short) 0;
            case 22:
                return (short) 0;
            case 25:
                return (short) 0;
        }
    }

    @Override // p000.AbstractC10552d20
    public final WritableMap getEventData() {
        switch (this.f55940a) {
            case 0:
                return Arguments.createMap();
            case 1:
                return Arguments.createMap();
            case 2:
                return Arguments.createMap();
            case 3:
                return Arguments.createMap();
            case 4:
                WritableMap createMap = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap, "createMap(...)");
                createMap.putInt("target", getViewTag());
                return createMap;
            case 5:
                WritableMap createMap2 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap2, "createMap(...)");
                return createMap2;
            case 6:
                WritableMap createMap3 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap3, "createMap(...)");
                return createMap3;
            case 7:
                WritableMap createMap4 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap4, "createMap(...)");
                createMap4.putInt("target", getViewTag());
                return createMap4;
            case 8:
                return Arguments.createMap();
            case 9:
                return Arguments.createMap();
            case 10:
                return Arguments.createMap();
            case 11:
                return Arguments.createMap();
            case 12:
                WritableMap createMap5 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap5, "createMap(...)");
                return createMap5;
            case 13:
                WritableMap createMap6 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap6, "createMap(...)");
                return createMap6;
            case 14:
                return Arguments.createMap();
            case 15:
                return Arguments.createMap();
            case 16:
                WritableMap createMap7 = Arguments.createMap();
                createMap7.putInt("dismissCount", 1);
                return createMap7;
            case 17:
                return Arguments.createMap();
            case 18:
                return Arguments.createMap();
            case 19:
                return Arguments.createMap();
            case 20:
                return Arguments.createMap();
            case 21:
                return Arguments.createMap();
            case 22:
                return Arguments.createMap();
            case 23:
                WritableMap createMap8 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap8, "createMap(...)");
                return createMap8;
            case 24:
                return Arguments.createMap();
            case 25:
                return Arguments.createMap();
            default:
                WritableMap createMap9 = Arguments.createMap();
                AbstractC10379bz0.m10864p(createMap9, "createMap(...)");
                return createMap9;
        }
    }

    @Override // p000.AbstractC10552d20
    public final String getEventName() {
        switch (this.f55940a) {
            case 0:
                return "topDidAppear";
            case 1:
                return "topDidDisappear";
            case 2:
                return "topWillAppear";
            case 3:
                return "topWillDisappear";
            case 4:
                return "topBlur";
            case 5:
                return "topDrawerClose";
            case 6:
                return "topDrawerOpen";
            case 7:
                return "topFocus";
            case 8:
                return "topAttached";
            case 9:
                return "topHeaderBackButtonClicked";
            case 10:
                return "topDetached";
            case 11:
                return "topAnimationLoaded";
            case 12:
                return "topRefresh";
            case 13:
                return "topRequestClose";
            case 14:
                return "topAppear";
            case 15:
                return "topDisappear";
            case 16:
                return "topDismissed";
            case 17:
                return "topWillAppear";
            case 18:
                return "topWillDisappear";
            case 19:
                return "topSearchBlur";
            case 20:
                return "topClose";
            case 21:
                return "topSearchFocus";
            case 22:
                return "topOpen";
            case 23:
                return "topShow";
            case 24:
                return "topPress";
            case 25:
                return "topFinishTransitioning";
            default:
                return "topClick";
        }
    }

    @Override // p000.InterfaceC13170t41
    /* renamed from: h */
    public String mo7068h() {
        switch (this.f55940a) {
            case 0:
                return "onDidAppear";
            case 1:
                return "onDidDisappear";
            case 2:
                return "onWillAppear";
            default:
                return "onWillDisappear";
        }
    }
}
