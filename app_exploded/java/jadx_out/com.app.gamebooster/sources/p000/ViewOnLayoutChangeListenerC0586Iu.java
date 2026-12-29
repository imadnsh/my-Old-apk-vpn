package p000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.app.gamebooster.features.overlay.OverlayService;
import com.google.android.material.carousel.CarouselLayoutManager;
import io.sentry.android.replay.C7045E;
import java.lang.ref.WeakReference;

/* renamed from: Iu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class ViewOnLayoutChangeListenerC0586Iu implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ int f6676a;

    /* renamed from: b */
    public final /* synthetic */ Object f6677b;

    public /* synthetic */ ViewOnLayoutChangeListenerC0586Iu(Object obj, int i) {
        this.f6676a = i;
        this.f6677b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C0986Ol c0986Ol;
        int height;
        int height2;
        int i9 = this.f6676a;
        int i10 = 2;
        int i11 = 1;
        Object obj = this.f6677b;
        switch (i9) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    view.post(new RunnableC7512k5(carouselLayoutManager, 14));
                    break;
                }
                break;
            case 1:
                ((C13734wb0) obj).m35481c();
                break;
            case 2:
                C0581Ip c0581Ip = (C0581Ip) obj;
                View view2 = c0581Ip.f43154r;
                ImageView imageView = c0581Ip.f43156t;
                if (imageView.getVisibility() == 0 && (c0986Ol = c0581Ip.f43129a0) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    c0986Ol.setBounds(rect);
                    c0986Ol.m5374k(imageView, null);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c0581Ip.f43153q.getLayoutParams();
                int i12 = (i3 - i) + layoutParams.rightMargin + layoutParams.leftMargin;
                int i13 = (i4 - i2) + layoutParams.topMargin + layoutParams.bottomMargin;
                if (c0581Ip.f43131b0 == 1 && c0581Ip.f43123S == -2) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    if (c0581Ip.f43123S == -2 && view2.getMeasuredWidth() != i12) {
                        layoutParams2.width = Math.max(i12, Math.min(c0581Ip.f43121Q, c0581Ip.getMeasuredWidth() - (c0581Ip.f43126V * 2)));
                        r1 = 1;
                    }
                    if (view2.getMeasuredHeight() < i13) {
                        layoutParams2.height = i13;
                    } else {
                        i11 = r1;
                    }
                    if (i11 != 0) {
                        view2.setLayoutParams(layoutParams2);
                        break;
                    }
                }
                break;
            case 3:
                int i14 = OverlayService.f26618t;
                ((OverlayService) obj).m16026a();
                break;
            case 4:
                C12307np1 c12307np1 = (C12307np1) obj;
                int i15 = c12307np1.f53510l;
                PopupWindow popupWindow = c12307np1.f53508k;
                int i16 = i4 - i2;
                int i17 = i8 - i6;
                if ((i3 - i != i7 - i5 || i16 != i17) && popupWindow.isShowing()) {
                    c12307np1.m32832q();
                    popupWindow.update(view, (c12307np1.getWidth() - popupWindow.getWidth()) - i15, (-popupWindow.getHeight()) - i15, -1, -1);
                    break;
                }
                break;
            case 5:
                C13125sp1 c13125sp1 = (C13125sp1) obj;
                C12307np1 c12307np12 = c13125sp1.f57238a;
                int width = (c12307np12.getWidth() - c12307np12.getPaddingLeft()) - c12307np12.getPaddingRight();
                int height3 = (c12307np12.getHeight() - c12307np12.getPaddingBottom()) - c12307np12.getPaddingTop();
                ViewGroup viewGroup = c13125sp1.f57240c;
                int m34427c = C13125sp1.m34427c(viewGroup) - (viewGroup != null ? viewGroup.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
                if (viewGroup == null) {
                    height = 0;
                } else {
                    height = viewGroup.getHeight();
                    ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                    if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                        height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    }
                }
                int paddingBottom = height - (viewGroup != null ? viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() : 0);
                int max = Math.max(m34427c, C13125sp1.m34427c(c13125sp1.f57248k) + C13125sp1.m34427c(c13125sp1.f57246i));
                ViewGroup viewGroup2 = c13125sp1.f57241d;
                if (viewGroup2 == null) {
                    height2 = 0;
                } else {
                    height2 = viewGroup2.getHeight();
                    ViewGroup.LayoutParams layoutParams4 = viewGroup2.getLayoutParams();
                    if (layoutParams4 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                        height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                }
                boolean z = width <= max || height3 <= (height2 * 2) + paddingBottom;
                if (c13125sp1.f57235A != z) {
                    c13125sp1.f57235A = z;
                    view.post(new RunnableC12473op1(c13125sp1, i11));
                }
                r1 = i3 - i != i7 - i5 ? 1 : 0;
                if (!c13125sp1.f57235A && r1 != 0) {
                    view.post(new RunnableC12473op1(c13125sp1, i10));
                    break;
                }
                break;
            default:
                C7045E c7045e = (C7045E) obj;
                int i18 = i4 - i2;
                int i19 = i8 - i6;
                if (i3 - i != i7 - i5 || i18 != i19) {
                    WeakReference weakReference = (WeakReference) AbstractC8207tz.m34806b1(c7045e.f48316g);
                    if (AbstractC10379bz0.m10859k(view, weakReference != null ? (View) weakReference.get() : null)) {
                        AbstractC10379bz0.m10862n(view);
                        c7045e.m30900e(view);
                        break;
                    }
                }
                break;
        }
    }
}
