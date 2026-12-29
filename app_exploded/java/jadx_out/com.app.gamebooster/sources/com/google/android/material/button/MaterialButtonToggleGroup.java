package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.google.android.material.timepicker.C2996d;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.AbstractC6490eM;
import p000.AbstractC9615Rv1;
import p000.BW0;
import p000.C11689k02;
import p000.C13132sr2;
import p000.C8340w;
import p000.LB1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MaterialButtonToggleGroup extends BW0 {

    /* renamed from: s */
    public static final /* synthetic */ int f27071s = 0;

    /* renamed from: m */
    public final LinkedHashSet f27072m;

    /* renamed from: n */
    public boolean f27073n;

    /* renamed from: o */
    public boolean f27074o;

    /* renamed from: p */
    public boolean f27075p;

    /* renamed from: q */
    public final int f27076q;

    /* renamed from: r */
    public HashSet f27077r;

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(AbstractC13426uh0.m34959X(context, attributeSet, 2130969506, 2132018647), attributeSet);
        this.f27072m = new LinkedHashSet();
        this.f27073n = false;
        this.f27077r = new HashSet();
        TypedArray m29064g0 = AbstractC6490eM.m29064g0(getContext(), attributeSet, AbstractC9615Rv1.f13496q, 2130969506, 2132018647, new int[0]);
        setSingleSelection(m29064g0.getBoolean(7, false));
        this.f27076q = m29064g0.getResourceId(2, -1);
        this.f27075p = m29064g0.getBoolean(4, false);
        if (this.f1116f == null) {
            this.f1116f = C11689k02.m31832b(new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        }
        setEnabled(m29064g0.getBoolean(0, true));
        m29064g0.recycle();
        setImportantForAccessibility(1);
    }

    private String getChildrenA11yClassName() {
        return (this.f27074o ? RadioButton.class : ToggleButton.class).getName();
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && getChildAt(i2).getVisibility() != 8) {
                i++;
            }
        }
        return i;
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setA11yClassName(getChildrenA11yClassName());
    }

    @Override // p000.BW0, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            AbstractC6925S.m30751h("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setupButtonChild(materialButton);
        m16429l(materialButton.getId(), materialButton.f27065u);
        AbstractC13935xn2.m35857q(materialButton, new LB1(this, 3));
    }

    public int getCheckedButtonId() {
        if (!this.f27074o || this.f27077r.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f27077r.iterator().next()).intValue();
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            int id = ((MaterialButton) getChildAt(i)).getId();
            if (this.f27077r.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public final void m16429l(int i, boolean z) {
        if (i == -1) {
            AbstractC6925S.m30751h("MButtonToggleGroup", "Button ID is not valid: " + i);
            return;
        }
        HashSet hashSet = new HashSet(this.f27077r);
        if (z && !hashSet.contains(Integer.valueOf(i))) {
            if (this.f27074o && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i));
        } else {
            if (z || !hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            if (!this.f27075p || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i));
            }
        }
        m16430m(hashSet);
    }

    /* renamed from: m */
    public final void m16430m(Set set) {
        HashSet hashSet = this.f27077r;
        this.f27077r = new HashSet(set);
        for (int i = 0; i < getChildCount(); i++) {
            int id = ((MaterialButton) getChildAt(i)).getId();
            boolean contains = set.contains(Integer.valueOf(id));
            View findViewById = findViewById(id);
            if (findViewById instanceof MaterialButton) {
                this.f27073n = true;
                ((MaterialButton) findViewById).setChecked(contains);
                this.f27073n = false;
            }
            if (hashSet.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                set.contains(Integer.valueOf(id));
                Iterator it = this.f27072m.iterator();
                while (it.hasNext()) {
                    ((C2996d) it.next()).m16489a();
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.f27076q;
        if (i != -1) {
            m16430m(Collections.singleton(Integer.valueOf(i)));
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C13132sr2.m34438Q(1, getVisibleButtonCount(), this.f27074o ? 1 : 2).f57279b);
    }

    public void setSelectionRequired(boolean z) {
        this.f27075p = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.f27074o != z) {
            this.f27074o = z;
            m16430m(new HashSet());
        }
        String childrenA11yClassName = getChildrenA11yClassName();
        for (int i = 0; i < getChildCount(); i++) {
            ((MaterialButton) getChildAt(i)).setA11yClassName(childrenA11yClassName);
        }
    }

    public void setSingleSelection(int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
