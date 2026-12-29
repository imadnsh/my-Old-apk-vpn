package p000;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.ironsource.C5266r2;

/* renamed from: jg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC11627jg0 {

    /* renamed from: I */
    public static MotionEvent.PointerProperties[] f50189I;

    /* renamed from: J */
    public static MotionEvent.PointerCoords[] f50190J;

    /* renamed from: K */
    public static short f50191K;

    /* renamed from: A */
    public InterfaceC12274ne1 f50192A;

    /* renamed from: B */
    public C9185Jw1 f50193B;

    /* renamed from: C */
    public int f50194C;

    /* renamed from: D */
    public int f50195D;

    /* renamed from: E */
    public int f50196E;

    /* renamed from: F */
    public boolean f50197F;

    /* renamed from: G */
    public boolean f50198G;

    /* renamed from: H */
    public boolean f50199H;

    /* renamed from: a */
    public final int[] f50200a = new int[12];

    /* renamed from: b */
    public int f50201b;

    /* renamed from: c */
    public final int[] f50202c;

    /* renamed from: d */
    public int f50203d;

    /* renamed from: e */
    public View f50204e;

    /* renamed from: f */
    public int f50205f;

    /* renamed from: g */
    public float f50206g;

    /* renamed from: h */
    public boolean f50207h;

    /* renamed from: i */
    public boolean f50208i;

    /* renamed from: j */
    public int f50209j;

    /* renamed from: k */
    public WritableArray f50210k;

    /* renamed from: l */
    public WritableArray f50211l;

    /* renamed from: m */
    public int f50212m;

    /* renamed from: n */
    public int f50213n;

    /* renamed from: o */
    public final C11464ig0[] f50214o;

    /* renamed from: p */
    public boolean f50215p;

    /* renamed from: q */
    public float[] f50216q;

    /* renamed from: r */
    public short f50217r;

    /* renamed from: s */
    public float f50218s;

    /* renamed from: t */
    public float f50219t;

    /* renamed from: u */
    public boolean f50220u;

    /* renamed from: v */
    public float f50221v;

    /* renamed from: w */
    public float f50222w;

    /* renamed from: x */
    public int f50223x;

    /* renamed from: y */
    public boolean f50224y;

    /* renamed from: z */
    public C11953lg0 f50225z;

    public AbstractC11627jg0() {
        int[] iArr = new int[2];
        for (int i = 0; i < 2; i++) {
            iArr[i] = 0;
        }
        this.f50202c = iArr;
        this.f50208i = true;
        C11464ig0[] c11464ig0Arr = new C11464ig0[12];
        for (int i2 = 0; i2 < 12; i2++) {
            c11464ig0Arr[i2] = null;
        }
        this.f50214o = c11464ig0Arr;
        this.f50194C = 4;
    }

    /* renamed from: f */
    public static WritableMap m31706f(C11464ig0 c11464ig0) {
        WritableMap createMap = Arguments.createMap();
        createMap.putInt("id", c11464ig0.f47243a);
        createMap.putDouble("x", AbstractC13263th0.m34702W(c11464ig0.f47244b));
        createMap.putDouble("y", AbstractC13263th0.m34702W(c11464ig0.f47245c));
        createMap.putDouble("absoluteX", AbstractC13263th0.m34702W(c11464ig0.f47246d));
        createMap.putDouble("absoluteY", AbstractC13263th0.m34702W(c11464ig0.f47247e));
        return createMap;
    }

    /* renamed from: n */
    public static Activity m31707n(Context context) {
        if (context instanceof ReactContext) {
            return ((ReactContext) context).getCurrentActivity();
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m31707n(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: A */
    public void mo636A() {
        this.f50215p = false;
        this.f50220u = false;
        this.f50224y = false;
        if (this.f50204e != null && !this.f50208i) {
            UiThreadUtil.runOnUiThread(new RunnableC11301hg0(0, this));
        }
        this.f50208i = true;
        this.f50216q = null;
        this.f50195D = 0;
    }

    /* renamed from: B */
    public void mo4103B() {
    }

    /* renamed from: C */
    public final void m31708C(float f, float f2, float f3, float f4, float f5, float f6) {
        if (this.f50216q == null) {
            this.f50216q = new float[6];
        }
        float[] fArr = this.f50216q;
        AbstractC10379bz0.m10862n(fArr);
        fArr[0] = f;
        float[] fArr2 = this.f50216q;
        AbstractC10379bz0.m10862n(fArr2);
        fArr2[1] = f2;
        float[] fArr3 = this.f50216q;
        AbstractC10379bz0.m10862n(fArr3);
        fArr3[2] = f3;
        float[] fArr4 = this.f50216q;
        AbstractC10379bz0.m10862n(fArr4);
        fArr4[3] = f4;
        float[] fArr5 = this.f50216q;
        AbstractC10379bz0.m10862n(fArr5);
        fArr5[4] = f5;
        float[] fArr6 = this.f50216q;
        AbstractC10379bz0.m10862n(fArr6);
        fArr6[5] = f6;
        if (!Float.isNaN(f5) && !Float.isNaN(f) && !Float.isNaN(f3)) {
            throw new IllegalArgumentException("Cannot have all of left, right and width defined");
        }
        if (!Float.isNaN(f5) && Float.isNaN(f) && Float.isNaN(f3)) {
            throw new IllegalArgumentException("When width is set one of left or right pads need to be defined");
        }
        if (!Float.isNaN(f6) && !Float.isNaN(f4) && !Float.isNaN(f2)) {
            throw new IllegalArgumentException("Cannot have all of top, bottom and height defined");
        }
        if (!Float.isNaN(f6) && Float.isNaN(f4) && Float.isNaN(f2)) {
            throw new IllegalArgumentException("When height is set one of top or bottom pads need to be defined");
        }
    }

    /* renamed from: D */
    public boolean mo4629D(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        if (abstractC11627jg0 == this || this.f50193B == null) {
            return false;
        }
        return abstractC11627jg0 instanceof M61 ? ((M61) abstractC11627jg0).f9177M : abstractC11627jg0 instanceof C9401Nw1;
    }

    /* renamed from: E */
    public boolean mo4630E(AbstractC11627jg0 abstractC11627jg0) {
        int[] iArr;
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        if (abstractC11627jg0 == this) {
            return true;
        }
        C9185Jw1 c9185Jw1 = this.f50193B;
        if (c9185Jw1 != null && (iArr = (int[]) c9185Jw1.f7522b.get(this.f50203d)) != null) {
            for (int i : iArr) {
                if (i == abstractC11627jg0.f50203d) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: F */
    public boolean mo29620F(AbstractC11627jg0 abstractC11627jg0) {
        C9185Jw1 c9185Jw1;
        int[] iArr;
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        if (abstractC11627jg0 != this && (c9185Jw1 = this.f50193B) != null && (iArr = (int[]) c9185Jw1.f7523c.get(this.f50203d)) != null) {
            for (int i : iArr) {
                if (i == abstractC11627jg0.f50203d) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: G */
    public final boolean m31709G(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "sourceEvent");
        if (motionEvent.getToolType(0) == 3) {
            if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 6 && motionEvent.getActionMasked() != 5) {
                if (motionEvent.getActionMasked() != 2) {
                    int actionButton = motionEvent.getActionButton();
                    int i = this.f50195D;
                    if (i != 0) {
                    }
                }
                if (motionEvent.getActionMasked() == 2) {
                    int buttonState = motionEvent.getButtonState();
                    int i2 = this.f50195D;
                    if (i2 != 0 ? (buttonState & i2) == 0 : buttonState != 1) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public final void m31710H(int i) {
        int[] iArr = this.f50200a;
        if (iArr[i] != -1) {
            return;
        }
        int i2 = 0;
        while (i2 < this.f50201b) {
            int i3 = 0;
            while (i3 < iArr.length && iArr[i3] != i2) {
                i3++;
            }
            if (i3 == iArr.length) {
                break;
            } else {
                i2++;
            }
        }
        iArr[i] = i2;
        this.f50201b++;
    }

    /* renamed from: I */
    public final void m31711I(MotionEvent motionEvent, MotionEvent motionEvent2) {
        int actionMasked = motionEvent.getActionMasked();
        C11464ig0[] c11464ig0Arr = this.f50214o;
        int[] iArr = this.f50202c;
        if (actionMasked == 0 || motionEvent.getActionMasked() == 5) {
            this.f50210k = null;
            this.f50212m = 1;
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            C11464ig0 c11464ig0 = new C11464ig0(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - iArr[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - iArr[1], pointerId);
            c11464ig0Arr[pointerId] = c11464ig0;
            this.f50213n++;
            m31713c(c11464ig0);
            m31719l();
            m31716i();
            m31717j(motionEvent, motionEvent2);
            return;
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 6) {
            if (motionEvent.getActionMasked() == 2) {
                m31717j(motionEvent, motionEvent2);
                return;
            }
            return;
        }
        m31717j(motionEvent, motionEvent2);
        int pointerId2 = motionEvent.getPointerId(motionEvent.getActionIndex());
        if (c11464ig0Arr[pointerId2] == null) {
            return;
        }
        m31719l();
        this.f50210k = null;
        this.f50212m = 3;
        C11464ig0 c11464ig02 = new C11464ig0(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), (motionEvent2.getX(motionEvent.getActionIndex()) + (motionEvent2.getRawX() - motionEvent2.getX())) - iArr[0], (motionEvent2.getY(motionEvent.getActionIndex()) + (motionEvent2.getRawY() - motionEvent2.getY())) - iArr[1], pointerId2);
        c11464ig0Arr[pointerId2] = c11464ig02;
        m31713c(c11464ig02);
        c11464ig0Arr[pointerId2] = null;
        this.f50213n--;
        m31716i();
    }

    /* renamed from: a */
    public void mo4104a(boolean z) {
        if (!this.f50220u || z) {
            int i = this.f50205f;
            if (i == 0 || i == 2) {
                m31725s(4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f5  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.MotionEvent m31712b(android.view.MotionEvent r30) {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11627jg0.m31712b(android.view.MotionEvent):android.view.MotionEvent");
    }

    /* renamed from: c */
    public final void m31713c(C11464ig0 c11464ig0) {
        if (this.f50210k == null) {
            this.f50210k = Arguments.createArray();
        }
        WritableArray writableArray = this.f50210k;
        AbstractC10379bz0.m10862n(writableArray);
        writableArray.pushMap(m31706f(c11464ig0));
    }

    /* renamed from: d */
    public final void m31714d() {
        if (this.f50205f == 0) {
            m31725s(2);
        }
    }

    /* renamed from: e */
    public final void m31715e() {
        int i = this.f50205f;
        if (i == 4 || i == 0 || i == 2 || this.f50198G) {
            mo4632t();
            m31725s(3);
        }
    }

    /* renamed from: g */
    public void mo637g(MotionEvent motionEvent) {
        AbstractC11188gw2 abstractC11188gw2;
        InterfaceC12274ne1 interfaceC12274ne1 = this.f50192A;
        if (interfaceC12274ne1 != null) {
            C9077Hw1 c9077Hw1 = (C9077Hw1) interfaceC12274ne1;
            if (this.f50203d < 0 || this.f50205f != 4) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= 9) {
                    abstractC11188gw2 = null;
                    break;
                }
                abstractC11188gw2 = AbstractC9131Iw1.f6722a[i];
                if (abstractC11188gw2.mo28768F().equals(getClass())) {
                    break;
                } else {
                    i++;
                }
            }
            if (abstractC11188gw2 == null) {
                return;
            }
            int i2 = this.f50209j;
            if (i2 == 1) {
                C13454uq1 c13454uq1 = C9023Gw1.f5369d;
                c9077Hw1.m3377b(AbstractC13426uh0.m34942F(this, abstractC11188gw2.mo28771m(this), false));
                return;
            }
            if (i2 == 2) {
                C13454uq1 c13454uq12 = C9023Gw1.f5369d;
                C9023Gw1 m34942F = AbstractC13426uh0.m34942F(this, abstractC11188gw2.mo28771m(this), true);
                UIManager m4352H = LV1.m4352H(c9077Hw1.f6092a, 2, true);
                AbstractC10379bz0.m10863o(m4352H, "null cannot be cast to non-null type com.facebook.react.fabric.FabricUIManager");
                ((FabricUIManager) m4352H).getEventDispatcher().mo85g(m34942F);
                return;
            }
            if (i2 == 3) {
                C13454uq1 c13454uq13 = C9023Gw1.f5369d;
                c9077Hw1.m3376a("onGestureHandlerEvent", AbstractC13426uh0.m34971n(abstractC11188gw2.mo28771m(this)));
            } else {
                if (i2 != 4) {
                    return;
                }
                C13454uq1 c13454uq14 = C9023Gw1.f5369d;
                c9077Hw1.m3376a("onGestureHandlerEvent", AbstractC13426uh0.m34971n(abstractC11188gw2.mo28771m(this)));
            }
        }
    }

    /* renamed from: h */
    public void mo638h(int i, int i2) {
        AbstractC11188gw2 abstractC11188gw2;
        InterfaceC12274ne1 interfaceC12274ne1 = this.f50192A;
        if (interfaceC12274ne1 != null) {
            C9077Hw1 c9077Hw1 = (C9077Hw1) interfaceC12274ne1;
            if (this.f50203d < 0) {
                return;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= 9) {
                    abstractC11188gw2 = null;
                    break;
                }
                abstractC11188gw2 = AbstractC9131Iw1.f6722a[i3];
                if (abstractC11188gw2.mo28768F().equals(getClass())) {
                    break;
                } else {
                    i3++;
                }
            }
            if (abstractC11188gw2 == null) {
                return;
            }
            int i4 = this.f50209j;
            if (i4 != 1) {
                if (i4 == 2 || i4 == 3) {
                    C13454uq1 c13454uq1 = C9671Sw1.f14256d;
                    c9077Hw1.m3376a("onGestureHandlerStateChange", AbstractC10216az0.m10512h(abstractC11188gw2.mo28771m(this), i, i2));
                    return;
                } else {
                    if (i4 != 4) {
                        return;
                    }
                    C13454uq1 c13454uq12 = C9671Sw1.f14256d;
                    c9077Hw1.m3376a("onGestureHandlerStateChange", AbstractC10216az0.m10512h(abstractC11188gw2.mo28771m(this), i, i2));
                    return;
                }
            }
            C13454uq1 c13454uq13 = C9671Sw1.f14256d;
            AbstractC11790kg0 mo28771m = abstractC11188gw2.mo28771m(this);
            C9671Sw1 c9671Sw1 = (C9671Sw1) C9671Sw1.f14256d.mo3940b();
            if (c9671Sw1 == null) {
                c9671Sw1 = new C9671Sw1();
            }
            View view = this.f50204e;
            AbstractC10379bz0.m10862n(view);
            c9671Sw1.init(LV1.m4350F(view), view.getId());
            c9671Sw1.f14257a = mo28771m;
            c9671Sw1.f14258b = i;
            c9671Sw1.f14259c = i2;
            c9077Hw1.m3377b(c9671Sw1);
        }
    }

    /* renamed from: i */
    public final void m31716i() {
        InterfaceC12274ne1 interfaceC12274ne1;
        if (this.f50210k == null || (interfaceC12274ne1 = this.f50192A) == null) {
            return;
        }
        C9077Hw1 c9077Hw1 = (C9077Hw1) interfaceC12274ne1;
        if (this.f50203d < 0) {
            return;
        }
        int i = this.f50205f;
        if (i == 2 || i == 4 || i == 0 || this.f50204e != null) {
            int i2 = this.f50209j;
            if (i2 != 1) {
                if (i2 != 4) {
                    return;
                }
                C13454uq1 c13454uq1 = C9725Tw1.f15091c;
                c9077Hw1.m3376a("onGestureHandlerEvent", AbstractC10379bz0.m10874z(this));
                return;
            }
            C9725Tw1 c9725Tw1 = (C9725Tw1) C9725Tw1.f15091c.mo3940b();
            if (c9725Tw1 == null) {
                c9725Tw1 = new C9725Tw1();
            }
            View view = this.f50204e;
            AbstractC10379bz0.m10862n(view);
            c9725Tw1.init(LV1.m4350F(view), view.getId());
            c9725Tw1.f15092a = AbstractC10379bz0.m10874z(this);
            c9725Tw1.f15093b = this.f50217r;
            c9077Hw1.m3377b(c9725Tw1);
        }
    }

    /* renamed from: j */
    public final void m31717j(MotionEvent motionEvent, MotionEvent motionEvent2) {
        this.f50210k = null;
        this.f50212m = 2;
        float rawX = motionEvent2.getRawX() - motionEvent2.getX();
        float rawY = motionEvent2.getRawY() - motionEvent2.getY();
        int pointerCount = motionEvent.getPointerCount();
        int i = 0;
        for (int i2 = 0; i2 < pointerCount; i2++) {
            C11464ig0 c11464ig0 = this.f50214o[motionEvent.getPointerId(i2)];
            if (c11464ig0 != null && (c11464ig0.f47244b != motionEvent.getX(i2) || c11464ig0.f47245c != motionEvent.getY(i2))) {
                c11464ig0.f47244b = motionEvent.getX(i2);
                c11464ig0.f47245c = motionEvent.getY(i2);
                float x = motionEvent2.getX(i2) + rawX;
                int[] iArr = this.f50202c;
                c11464ig0.f47246d = x - iArr[0];
                c11464ig0.f47247e = (motionEvent2.getY(i2) + rawY) - iArr[1];
                m31713c(c11464ig0);
                i++;
            }
        }
        if (i > 0) {
            m31719l();
            m31716i();
        }
    }

    /* renamed from: k */
    public final void m31718k() {
        int i = this.f50205f;
        if (i == 2 || i == 4) {
            m31725s(5);
        }
    }

    /* renamed from: l */
    public final void m31719l() {
        this.f50211l = null;
        for (C11464ig0 c11464ig0 : this.f50214o) {
            if (c11464ig0 != null) {
                if (this.f50211l == null) {
                    this.f50211l = Arguments.createArray();
                }
                WritableArray writableArray = this.f50211l;
                AbstractC10379bz0.m10862n(writableArray);
                writableArray.pushMap(m31706f(c11464ig0));
            }
        }
    }

    /* renamed from: m */
    public final void m31720m() {
        int i = this.f50205f;
        if (i == 4 || i == 0 || i == 2) {
            mo4633u();
            m31725s(1);
        }
    }

    /* renamed from: o */
    public final float m31721o() {
        return (this.f50218s + this.f50221v) - this.f50202c[0];
    }

    /* renamed from: p */
    public final float m31722p() {
        return (this.f50219t + this.f50222w) - this.f50202c[1];
    }

    /* renamed from: q */
    public final boolean m31723q(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, C5266r2.f37146d);
        int[] iArr = this.f50200a;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            if (iArr[i] != -1 && abstractC11627jg0.f50200a[i] != -1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x013f, code lost:
    
        if (r0 < 0) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0141, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0144, code lost:
    
        if (r3 != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0146, code lost:
    
        if (r13 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0148, code lost:
    
        if (r14 == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0143, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0150 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014b  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m31724r(android.view.View r13, float r14, float r15) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC11627jg0.m31724r(android.view.View, float, float):boolean");
    }

    /* renamed from: s */
    public final void m31725s(int i) {
        UiThreadUtil.assertOnUiThread();
        if (this.f50205f == i) {
            return;
        }
        if (this.f50213n > 0 && (i == 5 || i == 3 || i == 1)) {
            this.f50212m = 4;
            this.f50210k = null;
            m31719l();
            C11464ig0[] c11464ig0Arr = this.f50214o;
            for (C11464ig0 c11464ig0 : c11464ig0Arr) {
                if (c11464ig0 != null) {
                    m31713c(c11464ig0);
                }
            }
            this.f50213n = 0;
            AbstractC7626li.m32298q0(0, c11464ig0Arr.length, null, c11464ig0Arr);
            m31716i();
        }
        int i2 = this.f50205f;
        this.f50205f = i;
        if (i == 4) {
            short s = f50191K;
            f50191K = (short) (s + 1);
            this.f50217r = s;
        }
        C11953lg0 c11953lg0 = this.f50225z;
        AbstractC10379bz0.m10862n(c11953lg0);
        PointF pointF = C11953lg0.f51705o;
        c11953lg0.f51721l++;
        if (this.f50198G && (i == 3 || i == 1)) {
            this.f50198G = false;
        }
        if (C8364wN.m35367k(i)) {
            for (AbstractC11627jg0 abstractC11627jg0 : AbstractC8207tz.m34825u1(c11953lg0.f51715f)) {
                if (C8364wN.m35369m(abstractC11627jg0, this) && c11953lg0.f51719j.contains(Integer.valueOf(abstractC11627jg0.f50203d))) {
                    if (i == 5) {
                        abstractC11627jg0.m31715e();
                        if (abstractC11627jg0.f50205f == 5) {
                            abstractC11627jg0.mo638h(3, 2);
                        }
                        abstractC11627jg0.f50198G = false;
                    } else {
                        c11953lg0.m32262m(abstractC11627jg0);
                    }
                }
            }
            c11953lg0.m32250a();
        }
        if (i == 4) {
            c11953lg0.m32262m(this);
        } else if (i2 == 4 || i2 == 5) {
            if (this.f50197F) {
                mo638h(i, i2);
            } else if (i == 3 || i == 1) {
                mo638h(i, 2);
            }
        } else if (i2 != 0 || i != 3) {
            mo638h(i, i2);
        }
        int i3 = c11953lg0.f51721l - 1;
        c11953lg0.f51721l = i3;
        if (c11953lg0.f51720k || i3 != 0) {
            c11953lg0.f51722m = true;
        } else {
            c11953lg0.m32251b();
        }
        mo641z();
    }

    /* renamed from: t */
    public void mo4632t() {
    }

    public final String toString() {
        String simpleName;
        View view = this.f50204e;
        if (view == null) {
            simpleName = null;
        } else {
            AbstractC10379bz0.m10862n(view);
            simpleName = view.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "@[" + this.f50203d + "]:" + simpleName;
    }

    /* renamed from: u */
    public void mo4633u() {
    }

    /* renamed from: v */
    public abstract void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2);

    /* renamed from: w */
    public void mo5068w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
    }

    /* renamed from: x */
    public void mo4634x() {
    }

    /* renamed from: y */
    public void mo640y() {
    }

    /* renamed from: z */
    public void mo641z() {
    }
}
