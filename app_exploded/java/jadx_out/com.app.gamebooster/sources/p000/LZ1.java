package p000;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class LZ1 extends LinearLayout {

    /* renamed from: a */
    public final TextInputLayout f8750a;

    /* renamed from: b */
    public final C1634Yf f8751b;

    /* renamed from: c */
    public CharSequence f8752c;

    /* renamed from: d */
    public final CheckableImageButton f8753d;

    /* renamed from: e */
    public ColorStateList f8754e;

    /* renamed from: f */
    public PorterDuff.Mode f8755f;

    /* renamed from: g */
    public int f8756g;

    /* renamed from: h */
    public ImageView.ScaleType f8757h;

    /* renamed from: i */
    public View.OnLongClickListener f8758i;

    /* renamed from: j */
    public boolean f8759j;

    public LZ1(TextInputLayout textInputLayout, C12555pI1 c12555pI1) {
        super(textInputLayout.getContext());
        this.f8750a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(2131558742, (ViewGroup) this, false);
        this.f8753d = checkableImageButton;
        C1634Yf c1634Yf = new C1634Yf(getContext(), null);
        this.f8751b = c1634Yf;
        if (AbstractC1609YI.m8539u(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f8758i;
        checkableImageButton.setOnClickListener(null);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
        this.f8758i = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC14007yB2.m36022Z(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) c12555pI1.f54707c;
        if (typedArray.hasValue(70)) {
            this.f8754e = AbstractC1609YI.m8528j(getContext(), c12555pI1, 70);
        }
        if (typedArray.hasValue(71)) {
            this.f8755f = AbstractC11330hp2.m30130c(typedArray.getInt(71, -1), null);
        }
        if (typedArray.hasValue(67)) {
            m4444c(c12555pI1.m33197h(67));
            if (typedArray.hasValue(66)) {
                m4443b(typedArray.getText(66));
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(65, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(68, getResources().getDimensionPixelSize(2131166194));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f8756g) {
            this.f8756g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(69)) {
            ImageView.ScaleType m36038o = AbstractC14007yB2.m36038o(typedArray.getInt(69, -1));
            this.f8757h = m36038o;
            checkableImageButton.setScaleType(m36038o);
        }
        c1634Yf.setVisibility(8);
        c1634Yf.setId(2131362611);
        c1634Yf.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        c1634Yf.setAccessibilityLiveRegion(1);
        c1634Yf.setTextAppearance(typedArray.getResourceId(61, 0));
        if (typedArray.hasValue(62)) {
            c1634Yf.setTextColor(c12555pI1.m33196f(62));
        }
        CharSequence text = typedArray.getText(60);
        this.f8752c = TextUtils.isEmpty(text) ? null : text;
        c1634Yf.setText(text);
        m4447f();
        addView(checkableImageButton);
        addView(c1634Yf);
        checkableImageButton.setOnFocusableChangedListener(new WX0(this, 19));
    }

    /* renamed from: a */
    public final int m4442a() {
        int i;
        CheckableImageButton checkableImageButton = this.f8753d;
        if (checkableImageButton.getVisibility() == 0) {
            i = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            i = 0;
        }
        return this.f8751b.getPaddingStart() + getPaddingStart() + i;
    }

    /* renamed from: b */
    public final void m4443b(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f8753d;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
            AbstractC14007yB2.m36024b0(checkableImageButton, charSequence);
        }
    }

    /* renamed from: c */
    public final void m4444c(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f8753d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f8754e;
            PorterDuff.Mode mode = this.f8755f;
            TextInputLayout textInputLayout = this.f8750a;
            AbstractC14007yB2.m36034k(textInputLayout, checkableImageButton, colorStateList, mode);
            m4445d(true);
            AbstractC14007yB2.m36019W(textInputLayout, checkableImageButton, this.f8754e);
            return;
        }
        m4445d(false);
        View.OnLongClickListener onLongClickListener = this.f8758i;
        checkableImageButton.setOnClickListener(null);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
        this.f8758i = null;
        checkableImageButton.setOnLongClickListener(null);
        AbstractC14007yB2.m36022Z(checkableImageButton, null);
        m4443b(null);
    }

    /* renamed from: d */
    public final void m4445d(boolean z) {
        CheckableImageButton checkableImageButton = this.f8753d;
        if ((checkableImageButton.getVisibility() == 0) != z) {
            checkableImageButton.setVisibility(z ? 0 : 8);
            m4446e();
            m4447f();
        }
    }

    /* renamed from: e */
    public final void m4446e() {
        EditText editText = this.f8750a.f27207e;
        if (editText == null) {
            return;
        }
        this.f8751b.setPaddingRelative(this.f8753d.getVisibility() == 0 ? 0 : editText.getPaddingStart(), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(2131166064), editText.getCompoundPaddingBottom());
    }

    /* renamed from: f */
    public final void m4447f() {
        int i = (this.f8752c == null || this.f8759j) ? 8 : 0;
        setVisibility((this.f8753d.getVisibility() == 0 || i == 0) ? 0 : 8);
        this.f8751b.setVisibility(i);
        this.f8750a.m16471s();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        m4446e();
    }
}
