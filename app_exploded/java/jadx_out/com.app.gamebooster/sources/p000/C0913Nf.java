package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* renamed from: Nf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C0913Nf extends Spinner {

    /* renamed from: i */
    public static final int[] f10357i = {R.attr.spinnerMode};

    /* renamed from: a */
    public final C1306Te f10358a;

    /* renamed from: b */
    public final Context f10359b;

    /* renamed from: c */
    public final C0242Df f10360c;

    /* renamed from: d */
    public SpinnerAdapter f10361d;

    /* renamed from: e */
    public final boolean f10362e;

    /* renamed from: f */
    public final InterfaceC0848Mf f10363f;

    /* renamed from: g */
    public int f10364g;

    /* renamed from: h */
    public final Rect f10365h;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if (r7 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0913Nf(android.content.Context r13, android.util.AttributeSet r14) {
        /*
            r12 = this;
            r0 = 2130969875(0x7f040513, float:1.7548444E38)
            r12.<init>(r13, r14, r0)
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r12.f10365h = r1
            android.content.Context r1 = r12.getContext()
            p000.R92.m6255a(r12, r1)
            r1 = 0
            int[] r2 = p000.AbstractC10535cw1.f42940v
            pI1 r3 = p000.C12555pI1.m33194n(r0, r1, r13, r14, r2)
            java.lang.Object r4 = r3.f54707c
            android.content.res.TypedArray r4 = (android.content.res.TypedArray) r4
            Te r5 = new Te
            r5.<init>(r12)
            r12.f10358a = r5
            r5 = 4
            int r5 = r4.getResourceId(r5, r1)
            if (r5 == 0) goto L35
            vF r6 = new vF
            r6.<init>(r13, r5)
            r12.f10359b = r6
            goto L37
        L35:
            r12.f10359b = r13
        L37:
            r5 = -1
            r6 = 0
            int[] r7 = p000.C0913Nf.f10357i     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            android.content.res.TypedArray r7 = r13.obtainStyledAttributes(r14, r7, r0, r1)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            boolean r8 = r7.hasValue(r1)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4e
            if (r8 == 0) goto L50
            int r5 = r7.getInt(r1, r1)     // Catch: java.lang.Throwable -> L4a java.lang.Exception -> L4e
            goto L50
        L4a:
            r13 = move-exception
            r6 = r7
            goto Ld5
        L4e:
            r8 = move-exception
            goto L59
        L50:
            r7.recycle()
            goto L63
        L54:
            r13 = move-exception
            goto Ld5
        L57:
            r8 = move-exception
            r7 = r6
        L59:
            java.lang.String r9 = "AppCompatSpinner"
            java.lang.String r10 = "Could not read android:spinnerMode"
            android.util.Log.i(r9, r10, r8)     // Catch: java.lang.Throwable -> L4a
            if (r7 == 0) goto L63
            goto L50
        L63:
            r7 = 2
            r8 = 1
            if (r5 == 0) goto L9d
            if (r5 == r8) goto L6a
            goto Laa
        L6a:
            Kf r5 = new Kf
            android.content.Context r9 = r12.f10359b
            r5.<init>(r12, r9, r14)
            android.content.Context r9 = r12.f10359b
            pI1 r2 = p000.C12555pI1.m33194n(r0, r1, r9, r14, r2)
            java.lang.Object r9 = r2.f54707c
            android.content.res.TypedArray r9 = (android.content.res.TypedArray) r9
            r10 = 3
            r11 = -2
            int r9 = r9.getLayoutDimension(r10, r11)
            r12.f10364g = r9
            android.graphics.drawable.Drawable r9 = r2.m33197h(r8)
            r5.m33817n(r9)
            java.lang.String r7 = r4.getString(r7)
            r5.f8093C = r7
            r2.m33204p()
            r12.f10363f = r5
            Df r2 = new Df
            r2.<init>(r12, r12, r5)
            r12.f10360c = r2
            goto Laa
        L9d:
            Gf r2 = new Gf
            r2.<init>(r12)
            r12.f10363f = r2
            java.lang.String r5 = r4.getString(r7)
            r2.f5165c = r5
        Laa:
            java.lang.CharSequence[] r1 = r4.getTextArray(r1)
            if (r1 == 0) goto Lc1
            android.widget.ArrayAdapter r2 = new android.widget.ArrayAdapter
            r4 = 17367048(0x1090008, float:2.5162948E-38)
            r2.<init>(r13, r4, r1)
            r13 = 2131559732(0x7f0d0534, float:1.8744816E38)
            r2.setDropDownViewResource(r13)
            r12.setAdapter(r2)
        Lc1:
            r3.m33204p()
            r12.f10362e = r8
            android.widget.SpinnerAdapter r13 = r12.f10361d
            if (r13 == 0) goto Lcf
            r12.setAdapter(r13)
            r12.f10361d = r6
        Lcf:
            Te r13 = r12.f10358a
            r13.m7047h(r14, r0)
            return
        Ld5:
            if (r6 == 0) goto Lda
            r6.recycle()
        Lda:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0913Nf.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* renamed from: a */
    public final int m5019a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i2 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i2;
        }
        Rect rect = this.f10365h;
        drawable.getPadding(rect);
        return rect.left + rect.right + i2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1306Te c1306Te = this.f10358a;
        if (c1306Te != null) {
            c1306Te.m7040a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        return interfaceC0848Mf != null ? interfaceC0848Mf.mo2749b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        return interfaceC0848Mf != null ? interfaceC0848Mf.mo2757k() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f10363f != null ? this.f10364g : super.getDropDownWidth();
    }

    public final InterfaceC0848Mf getInternalPopup() {
        return this.f10363f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        return interfaceC0848Mf != null ? interfaceC0848Mf.mo2752f() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f10359b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        return interfaceC0848Mf != null ? interfaceC0848Mf.mo2751e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1306Te c1306Te = this.f10358a;
        if (c1306Te != null) {
            return c1306Te.m7043d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1306Te c1306Te = this.f10358a;
        if (c1306Te != null) {
            return c1306Te.m7044e();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        if (interfaceC0848Mf == null || !interfaceC0848Mf.mo2748a()) {
            return;
        }
        interfaceC0848Mf.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f10363f == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m5019a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0783Lf c0783Lf = (C0783Lf) parcelable;
        super.onRestoreInstanceState(c0783Lf.getSuperState());
        if (!c0783Lf.f8803a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0306Ef(this, 0));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0783Lf c0783Lf = new C0783Lf(super.onSaveInstanceState());
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        c0783Lf.f8803a = interfaceC0848Mf != null && interfaceC0848Mf.mo2748a();
        return c0783Lf;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0242Df c0242Df = this.f10360c;
        if (c0242Df == null || !c0242Df.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        if (interfaceC0848Mf == null) {
            return super.performClick();
        }
        if (interfaceC0848Mf.mo2748a()) {
            return true;
        }
        this.f10363f.mo2756j(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1306Te c1306Te = this.f10358a;
        if (c1306Te != null) {
            c1306Te.m7049j();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1306Te c1306Te = this.f10358a;
        if (c1306Te != null) {
            c1306Te.m7050k(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        if (interfaceC0848Mf == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            interfaceC0848Mf.mo2755i(i);
            interfaceC0848Mf.mo2750c(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        if (interfaceC0848Mf != null) {
            interfaceC0848Mf.mo2754h(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.f10363f != null) {
            this.f10364g = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        if (interfaceC0848Mf != null) {
            interfaceC0848Mf.mo2759n(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(AbstractC12602pe0.m33386y(i, getPopupContext()));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        if (interfaceC0848Mf != null) {
            interfaceC0848Mf.mo2753g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1306Te c1306Te = this.f10358a;
        if (c1306Te != null) {
            c1306Te.m7053n(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1306Te c1306Te = this.f10358a;
        if (c1306Te != null) {
            c1306Te.m7054o(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f10362e) {
            this.f10361d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC0848Mf interfaceC0848Mf = this.f10363f;
        if (interfaceC0848Mf != null) {
            Context context = this.f10359b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C0508Hf c0508Hf = new C0508Hf();
            c0508Hf.f5926a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c0508Hf.f5927b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                AbstractC0371Ff.m2328a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            interfaceC0848Mf.mo2758l(c0508Hf);
        }
    }
}
