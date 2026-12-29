package p000;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* renamed from: Jp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0656Jp extends AbstractC11220h71 {

    /* renamed from: b0 */
    public final int f7432b0;

    /* renamed from: c0 */
    public final int f7433c0;

    /* renamed from: d0 */
    public final int f7434d0;

    /* renamed from: e0 */
    public final int f7435e0;

    /* renamed from: f0 */
    public boolean f7436f0;

    /* renamed from: g0 */
    public final ArrayList f7437g0;

    public C0656Jp(Context context) {
        super(context);
        this.f7437g0 = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f7432b0 = resources.getDimensionPixelSize(2131165299);
        this.f7433c0 = resources.getDimensionPixelSize(2131165300);
        this.f7434d0 = resources.getDimensionPixelSize(2131165293);
        this.f7435e0 = resources.getDimensionPixelSize(2131165294);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                if (getLayoutDirection() == 1) {
                    int i9 = i5 - i7;
                    childAt.layout(i9 - childAt.getMeasuredWidth(), 0, i9, i6);
                } else {
                    childAt.layout(i7, 0, childAt.getMeasuredWidth() + i7, i6);
                }
                i7 += childAt.getMeasuredWidth();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d8  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0656Jp.onMeasure(int, int):void");
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.f7436f0 = z;
    }
}
