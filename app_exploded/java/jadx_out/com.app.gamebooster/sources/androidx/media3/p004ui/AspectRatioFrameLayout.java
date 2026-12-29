package androidx.media3.p004ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.common.util.UnstableApi;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC10047Zv1;
import p000.InterfaceC8118si;
import p000.RunnableC8414x4;

@UnstableApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* renamed from: d */
    public static final /* synthetic */ int f21263d = 0;

    /* renamed from: a */
    public final RunnableC8414x4 f21264a;

    /* renamed from: b */
    public float f21265b;

    /* renamed from: c */
    public int f21266c;

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21266c = 0;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC10047Zv1.f19700a, 0, 0);
            try {
                this.f21266c = obtainStyledAttributes.getInt(0, 0);
            } finally {
                obtainStyledAttributes.recycle();
            }
        }
        this.f21264a = new RunnableC8414x4(this);
    }

    public int getResizeMode() {
        return this.f21266c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        super.onMeasure(i, i2);
        if (this.f21265b <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f3 = measuredWidth;
        float f4 = measuredHeight;
        float f5 = (this.f21265b / (f3 / f4)) - 1.0f;
        float abs = Math.abs(f5);
        RunnableC8414x4 runnableC8414x4 = this.f21264a;
        if (abs <= 0.01f) {
            if (runnableC8414x4.f60117b) {
                return;
            }
            runnableC8414x4.f60117b = true;
            ((AspectRatioFrameLayout) runnableC8414x4.f60118c).post(runnableC8414x4);
            return;
        }
        int i3 = this.f21266c;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    f = this.f21265b;
                } else if (i3 == 4) {
                    if (f5 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        f = this.f21265b;
                    } else {
                        f2 = this.f21265b;
                    }
                }
                measuredWidth = (int) (f4 * f);
            } else {
                f2 = this.f21265b;
            }
            measuredHeight = (int) (f3 / f2);
        } else if (f5 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = this.f21265b;
            measuredHeight = (int) (f3 / f2);
        } else {
            f = this.f21265b;
            measuredWidth = (int) (f4 * f);
        }
        if (!runnableC8414x4.f60117b) {
            runnableC8414x4.f60117b = true;
            ((AspectRatioFrameLayout) runnableC8414x4.f60118c).post(runnableC8414x4);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f) {
        if (this.f21265b != f) {
            this.f21265b = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(InterfaceC8118si interfaceC8118si) {
    }

    public void setResizeMode(int i) {
        if (this.f21266c != i) {
            this.f21266c = i;
            requestLayout();
        }
    }
}
