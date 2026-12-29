package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KW0 extends C1502We {

    /* renamed from: e */
    public final LinkedHashSet f7995e;

    /* renamed from: f */
    public final LinkedHashSet f7996f;

    /* renamed from: g */
    public ColorStateList f7997g;

    /* renamed from: h */
    public boolean f7998h;

    /* renamed from: i */
    public boolean f7999i;

    /* renamed from: j */
    public boolean f8000j;

    /* renamed from: k */
    public CharSequence f8001k;

    /* renamed from: l */
    public Drawable f8002l;

    /* renamed from: m */
    public Drawable f8003m;

    /* renamed from: n */
    public boolean f8004n;

    /* renamed from: o */
    public ColorStateList f8005o;

    /* renamed from: p */
    public ColorStateList f8006p;

    /* renamed from: q */
    public PorterDuff.Mode f8007q;

    /* renamed from: r */
    public int f8008r;

    /* renamed from: s */
    public int[] f8009s;

    /* renamed from: t */
    public boolean f8010t;

    /* renamed from: u */
    public CharSequence f8011u;

    /* renamed from: v */
    public CompoundButton.OnCheckedChangeListener f8012v;

    /* renamed from: w */
    public final C0568Ic f8013w;

    /* renamed from: x */
    public final IW0 f8014x;

    /* renamed from: y */
    public static final int[] f7993y = {2130969910};

    /* renamed from: z */
    public static final int[] f7994z = {2130969909};

    /* renamed from: A */
    public static final int[][] f7991A = {new int[]{R.attr.state_enabled, 2130969909}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: B */
    public static final int f7992B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    public KW0(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130968802, 2132018639), attributeSet, 2130968802);
        this.f7995e = new LinkedHashSet();
        this.f7996f = new LinkedHashSet();
        Context context2 = getContext();
        C0568Ic c0568Ic = new C0568Ic(context2, 0);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = AbstractC10432cI1.f22371a;
        Drawable drawable = resources.getDrawable(2131231230, theme);
        c0568Ic.f17976a = drawable;
        drawable.setCallback(c0568Ic.f6488f);
        new C0505Hc(c0568Ic.f17976a.getConstantState(), 0);
        this.f8013w = c0568Ic;
        this.f8014x = new IW0(this);
        Context context3 = getContext();
        this.f8002l = getButtonDrawable();
        this.f8005o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C12555pI1 m29066h0 = AbstractC6490eM.m29066h0(context3, attributeSet, AbstractC9615Rv1.f13499t, 2130968802, 2132018639, new int[0]);
        TypedArray typedArray = (TypedArray) m29066h0.f54707c;
        this.f8003m = m29066h0.m33197h(2);
        if (this.f8002l != null && AbstractC0677K8.m4029h0(context3, 2130969303, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f7992B && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f8002l = AbstractC12602pe0.m33386y(2131231229, context3);
                this.f8004n = true;
                if (this.f8003m == null) {
                    this.f8003m = AbstractC12602pe0.m33386y(2131231231, context3);
                }
            }
        }
        this.f8006p = AbstractC1609YI.m8528j(context3, m29066h0, 3);
        this.f8007q = AbstractC11330hp2.m30130c(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.f7998h = typedArray.getBoolean(10, false);
        this.f7999i = typedArray.getBoolean(6, true);
        this.f8000j = typedArray.getBoolean(9, false);
        this.f8001k = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        m29066h0.m33204p();
        m4140a();
    }

    private String getButtonStateDescription() {
        int i = this.f8008r;
        return i == 1 ? getResources().getString(2131952056) : i == 0 ? getResources().getString(2131952058) : getResources().getString(2131952057);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f7997g == null) {
            int m4369Y = LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968879, this));
            int m4369Y2 = LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968882, this));
            int m4369Y3 = LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968922, this));
            int m4369Y4 = LV1.m4369Y(getContext(), AbstractC0677K8.m4033j0(2130968899, this));
            this.f7997g = new ColorStateList(f7991A, new int[]{LV1.m4357M(1.0f, m4369Y3, m4369Y2), LV1.m4357M(1.0f, m4369Y3, m4369Y), LV1.m4357M(0.54f, m4369Y3, m4369Y4), LV1.m4357M(0.38f, m4369Y3, m4369Y4), LV1.m4357M(0.38f, m4369Y3, m4369Y4)});
        }
        return this.f7997g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f8005o;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    /* renamed from: a */
    public final void m4140a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C8277v3 c8277v3;
        Drawable drawable = this.f8002l;
        ColorStateList colorStateList3 = this.f8005o;
        PorterDuff.Mode buttonTintMode = getButtonTintMode();
        if (drawable == null) {
            drawable = null;
        } else if (colorStateList3 != null) {
            drawable = drawable.mutate();
            if (buttonTintMode != null) {
                drawable.setTintMode(buttonTintMode);
            }
        }
        this.f8002l = drawable;
        Drawable drawable2 = this.f8003m;
        ColorStateList colorStateList4 = this.f8006p;
        PorterDuff.Mode mode = this.f8007q;
        if (drawable2 == null) {
            drawable2 = null;
        } else if (colorStateList4 != null) {
            drawable2 = drawable2.mutate();
            if (mode != null) {
                drawable2.setTintMode(mode);
            }
        }
        this.f8003m = drawable2;
        if (this.f8004n) {
            C0568Ic c0568Ic = this.f8013w;
            if (c0568Ic != null) {
                C0439Gc c0439Gc = c0568Ic.f6484b;
                Drawable drawable3 = c0568Ic.f17976a;
                IW0 iw0 = this.f8014x;
                if (drawable3 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable3;
                    if (iw0.f6429a == null) {
                        iw0.f6429a = new C0777Lb(iw0);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(iw0.f6429a);
                }
                ArrayList arrayList = c0568Ic.f6487e;
                if (arrayList != null && iw0 != null) {
                    arrayList.remove(iw0);
                    if (c0568Ic.f6487e.size() == 0 && (c8277v3 = c0568Ic.f6486d) != null) {
                        c0439Gc.f5130b.removeListener(c8277v3);
                        c0568Ic.f6486d = null;
                    }
                }
                Drawable drawable4 = c0568Ic.f17976a;
                if (drawable4 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable4;
                    if (iw0.f6429a == null) {
                        iw0.f6429a = new C0777Lb(iw0);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(iw0.f6429a);
                } else if (iw0 != null) {
                    if (c0568Ic.f6487e == null) {
                        c0568Ic.f6487e = new ArrayList();
                    }
                    if (!c0568Ic.f6487e.contains(iw0)) {
                        c0568Ic.f6487e.add(iw0);
                        if (c0568Ic.f6486d == null) {
                            c0568Ic.f6486d = new C8277v3(c0568Ic, 1);
                        }
                        c0439Gc.f5130b.addListener(c0568Ic.f6486d);
                    }
                }
            }
            Drawable drawable5 = this.f8002l;
            if ((drawable5 instanceof AnimatedStateListDrawable) && c0568Ic != null) {
                ((AnimatedStateListDrawable) drawable5).addTransition(2131361980, 2131362637, c0568Ic, false);
                ((AnimatedStateListDrawable) this.f8002l).addTransition(2131362270, 2131362637, c0568Ic, false);
            }
        }
        Drawable drawable6 = this.f8002l;
        if (drawable6 != null && (colorStateList2 = this.f8005o) != null) {
            drawable6.setTintList(colorStateList2);
        }
        Drawable drawable7 = this.f8003m;
        if (drawable7 != null && (colorStateList = this.f8006p) != null) {
            drawable7.setTintList(colorStateList);
        }
        Drawable drawable8 = this.f8002l;
        Drawable drawable9 = this.f8003m;
        if (drawable8 == null) {
            drawable8 = drawable9;
        } else if (drawable9 != null) {
            int intrinsicWidth = drawable9.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable8.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable9.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable8.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable8.getIntrinsicWidth() || intrinsicHeight > drawable8.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable8.getIntrinsicWidth() / drawable8.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable8.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable8.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable8, drawable9});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable8 = layerDrawable;
        }
        super.setButtonDrawable(drawable8);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f8002l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f8003m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f8006p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f8007q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f8005o;
    }

    public int getCheckedState() {
        return this.f8008r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f8001k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f8008r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f7998h && this.f8005o == null && this.f8006p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] copyOf;
        int[] onCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f7993y);
        }
        if (this.f8000j) {
            View.mergeDrawableStates(onCreateDrawableState, f7994z);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= onCreateDrawableState.length) {
                copyOf = Arrays.copyOf(onCreateDrawableState, onCreateDrawableState.length + 1);
                copyOf[onCreateDrawableState.length] = 16842912;
                break;
            }
            int i3 = onCreateDrawableState[i2];
            if (i3 == 16842912) {
                copyOf = onCreateDrawableState;
                break;
            }
            if (i3 == 0) {
                copyOf = (int[]) onCreateDrawableState.clone();
                copyOf[i2] = 16842912;
                break;
            }
            i2++;
        }
        this.f8009s = copyOf;
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.f7999i || !TextUtils.isEmpty(getText()) || (buttonDrawable = getButtonDrawable()) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int save = canvas.save();
        canvas.translate(width, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        super.onDraw(canvas);
        canvas.restoreToCount(save);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f8000j) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f8001k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof JW0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        JW0 jw0 = (JW0) parcelable;
        super.onRestoreInstanceState(jw0.getSuperState());
        setCheckedState(jw0.f7198a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        JW0 jw0 = new JW0(super.onSaveInstanceState());
        jw0.f7198a = getCheckedState();
        return jw0;
    }

    @Override // p000.C1502We, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f8003m = drawable;
        m4140a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f8006p == colorStateList) {
            return;
        }
        this.f8006p = colorStateList;
        m4140a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f8007q == mode) {
            return;
        }
        this.f8007q = mode;
        m4140a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f8005o == colorStateList) {
            return;
        }
        this.f8005o = colorStateList;
        m4140a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        m4140a();
    }

    public void setCenterIfNoTextEnabled(boolean z) {
        this.f7999i = z;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        setCheckedState(z ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f8008r != i) {
            this.f8008r = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.f8011u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f8010t) {
                return;
            }
            this.f8010t = true;
            LinkedHashSet linkedHashSet = this.f7996f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw GD0.m2522d(it);
                }
            }
            if (this.f8008r != 2 && (onCheckedChangeListener = this.f8012v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f8010t = false;
        }
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f8001k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z) {
        if (this.f8000j == z) {
            return;
        }
        this.f8000j = z;
        refreshDrawableState();
        Iterator it = this.f7995e.iterator();
        if (it.hasNext()) {
            throw GD0.m2522d(it);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f8012v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f8011u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f7998h = z;
        if (z) {
            setButtonTintList(getMaterialThemeColorsTintList());
        } else {
            setButtonTintList(null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // p000.C1502We, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f8002l = drawable;
        this.f8004n = false;
        m4140a();
    }
}
