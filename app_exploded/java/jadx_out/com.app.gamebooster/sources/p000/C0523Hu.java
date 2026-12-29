package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: Hu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C0523Hu extends FrameLayout {

    /* renamed from: f */
    public static final int[] f6060f = {R.attr.colorBackground};

    /* renamed from: g */
    public static final C14046yV0 f6061g = new C14046yV0(15);

    /* renamed from: a */
    public boolean f6062a;

    /* renamed from: b */
    public boolean f6063b;

    /* renamed from: c */
    public final Rect f6064c;

    /* renamed from: d */
    public final Rect f6065d;

    /* renamed from: e */
    public final C10251bA2 f6066e;

    public C0523Hu(Context context) {
        super(context, null, 2130968783);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f6064c = rect;
        this.f6065d = new Rect();
        C10251bA2 c10251bA2 = new C10251bA2();
        c10251bA2.f21692b = this;
        this.f6066e = c10251bA2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC9723Tv1.f15083a, 2130968783, 2132017467);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f6060f);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(2131099734) : getResources().getColor(2131099733));
        }
        float dimension = obtainStyledAttributes.getDimension(3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float dimension2 = obtainStyledAttributes.getDimension(4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float dimension3 = obtainStyledAttributes.getDimension(5, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f6062a = obtainStyledAttributes.getBoolean(7, false);
        this.f6063b = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        NJ1 nj1 = new NJ1(valueOf, dimension);
        c10251bA2.f21691a = nj1;
        setBackgroundDrawable(nj1);
        setClipToOutline(true);
        setElevation(dimension2);
        f6061g.m36109o(c10251bA2, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((NJ1) ((Drawable) this.f6066e.f21691a)).f10057h;
    }

    public float getCardElevation() {
        return ((C0523Hu) this.f6066e.f21692b).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f6064c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f6064c.left;
    }

    public int getContentPaddingRight() {
        return this.f6064c.right;
    }

    public int getContentPaddingTop() {
        return this.f6064c.top;
    }

    public float getMaxCardElevation() {
        return ((NJ1) ((Drawable) this.f6066e.f21691a)).f10054e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f6063b;
    }

    public float getRadius() {
        return ((NJ1) ((Drawable) this.f6066e.f21691a)).f10050a;
    }

    public boolean getUseCompatPadding() {
        return this.f6062a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setCardBackgroundColor(int i) {
        ColorStateList valueOf = ColorStateList.valueOf(i);
        NJ1 nj1 = (NJ1) ((Drawable) this.f6066e.f21691a);
        if (valueOf == null) {
            nj1.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        nj1.f10057h = valueOf;
        nj1.f10051b.setColor(valueOf.getColorForState(nj1.getState(), nj1.f10057h.getDefaultColor()));
        nj1.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((C0523Hu) this.f6066e.f21692b).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        f6061g.m36109o(this.f6066e, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f6063b) {
            this.f6063b = z;
            C10251bA2 c10251bA2 = this.f6066e;
            f6061g.m36109o(c10251bA2, ((NJ1) ((Drawable) c10251bA2.f21691a)).f10054e);
        }
    }

    public void setRadius(float f) {
        NJ1 nj1 = (NJ1) ((Drawable) this.f6066e.f21691a);
        if (f == nj1.f10050a) {
            return;
        }
        nj1.f10050a = f;
        nj1.m4930b(null);
        nj1.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f6062a != z) {
            this.f6062a = z;
            C10251bA2 c10251bA2 = this.f6066e;
            f6061g.m36109o(c10251bA2, ((NJ1) ((Drawable) c10251bA2.f21691a)).f10054e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        NJ1 nj1 = (NJ1) ((Drawable) this.f6066e.f21691a);
        if (colorStateList == null) {
            nj1.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        nj1.f10057h = colorStateList;
        nj1.f10051b.setColor(colorStateList.getColorForState(nj1.getState(), nj1.f10057h.getDefaultColor()));
        nj1.invalidateSelf();
    }
}
