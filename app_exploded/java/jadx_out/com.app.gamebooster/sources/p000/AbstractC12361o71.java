package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: o71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC12361o71 extends FrameLayout {

    /* renamed from: a */
    public final C10731e71 f53763a;

    /* renamed from: b */
    public final C0656Jp f53764b;

    /* renamed from: c */
    public final C11546j71 f53765c;

    /* renamed from: d */
    public C13168t32 f53766d;

    /* renamed from: e */
    public InterfaceC12035m71 f53767e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    public AbstractC12361o71(C8290vF c8290vF) {
        super(AbstractC13426uh0.m34958W(2130968732, 2132018303, c8290vF, null, new int[0]), null, 2130968732);
        ?? r10;
        C11546j71 c11546j71 = new C11546j71();
        c11546j71.f49812b = false;
        this.f53765c = c11546j71;
        Context context = getContext();
        C12555pI1 m29066h0 = AbstractC6490eM.m29066h0(context, null, AbstractC9615Rv1.f13470C, 2130968732, 2132018303, 17, 15);
        C10731e71 c10731e71 = new C10731e71(context, getClass(), getMaxItemCount());
        this.f53763a = c10731e71;
        C0656Jp c0656Jp = new C0656Jp(context);
        this.f53764b = c0656Jp;
        c0656Jp.setMinimumHeight(getSuggestedMinimumHeight());
        c0656Jp.setCollapsedMaxItemCount(getCollapsedMaxItemCount());
        c11546j71.f49811a = c0656Jp;
        c11546j71.f49813c = 1;
        c0656Jp.setPresenter(c11546j71);
        c10731e71.m33299b(c11546j71, c10731e71.f54886a);
        c11546j71.mo212k(getContext(), c10731e71);
        TypedArray typedArray = (TypedArray) m29066h0.f54707c;
        if (typedArray.hasValue(11)) {
            c0656Jp.setIconTintList(m29066h0.m33196f(11));
        } else {
            c0656Jp.setIconTintList(c0656Jp.m29985c());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(10, getResources().getDimensionPixelSize(2131166195)));
        if (typedArray.hasValue(17)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(17, 0));
        }
        if (typedArray.hasValue(15)) {
            setItemTextAppearanceActive(typedArray.getResourceId(15, 0));
        }
        if (typedArray.hasValue(4)) {
            setHorizontalItemTextAppearanceInactive(typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(3)) {
            setHorizontalItemTextAppearanceActive(typedArray.getResourceId(3, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(16, true));
        if (typedArray.hasValue(18)) {
            setItemTextColor(m29066h0.m33196f(18));
        }
        Drawable background = getBackground();
        ColorStateList m29538K = C10987fk0.m29538K(background);
        if (background == null || m29538K != null) {
            RW0 rw0 = new RW0(DS1.m1516g(context, null, 2130968732, 2132018303).m1190a());
            if (m29538K != null) {
                rw0.m6417q(m29538K);
            }
            rw0.m6413m(context);
            setBackground(rw0);
        }
        if (typedArray.hasValue(13)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(13, 0));
        }
        if (typedArray.hasValue(12)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(12, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(5)) {
            setIconLabelHorizontalSpacing(typedArray.getDimensionPixelSize(5, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation(typedArray.getDimensionPixelSize(2, 0));
        }
        getBackground().mutate().setTintList(AbstractC1609YI.m8528j(context, m29066h0, 1));
        setLabelVisibilityMode(typedArray.getInteger(21, -1));
        setItemIconGravity(typedArray.getInteger(9, 0));
        setItemGravity(typedArray.getInteger(8, 49));
        int resourceId = typedArray.getResourceId(7, 0);
        if (resourceId != 0) {
            c0656Jp.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(AbstractC1609YI.m8528j(context, m29066h0, 14));
        }
        setMeasureBottomPaddingFromLabelBaseline(typedArray.getBoolean(22, true));
        setLabelFontScalingEnabled(typedArray.getBoolean(19, false));
        setLabelMaxLines(typedArray.getInteger(20, 1));
        int resourceId2 = typedArray.getResourceId(6, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId2, AbstractC9615Rv1.f13469B);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, 0);
            setItemActiveIndicatorWidth(dimensionPixelSize);
            setItemActiveIndicatorHeight(obtainStyledAttributes.getDimensionPixelSize(0, 0));
            int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(10, 0);
            setItemActiveIndicatorMarginHorizontal(dimensionPixelOffset);
            String string = obtainStyledAttributes.getString(9);
            int i = -2;
            if (string != null) {
                if (String.valueOf(-1).equals(string)) {
                    i = -1;
                } else if (!String.valueOf(-2).equals(string)) {
                    i = obtainStyledAttributes.getDimensionPixelSize(9, -2);
                }
            }
            setItemActiveIndicatorExpandedWidth(i);
            setItemActiveIndicatorExpandedHeight(obtainStyledAttributes.getDimensionPixelSize(7, dimensionPixelSize));
            setItemActiveIndicatorExpandedMarginHorizontal(obtainStyledAttributes.getDimensionPixelOffset(8, dimensionPixelOffset));
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(2131165890);
            int dimensionPixelOffset2 = obtainStyledAttributes.getDimensionPixelOffset(5, dimensionPixelSize2);
            int dimensionPixelOffset3 = obtainStyledAttributes.getDimensionPixelOffset(4, dimensionPixelSize2);
            int i2 = getLayoutDirection() == 1 ? dimensionPixelOffset3 : dimensionPixelOffset2;
            int dimensionPixelOffset4 = obtainStyledAttributes.getDimensionPixelOffset(6, 0);
            dimensionPixelOffset2 = getLayoutDirection() != 1 ? dimensionPixelOffset3 : dimensionPixelOffset2;
            int dimensionPixelOffset5 = obtainStyledAttributes.getDimensionPixelOffset(3, 0);
            Rect rect = c0656Jp.f46092V;
            rect.left = i2;
            rect.top = dimensionPixelOffset4;
            rect.right = dimensionPixelOffset2;
            rect.bottom = dimensionPixelOffset5;
            InterfaceC11057g71[] interfaceC11057g71Arr = c0656Jp.f46099g;
            if (interfaceC11057g71Arr != null) {
                for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                    if (interfaceC11057g71 instanceof AbstractC10568d71) {
                        ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorExpandedPadding(rect);
                    }
                }
            }
            setItemActiveIndicatorColor(AbstractC1609YI.m8529k(context, obtainStyledAttributes, 2));
            r10 = 0;
            setItemActiveIndicatorShapeAppearance(DS1.m1514e(context, obtainStyledAttributes.getResourceId(11, 0), 0).m1190a());
            obtainStyledAttributes.recycle();
        } else {
            r10 = 0;
        }
        if (typedArray.hasValue(23)) {
            int resourceId3 = typedArray.getResourceId(23, r10);
            C11546j71 c11546j712 = this.f53765c;
            c11546j712.f49812b = true;
            getMenuInflater().inflate(resourceId3, this.f53763a);
            c11546j712.f49812b = r10;
            c11546j712.mo1914h(true);
        }
        m29066h0.m33204p();
        addView(this.f53764b);
        this.f53763a.f54890e = new Ow2((C0858Mp) this);
    }

    private MenuInflater getMenuInflater() {
        if (this.f53766d == null) {
            this.f53766d = new C13168t32(getContext());
        }
        return this.f53766d;
    }

    private void setMeasureBottomPaddingFromLabelBaseline(boolean z) {
        this.f53764b.setMeasurePaddingFromLabelBaseline(z);
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f53764b.getActiveIndicatorLabelPadding();
    }

    public int getCollapsedMaxItemCount() {
        return getMaxItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.f53764b.getHorizontalItemTextAppearanceActive();
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.f53764b.getHorizontalItemTextAppearanceInactive();
    }

    public int getIconLabelHorizontalSpacing() {
        return this.f53764b.getIconLabelHorizontalSpacing();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f53764b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.f53764b.getItemActiveIndicatorExpandedHeight();
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.f53764b.getItemActiveIndicatorExpandedMarginHorizontal();
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.f53764b.getItemActiveIndicatorExpandedWidth();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f53764b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f53764b.getItemActiveIndicatorMarginHorizontal();
    }

    public DS1 getItemActiveIndicatorShapeAppearance() {
        return this.f53764b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f53764b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f53764b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f53764b.getItemBackgroundRes();
    }

    public int getItemGravity() {
        return this.f53764b.getItemGravity();
    }

    public int getItemIconGravity() {
        return this.f53764b.getItemIconGravity();
    }

    public int getItemIconSize() {
        return this.f53764b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f53764b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f53764b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f53764b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f53764b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f53764b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f53764b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f53764b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f53764b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f53763a;
    }

    public LZ0 getMenuView() {
        return this.f53764b;
    }

    public ViewGroup getMenuViewGroup() {
        return this.f53764b;
    }

    public C11546j71 getPresenter() {
        return this.f53765c;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.f53764b.getScaleLabelTextWithFont();
    }

    public int getSelectedItemId() {
        return this.f53764b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof RW0) {
            AbstractC1676ZI.m8916P(this, (RW0) background);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C12198n71)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C12198n71 c12198n71 = (C12198n71) parcelable;
        super.onRestoreInstanceState(c12198n71.f58132a);
        Bundle bundle = c12198n71.f52952c;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f53763a.f54906u;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            IZ0 iz0 = (IZ0) weakReference.get();
            if (iz0 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = iz0.getId();
                if (id > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    iz0.mo1911e(parcelable2);
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable mo1913g;
        C12198n71 c12198n71 = new C12198n71(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        c12198n71.f52952c = bundle;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f53763a.f54906u;
        if (copyOnWriteArrayList.isEmpty()) {
            return c12198n71;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            IZ0 iz0 = (IZ0) weakReference.get();
            if (iz0 == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = iz0.getId();
                if (id > 0 && (mo1913g = iz0.mo1913g()) != null) {
                    sparseArray.put(id, mo1913g);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        return c12198n71;
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.f53764b.setActiveIndicatorLabelPadding(i);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof RW0) {
            ((RW0) background).m6416p(f);
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.f53764b.setHorizontalItemTextAppearanceActive(i);
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.f53764b.setHorizontalItemTextAppearanceInactive(i);
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.f53764b.setIconLabelHorizontalSpacing(i);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f53764b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.f53764b.setItemActiveIndicatorEnabled(z);
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.f53764b.setItemActiveIndicatorExpandedHeight(i);
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.f53764b.setItemActiveIndicatorExpandedMarginHorizontal(i);
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.f53764b.setItemActiveIndicatorExpandedWidth(i);
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.f53764b.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.f53764b.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(DS1 ds1) {
        this.f53764b.setItemActiveIndicatorShapeAppearance(ds1);
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.f53764b.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(Drawable drawable) {
        this.f53764b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i) {
        this.f53764b.setItemBackgroundRes(i);
    }

    public void setItemGravity(int i) {
        C0656Jp c0656Jp = this.f53764b;
        if (c0656Jp.getItemGravity() != i) {
            c0656Jp.setItemGravity(i);
            this.f53765c.mo1914h(false);
        }
    }

    public void setItemIconGravity(int i) {
        C0656Jp c0656Jp = this.f53764b;
        if (c0656Jp.getItemIconGravity() != i) {
            c0656Jp.setItemIconGravity(i);
            this.f53765c.mo1914h(false);
        }
    }

    public void setItemIconSize(int i) {
        this.f53764b.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f53764b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i) {
        this.f53764b.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(int i) {
        this.f53764b.setItemPaddingTop(i);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f53764b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i) {
        this.f53764b.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.f53764b.setItemTextAppearanceActiveBoldEnabled(z);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f53764b.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f53764b.setItemTextColor(colorStateList);
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.f53764b.setLabelFontScalingEnabled(z);
    }

    public void setLabelMaxLines(int i) {
        this.f53764b.setLabelMaxLines(i);
    }

    public void setLabelVisibilityMode(int i) {
        C0656Jp c0656Jp = this.f53764b;
        if (c0656Jp.getLabelVisibilityMode() != i) {
            c0656Jp.setLabelVisibilityMode(i);
            this.f53765c.mo1914h(false);
        }
    }

    public void setOnItemReselectedListener(InterfaceC11872l71 interfaceC11872l71) {
    }

    public void setOnItemSelectedListener(InterfaceC12035m71 interfaceC12035m71) {
        this.f53767e = interfaceC12035m71;
    }

    public void setSelectedItemId(int i) {
        C10731e71 c10731e71 = this.f53763a;
        MenuItem findItem = c10731e71.findItem(i);
        if (findItem != null) {
            boolean m33306q = c10731e71.m33306q(findItem, this.f53765c, 0);
            if (findItem.isCheckable()) {
                if (!m33306q || findItem.isChecked()) {
                    this.f53764b.setCheckedItem(findItem);
                }
            }
        }
    }
}
