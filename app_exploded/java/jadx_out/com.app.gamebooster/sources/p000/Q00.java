package p000;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q00 extends LinearLayout {

    /* renamed from: a */
    public final TextInputLayout f12122a;

    /* renamed from: b */
    public final FrameLayout f12123b;

    /* renamed from: c */
    public final CheckableImageButton f12124c;

    /* renamed from: d */
    public ColorStateList f12125d;

    /* renamed from: e */
    public PorterDuff.Mode f12126e;

    /* renamed from: f */
    public View.OnLongClickListener f12127f;

    /* renamed from: g */
    public final CheckableImageButton f12128g;

    /* renamed from: h */
    public final C1774aj f12129h;

    /* renamed from: i */
    public int f12130i;

    /* renamed from: j */
    public final LinkedHashSet f12131j;

    /* renamed from: k */
    public ColorStateList f12132k;

    /* renamed from: l */
    public PorterDuff.Mode f12133l;

    /* renamed from: m */
    public int f12134m;

    /* renamed from: n */
    public ImageView.ScaleType f12135n;

    /* renamed from: o */
    public View.OnLongClickListener f12136o;

    /* renamed from: p */
    public CharSequence f12137p;

    /* renamed from: q */
    public final C1634Yf f12138q;

    /* renamed from: r */
    public boolean f12139r;

    /* renamed from: s */
    public EditText f12140s;

    /* renamed from: t */
    public final AccessibilityManager f12141t;

    /* renamed from: u */
    public AccessibilityManager.TouchExplorationStateChangeListener f12142u;

    /* renamed from: v */
    public final O00 f12143v;

    public Q00(TextInputLayout textInputLayout, C12555pI1 c12555pI1) {
        super(textInputLayout.getContext());
        this.f12130i = 0;
        this.f12131j = new LinkedHashSet();
        this.f12143v = new O00(this);
        P00 p00 = new P00(this);
        this.f12141t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f12122a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f12123b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater from = LayoutInflater.from(getContext());
        CheckableImageButton m5798a = m5798a(this, from, 2131362605);
        this.f12124c = m5798a;
        CheckableImageButton m5798a2 = m5798a(frameLayout, from, 2131362604);
        this.f12128g = m5798a2;
        this.f12129h = new C1774aj(this, c12555pI1);
        C1634Yf c1634Yf = new C1634Yf(getContext(), null);
        this.f12138q = c1634Yf;
        TypedArray typedArray = (TypedArray) c12555pI1.f54707c;
        if (typedArray.hasValue(38)) {
            this.f12125d = AbstractC1609YI.m8528j(getContext(), c12555pI1, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f12126e = AbstractC11330hp2.m30130c(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            m5807j(c12555pI1.m33197h(37));
        }
        m5798a.setContentDescription(getResources().getText(2131951813));
        m5798a.setImportantForAccessibility(2);
        m5798a.setClickable(false);
        m5798a.setPressable(false);
        m5798a.setCheckable(false);
        m5798a.setFocusable(false);
        if (!typedArray.hasValue(54)) {
            if (typedArray.hasValue(32)) {
                this.f12132k = AbstractC1609YI.m8528j(getContext(), c12555pI1, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f12133l = AbstractC11330hp2.m30130c(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            m5805h(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27)) {
                m5804g(typedArray.getText(27));
            }
            m5798a2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(54)) {
            if (typedArray.hasValue(55)) {
                this.f12132k = AbstractC1609YI.m8528j(getContext(), c12555pI1, 55);
            }
            if (typedArray.hasValue(56)) {
                this.f12133l = AbstractC11330hp2.m30130c(typedArray.getInt(56, -1), null);
            }
            m5805h(typedArray.getBoolean(54, false) ? 1 : 0);
            m5804g(typedArray.getText(52));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(2131166194));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f12134m) {
            this.f12134m = dimensionPixelSize;
            m5798a2.setMinimumWidth(dimensionPixelSize);
            m5798a2.setMinimumHeight(dimensionPixelSize);
            m5798a.setMinimumWidth(dimensionPixelSize);
            m5798a.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType m36038o = AbstractC14007yB2.m36038o(typedArray.getInt(31, -1));
            this.f12135n = m36038o;
            m5798a2.setScaleType(m36038o);
            m5798a.setScaleType(m36038o);
        }
        c1634Yf.setVisibility(8);
        c1634Yf.setId(2131362612);
        c1634Yf.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        c1634Yf.setAccessibilityLiveRegion(1);
        c1634Yf.setTextAppearance(typedArray.getResourceId(73, 0));
        if (typedArray.hasValue(74)) {
            c1634Yf.setTextColor(c12555pI1.m33196f(74));
        }
        CharSequence text = typedArray.getText(72);
        this.f12137p = TextUtils.isEmpty(text) ? null : text;
        c1634Yf.setText(text);
        m5812o();
        frameLayout.addView(m5798a2);
        addView(c1634Yf);
        addView(frameLayout);
        addView(m5798a);
        final int i = 0;
        m5798a.setOnFocusableChangedListener(new InterfaceC7643lw(this) { // from class: N00

            /* renamed from: b */
            public final /* synthetic */ Q00 f9823b;

            {
                this.f9823b = this;
            }

            @Override // p000.InterfaceC7643lw
            /* renamed from: e */
            public final void mo4877e() {
                switch (i) {
                    case 0:
                        CheckableImageButton checkableImageButton = this.f9823b.f12124c;
                        AbstractC14007yB2.m36024b0(checkableImageButton, checkableImageButton.getContentDescription());
                        break;
                    default:
                        CheckableImageButton checkableImageButton2 = this.f9823b.f12128g;
                        AbstractC14007yB2.m36024b0(checkableImageButton2, checkableImageButton2.getContentDescription());
                        break;
                }
            }
        });
        final int i2 = 1;
        m5798a2.setOnFocusableChangedListener(new InterfaceC7643lw(this) { // from class: N00

            /* renamed from: b */
            public final /* synthetic */ Q00 f9823b;

            {
                this.f9823b = this;
            }

            @Override // p000.InterfaceC7643lw
            /* renamed from: e */
            public final void mo4877e() {
                switch (i2) {
                    case 0:
                        CheckableImageButton checkableImageButton = this.f9823b.f12124c;
                        AbstractC14007yB2.m36024b0(checkableImageButton, checkableImageButton.getContentDescription());
                        break;
                    default:
                        CheckableImageButton checkableImageButton2 = this.f9823b.f12128g;
                        AbstractC14007yB2.m36024b0(checkableImageButton2, checkableImageButton2.getContentDescription());
                        break;
                }
            }
        });
        textInputLayout.f27210f0.add(p00);
        if (textInputLayout.f27207e != null) {
            p00.m5484a(textInputLayout);
        }
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC0273E9(this, 2));
    }

    /* renamed from: a */
    public final CheckableImageButton m5798a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(2131558741, viewGroup, false);
        checkableImageButton.setId(i);
        if (AbstractC1609YI.m8539u(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    /* renamed from: b */
    public final R00 m5799b() {
        R00 c7525kI;
        int i = this.f12130i;
        C1774aj c1774aj = this.f12129h;
        SparseArray sparseArray = (SparseArray) c1774aj.f20285d;
        R00 r00 = (R00) sparseArray.get(i);
        if (r00 != null) {
            return r00;
        }
        Q00 q00 = (Q00) c1774aj.f20286e;
        if (i == -1) {
            c7525kI = new C7525kI(q00, 0);
        } else if (i == 0) {
            c7525kI = new C7525kI(q00, 1);
        } else if (i == 1) {
            c7525kI = new C11320hm1(q00, c1774aj.f20284c);
        } else if (i == 2) {
            c7525kI = new C0589Ix(q00);
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(i, "Invalid end icon mode: "));
            }
            c7525kI = new C1102QX(q00);
        }
        sparseArray.append(i, c7525kI);
        return c7525kI;
    }

    /* renamed from: c */
    public final int m5800c() {
        int marginStart;
        if (m5801d() || m5802e()) {
            CheckableImageButton checkableImageButton = this.f12128g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        return this.f12138q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    /* renamed from: d */
    public final boolean m5801d() {
        return this.f12123b.getVisibility() == 0 && this.f12128g.getVisibility() == 0;
    }

    /* renamed from: e */
    public final boolean m5802e() {
        return this.f12124c.getVisibility() == 0;
    }

    /* renamed from: f */
    public final void m5803f(boolean z) {
        boolean z2;
        boolean isActivated;
        boolean z3;
        R00 m5799b = m5799b();
        boolean mo6155k = m5799b.mo6155k();
        CheckableImageButton checkableImageButton = this.f12128g;
        boolean z4 = true;
        if (!mo6155k || (z3 = checkableImageButton.f27124d) == m5799b.mo6052l()) {
            z2 = false;
        } else {
            checkableImageButton.setChecked(!z3);
            z2 = true;
        }
        if (!(m5799b instanceof C1102QX) || (isActivated = checkableImageButton.isActivated()) == m5799b.mo6051j()) {
            z4 = z2;
        } else {
            checkableImageButton.setActivated(!isActivated);
        }
        if (z || z4) {
            AbstractC14007yB2.m36019W(this.f12122a, checkableImageButton, this.f12132k);
        }
    }

    /* renamed from: g */
    public final void m5804g(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.f12128g;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
            AbstractC14007yB2.m36024b0(checkableImageButton, charSequence);
        }
    }

    /* renamed from: h */
    public final void m5805h(int i) {
        if (this.f12130i == i) {
            return;
        }
        R00 m5799b = m5799b();
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = this.f12142u;
        AccessibilityManager accessibilityManager = this.f12141t;
        if (touchExplorationStateChangeListener != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        }
        this.f12142u = null;
        m5799b.mo3710s();
        this.f12130i = i;
        Iterator it = this.f12131j.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
        m5806i(i != 0);
        R00 m5799b2 = m5799b();
        int i2 = this.f12129h.f20283b;
        if (i2 == 0) {
            i2 = m5799b2.mo3703d();
        }
        Drawable m33386y = i2 != 0 ? AbstractC12602pe0.m33386y(i2, getContext()) : null;
        CheckableImageButton checkableImageButton = this.f12128g;
        checkableImageButton.setImageDrawable(m33386y);
        TextInputLayout textInputLayout = this.f12122a;
        if (m33386y != null) {
            AbstractC14007yB2.m36034k(textInputLayout, checkableImageButton, this.f12132k, this.f12133l);
            AbstractC14007yB2.m36019W(textInputLayout, checkableImageButton, this.f12132k);
        }
        checkableImageButton.setCheckable(m5799b2.mo6155k());
        if (!m5799b2.mo6050i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        m5799b2.mo3709r();
        AccessibilityManager.TouchExplorationStateChangeListener mo6049h = m5799b2.mo6049h();
        this.f12142u = mo6049h;
        if (mo6049h != null && accessibilityManager != null && isAttachedToWindow()) {
            accessibilityManager.addTouchExplorationStateChangeListener(this.f12142u);
        }
        View.OnClickListener mo3705f = m5799b2.mo3705f();
        View.OnLongClickListener onLongClickListener = this.f12136o;
        checkableImageButton.setOnClickListener(mo3705f);
        AbstractC14007yB2.m36022Z(checkableImageButton, onLongClickListener);
        int mo3702c = m5799b2.mo3702c();
        m5804g(mo3702c != 0 ? getResources().getText(mo3702c) : null);
        EditText editText = this.f12140s;
        if (editText != null) {
            m5799b2.mo3707m(editText);
            m5808k(m5799b2);
        }
        AbstractC14007yB2.m36034k(textInputLayout, checkableImageButton, this.f12132k, this.f12133l);
        m5803f(true);
    }

    /* renamed from: i */
    public final void m5806i(boolean z) {
        if (m5801d() != z) {
            this.f12128g.setVisibility(z ? 0 : 8);
            m5809l();
            m5811n();
            this.f12122a.m16471s();
        }
    }

    /* renamed from: j */
    public final void m5807j(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f12124c;
        checkableImageButton.setImageDrawable(drawable);
        m5810m();
        AbstractC14007yB2.m36034k(this.f12122a, checkableImageButton, this.f12125d, this.f12126e);
    }

    /* renamed from: k */
    public final void m5808k(R00 r00) {
        if (this.f12140s == null) {
            return;
        }
        if (r00.mo3704e() != null) {
            this.f12140s.setOnFocusChangeListener(r00.mo3704e());
        }
        if (r00.mo3706g() != null) {
            this.f12128g.setOnFocusChangeListener(r00.mo3706g());
        }
    }

    /* renamed from: l */
    public final void m5809l() {
        this.f12123b.setVisibility((this.f12128g.getVisibility() != 0 || m5802e()) ? 8 : 0);
        setVisibility((m5801d() || m5802e() || !((this.f12137p == null || this.f12139r) ? 8 : false)) ? 0 : 8);
    }

    /* renamed from: m */
    public final void m5810m() {
        CheckableImageButton checkableImageButton = this.f12124c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f12122a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f27219k.f12019q && textInputLayout.m16467o()) ? 0 : 8);
        m5809l();
        m5811n();
        if (this.f12130i != 0) {
            return;
        }
        textInputLayout.m16471s();
    }

    /* renamed from: n */
    public final void m5811n() {
        TextInputLayout textInputLayout = this.f12122a;
        if (textInputLayout.f27207e == null) {
            return;
        }
        this.f12138q.setPaddingRelative(getContext().getResources().getDimensionPixelSize(2131166064), textInputLayout.f27207e.getPaddingTop(), (m5801d() || m5802e()) ? 0 : textInputLayout.f27207e.getPaddingEnd(), textInputLayout.f27207e.getPaddingBottom());
    }

    /* renamed from: o */
    public final void m5812o() {
        C1634Yf c1634Yf = this.f12138q;
        int visibility = c1634Yf.getVisibility();
        int i = (this.f12137p == null || this.f12139r) ? 8 : 0;
        if (visibility != i) {
            m5799b().mo3708p(i == 0);
        }
        m5809l();
        c1634Yf.setVisibility(i);
        this.f12122a.m16471s();
    }
}
