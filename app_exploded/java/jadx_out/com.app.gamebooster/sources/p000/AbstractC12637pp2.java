package p000;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: pp2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC12637pp2 extends AbstractC1474WD {

    /* renamed from: h */
    public boolean f55118h;

    /* renamed from: i */
    public boolean f55119i;

    @Override // p000.AbstractC1474WD
    /* renamed from: e */
    public final void mo7874e(ConstraintLayout constraintLayout) {
        m7873d(constraintLayout);
    }

    @Override // p000.AbstractC1474WD
    /* renamed from: g */
    public void mo7876g(AttributeSet attributeSet) {
        super.mo7876g(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC9777Uv1.f15860b);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = obtainStyledAttributes.getIndex(i);
                if (index == 6) {
                    this.f55118h = true;
                } else if (index == 22) {
                    this.f55119i = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: j */
    public abstract void mo9549j(C14161z90 c14161z90, int i, int i2);

    @Override // p000.AbstractC1474WD, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f55118h || this.f55119i) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i = 0; i < this.f16795b; i++) {
                    View view = (View) constraintLayout.f20784a.get(this.f16794a[i]);
                    if (view != null) {
                        if (this.f55118h) {
                            view.setVisibility(visibility);
                        }
                        if (this.f55119i && elevation > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            view.setTranslationZ(view.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m7873d((ConstraintLayout) parent);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m7873d((ConstraintLayout) parent);
    }
}
