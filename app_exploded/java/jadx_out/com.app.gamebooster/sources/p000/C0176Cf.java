package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Cf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0176Cf extends C9076Hw0 {

    /* renamed from: e */
    public final C0109Bf f2112e;

    /* renamed from: f */
    public Drawable f2113f;

    /* renamed from: g */
    public ColorStateList f2114g;

    /* renamed from: h */
    public PorterDuff.Mode f2115h;

    /* renamed from: i */
    public boolean f2116i;

    /* renamed from: j */
    public boolean f2117j;

    public C0176Cf(C0109Bf c0109Bf) {
        super(c0109Bf, 1);
        this.f2114g = null;
        this.f2115h = null;
        this.f2116i = false;
        this.f2117j = false;
        this.f2112e = c0109Bf;
    }

    @Override // p000.C9076Hw0
    /* renamed from: H */
    public final void mo1272H(AttributeSet attributeSet, int i) {
        super.mo1272H(attributeSet, 2130969802);
        C0109Bf c0109Bf = this.f2112e;
        Context context = c0109Bf.getContext();
        int[] iArr = AbstractC10535cw1.f42925g;
        C12555pI1 m33194n = C12555pI1.m33194n(2130969802, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        AbstractC13935xn2.m35856p(c0109Bf, c0109Bf.getContext(), iArr, attributeSet, (TypedArray) m33194n.f54707c, 2130969802, 0);
        Drawable m33198i = m33194n.m33198i(0);
        if (m33198i != null) {
            c0109Bf.setThumb(m33198i);
        }
        Drawable m33197h = m33194n.m33197h(1);
        Drawable drawable = this.f2113f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f2113f = m33197h;
        if (m33197h != null) {
            m33197h.setCallback(c0109Bf);
            m33197h.setLayoutDirection(c0109Bf.getLayoutDirection());
            if (m33197h.isStateful()) {
                m33197h.setState(c0109Bf.getDrawableState());
            }
            m1273T();
        }
        c0109Bf.invalidate();
        if (typedArray.hasValue(3)) {
            this.f2115h = AbstractC1493WW.m7954c(typedArray.getInt(3, -1), this.f2115h);
            this.f2117j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f2114g = m33194n.m33196f(2);
            this.f2116i = true;
        }
        m33194n.m33204p();
        m1273T();
    }

    /* renamed from: T */
    public final void m1273T() {
        Drawable drawable = this.f2113f;
        if (drawable != null) {
            if (this.f2116i || this.f2117j) {
                Drawable mutate = drawable.mutate();
                this.f2113f = mutate;
                if (this.f2116i) {
                    mutate.setTintList(this.f2114g);
                }
                if (this.f2117j) {
                    this.f2113f.setTintMode(this.f2115h);
                }
                if (this.f2113f.isStateful()) {
                    this.f2113f.setState(this.f2112e.getDrawableState());
                }
            }
        }
    }

    /* renamed from: U */
    public final void m1274U(Canvas canvas) {
        if (this.f2113f != null) {
            int max = this.f2112e.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2113f.getIntrinsicWidth();
                int intrinsicHeight = this.f2113f.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2113f.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f2113f.draw(canvas);
                    canvas.translate(width, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
