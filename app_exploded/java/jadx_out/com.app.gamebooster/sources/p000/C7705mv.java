package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.C5126m4;
import java.util.HashMap;

/* renamed from: mv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7705mv extends AbstractC10481ce2 {

    /* renamed from: G */
    public static final String[] f52816G = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: H */
    public static final C7435iv f52817H = new C7435iv("topLeft", 0, PointF.class);

    /* renamed from: I */
    public static final C7435iv f52818I = new C7435iv("bottomRight", 1, PointF.class);

    /* renamed from: J */
    public static final C7435iv f52819J = new C7435iv("bottomRight", 2, PointF.class);

    /* renamed from: K */
    public static final C7435iv f52820K = new C7435iv("topLeft", 3, PointF.class);

    /* renamed from: L */
    public static final C7435iv f52821L = new C7435iv(C5126m4.i.f35940O, 4, PointF.class);

    /* renamed from: O */
    public static void m32553O(C12275ne2 c12275ne2) {
        View view = c12275ne2.f53355b;
        HashMap hashMap = c12275ne2.f53354a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        hashMap.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        hashMap.put("android:changeBounds:parent", c12275ne2.f53355b.getParent());
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: d */
    public final void mo4551d(C12275ne2 c12275ne2) {
        m32553O(c12275ne2);
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: g */
    public final void mo3427g(C12275ne2 c12275ne2) {
        m32553O(c12275ne2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.AbstractC10481ce2
    /* renamed from: k */
    public final Animator mo4552k(ViewGroup viewGroup, C12275ne2 c12275ne2, C12275ne2 c12275ne22) {
        int i;
        C7705mv c7705mv;
        ObjectAnimator ofObject;
        if (c12275ne2 != null) {
            HashMap hashMap = c12275ne2.f53354a;
            if (c12275ne22 != null) {
                HashMap hashMap2 = c12275ne22.f53354a;
                ViewGroup viewGroup2 = (ViewGroup) hashMap.get("android:changeBounds:parent");
                ViewGroup viewGroup3 = (ViewGroup) hashMap2.get("android:changeBounds:parent");
                if (viewGroup2 != null && viewGroup3 != null) {
                    View view = c12275ne22.f53355b;
                    Rect rect = (Rect) hashMap.get("android:changeBounds:bounds");
                    Rect rect2 = (Rect) hashMap2.get("android:changeBounds:bounds");
                    int i2 = rect.left;
                    int i3 = rect2.left;
                    int i4 = rect.top;
                    int i5 = rect2.top;
                    int i6 = rect.right;
                    int i7 = rect2.right;
                    int i8 = rect.bottom;
                    int i9 = rect2.bottom;
                    int i10 = i6 - i2;
                    int i11 = i8 - i4;
                    int i12 = i7 - i3;
                    int i13 = i9 - i5;
                    Rect rect3 = (Rect) hashMap.get("android:changeBounds:clip");
                    Rect rect4 = (Rect) hashMap2.get("android:changeBounds:clip");
                    if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
                        i = 0;
                    } else {
                        i = (i2 == i3 && i4 == i5) ? 0 : 1;
                        if (i6 != i7 || i8 != i9) {
                            i++;
                        }
                    }
                    if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
                        i++;
                    }
                    int i14 = i;
                    if (i14 > 0) {
                        AbstractC11167gp2.m29844a(view, i2, i4, i6, i8);
                        if (i14 != 2) {
                            c7705mv = this;
                            if (i2 == i3 && i4 == i5) {
                                c7705mv.f22691y.getClass();
                                ofObject = ObjectAnimator.ofObject(view, f52819J, (TypeConverter) null, C13916xh1.m35824e(i6, i8, i7, i9));
                            } else {
                                c7705mv.f22691y.getClass();
                                ofObject = ObjectAnimator.ofObject(view, f52820K, (TypeConverter) null, C13916xh1.m35824e(i2, i4, i3, i5));
                            }
                        } else if (i10 == i12 && i11 == i13) {
                            c7705mv = this;
                            c7705mv.f22691y.getClass();
                            ofObject = ObjectAnimator.ofObject(view, f52821L, (TypeConverter) null, C13916xh1.m35824e(i2, i4, i3, i5));
                        } else {
                            c7705mv = this;
                            C7642lv c7642lv = new C7642lv(view);
                            c7705mv.f22691y.getClass();
                            ObjectAnimator ofObject2 = ObjectAnimator.ofObject(c7642lv, f52817H, (TypeConverter) null, C13916xh1.m35824e(i2, i4, i3, i5));
                            c7705mv.f22691y.getClass();
                            ObjectAnimator ofObject3 = ObjectAnimator.ofObject(c7642lv, f52818I, (TypeConverter) null, C13916xh1.m35824e(i6, i8, i7, i9));
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(ofObject2, ofObject3);
                            animatorSet.addListener(new C7500jv(c7642lv));
                            ofObject = animatorSet;
                        }
                        if (view.getParent() instanceof ViewGroup) {
                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                            Uv2.m7517m0(viewGroup4, true);
                            c7705mv.m11114p().m11103a(new C7566kv(viewGroup4));
                        }
                        return ofObject;
                    }
                }
            }
        }
        return null;
    }

    @Override // p000.AbstractC10481ce2
    /* renamed from: r */
    public final String[] mo4553r() {
        return f52816G;
    }
}
