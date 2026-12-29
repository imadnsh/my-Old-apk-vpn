package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000.AbstractC10214ay1;
import p000.AbstractC13935xn2;
import p000.AbstractC1609YI;
import p000.AbstractC6490eM;
import p000.AbstractC9615Rv1;
import p000.C0867My;
import p000.C13132sr2;
import p000.C6419dE;
import p000.C6482eE;
import p000.C6746iE;
import p000.InterfaceC0999Oy;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
class ClockFaceView extends AbstractC10214ay1 implements InterfaceC0999Oy {

    /* renamed from: A */
    public final float[] f27255A;

    /* renamed from: B */
    public final int f27256B;

    /* renamed from: C */
    public final int f27257C;

    /* renamed from: D */
    public final int f27258D;

    /* renamed from: E */
    public final int f27259E;

    /* renamed from: F */
    public final String[] f27260F;

    /* renamed from: G */
    public float f27261G;

    /* renamed from: H */
    public final ColorStateList f27262H;

    /* renamed from: I */
    public C2997e f27263I;

    /* renamed from: t */
    public final ClockHandView f27264t;

    /* renamed from: u */
    public final Rect f27265u;

    /* renamed from: v */
    public final RectF f27266v;

    /* renamed from: w */
    public final Rect f27267w;

    /* renamed from: x */
    public final SparseArray f27268x;

    /* renamed from: y */
    public final C2993a f27269y;

    /* renamed from: z */
    public final int[] f27270z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27265u = new Rect();
        this.f27266v = new RectF();
        this.f27267w = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f27268x = sparseArray;
        this.f27255A = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.9f, 1.0f};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC9615Rv1.f13487h, 2130969528, 2132018707);
        Resources resources = getResources();
        int i = 1;
        ColorStateList m8529k = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 1);
        this.f27262H = m8529k;
        LayoutInflater.from(context).inflate(2131559078, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(2131362309);
        this.f27264t = clockHandView;
        this.f27256B = resources.getDimensionPixelSize(2131166040);
        int colorForState = m8529k.getColorForState(new int[]{R.attr.state_selected}, m8529k.getDefaultColor());
        this.f27270z = new int[]{colorForState, colorForState, m8529k.getDefaultColor()};
        clockHandView.f27274c.add(this);
        int defaultColor = AbstractC6490eM.m29040I(2131100698, context).getDefaultColor();
        ColorStateList m8529k2 = AbstractC1609YI.m8529k(context, obtainStyledAttributes, 0);
        setBackgroundColor(m8529k2 != null ? m8529k2.getDefaultColor() : defaultColor);
        obtainStyledAttributes.recycle();
        setOutlineProvider(new C0867My(0));
        setFocusable(true);
        setClipToOutline(true);
        this.f27269y = new C2993a(this, i);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f27260F = strArr;
        LayoutInflater from = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z = false;
        for (int i2 = 0; i2 < Math.max(this.f27260F.length, size); i2++) {
            TextView textView = (TextView) sparseArray.get(i2);
            if (i2 >= this.f27260F.length) {
                removeView(textView);
                sparseArray.remove(i2);
            } else {
                if (textView == null) {
                    textView = (TextView) from.inflate(2131559077, (ViewGroup) this, false);
                    sparseArray.put(i2, textView);
                    addView(textView);
                }
                textView.setText(this.f27260F[i2]);
                textView.setTag(2131362325, Integer.valueOf(i2));
                int i3 = (i2 / 12) + 1;
                textView.setTag(2131362310, Integer.valueOf(i3));
                z = i3 > 1 ? true : z;
                AbstractC13935xn2.m35857q(textView, this.f27269y);
                textView.setTextColor(this.f27262H);
            }
        }
        ClockHandView clockHandView2 = this.f27264t;
        if (clockHandView2.f27273b && !z) {
            clockHandView2.f27284m = 1;
        }
        clockHandView2.f27273b = z;
        clockHandView2.invalidate();
        this.f27257C = resources.getDimensionPixelSize(2131166069);
        this.f27258D = resources.getDimensionPixelSize(2131166070);
        this.f27259E = resources.getDimensionPixelSize(2131166047);
    }

    @Override // p000.AbstractC10214ay1
    /* renamed from: m */
    public final void mo10491m() {
        C6746iE c6746iE = new C6746iE();
        c6746iE.m30264b(this);
        HashMap hashMap = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != 2131362072 && !"skip".equals(childAt.getTag())) {
                int i2 = (Integer) childAt.getTag(2131362310);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!hashMap.containsKey(i2)) {
                    hashMap.put(i2, new ArrayList());
                }
                ((List) hashMap.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            List list = (List) entry.getValue();
            int round = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f21590r * 0.66f) : this.f21590r;
            Iterator it = list.iterator();
            float f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                Integer valueOf = Integer.valueOf(id);
                HashMap hashMap2 = c6746iE.f47003c;
                if (!hashMap2.containsKey(valueOf)) {
                    hashMap2.put(Integer.valueOf(id), new C6419dE());
                }
                C6482eE c6482eE = ((C6419dE) hashMap2.get(Integer.valueOf(id))).f43246d;
                c6482eE.f43961z = 2131362072;
                c6482eE.f43895A = round;
                c6482eE.f43896B = f;
                f += 360.0f / list.size();
            }
        }
        c6746iE.m30263a(this);
        setConstraintSet(null);
        requestLayout();
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f27268x;
            if (i3 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i3)).setVisibility(0);
            i3++;
        }
    }

    /* renamed from: n */
    public final void m16485n() {
        SparseArray sparseArray;
        Rect rect;
        RectF rectF;
        RectF rectF2 = this.f27264t.f27278g;
        float f = Float.MAX_VALUE;
        TextView textView = null;
        int i = 0;
        while (true) {
            sparseArray = this.f27268x;
            int size = sparseArray.size();
            rect = this.f27265u;
            rectF = this.f27266v;
            if (i >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float height = rectF.height() * rectF.width();
                if (height < f) {
                    textView = textView2;
                    f = height;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            TextView textView3 = (TextView) sparseArray.get(i2);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.f27267w);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f27270z, this.f27255A, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C13132sr2.m34438Q(1, this.f27260F.length, 1).f57279b);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        int length;
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f27268x;
            if (i3 >= sparseArray.size()) {
                i2 = -1;
                break;
            }
            TextView textView = (TextView) sparseArray.valueAt(i3);
            if (textView.isSelected()) {
                i2 = ((Integer) textView.getTag(2131362325)).intValue();
                break;
            }
            i3++;
        }
        if (!isShown() || i2 == -1) {
            return super.onKeyDown(i, keyEvent);
        }
        if (i != 66) {
            switch (i) {
                case 19:
                case 22:
                    length = (i2 + 1) % this.f27260F.length;
                    break;
                case 20:
                case 21:
                    String[] strArr = this.f27260F;
                    length = ((i2 - 1) + strArr.length) % strArr.length;
                    break;
                case 23:
                    break;
                default:
                    return super.onKeyDown(i, keyEvent);
            }
            if (length == i2) {
                return super.onKeyDown(i, keyEvent);
            }
            int i4 = (length / 12) + 1;
            ClockHandView clockHandView = this.f27264t;
            if (i4 != clockHandView.f27284m) {
                clockHandView.f27284m = i4;
                clockHandView.invalidate();
            }
            clockHandView.m16487b((length % 12) * 30.0f);
            m16485n();
            return true;
        }
        C2997e c2997e = this.f27263I;
        if (c2997e != null) {
            c2997e.f27291a.f27286q.isChecked();
        }
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        m16485n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int max = (int) (this.f27259E / Math.max(Math.max(this.f27257C / displayMetrics.heightPixels, this.f27258D / displayMetrics.widthPixels), 1.0f));
        if (View.MeasureSpec.getMode(i) != 0) {
            max = Math.min(max, View.MeasureSpec.getSize(i));
        }
        if (View.MeasureSpec.getMode(i2) != 0) {
            max = Math.min(max, View.MeasureSpec.getSize(i2));
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        ClockHandView clockHandView = this.f27264t;
        int i3 = ((max / 2) - clockHandView.f27275d) - this.f27256B;
        int i4 = this.f21590r;
        if (i3 != i4 && i3 != i4) {
            this.f21590r = i3;
            mo10491m();
            clockHandView.f27283l = this.f21590r;
            clockHandView.invalidate();
        }
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }
}
