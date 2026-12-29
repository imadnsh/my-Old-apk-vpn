package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashSet;

/* renamed from: h71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC11220h71 extends ViewGroup implements LZ0 {

    /* renamed from: W */
    public static final int[] f46069W = {R.attr.state_checked};

    /* renamed from: a0 */
    public static final int[] f46070a0 = {-16842910};

    /* renamed from: A */
    public boolean f46071A;

    /* renamed from: B */
    public int f46072B;

    /* renamed from: C */
    public int f46073C;

    /* renamed from: D */
    public int f46074D;

    /* renamed from: E */
    public int f46075E;

    /* renamed from: F */
    public int f46076F;

    /* renamed from: G */
    public int f46077G;

    /* renamed from: H */
    public int f46078H;

    /* renamed from: I */
    public DS1 f46079I;

    /* renamed from: J */
    public boolean f46080J;

    /* renamed from: K */
    public ColorStateList f46081K;

    /* renamed from: L */
    public C11546j71 f46082L;

    /* renamed from: M */
    public C10894f71 f46083M;

    /* renamed from: N */
    public boolean f46084N;

    /* renamed from: O */
    public boolean f46085O;

    /* renamed from: P */
    public int f46086P;

    /* renamed from: Q */
    public int f46087Q;

    /* renamed from: R */
    public boolean f46088R;

    /* renamed from: S */
    public MenuItem f46089S;

    /* renamed from: T */
    public int f46090T;

    /* renamed from: U */
    public boolean f46091U;

    /* renamed from: V */
    public final Rect f46092V;

    /* renamed from: a */
    public final C0376Fk f46093a;

    /* renamed from: b */
    public final ViewOnClickListenerC8212u3 f46094b;

    /* renamed from: c */
    public C13454uq1 f46095c;

    /* renamed from: d */
    public final SparseArray f46096d;

    /* renamed from: e */
    public int f46097e;

    /* renamed from: f */
    public int f46098f;

    /* renamed from: g */
    public InterfaceC11057g71[] f46099g;

    /* renamed from: h */
    public int f46100h;

    /* renamed from: i */
    public int f46101i;

    /* renamed from: j */
    public ColorStateList f46102j;

    /* renamed from: k */
    public int f46103k;

    /* renamed from: l */
    public ColorStateList f46104l;

    /* renamed from: m */
    public final ColorStateList f46105m;

    /* renamed from: n */
    public int f46106n;

    /* renamed from: o */
    public int f46107o;

    /* renamed from: p */
    public int f46108p;

    /* renamed from: q */
    public int f46109q;

    /* renamed from: r */
    public boolean f46110r;

    /* renamed from: s */
    public Drawable f46111s;

    /* renamed from: t */
    public ColorStateList f46112t;

    /* renamed from: u */
    public int f46113u;

    /* renamed from: v */
    public final SparseArray f46114v;

    /* renamed from: w */
    public int f46115w;

    /* renamed from: x */
    public int f46116x;

    /* renamed from: y */
    public int f46117y;

    /* renamed from: z */
    public int f46118z;

    public AbstractC11220h71(Context context) {
        super(context);
        this.f46096d = new SparseArray();
        this.f46100h = -1;
        this.f46101i = -1;
        this.f46114v = new SparseArray();
        this.f46115w = -1;
        this.f46116x = -1;
        this.f46117y = -1;
        this.f46118z = -1;
        this.f46078H = 49;
        this.f46080J = false;
        this.f46086P = 1;
        this.f46087Q = 0;
        this.f46089S = null;
        this.f46090T = 7;
        this.f46091U = false;
        this.f46092V = new Rect();
        this.f46105m = m29985c();
        if (isInEditMode()) {
            this.f46093a = null;
        } else {
            C0376Fk c0376Fk = new C0376Fk();
            this.f46093a = c0376Fk;
            c0376Fk.m32249S(0);
            c0376Fk.mo11112n();
            c0376Fk.mo11095G(AbstractC8978Ga2.m2691d0(getContext(), 2130969596, getResources().getInteger(2131427377)));
            c0376Fk.mo11097I(AbstractC8978Ga2.m2693e0(getContext(), 2130969609, AbstractC7547kd.f51028b));
            c0376Fk.m32245O(new C14001y92());
        }
        this.f46094b = new ViewOnClickListenerC8212u3((C0656Jp) this, 3);
        setImportantForAccessibility(1);
    }

    private int getCollapsedVisibleItemCount() {
        return Math.min(this.f46090T, this.f46083M.f44662e);
    }

    private AbstractC10568d71 getNewItem() {
        C13454uq1 c13454uq1 = this.f46095c;
        AbstractC10568d71 abstractC10568d71 = c13454uq1 != null ? (AbstractC10568d71) c13454uq1.mo3940b() : null;
        return abstractC10568d71 == null ? new C0581Ip(getContext()) : abstractC10568d71;
    }

    private void setBadgeIfNeeded(AbstractC10568d71 abstractC10568d71) {
        C0986Ol c0986Ol;
        int id = abstractC10568d71.getId();
        if (id == -1 || (c0986Ol = (C0986Ol) this.f46114v.get(id)) == null) {
            return;
        }
        abstractC10568d71.setBadge(c0986Ol);
    }

    @Override // p000.LZ0
    /* renamed from: a */
    public final void mo4441a(MenuC12588pZ0 menuC12588pZ0) {
        this.f46083M = new C10894f71(menuC12588pZ0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m29984b() {
        AbstractC10568d71 abstractC10568d71;
        removeAllViews();
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null && this.f46095c != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    AbstractC10568d71 abstractC10568d712 = (AbstractC10568d71) interfaceC11057g71;
                    this.f46095c.mo3939a(abstractC10568d712);
                    abstractC10568d712.m28744j(abstractC10568d712.f43156t);
                    abstractC10568d712.f43113I = null;
                    abstractC10568d712.f43119O = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                    abstractC10568d712.f43128a = false;
                }
            }
        }
        this.f46082L.f49812b = true;
        this.f46083M.m29306b();
        this.f46082L.f49812b = false;
        int i = this.f46083M.f44660c;
        if (i == 0) {
            this.f46100h = 0;
            this.f46101i = 0;
            this.f46099g = null;
            this.f46095c = null;
            return;
        }
        if (this.f46095c == null || this.f46087Q != i) {
            this.f46087Q = i;
            this.f46095c = new C13454uq1(i);
        }
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < this.f46083M.f44659b.size(); i2++) {
            hashSet.add(Integer.valueOf(this.f46083M.m29305a(i2).getItemId()));
        }
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f46114v;
            if (i3 >= sparseArray.size()) {
                break;
            }
            int keyAt = sparseArray.keyAt(i3);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                sparseArray.delete(keyAt);
            }
            i3++;
        }
        int size = this.f46083M.f44659b.size();
        this.f46099g = new InterfaceC11057g71[size];
        int i4 = this.f46097e;
        boolean z = i4 != -1 ? i4 == 0 : getCurrentVisibleContentItemCount() > 3;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem m29305a = this.f46083M.m29305a(i7);
            boolean z2 = m29305a instanceof MenuItemC1956bV;
            if (z2) {
                Context context = getContext();
                C10078a71 c10078a71 = new C10078a71(context);
                LayoutInflater.from(context).inflate(2131559066, (ViewGroup) c10078a71, true);
                c10078a71.m9216a();
                c10078a71.setOnlyShowWhenExpanded(true);
                c10078a71.setDividersEnabled(this.f46091U);
                abstractC10568d71 = c10078a71;
            } else if (m29305a.hasSubMenu()) {
                if (i5 > 0) {
                    throw new IllegalArgumentException("Only one layer of submenu is supported; a submenu inside a submenu is not supported by the Navigation Bar.");
                }
                C11709k71 c11709k71 = new C11709k71(getContext());
                int i8 = this.f46109q;
                if (i8 == 0) {
                    i8 = this.f46107o;
                }
                c11709k71.setTextAppearance(i8);
                c11709k71.setTextColor(this.f46104l);
                c11709k71.setOnlyShowWhenExpanded(true);
                c11709k71.mo4152b((C13566vZ0) m29305a);
                i5 = m29305a.getSubMenu().size();
                abstractC10568d71 = c11709k71;
            } else if (i5 > 0) {
                i5--;
                abstractC10568d71 = m29987e(i7, (C13566vZ0) m29305a, z, true);
            } else {
                C13566vZ0 c13566vZ0 = (C13566vZ0) m29305a;
                boolean z3 = i6 >= this.f46090T;
                i6++;
                abstractC10568d71 = m29987e(i7, c13566vZ0, z, z3);
            }
            if (!z2 && m29305a.isCheckable() && this.f46101i == -1) {
                this.f46101i = i7;
            }
            this.f46099g[i7] = abstractC10568d71;
            addView(abstractC10568d71);
        }
        int min = Math.min(size - 1, this.f46101i);
        this.f46101i = min;
        setCheckedItem(this.f46099g[min].getItemData());
    }

    /* renamed from: c */
    public final ColorStateList m29985c() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList m29040I = AbstractC6490eM.m29040I(typedValue.resourceId, getContext());
        if (!getContext().getTheme().resolveAttribute(2130968908, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = m29040I.getDefaultColor();
        int[] iArr = f46069W;
        int[] iArr2 = ViewGroup.EMPTY_STATE_SET;
        int[] iArr3 = f46070a0;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{m29040I.getColorForState(iArr3, defaultColor), i, defaultColor});
    }

    /* renamed from: d */
    public final RW0 m29986d() {
        if (this.f46079I == null || this.f46081K == null) {
            return null;
        }
        RW0 rw0 = new RW0(this.f46079I);
        rw0.m6417q(this.f46081K);
        return rw0;
    }

    /* renamed from: e */
    public final AbstractC10568d71 m29987e(int i, C13566vZ0 c13566vZ0, boolean z, boolean z2) {
        this.f46082L.f49812b = true;
        c13566vZ0.setCheckable(true);
        this.f46082L.f49812b = false;
        AbstractC10568d71 newItem = getNewItem();
        newItem.setShifting(z);
        newItem.setLabelMaxLines(this.f46086P);
        newItem.setIconTintList(this.f46102j);
        newItem.setIconSize(this.f46103k);
        newItem.setTextColor(this.f46105m);
        newItem.setTextAppearanceInactive(this.f46106n);
        newItem.setTextAppearanceActive(this.f46107o);
        newItem.setHorizontalTextAppearanceInactive(this.f46108p);
        newItem.setHorizontalTextAppearanceActive(this.f46109q);
        newItem.setTextAppearanceActiveBoldEnabled(this.f46110r);
        newItem.setTextColor(this.f46104l);
        int i2 = this.f46115w;
        if (i2 != -1) {
            newItem.setItemPaddingTop(i2);
        }
        int i3 = this.f46116x;
        if (i3 != -1) {
            newItem.setItemPaddingBottom(i3);
        }
        newItem.setMeasureBottomPaddingFromLabelBaseline(this.f46084N);
        newItem.setLabelFontScalingEnabled(this.f46085O);
        int i4 = this.f46117y;
        if (i4 != -1) {
            newItem.setActiveIndicatorLabelPadding(i4);
        }
        int i5 = this.f46118z;
        if (i5 != -1) {
            newItem.setIconLabelHorizontalSpacing(i5);
        }
        newItem.setActiveIndicatorWidth(this.f46072B);
        newItem.setActiveIndicatorHeight(this.f46073C);
        newItem.setActiveIndicatorExpandedWidth(this.f46074D);
        newItem.setActiveIndicatorExpandedHeight(this.f46075E);
        newItem.setActiveIndicatorMarginHorizontal(this.f46076F);
        newItem.setItemGravity(this.f46078H);
        newItem.setActiveIndicatorExpandedPadding(this.f46092V);
        newItem.setActiveIndicatorExpandedMarginHorizontal(this.f46077G);
        newItem.setActiveIndicatorDrawable(m29986d());
        newItem.setActiveIndicatorResizeable(this.f46080J);
        newItem.setActiveIndicatorEnabled(this.f46071A);
        Drawable drawable = this.f46111s;
        if (drawable != null) {
            newItem.setItemBackground(drawable);
        } else {
            newItem.setItemBackground(this.f46113u);
        }
        newItem.setItemRippleColor(this.f46112t);
        newItem.setLabelVisibilityMode(this.f46097e);
        newItem.setItemIconGravity(this.f46098f);
        newItem.setOnlyShowWhenExpanded(z2);
        newItem.setExpanded(this.f46088R);
        newItem.mo4152b(c13566vZ0);
        newItem.setItemPosition(i);
        int i6 = c13566vZ0.f59115a;
        newItem.setOnTouchListener((View.OnTouchListener) this.f46096d.get(i6));
        newItem.setOnClickListener(this.f46094b);
        int i7 = this.f46100h;
        if (i7 != 0 && i6 == i7) {
            this.f46101i = i;
        }
        setBadgeIfNeeded(newItem);
        return newItem;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f46117y;
    }

    public SparseArray<C0986Ol> getBadgeDrawables() {
        return this.f46114v;
    }

    public int getCurrentVisibleContentItemCount() {
        return this.f46088R ? this.f46083M.f44661d : getCollapsedVisibleItemCount();
    }

    public int getHorizontalItemTextAppearanceActive() {
        return this.f46109q;
    }

    public int getHorizontalItemTextAppearanceInactive() {
        return this.f46108p;
    }

    public int getIconLabelHorizontalSpacing() {
        return this.f46118z;
    }

    public ColorStateList getIconTintList() {
        return this.f46102j;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f46081K;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f46071A;
    }

    public int getItemActiveIndicatorExpandedHeight() {
        return this.f46075E;
    }

    public int getItemActiveIndicatorExpandedMarginHorizontal() {
        return this.f46077G;
    }

    public int getItemActiveIndicatorExpandedWidth() {
        return this.f46074D;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f46073C;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f46076F;
    }

    public DS1 getItemActiveIndicatorShapeAppearance() {
        return this.f46079I;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f46072B;
    }

    public Drawable getItemBackground() {
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null && interfaceC11057g71Arr.length > 0) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    return ((AbstractC10568d71) interfaceC11057g71).getBackground();
                }
            }
        }
        return this.f46111s;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f46113u;
    }

    public int getItemGravity() {
        return this.f46078H;
    }

    public int getItemIconGravity() {
        return this.f46098f;
    }

    public int getItemIconSize() {
        return this.f46103k;
    }

    public int getItemPaddingBottom() {
        return this.f46116x;
    }

    public int getItemPaddingTop() {
        return this.f46115w;
    }

    public ColorStateList getItemRippleColor() {
        return this.f46112t;
    }

    public int getItemTextAppearanceActive() {
        return this.f46107o;
    }

    public int getItemTextAppearanceInactive() {
        return this.f46106n;
    }

    public ColorStateList getItemTextColor() {
        return this.f46104l;
    }

    public int getLabelMaxLines() {
        return this.f46086P;
    }

    public int getLabelVisibilityMode() {
        return this.f46097e;
    }

    public C10894f71 getMenu() {
        return this.f46083M;
    }

    public boolean getScaleLabelTextWithFont() {
        return this.f46085O;
    }

    public int getSelectedItemId() {
        return this.f46100h;
    }

    public int getSelectedItemPosition() {
        return this.f46101i;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C13132sr2.m34438Q(1, getCurrentVisibleContentItemCount(), 1).f57279b);
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.f46117y = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorLabelPadding(i);
                }
            }
        }
    }

    public void setCheckedItem(MenuItem menuItem) {
        if (this.f46089S == menuItem || !menuItem.isCheckable()) {
            return;
        }
        MenuItem menuItem2 = this.f46089S;
        if (menuItem2 != null && menuItem2.isChecked()) {
            this.f46089S.setChecked(false);
        }
        menuItem.setChecked(true);
        this.f46089S = menuItem;
    }

    public void setCollapsedMaxItemCount(int i) {
        this.f46090T = i;
    }

    public void setExpanded(boolean z) {
        this.f46088R = z;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                interfaceC11057g71.setExpanded(z);
            }
        }
    }

    public void setHorizontalItemTextAppearanceActive(int i) {
        this.f46109q = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setHorizontalTextAppearanceActive(i);
                }
            }
        }
    }

    public void setHorizontalItemTextAppearanceInactive(int i) {
        this.f46108p = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setHorizontalTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setIconLabelHorizontalSpacing(int i) {
        this.f46118z = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setIconLabelHorizontalSpacing(i);
                }
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f46102j = colorStateList;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setIconTintList(colorStateList);
                }
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f46081K = colorStateList;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorDrawable(m29986d());
                }
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z) {
        this.f46071A = z;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorEnabled(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedHeight(int i) {
        this.f46075E = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorExpandedHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedMarginHorizontal(int i) {
        this.f46077G = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorExpandedMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorExpandedWidth(int i) {
        this.f46074D = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorExpandedWidth(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.f46073C = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorHeight(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.f46076F = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorMarginHorizontal(i);
                }
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z) {
        this.f46080J = z;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorResizeable(z);
                }
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(DS1 ds1) {
        this.f46079I = ds1;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorDrawable(m29986d());
                }
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.f46072B = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setActiveIndicatorWidth(i);
                }
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f46111s = drawable;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setItemBackground(drawable);
                }
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f46113u = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setItemBackground(i);
                }
            }
        }
    }

    public void setItemGravity(int i) {
        this.f46078H = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setItemGravity(i);
                }
            }
        }
    }

    public void setItemIconGravity(int i) {
        this.f46098f = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setItemIconGravity(i);
                }
            }
        }
    }

    public void setItemIconSize(int i) {
        this.f46103k = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setIconSize(i);
                }
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.f46116x = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setItemPaddingBottom(this.f46116x);
                }
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.f46115w = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setItemPaddingTop(i);
                }
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f46112t = colorStateList;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setItemRippleColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f46107o = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setTextAppearanceActive(i);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z) {
        this.f46110r = z;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setTextAppearanceActiveBoldEnabled(z);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f46106n = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setTextAppearanceInactive(i);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f46104l = colorStateList;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setTextColor(colorStateList);
                }
            }
        }
    }

    public void setLabelFontScalingEnabled(boolean z) {
        this.f46085O = z;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setLabelFontScalingEnabled(z);
                }
            }
        }
    }

    public void setLabelMaxLines(int i) {
        this.f46086P = i;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setLabelMaxLines(i);
                }
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f46097e = i;
    }

    public void setMeasurePaddingFromLabelBaseline(boolean z) {
        this.f46084N = z;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof AbstractC10568d71) {
                    ((AbstractC10568d71) interfaceC11057g71).setMeasureBottomPaddingFromLabelBaseline(z);
                }
            }
        }
    }

    public void setPresenter(C11546j71 c11546j71) {
        this.f46082L = c11546j71;
    }

    public void setSubmenuDividersEnabled(boolean z) {
        if (this.f46091U == z) {
            return;
        }
        this.f46091U = z;
        InterfaceC11057g71[] interfaceC11057g71Arr = this.f46099g;
        if (interfaceC11057g71Arr != null) {
            for (InterfaceC11057g71 interfaceC11057g71 : interfaceC11057g71Arr) {
                if (interfaceC11057g71 instanceof C10078a71) {
                    ((C10078a71) interfaceC11057g71).setDividersEnabled(z);
                }
            }
        }
    }
}
