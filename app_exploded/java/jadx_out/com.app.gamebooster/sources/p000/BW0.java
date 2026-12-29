package p000;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.TreeMap;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class BW0 extends LinearLayout {

    /* renamed from: l */
    public static final Object f1110l = null;

    /* renamed from: a */
    public int f1111a;

    /* renamed from: b */
    public final ArrayList f1112b;

    /* renamed from: c */
    public final C13893xZ1 f1113c;

    /* renamed from: d */
    public final C0880NA f1114d;

    /* renamed from: e */
    public Integer[] f1115e;

    /* renamed from: f */
    public C11689k02 f1116f;

    /* renamed from: g */
    public C12015m02 f1117g;

    /* renamed from: h */
    public int f1118h;

    /* renamed from: i */
    public C12178n02 f1119i;

    /* renamed from: j */
    public boolean f1120j;

    /* renamed from: k */
    public final ArrayList f1121k;

    public BW0(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130969506, 2132018439), attributeSet, 2130969506);
        C11689k02 m31832b;
        XmlResourceParser xml;
        int next;
        C12178n02 c12178n02;
        AttributeSet asAttributeSet;
        int next2;
        this.f1111a = 0;
        this.f1112b = new ArrayList();
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this;
        this.f1113c = new C13893xZ1(materialButtonToggleGroup, 21);
        this.f1114d = new C0880NA(materialButtonToggleGroup, 2);
        this.f1120j = true;
        new HashMap();
        new HashMap();
        new ArrayList();
        new ArrayList();
        this.f1121k = new ArrayList();
        Context context2 = getContext();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(context2, attributeSet, AbstractC9615Rv1.f13494o, 2130969506, 2132018439, new int[0]);
        if (m29064g0.hasValue(2)) {
            int resourceId = m29064g0.getResourceId(2, 0);
            if (resourceId != 0 && context2.getResources().getResourceTypeName(resourceId).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId);
                    try {
                        c12178n02 = new C12178n02();
                        c12178n02.f52861c = new int[10][];
                        c12178n02.f52862d = new T41[10];
                        asAttributeSet = Xml.asAttributeSet(xml);
                        do {
                            next2 = xml.next();
                            if (next2 == 2) {
                                break;
                            }
                        } while (next2 != 1);
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
                }
                if (next2 != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    c12178n02.m32569a(context2, xml, asAttributeSet, context2.getTheme());
                }
                xml.close();
                this.f1119i = c12178n02;
            }
            c12178n02 = null;
            this.f1119i = c12178n02;
        }
        if (m29064g0.hasValue(6)) {
            C12015m02 m32349f = C12015m02.m32349f(context2, m29064g0, 6);
            this.f1117g = m32349f;
            if (m32349f == null) {
                C11852l02 c11852l02 = new C11852l02(DS1.m1514e(context2, m29064g0.getResourceId(6, 0), m29064g0.getResourceId(7, 0)).m1190a());
                this.f1117g = c11852l02.f51311a != 0 ? new C12015m02(c11852l02) : null;
            }
        }
        if (m29064g0.hasValue(3)) {
            C8340w c8340w = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            int resourceId2 = m29064g0.getResourceId(3, 0);
            if (resourceId2 == 0) {
                m31832b = C11689k02.m31832b(DS1.m1517h(m29064g0, 3, c8340w));
            } else if (context2.getResources().getResourceTypeName(resourceId2).equals("xml")) {
                try {
                    xml = context2.getResources().getXml(resourceId2);
                    try {
                        m31832b = new C11689k02();
                        AttributeSet asAttributeSet2 = Xml.asAttributeSet(xml);
                        do {
                            next = xml.next();
                            if (next == 2) {
                                break;
                            }
                        } while (next != 1);
                        if (next != 2) {
                            throw new XmlPullParserException("No start tag found");
                        }
                        if (xml.getName().equals("selector")) {
                            m31832b.m31835d(context2, xml, asAttributeSet2, context2.getTheme());
                        }
                        xml.close();
                    } finally {
                    }
                } catch (Resources.NotFoundException | IOException | XmlPullParserException unused2) {
                    m31832b = C11689k02.m31832b(c8340w);
                }
            } else {
                m31832b = C11689k02.m31832b(DS1.m1517h(m29064g0, 3, c8340w));
            }
            this.f1116f = m31832b;
        }
        this.f1118h = m29064g0.getDimensionPixelSize(1, 0);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(m29064g0.getBoolean(0, true));
        setOverflowMode(m29064g0.getInt(5, 0));
        getResources().getDimensionPixelOffset(2131165449);
        m29064g0.recycle();
    }

    /* renamed from: d */
    public static LinearLayout.LayoutParams m651d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new AW0(layoutParams.width, layoutParams.height);
    }

    /* renamed from: f */
    public static AW0 m652f(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new AW0((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new AW0((ViewGroup.MarginLayoutParams) layoutParams) : new AW0(layoutParams);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (m659i(i)) {
                return i;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m659i(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(View.generateViewId());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m653a() {
        /*
            r10 = this;
            int r0 = r10.getFirstVisibleChildIndex()
            r1 = -1
            if (r0 != r1) goto L9
            goto L96
        L9:
            int r2 = r0 + 1
        Lb:
            int r3 = r10.getChildCount()
            r4 = 1
            r5 = 0
            if (r2 >= r3) goto L6e
            android.view.View r3 = r10.getChildAt(r2)
            int r6 = r2 + (-1)
            android.view.View r6 = r10.getChildAt(r6)
            boolean r7 = r3 instanceof com.google.android.material.button.MaterialButton
            if (r7 == 0) goto L47
            boolean r7 = r6 instanceof com.google.android.material.button.MaterialButton
            if (r7 == 0) goto L47
            r7 = r3
            com.google.android.material.button.MaterialButton r7 = (com.google.android.material.button.MaterialButton) r7
            com.google.android.material.button.MaterialButton r6 = (com.google.android.material.button.MaterialButton) r6
            int r8 = r10.f1118h
            if (r8 > 0) goto L41
            int r8 = r7.getStrokeWidth()
            int r9 = r6.getStrokeWidth()
            int r8 = java.lang.Math.min(r8, r9)
            r7.setShouldDrawSurfaceColorStroke(r4)
            r6.setShouldDrawSurfaceColorStroke(r4)
            goto L48
        L41:
            r7.setShouldDrawSurfaceColorStroke(r5)
            r6.setShouldDrawSurfaceColorStroke(r5)
        L47:
            r8 = r5
        L48:
            android.widget.LinearLayout$LayoutParams r4 = m651d(r3)
            int r6 = r10.getOrientation()
            if (r6 != 0) goto L5e
            r4.setMarginEnd(r5)
            int r6 = r10.f1118h
            int r6 = r6 - r8
            r4.setMarginStart(r6)
            r4.topMargin = r5
            goto L68
        L5e:
            r4.bottomMargin = r5
            int r6 = r10.f1118h
            int r6 = r6 - r8
            r4.topMargin = r6
            r4.setMarginStart(r5)
        L68:
            r3.setLayoutParams(r4)
            int r2 = r2 + 1
            goto Lb
        L6e:
            int r2 = r10.getChildCount()
            if (r2 == 0) goto L96
            if (r0 != r1) goto L77
            goto L96
        L77:
            android.view.View r0 = r10.getChildAt(r0)
            com.google.android.material.button.MaterialButton r0 = (com.google.android.material.button.MaterialButton) r0
            android.widget.LinearLayout$LayoutParams r0 = m651d(r0)
            int r1 = r10.getOrientation()
            if (r1 != r4) goto L8c
            r0.topMargin = r5
            r0.bottomMargin = r5
            return
        L8c:
            r0.setMarginEnd(r5)
            r0.setMarginStart(r5)
            r0.leftMargin = r5
            r0.rightMargin = r5
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.BW0.m653a():void");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            AbstractC6925S.m30751h("MButtonGroup", "Child views must be of type MaterialButton.");
            return;
        }
        m660j();
        this.f1120j = true;
        int indexOfChild = indexOfChild(null);
        if (indexOfChild < 0 || i != -1) {
            super.addView(view, i, layoutParams);
        } else {
            super.addView(view, indexOfChild, layoutParams);
        }
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        materialButton.setOnPressedChangeListenerInternal(this.f1113c);
        this.f1112b.add(materialButton.getShapeAppearance());
        materialButton.setEnabled(isEnabled());
    }

    /* renamed from: b */
    public final void m654b() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        if (firstVisibleChildIndex == -1 || this.f1119i == null) {
            return;
        }
        if (this.f1111a != 2) {
            m655c(firstVisibleChildIndex, lastVisibleChildIndex);
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f1121k;
            if (i >= arrayList.size()) {
                return;
            }
            m655c(((Integer) arrayList.get(i)).intValue(), (i == arrayList.size() + (-1) ? getChildCount() : ((Integer) arrayList.get(i + 1)).intValue()) - 1);
            i++;
        }
    }

    /* renamed from: c */
    public final void m655c(int i, int i2) {
        float max;
        if (i == i2) {
            ((MaterialButton) getChildAt(i)).setWidthChangeDirection(EnumC14210zW0.f61860a);
            return;
        }
        int i3 = Integer.MAX_VALUE;
        int i4 = i;
        while (i4 <= i2) {
            if (m659i(i4)) {
                ((MaterialButton) getChildAt(i4)).setWidthChangeDirection(i4 == i ? EnumC14210zW0.f61862c : i4 == i2 ? EnumC14210zW0.f61861b : EnumC14210zW0.f61863d);
                if (m659i(i4) && this.f1119i != null) {
                    MaterialButton materialButton = (MaterialButton) getChildAt(i4);
                    C12178n02 c12178n02 = this.f1119i;
                    int width = materialButton.getWidth();
                    int i5 = -width;
                    for (int i6 = 0; i6 < c12178n02.f52859a; i6++) {
                        XJ0 xj0 = (XJ0) c12178n02.f52862d[i6].f14375b;
                        int i7 = xj0.f17589a;
                        float f = xj0.f17590b;
                        if (i7 == 2) {
                            max = Math.max(i5, f);
                        } else if (i7 == 1) {
                            max = Math.max(i5, width * f);
                        }
                        i5 = (int) max;
                    }
                    int max2 = Math.max(0, i5);
                    MaterialButton m658h = m658h(i4);
                    int allowedWidthDecrease = m658h == null ? 0 : m658h.getAllowedWidthDecrease();
                    MaterialButton m657g = m657g(i4);
                    r4 = Math.min(max2, allowedWidthDecrease + (m657g != null ? m657g.getAllowedWidthDecrease() : 0));
                }
                if (i4 != i && i4 != i2) {
                    r4 /= 2;
                }
                i3 = Math.min(i3, r4);
            }
            i4++;
        }
        while (i <= i2) {
            if (m659i(i)) {
                MaterialButton materialButton2 = (MaterialButton) getChildAt(i);
                materialButton2.setSizeChange(this.f1119i);
                materialButton2.setWidthChangeMax(i3 * 2);
            }
            i++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof AW0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f1114d);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put((MaterialButton) getChildAt(i), Integer.valueOf(i));
        }
        this.f1115e = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AW0 generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        AW0 aw0 = new AW0(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13495p);
        obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.getText(1);
        obtainStyledAttributes.recycle();
        return aw0;
    }

    /* renamed from: g */
    public final MaterialButton m657g(int i) {
        int childCount = getChildCount();
        int i2 = i + 1;
        while (true) {
            if (i2 >= childCount) {
                i2 = -1;
                break;
            }
            if (m659i(i2)) {
                break;
            }
            i2++;
        }
        ArrayList arrayList = this.f1121k;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            while (i3 < arrayList.size()) {
                int intValue = ((Integer) arrayList.get(i3)).intValue();
                int intValue2 = i3 == arrayList.size() + (-1) ? childCount - 1 : ((Integer) arrayList.get(i3 + 1)).intValue() - 1;
                if (i >= intValue && i <= intValue2 && (i2 < intValue || i2 > intValue2)) {
                    return null;
                }
                i3++;
            }
        }
        if (i2 == -1) {
            return null;
        }
        return (MaterialButton) getChildAt(i2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new AW0(-2, -2);
    }

    public C12178n02 getButtonSizeChange() {
        return this.f1119i;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.f1115e;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        AbstractC6925S.m30769z("MButtonGroup", "Child order wasn't updated");
        return i2;
    }

    public InterfaceC0149CG getInnerCornerSize() {
        return this.f1116f.f50535b;
    }

    public C11689k02 getInnerCornerSizeStateList() {
        return this.f1116f;
    }

    public Drawable getOverflowButtonIcon() {
        throw null;
    }

    public int getOverflowMode() {
        return this.f1111a;
    }

    public DS1 getShapeAppearance() {
        C12015m02 c12015m02 = this.f1117g;
        if (c12015m02 == null) {
            return null;
        }
        return c12015m02.m32350g();
    }

    public int getSpacing() {
        return this.f1118h;
    }

    public C12015m02 getStateListShapeAppearance() {
        return this.f1117g;
    }

    /* renamed from: h */
    public final MaterialButton m658h(int i) {
        int childCount = getChildCount();
        int i2 = i - 1;
        while (true) {
            if (i2 < 0) {
                i2 = -1;
                break;
            }
            if (m659i(i2)) {
                break;
            }
            i2--;
        }
        ArrayList arrayList = this.f1121k;
        if (!arrayList.isEmpty()) {
            int i3 = 0;
            while (i3 < arrayList.size()) {
                int intValue = ((Integer) arrayList.get(i3)).intValue();
                int intValue2 = i3 == arrayList.size() + (-1) ? childCount : ((Integer) arrayList.get(i3 + 1)).intValue();
                if (i >= intValue && i < intValue2 && (i2 < intValue || i2 >= intValue2)) {
                    return null;
                }
                i3++;
            }
        }
        if (i2 == -1) {
            return null;
        }
        return (MaterialButton) getChildAt(i2);
    }

    /* renamed from: i */
    public final boolean m659i(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    /* renamed from: j */
    public final void m660j() {
        for (int i = 0; i < getChildCount(); i++) {
            MaterialButton materialButton = (MaterialButton) getChildAt(i);
            LinearLayout.LayoutParams layoutParams = materialButton.f27037C;
            if (layoutParams != null) {
                materialButton.setLayoutParams(layoutParams);
                materialButton.f27037C = null;
                materialButton.f27070z = -2.14748365E9f;
            }
        }
    }

    /* renamed from: k */
    public final void m661k() {
        C11852l02 c11852l02;
        int i;
        if (!(this.f1116f == null && this.f1117g == null) && this.f1120j) {
            this.f1120j = false;
            int childCount = getChildCount();
            int firstVisibleChildIndex = getFirstVisibleChildIndex();
            int lastVisibleChildIndex = getLastVisibleChildIndex();
            int i2 = 0;
            while (i2 < childCount) {
                MaterialButton materialButton = (MaterialButton) getChildAt(i2);
                if (materialButton.getVisibility() != 8) {
                    boolean z = i2 == firstVisibleChildIndex;
                    boolean z2 = i2 == lastVisibleChildIndex;
                    BS1 bs1 = this.f1117g;
                    ArrayList arrayList = this.f1112b;
                    if (bs1 == null || (!z && !z2)) {
                        bs1 = (BS1) arrayList.get(i2);
                    }
                    if (bs1 instanceof C12015m02) {
                        C12015m02 c12015m02 = (C12015m02) bs1;
                        C11852l02 c11852l022 = new C11852l02();
                        int i3 = c12015m02.f52013a;
                        c11852l022.f51311a = i3;
                        c11852l022.f51312b = c12015m02.f52014b;
                        int[][] iArr = c12015m02.f52015c;
                        int[][] iArr2 = new int[iArr.length][];
                        c11852l022.f51313c = iArr2;
                        DS1[] ds1Arr = c12015m02.f52016d;
                        c11852l022.f51314d = new DS1[ds1Arr.length];
                        System.arraycopy(iArr, 0, iArr2, 0, i3);
                        System.arraycopy(ds1Arr, 0, c11852l022.f51314d, 0, c11852l022.f51311a);
                        c11852l022.f51315e = c12015m02.f52017e;
                        c11852l022.f51316f = c12015m02.f52018f;
                        c11852l022.f51317g = c12015m02.f52019g;
                        c11852l022.f51318h = c12015m02.f52020h;
                        c11852l02 = c11852l022;
                    } else {
                        c11852l02 = new C11852l02((DS1) arrayList.get(i2));
                    }
                    boolean z3 = getOrientation() == 0;
                    boolean z4 = getLayoutDirection() == 1;
                    if (z3) {
                        i = z ? 5 : 0;
                        if (z2) {
                            i |= 10;
                        }
                        if (z4) {
                            i = ((i & 10) >> 1) | ((i & 5) << 1);
                        }
                    } else {
                        i = z ? 3 : 0;
                        if (z2) {
                            i |= 12;
                        }
                    }
                    int i4 = ~i;
                    C11689k02 c11689k02 = this.f1116f;
                    if ((i4 | 1) == i4) {
                        c11852l02.f51315e = c11689k02;
                    }
                    if ((i4 | 2) == i4) {
                        c11852l02.f51316f = c11689k02;
                    }
                    if ((i4 | 4) == i4) {
                        c11852l02.f51317g = c11689k02;
                    }
                    if ((i4 | 8) == i4) {
                        c11852l02.f51318h = c11689k02;
                    }
                    C12015m02 c12015m022 = c11852l02.f51311a == 0 ? null : new C12015m02(c11852l02);
                    boolean mo633j = c12015m022.mo633j();
                    DS1 ds1 = c12015m022;
                    if (!mo633j) {
                        ds1 = c12015m022.m32350g();
                    }
                    materialButton.setShapeAppearance(ds1);
                }
                i2++;
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            m660j();
            m654b();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        m653a();
        if (this.f1111a != 2) {
            i3 = 0;
        } else {
            if (getOrientation() == 1) {
                throw new IllegalArgumentException("The wrap overflow mode is not compatible to the vertical orientation.");
            }
            if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
                throw new IllegalArgumentException("The wrap overflow mode is not compatible with wrap_content layout width.");
            }
            ArrayList arrayList = this.f1121k;
            arrayList.clear();
            int size = View.MeasureSpec.getSize(i);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                if (m659i(i7)) {
                    View view = (MaterialButton) getChildAt(i7);
                    measureChild(view, i, i2);
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    if (measuredWidth > 0) {
                        LinearLayout.LayoutParams m651d = m651d(view);
                        if (i4 + measuredWidth + (arrayList2.isEmpty() ? 0 : this.f1118h) > size || arrayList2.isEmpty()) {
                            if (!arrayList2.isEmpty()) {
                                arrayList3.add(Integer.valueOf(i4));
                            }
                            i6 += i5 + (arrayList.isEmpty() ? 0 : this.f1118h);
                            arrayList.add(Integer.valueOf(i7));
                            m651d.setMarginStart(-i4);
                            arrayList2.clear();
                            i4 = 0;
                            i5 = 0;
                        }
                        i4 += measuredWidth + (i4 == 0 ? 0 : this.f1118h);
                        i5 = Math.max(i5, measuredHeight);
                        arrayList2.add(Integer.valueOf(i7));
                        m651d.topMargin += i6;
                        view.setLayoutParams(m651d);
                    }
                }
            }
            arrayList3.add(Integer.valueOf(i4));
            int intValue = ((Integer) Collections.max(arrayList3)).intValue();
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                int intValue2 = ((Integer) arrayList.get(i9)).intValue();
                int intValue3 = ((Integer) arrayList3.get(i9)).intValue();
                MaterialButton materialButton = (MaterialButton) getChildAt(intValue2);
                LinearLayout.LayoutParams m651d2 = m651d(materialButton);
                int i10 = m651d2.gravity & 8388615;
                int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
                int i11 = intValue - intValue3;
                if (i10 != 8388611) {
                    if (absoluteGravity == 1) {
                        i11 /= 2;
                    }
                    m651d2.setMarginStart((m651d2.getMarginStart() + i11) - i8);
                    materialButton.setLayoutParams(m651d2);
                    i8 = i11;
                }
            }
            i3 = getPaddingBottom() + getPaddingTop() + i6 + i5;
        }
        m661k();
        super.onMeasure(i, i2);
        if (this.f1111a != 2 || i3 == getMeasuredHeight()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth(), i3);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int indexOfChild = indexOfChild(view);
        if (indexOfChild >= 0) {
            this.f1112b.remove(indexOfChild);
        }
        this.f1120j = true;
        m661k();
        m660j();
        m653a();
    }

    public void setButtonSizeChange(C12178n02 c12178n02) {
        if (this.f1119i != c12178n02) {
            this.f1119i = c12178n02;
            m654b();
            requestLayout();
            invalidate();
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setEnabled(z);
        }
    }

    public void setInnerCornerSize(InterfaceC0149CG interfaceC0149CG) {
        this.f1116f = C11689k02.m31832b(interfaceC0149CG);
        this.f1120j = true;
        m661k();
        invalidate();
    }

    public void setInnerCornerSizeStateList(C11689k02 c11689k02) {
        this.f1116f = c11689k02;
        this.f1120j = true;
        m661k();
        invalidate();
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (getOrientation() != i) {
            this.f1120j = true;
        }
        super.setOrientation(i);
    }

    public void setOverflowButtonIcon(Drawable drawable) {
        throw null;
    }

    public void setOverflowButtonIconResource(int i) {
        throw null;
    }

    public void setOverflowMode(int i) {
        if (this.f1111a != i) {
            this.f1111a = i;
            requestLayout();
            invalidate();
        }
    }

    public void setShapeAppearance(DS1 ds1) {
        C11852l02 c11852l02 = new C11852l02(ds1);
        this.f1117g = c11852l02.f51311a == 0 ? null : new C12015m02(c11852l02);
        this.f1120j = true;
        m661k();
        invalidate();
    }

    public void setSpacing(int i) {
        this.f1118h = i;
        invalidate();
        requestLayout();
    }

    public void setStateListShapeAppearance(C12015m02 c12015m02) {
        this.f1117g = c12015m02;
        this.f1120j = true;
        m661k();
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new AW0(-2, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m652f(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m652f(layoutParams);
    }
}
