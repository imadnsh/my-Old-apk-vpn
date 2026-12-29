package p000;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

/* renamed from: Kf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0717Kf extends C12894rP0 implements InterfaceC0848Mf {

    /* renamed from: C */
    public CharSequence f8093C;

    /* renamed from: D */
    public C0508Hf f8094D;

    /* renamed from: E */
    public final Rect f8095E;

    /* renamed from: F */
    public int f8096F;

    /* renamed from: G */
    public final /* synthetic */ C0913Nf f8097G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0717Kf(C0913Nf c0913Nf, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969875, 0);
        this.f8097G = c0913Nf;
        this.f8095E = new Rect();
        this.f56134o = c0913Nf;
        this.f56144y = true;
        this.f56145z.setFocusable(true);
        this.f56135p = new C0571If(this, 0);
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: e */
    public final CharSequence mo2751e() {
        return this.f8093C;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: g */
    public final void mo2753g(CharSequence charSequence) {
        this.f8093C = charSequence;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: i */
    public final void mo2755i(int i) {
        this.f8096F = i;
    }

    @Override // p000.InterfaceC0848Mf
    /* renamed from: j */
    public final void mo2756j(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        C8451xf c8451xf = this.f56145z;
        boolean isShowing = c8451xf.isShowing();
        m4157r();
        this.f56145z.setInputMethodMode(2);
        show();
        C0297EX c0297ex = this.f56122c;
        c0297ex.setChoiceMode(1);
        c0297ex.setTextDirection(i);
        c0297ex.setTextAlignment(i2);
        C0913Nf c0913Nf = this.f8097G;
        int selectedItemPosition = c0913Nf.getSelectedItemPosition();
        C0297EX c0297ex2 = this.f56122c;
        if (c8451xf.isShowing() && c0297ex2 != null) {
            c0297ex2.setListSelectionHidden(false);
            c0297ex2.setSelection(selectedItemPosition);
            if (c0297ex2.getChoiceMode() != 0) {
                c0297ex2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = c0913Nf.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0306Ef viewTreeObserverOnGlobalLayoutListenerC0306Ef = new ViewTreeObserverOnGlobalLayoutListenerC0306Ef(this, 1);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0306Ef);
        this.f56145z.setOnDismissListener(new C0646Jf(this, viewTreeObserverOnGlobalLayoutListenerC0306Ef));
    }

    @Override // p000.C12894rP0, p000.InterfaceC0848Mf
    /* renamed from: l */
    public final void mo2758l(ListAdapter listAdapter) {
        super.mo2758l(listAdapter);
        this.f8094D = (C0508Hf) listAdapter;
    }

    /* renamed from: r */
    public final void m4157r() {
        int i;
        C0913Nf c0913Nf = this.f8097G;
        Rect rect = c0913Nf.f10365h;
        C8451xf c8451xf = this.f56145z;
        Drawable background = c8451xf.getBackground();
        if (background != null) {
            background.getPadding(rect);
            i = c0913Nf.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = c0913Nf.getPaddingLeft();
        int paddingRight = c0913Nf.getPaddingRight();
        int width = c0913Nf.getWidth();
        int i2 = c0913Nf.f10364g;
        if (i2 == -2) {
            int m5019a = c0913Nf.m5019a(this.f8094D, c8451xf.getBackground());
            int i3 = (c0913Nf.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (m5019a > i3) {
                m5019a = i3;
            }
            m33818q(Math.max(m5019a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            m33818q((width - paddingLeft) - paddingRight);
        } else {
            m33818q(i2);
        }
        this.f56125f = c0913Nf.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f56124e) - this.f8096F) + i : paddingLeft + this.f8096F + i;
    }
}
