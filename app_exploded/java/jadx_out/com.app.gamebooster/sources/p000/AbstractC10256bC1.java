package p000;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: bC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10256bC1 {

    /* renamed from: a */
    public static final CopyOnWriteArrayList f21702a = new CopyOnWriteArrayList();

    /* renamed from: b */
    public static final CopyOnWriteArrayList f21703b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public static int f21704c = 250;

    /* renamed from: d */
    public static boolean f21705d;

    /* renamed from: a */
    public static final void m10617a(FrameLayout frameLayout) {
        Iterator it = f21703b.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            WB1 wb1 = (WB1) ((WeakReference) it.next()).get();
            if (wb1 != null) {
                ZC1 zc1 = (ZC1) wb1;
                if (frameLayout.equals(zc1.f19086h)) {
                    zc1.f19092n = true;
                    zc1.m8857i(false);
                }
            }
        }
    }

    /* renamed from: b */
    public static final void m10618b(FrameLayout frameLayout) {
        Iterator it = f21702a.iterator();
        AbstractC10379bz0.m10864p(it, "iterator(...)");
        while (it.hasNext()) {
            ZB1 zb1 = (ZB1) ((WeakReference) it.next()).get();
            if (zb1 != null) {
                ZC1 zc1 = (ZC1) zb1;
                if (frameLayout.equals(zc1.f19086h)) {
                    zc1.m8857i(false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m10619c(ViewGroup viewGroup, EnumC13543vN1 enumC13543vN1, float f, float f2) {
        long currentTimeMillis = System.currentTimeMillis();
        if (enumC13543vN1 == EnumC13543vN1.f59026d) {
            if (r0.getScrollEventThrottle() >= Math.max(17L, currentTimeMillis - ((SB1) viewGroup).getLastScrollDispatchTime())) {
                return;
            }
        }
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return;
        }
        Iterator it = AbstractC8207tz.m34825u1(f21702a).iterator();
        while (it.hasNext()) {
            ZB1 zb1 = (ZB1) ((WeakReference) it.next()).get();
            if (zb1 != null) {
                ZC1 zc1 = (ZC1) zb1;
                if (viewGroup.equals(zc1.f19086h)) {
                    zc1.m8857i(false);
                }
            }
        }
        Context context = viewGroup.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        int m4349E = LV1.m4349E(reactContext);
        EventDispatcher m4412z = LV1.m4412z(reactContext, viewGroup.getId());
        if (m4412z != null) {
            C13454uq1 c13454uq1 = C13054sN1.f56943k;
            m4412z.mo85g(AbstractC1609YI.m8493B(m4349E, viewGroup.getId(), enumC13543vN1, viewGroup.getScrollX(), viewGroup.getScrollY(), f, f2, childAt.getWidth(), childAt.getHeight(), viewGroup.getWidth(), viewGroup.getHeight()));
            if (enumC13543vN1 == EnumC13543vN1.f59026d) {
                ((SB1) viewGroup).setLastScrollDispatchTime(currentTimeMillis);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static final View m10620d(FrameLayout frameLayout, View view, int i) {
        FabricUIManager fabricUIManager;
        Integer findNextFocusableElement;
        AbstractC10379bz0.m10865q(view, "focused");
        Context context = frameLayout.getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        UIManager m4352H = LV1.m4352H((ReactContext) context, 2, true);
        if (m4352H == null || (findNextFocusableElement = (fabricUIManager = (FabricUIManager) m4352H).findNextFocusableElement(frameLayout.getId(), view.getId(), i)) == null) {
            return null;
        }
        int intValue = findNextFocusableElement.intValue();
        int[] relativeAncestorList = fabricUIManager.getRelativeAncestorList(frameLayout.getChildAt(0).getId(), intValue);
        if (relativeAncestorList == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(AbstractC11112gW0.m29786e0(relativeAncestorList.length));
        for (int i2 : relativeAncestorList) {
            linkedHashSet.add(Integer.valueOf(i2));
        }
        linkedHashSet.add(findNextFocusableElement);
        ((InterfaceC10217az1) frameLayout).updateClippingRect(linkedHashSet);
        return frameLayout.findViewById(intValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public static final void m10621e(ViewGroup viewGroup) {
        YB1 reactScrollViewScrollState = ((TB1) viewGroup).getReactScrollViewScrollState();
        int i = reactScrollViewScrollState.f18340b;
        Point point = reactScrollViewScrollState.f18341c;
        int i2 = point.x;
        int i3 = point.y;
        InterfaceC13159t02 stateWrapper = ((VB1) viewGroup).getStateWrapper();
        if (stateWrapper != null) {
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("contentOffsetLeft", AbstractC13263th0.m34702W(i2));
            writableNativeMap.putDouble("contentOffsetTop", AbstractC13263th0.m34702W(i3));
            writableNativeMap.putDouble("scrollAwayPaddingTop", AbstractC13263th0.m34702W(i));
            stateWrapper.updateState(writableNativeMap);
        }
    }

    /* renamed from: f */
    public static final int m10622f(Context context) {
        if (!f21705d) {
            f21705d = true;
            try {
                XB1 xb1 = new XB1(context);
                xb1.f17523a = 250;
                xb1.startScroll(0, 0, 0, 0);
                f21704c = xb1.f17523a;
            } catch (Throwable unused) {
            }
        }
        return f21704c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static final int m10623g(FrameLayout frameLayout, int i, int i2, int i3) {
        YB1 reactScrollViewScrollState = ((TB1) frameLayout).getReactScrollViewScrollState();
        return (!reactScrollViewScrollState.f18343e || (reactScrollViewScrollState.f18342d && ((i2 - i) * (i3 != 0 ? i3 / Math.abs(i3) : 0) > 0))) ? i2 : i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if (r3.equals("auto") != false) goto L25;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int m10624h(java.lang.String r3) {
        /*
            r0 = 1
            if (r3 == 0) goto L41
            int r1 = r3.hashCode()
            r2 = -1414557169(0xffffffffabaf920f, float:-1.2475037E-12)
            if (r1 == r2) goto L2b
            r2 = 3005871(0x2dddaf, float:4.212122E-39)
            if (r1 == r2) goto L22
            r2 = 104712844(0x63dca8c, float:3.5695757E-35)
            if (r1 == r2) goto L17
            goto L33
        L17:
            java.lang.String r1 = "never"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L20
            goto L33
        L20:
            r3 = 2
            return r3
        L22:
            java.lang.String r1 = "auto"
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L33
            goto L41
        L2b:
            java.lang.String r1 = "always"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L3f
        L33:
            java.lang.String r1 = "wrong overScrollMode: "
            java.lang.String r3 = r1.concat(r3)
            java.lang.String r1 = "ReactNative"
            p000.AbstractC13498v50.m35073s(r1, r3)
            return r0
        L3f:
            r3 = 0
            return r3
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10256bC1.m10624h(java.lang.String):int");
    }

    /* renamed from: i */
    public static final int m10625i(String str) {
        if (str == null) {
            return 0;
        }
        if ("start".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("center".equalsIgnoreCase(str)) {
            return 2;
        }
        if ("end".equals(str)) {
            return 3;
        }
        AbstractC13498v50.m35073s("ReactNative", "wrong snap alignment value: ".concat(str));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static final Point m10626j(FrameLayout frameLayout, int i, int i2, int i3, int i4) {
        YB1 reactScrollViewScrollState = ((TB1) frameLayout).getReactScrollViewScrollState();
        OverScroller overScroller = new OverScroller(frameLayout.getContext());
        overScroller.setFriction(1.0f - reactScrollViewScrollState.f18344f);
        int width = (frameLayout.getWidth() - frameLayout.getPaddingStart()) - frameLayout.getPaddingEnd();
        int height = (frameLayout.getHeight() - frameLayout.getPaddingBottom()) - frameLayout.getPaddingTop();
        Point point = reactScrollViewScrollState.f18339a;
        overScroller.fling(m10623g(frameLayout, frameLayout.getScrollX(), point.x, i), m10623g(frameLayout, frameLayout.getScrollY(), point.y, i2), i, i2, 0, i3, 0, i4, width / 2, height / 2);
        return new Point(overScroller.getFinalX(), overScroller.getFinalY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public static final void m10627k(FrameLayout frameLayout, int i, int i2) {
        RB1 rb1 = (RB1) frameLayout;
        ValueAnimator flingAnimator = rb1.getFlingAnimator();
        if (flingAnimator.getListeners() == null || flingAnimator.getListeners().size() == 0) {
            rb1.getFlingAnimator().addListener(new C10093aC1(frameLayout, 1));
        }
        ((TB1) frameLayout).getReactScrollViewScrollState().f18339a.set(i, i2);
        int scrollX = frameLayout.getScrollX();
        int scrollY = frameLayout.getScrollY();
        if (scrollX != i) {
            rb1.mo1682d(scrollX, i);
        }
        if (scrollY != i2) {
            rb1.mo1682d(scrollY, i2);
        }
    }

    /* renamed from: l */
    public static final void m10628l(ViewGroup viewGroup) {
        m10629m(viewGroup, viewGroup.getScrollX(), viewGroup.getScrollY());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public static void m10629m(ViewGroup viewGroup, int i, int i2) {
        if (AbstractC10351bp2.m10729a(viewGroup.getId()) == 1 || ((VB1) viewGroup).getStateWrapper() == null) {
            return;
        }
        YB1 reactScrollViewScrollState = ((TB1) viewGroup).getReactScrollViewScrollState();
        if (reactScrollViewScrollState.f18341c.equals(i, i2)) {
            return;
        }
        reactScrollViewScrollState.f18341c.set(i, i2);
        m10621e(viewGroup);
    }
}
