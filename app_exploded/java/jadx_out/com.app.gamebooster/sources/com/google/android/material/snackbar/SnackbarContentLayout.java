package com.google.android.material.snackbar;

import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import p000.AbstractC7547kd;
import p000.AbstractC8978Ga2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* renamed from: a */
    public TextView f27166a;

    /* renamed from: b */
    public Button f27167b;

    /* renamed from: c */
    public Button f27168c;

    /* renamed from: d */
    public int f27169d;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        AbstractC8978Ga2.m2693e0(context, 2130969606, AbstractC7547kd.f51028b);
    }

    /* renamed from: a */
    public final boolean m16452a(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f27166a.getPaddingTop() == i2 && this.f27166a.getPaddingBottom() == i3) {
            return z;
        }
        TextView textView = this.f27166a;
        if (textView.isPaddingRelative()) {
            textView.setPaddingRelative(textView.getPaddingStart(), i2, textView.getPaddingEnd(), i3);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i2, textView.getPaddingRight(), i3);
        return true;
    }

    public Button getActionView() {
        return this.f27167b;
    }

    public Button getCloseView() {
        return this.f27168c;
    }

    public TextView getMessageView() {
        return this.f27166a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f27166a = (TextView) findViewById(2131362541);
        this.f27167b = (Button) findViewById(2131362540);
        this.f27168c = (Button) findViewById(2131362368);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(2131165333);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(2131165332);
        Layout layout = this.f27166a.getLayout();
        boolean z = layout != null && layout.getLineCount() > 1;
        if (!z || this.f27169d <= 0 || this.f27167b.getMeasuredWidth() <= this.f27169d) {
            if (!z) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m16452a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m16452a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setMaxInlineActionWidth(int i) {
        this.f27169d = i;
    }
}
