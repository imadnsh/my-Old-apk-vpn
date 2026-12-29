package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* renamed from: dg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6448dg extends ToggleButton {

    /* renamed from: a */
    public final C1306Te f43515a;

    /* renamed from: b */
    public final C1370Uf f43516b;

    /* renamed from: c */
    public C8186tf f43517c;

    public C6448dg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        R92.m6255a(this, getContext());
        C1306Te c1306Te = new C1306Te(this);
        this.f43515a = c1306Te;
        c1306Te.m7047h(attributeSet, R.attr.buttonStyleToggle);
        C1370Uf c1370Uf = new C1370Uf(this);
        this.f43516b = c1370Uf;
        c1370Uf.m7381f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().m34676b(attributeSet, R.attr.buttonStyleToggle);
    }

    private C8186tf getEmojiTextViewHelper() {
        if (this.f43517c == null) {
            this.f43517c = new C8186tf(this);
        }
        return this.f43517c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1306Te c1306Te = this.f43515a;
        if (c1306Te != null) {
            c1306Te.m7040a();
        }
        C1370Uf c1370Uf = this.f43516b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1306Te c1306Te = this.f43515a;
        if (c1306Te != null) {
            return c1306Te.m7043d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1306Te c1306Te = this.f43515a;
        if (c1306Te != null) {
            return c1306Te.m7044e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f43516b.m7379d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f43516b.m7380e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m34677c(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1306Te c1306Te = this.f43515a;
        if (c1306Te != null) {
            c1306Te.m7049j();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1306Te c1306Te = this.f43515a;
        if (c1306Te != null) {
            c1306Te.m7050k(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f43516b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f43516b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().m34678d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m34675a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1306Te c1306Te = this.f43515a;
        if (c1306Te != null) {
            c1306Te.m7053n(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1306Te c1306Te = this.f43515a;
        if (c1306Te != null) {
            c1306Te.m7054o(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1370Uf c1370Uf = this.f43516b;
        c1370Uf.m7383h(colorStateList);
        c1370Uf.m7378b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1370Uf c1370Uf = this.f43516b;
        c1370Uf.m7384i(mode);
        c1370Uf.m7378b();
    }
}
