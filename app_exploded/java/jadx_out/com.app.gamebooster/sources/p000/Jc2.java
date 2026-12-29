package p000;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import com.unity3d.services.UnityAdsConstants;
import java.util.EnumSet;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Jc2 {

    /* renamed from: a */
    public static final float[] f7272a = new float[2];

    /* renamed from: b */
    public static final PointF f7273b = new PointF();

    /* renamed from: c */
    public static final float[] f7274c = new float[2];

    /* renamed from: d */
    public static final Matrix f7275d = new Matrix();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final int m3849a(float f, float f2, ViewGroup viewGroup, float[] fArr) {
        AbstractC10379bz0.m10865q(viewGroup, "viewGroup");
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        fArr[0] = f;
        fArr[1] = f2;
        View m3851c = m3851c(viewGroup, null, fArr);
        if (m3851c != 0) {
            while (m3851c != 0 && m3851c.getId() <= 0) {
                Object parent = m3851c.getParent();
                m3851c = parent instanceof View ? (View) parent : 0;
            }
            if (m3851c != 0) {
                return m3851c instanceof InterfaceC10544cz1 ? ((InterfaceC10544cz1) m3851c).reactTagForTouch(fArr[0], fArr[1]) : m3851c.getId();
            }
        }
        return id;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r5 < (r12.getHeight() - r0.bottom)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if ("scroll".equals(r0) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007d, code lost:
    
        if (((android.view.ViewGroup) r12).getClipChildren() != false) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.view.View m3850b(float[] r11, android.view.View r12, java.util.EnumSet r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Jc2.m3850b(float[], android.view.View, java.util.EnumSet, java.util.List):android.view.View");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static View m3851c(View view, List list, float[] fArr) {
        EnumC9441Op1 pointerEvents = view instanceof InterfaceC13354uB1 ? ((InterfaceC13354uB1) view).getPointerEvents() : EnumC9441Op1.f11162e;
        if (!view.isEnabled()) {
            int ordinal = pointerEvents.ordinal();
            if (ordinal == 2) {
                pointerEvents = EnumC9441Op1.f11159b;
            } else if (ordinal == 3) {
                pointerEvents = EnumC9441Op1.f11160c;
            }
        }
        int ordinal2 = pointerEvents.ordinal();
        if (ordinal2 == 0) {
            return null;
        }
        if (ordinal2 == 1) {
            EnumSet of = EnumSet.of(Hc2.f5879b);
            AbstractC10379bz0.m10864p(of, "of(...)");
            View m3850b = m3850b(fArr, view, of, list);
            if (m3850b != null) {
                if (list != null) {
                    list.add(new Ic2(view.getId(), view));
                }
                return m3850b;
            }
            if (!(view instanceof InterfaceC10544cz1) || !m3852d(view, fArr[0], fArr[1]) || ((InterfaceC10544cz1) view).reactTagForTouch(fArr[0], fArr[1]) == view.getId()) {
                return null;
            }
            if (list != null) {
                list.add(new Ic2(view.getId(), view));
            }
        } else {
            if (ordinal2 == 2) {
                EnumSet of2 = EnumSet.of(Hc2.f5878a);
                AbstractC10379bz0.m10864p(of2, "of(...)");
                View m3850b2 = m3850b(fArr, view, of2, list);
                if (m3850b2 != null && list != null) {
                    list.add(new Ic2(view.getId(), view));
                }
                return m3850b2;
            }
            if (pointerEvents != EnumC9441Op1.f11162e) {
                AbstractC13498v50.m35073s("ReactNative", "Unknown pointer event type: " + pointerEvents);
            }
            if (!(view instanceof InterfaceC10707dz1) || !m3852d(view, fArr[0], fArr[1]) || !((InterfaceC10707dz1) view).interceptsTouchEvent(fArr[0], fArr[1])) {
                EnumSet of3 = EnumSet.of(Hc2.f5878a, Hc2.f5879b);
                AbstractC10379bz0.m10864p(of3, "of(...)");
                View m3850b3 = m3850b(fArr, view, of3, list);
                if (m3850b3 != null && list != null) {
                    list.add(new Ic2(view.getId(), view));
                }
                return m3850b3;
            }
            if (list != null) {
                list.add(new Ic2(view.getId(), view));
                return view;
            }
        }
        return view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static boolean m3852d(View view, float f, float f2) {
        InterfaceC14294zz1 interfaceC14294zz1 = view instanceof InterfaceC14294zz1 ? (InterfaceC14294zz1) view : null;
        Rect hitSlopRect = interfaceC14294zz1 != null ? interfaceC14294zz1.getHitSlopRect() : null;
        return hitSlopRect != null ? f >= ((float) (-hitSlopRect.left)) && f < ((float) (view.getWidth() + hitSlopRect.right)) && f2 >= ((float) (-hitSlopRect.top)) && f2 < ((float) (view.getHeight() + hitSlopRect.bottom)) : f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f < ((float) view.getWidth()) && f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && f2 < ((float) view.getHeight());
    }
}
