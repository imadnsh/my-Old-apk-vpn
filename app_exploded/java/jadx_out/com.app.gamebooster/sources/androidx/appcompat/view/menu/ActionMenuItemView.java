package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import p000.AbstractC0267E3;
import p000.AbstractC10535cw1;
import p000.AbstractC13739wc2;
import p000.C0203D3;
import p000.C13566vZ0;
import p000.C1634Yf;
import p000.InterfaceC0742L3;
import p000.InterfaceC12424oZ0;
import p000.KZ0;
import p000.MenuC12588pZ0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ActionMenuItemView extends C1634Yf implements KZ0, View.OnClickListener, InterfaceC0742L3 {

    /* renamed from: h */
    public C13566vZ0 f20386h;

    /* renamed from: i */
    public CharSequence f20387i;

    /* renamed from: j */
    public Drawable f20388j;

    /* renamed from: k */
    public InterfaceC12424oZ0 f20389k;

    /* renamed from: l */
    public C0203D3 f20390l;

    /* renamed from: m */
    public AbstractC0267E3 f20391m;

    /* renamed from: n */
    public boolean f20392n;

    /* renamed from: o */
    public boolean f20393o;

    /* renamed from: p */
    public final int f20394p;

    /* renamed from: q */
    public int f20395q;

    /* renamed from: r */
    public final int f20396r;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f20392n = m9376g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42921c, 0, 0);
        this.f20394p = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f20396r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f20395q = -1;
        setSaveEnabled(false);
    }

    @Override // p000.InterfaceC0742L3
    /* renamed from: a */
    public final boolean mo2958a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p000.KZ0
    /* renamed from: b */
    public final void mo4152b(C13566vZ0 c13566vZ0) {
        this.f20386h = c13566vZ0;
        setIcon(c13566vZ0.getIcon());
        setTitle(c13566vZ0.getTitleCondensed());
        setId(c13566vZ0.f59115a);
        setVisibility(c13566vZ0.isVisible() ? 0 : 8);
        setEnabled(c13566vZ0.isEnabled());
        if (c13566vZ0.hasSubMenu() && this.f20390l == null) {
            this.f20390l = new C0203D3(this);
        }
    }

    @Override // p000.InterfaceC0742L3
    /* renamed from: c */
    public final boolean mo2959c() {
        return !TextUtils.isEmpty(getText()) && this.f20386h.getIcon() == null;
    }

    /* renamed from: g */
    public final boolean m9376g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p000.KZ0
    public C13566vZ0 getItemData() {
        return this.f20386h;
    }

    /* renamed from: h */
    public final void m9377h() {
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(this.f20387i);
        if (this.f20388j != null && ((this.f20386h.f59139y & 4) != 4 || (!this.f20392n && !this.f20393o))) {
            z = false;
        }
        boolean z3 = z2 & z;
        setText(z3 ? this.f20387i : null);
        CharSequence charSequence = this.f20386h.f59131q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z3 ? null : this.f20386h.f59119e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f20386h.f59132r;
        if (TextUtils.isEmpty(charSequence2)) {
            AbstractC13739wc2.m35482a(this, z3 ? null : this.f20386h.f59119e);
        } else {
            AbstractC13739wc2.m35482a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC12424oZ0 interfaceC12424oZ0 = this.f20389k;
        if (interfaceC12424oZ0 != null) {
            interfaceC12424oZ0.mo9378c(this.f20386h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f20392n = m9376g();
        m9377h();
    }

    @Override // p000.C1634Yf, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i3 = this.f20395q) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.f20394p;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i2);
        }
        if (!isEmpty || this.f20388j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f20388j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0203D3 c0203d3;
        if (this.f20386h.hasSubMenu() && (c0203d3 = this.f20390l) != null && c0203d3.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if (this.f20393o != z) {
            this.f20393o = z;
            C13566vZ0 c13566vZ0 = this.f20386h;
            if (c13566vZ0 != null) {
                MenuC12588pZ0 menuC12588pZ0 = c13566vZ0.f59128n;
                menuC12588pZ0.f54896k = true;
                menuC12588pZ0.m33305p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f20388j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f20396r;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        m9377h();
    }

    public void setItemInvoker(InterfaceC12424oZ0 interfaceC12424oZ0) {
        this.f20389k = interfaceC12424oZ0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.f20395q = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0267E3 abstractC0267E3) {
        this.f20391m = abstractC0267E3;
    }

    public void setTitle(CharSequence charSequence) {
        this.f20387i = charSequence;
        m9377h();
    }
}
