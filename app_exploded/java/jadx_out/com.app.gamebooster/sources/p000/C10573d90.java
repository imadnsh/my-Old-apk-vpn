package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;

/* renamed from: d90, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10573d90 extends AbstractC11188gw2 {

    /* renamed from: d */
    public final /* synthetic */ int f43180d;

    public /* synthetic */ C10573d90(int i) {
        this.f43180d = i;
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: A */
    public final String mo28767A() {
        switch (this.f43180d) {
            case 0:
                return "FlingGestureHandler";
            case 1:
                return "HoverGestureHandler";
            case 2:
                return "LongPressGestureHandler";
            case 3:
                return "ManualGestureHandler";
            case 4:
                return "NativeViewGestureHandler";
            case 5:
                return "PanGestureHandler";
            case 6:
                return "PinchGestureHandler";
            case 7:
                return "RotationGestureHandler";
            default:
                return "TapGestureHandler";
        }
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: F */
    public final Class mo28768F() {
        switch (this.f43180d) {
            case 0:
                return C10736e90.class;
            case 1:
                return C10990fl0.class;
            case 2:
                return BT0.class;
            case 3:
                return C13721wV0.class;
            case 4:
                return M61.class;
            case 5:
                return C11806kl1.class;
            case 6:
                return C9545Qn1.class;
            case 7:
                return KJ1.class;
            default:
                return C10566d62.class;
        }
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: U */
    public void mo28769U(AbstractC11627jg0 abstractC11627jg0, ReadableMap readableMap) {
        boolean z;
        switch (this.f43180d) {
            case 0:
                C10736e90 c10736e90 = (C10736e90) abstractC11627jg0;
                super.mo28769U(c10736e90, readableMap);
                if (readableMap.hasKey("numberOfPointers")) {
                    c10736e90.f43857L = readableMap.getInt("numberOfPointers");
                }
                if (readableMap.hasKey("direction")) {
                    c10736e90.f43858M = readableMap.getInt("direction");
                    break;
                }
                break;
            case 1:
            case 3:
            case 6:
            case 7:
            default:
                super.mo28769U(abstractC11627jg0, readableMap);
                break;
            case 2:
                BT0 bt0 = (BT0) abstractC11627jg0;
                super.mo28769U(bt0, readableMap);
                if (readableMap.hasKey("minDurationMs")) {
                    bt0.f1073L = readableMap.getInt("minDurationMs");
                }
                if (readableMap.hasKey("maxDist")) {
                    bt0.f1075N = AbstractC13263th0.m34703X((float) readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("numberOfPointers")) {
                    bt0.f1076O = readableMap.getInt("numberOfPointers");
                    break;
                }
                break;
            case 4:
                M61 m61 = (M61) abstractC11627jg0;
                super.mo28769U(m61, readableMap);
                if (readableMap.hasKey("shouldActivateOnStart")) {
                    m61.f9176L = readableMap.getBoolean("shouldActivateOnStart");
                }
                if (readableMap.hasKey("disallowInterruption")) {
                    m61.f9177M = readableMap.getBoolean("disallowInterruption");
                    break;
                }
                break;
            case 5:
                C11806kl1 c11806kl1 = (C11806kl1) abstractC11627jg0;
                super.mo28769U(c11806kl1, readableMap);
                boolean z2 = true;
                if (readableMap.hasKey("activeOffsetXStart")) {
                    c11806kl1.f51112P = AbstractC13263th0.m34703X((float) readableMap.getDouble("activeOffsetXStart"));
                    z = true;
                } else {
                    z = false;
                }
                if (readableMap.hasKey("activeOffsetXEnd")) {
                    c11806kl1.f51113Q = AbstractC13263th0.m34703X((float) readableMap.getDouble("activeOffsetXEnd"));
                    z = true;
                }
                if (readableMap.hasKey("failOffsetXStart")) {
                    c11806kl1.f51114R = AbstractC13263th0.m34703X((float) readableMap.getDouble("failOffsetXStart"));
                    z = true;
                }
                if (readableMap.hasKey("failOffsetXEnd")) {
                    c11806kl1.f51115S = AbstractC13263th0.m34703X((float) readableMap.getDouble("failOffsetXEnd"));
                    z = true;
                }
                if (readableMap.hasKey("activeOffsetYStart")) {
                    c11806kl1.f51116T = AbstractC13263th0.m34703X((float) readableMap.getDouble("activeOffsetYStart"));
                    z = true;
                }
                if (readableMap.hasKey("activeOffsetYEnd")) {
                    c11806kl1.f51117U = AbstractC13263th0.m34703X((float) readableMap.getDouble("activeOffsetYEnd"));
                    z = true;
                }
                if (readableMap.hasKey("failOffsetYStart")) {
                    c11806kl1.f51118V = AbstractC13263th0.m34703X((float) readableMap.getDouble("failOffsetYStart"));
                    z = true;
                }
                if (readableMap.hasKey("failOffsetYEnd")) {
                    c11806kl1.f51119W = AbstractC13263th0.m34703X((float) readableMap.getDouble("failOffsetYEnd"));
                    z = true;
                }
                if (readableMap.hasKey("minVelocity")) {
                    c11806kl1.f51122Z = AbstractC13263th0.m34703X((float) readableMap.getDouble("minVelocity"));
                    z = true;
                }
                if (readableMap.hasKey("minVelocityX")) {
                    c11806kl1.f51120X = AbstractC13263th0.m34703X((float) readableMap.getDouble("minVelocityX"));
                    z = true;
                }
                if (readableMap.hasKey("minVelocityY")) {
                    c11806kl1.f51121Y = AbstractC13263th0.m34703X((float) readableMap.getDouble("minVelocityY"));
                } else {
                    z2 = z;
                }
                if (readableMap.hasKey("minDist")) {
                    c11806kl1.f51111O = AbstractC13263th0.m34703X((float) readableMap.getDouble("minDist"));
                } else if (z2) {
                    c11806kl1.f51111O = Float.MAX_VALUE;
                }
                if (readableMap.hasKey("minPointers")) {
                    c11806kl1.f51123a0 = readableMap.getInt("minPointers");
                }
                if (readableMap.hasKey("maxPointers")) {
                    c11806kl1.f51124b0 = readableMap.getInt("maxPointers");
                }
                if (readableMap.hasKey("avgTouches")) {
                    c11806kl1.f51132j0 = readableMap.getBoolean("avgTouches");
                }
                if (readableMap.hasKey("activateAfterLongPress")) {
                    c11806kl1.f51133k0 = readableMap.getInt("activateAfterLongPress");
                    break;
                }
                break;
            case 8:
                C10566d62 c10566d62 = (C10566d62) abstractC11627jg0;
                super.mo28769U(c10566d62, readableMap);
                if (readableMap.hasKey("numberOfTaps")) {
                    c10566d62.f43080Q = readableMap.getInt("numberOfTaps");
                }
                if (readableMap.hasKey("maxDurationMs")) {
                    c10566d62.f43078O = readableMap.getInt("maxDurationMs");
                }
                if (readableMap.hasKey("maxDelayMs")) {
                    c10566d62.f43079P = readableMap.getInt("maxDelayMs");
                }
                if (readableMap.hasKey("maxDeltaX")) {
                    c10566d62.f43075L = AbstractC13263th0.m34703X((float) readableMap.getDouble("maxDeltaX"));
                }
                if (readableMap.hasKey("maxDeltaY")) {
                    c10566d62.f43076M = AbstractC13263th0.m34703X((float) readableMap.getDouble("maxDeltaY"));
                }
                if (readableMap.hasKey("maxDist")) {
                    c10566d62.f43077N = AbstractC13263th0.m34703X((float) readableMap.getDouble("maxDist"));
                }
                if (readableMap.hasKey("minPointers")) {
                    c10566d62.f43081R = readableMap.getInt("minPointers");
                    break;
                }
                break;
        }
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: l */
    public final AbstractC11627jg0 mo28770l(ReactApplicationContext reactApplicationContext) {
        switch (this.f43180d) {
            case 0:
                return new C10736e90();
            case 1:
                C10990fl0 c10990fl0 = new C10990fl0();
                c10990fl0.f45179M = new RunnableC1027PP(c10990fl0, 18);
                c10990fl0.f45180N = new K12();
                return c10990fl0;
            case 2:
                AbstractC10379bz0.m10862n(reactApplicationContext);
                return new BT0(reactApplicationContext);
            case 3:
                return new C13721wV0();
            case 4:
                M61 m61 = new M61();
                m61.f9178N = M61.f9175O;
                m61.f50224y = true;
                return m61;
            case 5:
                return new C11806kl1(reactApplicationContext);
            case 6:
                return new C9545Qn1();
            case 7:
                return new KJ1();
            default:
                return new C10566d62();
        }
    }

    @Override // p000.AbstractC11188gw2
    /* renamed from: m */
    public final AbstractC11790kg0 mo28771m(AbstractC11627jg0 abstractC11627jg0) {
        switch (this.f43180d) {
            case 0:
                return new C10899f90((C10736e90) abstractC11627jg0);
            case 1:
                return new C11153gl0((C10990fl0) abstractC11627jg0);
            case 2:
                return new CT0((BT0) abstractC11627jg0);
            case 3:
                return new C13884xV0((C13721wV0) abstractC11627jg0);
            case 4:
                return new P51((M61) abstractC11627jg0);
            case 5:
                return new C11969ll1((C11806kl1) abstractC11627jg0);
            case 6:
                return new C9599Rn1((C9545Qn1) abstractC11627jg0);
            case 7:
                return new C9599Rn1((KJ1) abstractC11627jg0);
            default:
                return new C10899f90((C10566d62) abstractC11627jg0);
        }
    }
}
