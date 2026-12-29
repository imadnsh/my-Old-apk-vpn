package p000;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.Filterable;
import android.widget.ListAdapter;
import com.google.android.material.textfield.TextInputLayout;
import java.util.List;
import java.util.Locale;

/* renamed from: uW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13397uW0 extends C1242Se {

    /* renamed from: e */
    public final C12894rP0 f58496e;

    /* renamed from: f */
    public final AccessibilityManager f58497f;

    /* renamed from: g */
    public final Rect f58498g;

    /* renamed from: h */
    public final int f58499h;

    /* renamed from: i */
    public final float f58500i;

    /* renamed from: j */
    public ColorStateList f58501j;

    /* renamed from: k */
    public int f58502k;

    /* renamed from: l */
    public ColorStateList f58503l;

    public C13397uW0(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130968654, 0), attributeSet);
        this.f58498g = new Rect();
        Context context2 = getContext();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context2, attributeSet, AbstractC9615Rv1.f13492m, 2130968654, 2132018231, new int[0]);
        if (m29064g0.hasValue(0) && m29064g0.getInt(0, 0) == 0) {
            setKeyListener(null);
        }
        this.f58499h = m29064g0.getResourceId(3, 2131559109);
        this.f58500i = m29064g0.getDimensionPixelOffset(1, 2131166163);
        if (m29064g0.hasValue(2)) {
            this.f58501j = ColorStateList.valueOf(m29064g0.getColor(2, 0));
        }
        this.f58502k = m29064g0.getColor(4, 0);
        this.f58503l = AbstractC1609YI.m8529k(context2, m29064g0, 5);
        this.f58497f = (AccessibilityManager) context2.getSystemService("accessibility");
        C12894rP0 c12894rP0 = new C12894rP0(context2, null, 2130969452, 0);
        this.f58496e = c12894rP0;
        c12894rP0.f56144y = true;
        c12894rP0.f56145z.setFocusable(true);
        c12894rP0.f56134o = this;
        c12894rP0.f56145z.setInputMethodMode(2);
        c12894rP0.mo2758l(getAdapter());
        c12894rP0.f56135p = new C0571If(this, 1);
        if (m29064g0.hasValue(6)) {
            setSimpleItems(m29064g0.getResourceId(6, 0));
        }
        m29064g0.recycle();
    }

    /* renamed from: b */
    public final TextInputLayout m34919b() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* renamed from: c */
    public final boolean m34920c() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f58497f;
        if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        if (accessibilityManager == null || !accessibilityManager.isEnabled() || (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16)) == null) {
            return false;
        }
        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
            if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.AutoCompleteTextView
    public final void dismissDropDown() {
        if (m34920c()) {
            this.f58496e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f58501j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout m34919b = m34919b();
        return (m34919b == null || !m34919b.f27181F) ? super.getHint() : m34919b.getHint();
    }

    public float getPopupElevation() {
        return this.f58500i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f58502k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f58503l;
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout m34919b = m34919b();
        if (m34919b != null && m34919b.f27181F && super.getHint() == null) {
            String str = Build.MANUFACTURER;
            if ((str != null ? str.toLowerCase(Locale.ENGLISH) : "").equals("meizu")) {
                setHint("");
            }
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f58496e.dismiss();
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        boolean z = i == 66 || i == 23;
        boolean z2 = i == 62;
        if (getKeyListener() == null ? !(z || z2) : !(z && getMaxLines() == 1)) {
            return super.onKeyDown(i, keyEvent);
        }
        TextInputLayout m34919b = m34919b();
        if (m34919b != null) {
            m34919b.getEndIconView().performClick();
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            int measuredWidth = getMeasuredWidth();
            ListAdapter adapter = getAdapter();
            TextInputLayout m34919b = m34919b();
            int i3 = 0;
            if (adapter != null && m34919b != null) {
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
                int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
                C12894rP0 c12894rP0 = this.f58496e;
                int min = Math.min(adapter.getCount(), Math.max(0, !c12894rP0.f56145z.isShowing() ? -1 : c12894rP0.f56122c.getSelectedItemPosition()) + 15);
                View view = null;
                int i4 = 0;
                for (int max = Math.max(0, min - 15); max < min; max++) {
                    int itemViewType = adapter.getItemViewType(max);
                    if (itemViewType != i3) {
                        view = null;
                        i3 = itemViewType;
                    }
                    view = adapter.getView(max, view, m34919b);
                    if (view.getLayoutParams() == null) {
                        view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                    }
                    view.measure(makeMeasureSpec, makeMeasureSpec2);
                    i4 = Math.max(i4, view.getMeasuredWidth());
                }
                Drawable background = c12894rP0.f56145z.getBackground();
                if (background != null) {
                    Rect rect = this.f58498g;
                    background.getPadding(rect);
                    i4 += rect.left + rect.right;
                }
                i3 = m34919b.getEndIconView().getMeasuredWidth() + i4;
            }
            setMeasuredDimension(Math.min(Math.max(measuredWidth, i3), View.MeasureSpec.getSize(i)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z) {
        if (m34920c()) {
            return;
        }
        super.onWindowFocusChanged(z);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t) {
        super.setAdapter(t);
        this.f58496e.mo2758l(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C12894rP0 c12894rP0 = this.f58496e;
        if (c12894rP0 != null) {
            c12894rP0.m33817n(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f58501j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof RW0) {
            ((RW0) dropDownBackground).m6417q(this.f58501j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f58496e.f56136q = getOnItemSelectedListener();
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i) {
        super.setRawInputType(i);
        TextInputLayout m34919b = m34919b();
        if (m34919b != null) {
            m34919b.m16473u();
        }
    }

    public void setSimpleItemSelectedColor(int i) {
        this.f58502k = i;
        if (getAdapter() instanceof C13234tW0) {
            ((C13234tW0) getAdapter()).m34647a();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f58503l = colorStateList;
        if (getAdapter() instanceof C13234tW0) {
            ((C13234tW0) getAdapter()).m34647a();
        }
    }

    public void setSimpleItems(int i) {
        setSimpleItems(getResources().getStringArray(i));
    }

    @Override // android.widget.AutoCompleteTextView
    public final void showDropDown() {
        if (m34920c()) {
            this.f58496e.show();
        } else {
            super.showDropDown();
        }
    }

    public void setSimpleItems(String[] strArr) {
        setAdapter(new C13234tW0(this, getContext(), this.f58499h, strArr));
    }
}
