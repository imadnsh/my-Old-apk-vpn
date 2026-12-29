package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import p000.AbstractC13935xn2;
import p000.C6570fX;
import p000.HW0;
import p000.NW0;
import p000.Ow2;
import p000.R11;
import p000.Sk2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: a */
    public final boolean f27102a;

    /* renamed from: b */
    public Ow2 f27103b;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Sk2.m6776c(null);
        if (NW0.m4992k(R.attr.windowFullscreen, getContext())) {
            setNextFocusLeftId(2131361965);
            setNextFocusRightId(2131362082);
        }
        this.f27102a = NW0.m4992k(2130969649, getContext());
        AbstractC13935xn2.m35857q(this, new C6570fX(3));
    }

    /* renamed from: a */
    public final R11 m16443a() {
        return (R11) super.getAdapter();
    }

    /* renamed from: b */
    public final boolean m16444b(int i, boolean z) {
        Ow2 ow2;
        Ow2 ow22;
        int m6158a = z ? ((R11) super.getAdapter()).m6158a(i) : ((R11) super.getAdapter()).m6159b(i);
        if (m6158a != -1) {
            setSelection(m6158a);
            return true;
        }
        if (!z && (ow22 = this.f27103b) != null) {
            return HW0.m3214i((HW0) ow22.f11278a, false);
        }
        if (!z || (ow2 = this.f27103b) == null) {
            return true;
        }
        return HW0.m3214i((HW0) ow2.f11278a, true);
    }

    /* renamed from: c */
    public final boolean m16445c(int i) {
        R11 r11 = (R11) super.getAdapter();
        if (!r11.m6162e(i)) {
            long itemId = r11.getItemId(i);
            for (int i2 = 1; i2 < r11.f12862a.f12155d; i2++) {
                int i3 = i + i2;
                if ((i3 < R11.f12861e && r11.getItemId(i3) == itemId && r11.m6162e(i3)) || ((i3 = i - i2) >= 0 && r11.getItemId(i3) == itemId && r11.m6162e(i3))) {
                    i = i3;
                    break;
                }
            }
            i = -1;
        }
        if (i == -1) {
            return false;
        }
        setSelection(i);
        return true;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final ListAdapter getAdapter() {
        return (R11) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((R11) super.getAdapter()).notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        R11 r11 = (R11) super.getAdapter();
        r11.getClass();
        int max = Math.max(r11.m6160c(), getFirstVisiblePosition());
        int min = Math.min(r11.m6163f(), getLastVisiblePosition());
        r11.getItem(max);
        r11.getItem(min);
        throw null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        int m6159b;
        if (!z) {
            super.onFocusChanged(false, i, rect);
            return;
        }
        if (i == 33 || i == 1) {
            R11 r11 = (R11) super.getAdapter();
            m6159b = r11.m6159b(r11.m6163f() + 1);
        } else if (i == 130 || i == 2) {
            R11 r112 = (R11) super.getAdapter();
            m6159b = r112.m6158a(r112.m6160c() - 1);
        } else {
            m6159b = -1;
        }
        if (m6159b != -1) {
            setSelection(m6159b);
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1) {
            return super.onKeyDown(i, keyEvent);
        }
        boolean z = getLayoutDirection() == 1;
        if (i == 21) {
            return m16444b(selectedItemPosition, z);
        }
        if (i == 22) {
            return m16444b(selectedItemPosition, !z);
        }
        if (i == 61) {
            int m6159b = keyEvent.isShiftPressed() ? ((R11) super.getAdapter()).m6159b(selectedItemPosition) : ((R11) super.getAdapter()).m6158a(selectedItemPosition);
            if (m6159b == -1) {
                return false;
            }
            setSelection(m6159b);
            return true;
        }
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        R11 r11 = (R11) super.getAdapter();
        int selectedItemPosition2 = getSelectedItemPosition();
        if (selectedItemPosition2 == -1 || r11.m6162e(selectedItemPosition2)) {
            return true;
        }
        R11 r112 = (R11) super.getAdapter();
        if (!m16445c(selectedItemPosition2)) {
            if (19 != i) {
                if (i == 20) {
                    int numColumns = getNumColumns();
                    while (true) {
                        numColumns += selectedItemPosition2;
                        if (numColumns > r112.m6163f()) {
                            break;
                        }
                        if (m16445c(numColumns)) {
                            break;
                        }
                        selectedItemPosition2 = getNumColumns();
                    }
                }
                return false;
            }
            int numColumns2 = getNumColumns();
            while (true) {
                selectedItemPosition2 -= numColumns2;
                if (selectedItemPosition2 < r112.m6160c()) {
                    break;
                }
                if (m16445c(selectedItemPosition2)) {
                    break;
                }
                numColumns2 = getNumColumns();
            }
        }
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.f27102a) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public final void setSelection(int i) {
        super.setSelection(Math.max(i, ((R11) super.getAdapter()).m6158a(r0.m6160c() - 1)));
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: getAdapter, reason: avoid collision after fix types in other method */
    public final ListAdapter getAdapter2() {
        return (R11) super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof R11)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), R11.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
