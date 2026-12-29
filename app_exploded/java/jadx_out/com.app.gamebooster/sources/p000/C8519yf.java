package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* renamed from: yf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8519yf extends RadioButton implements InterfaceC10007Zb2 {

    /* renamed from: a */
    public final C1631Ye f61315a;

    /* renamed from: b */
    public final C1306Te f61316b;

    /* renamed from: c */
    public final C1370Uf f61317c;

    /* renamed from: d */
    public C8186tf f61318d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8519yf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130969738);
        AbstractC9899Xb2.m8229a(context);
        R92.m6255a(this, getContext());
        C1631Ye c1631Ye = new C1631Ye(this, 1);
        this.f61315a = c1631Ye;
        c1631Ye.m8653g(attributeSet, 2130969738);
        C1306Te c1306Te = new C1306Te(this);
        this.f61316b = c1306Te;
        c1306Te.m7047h(attributeSet, 2130969738);
        C1370Uf c1370Uf = new C1370Uf(this);
        this.f61317c = c1370Uf;
        c1370Uf.m7381f(attributeSet, 2130969738);
        getEmojiTextViewHelper().m34676b(attributeSet, 2130969738);
    }

    private C8186tf getEmojiTextViewHelper() {
        if (this.f61318d == null) {
            this.f61318d = new C8186tf(this);
        }
        return this.f61318d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1306Te c1306Te = this.f61316b;
        if (c1306Te != null) {
            c1306Te.m7040a();
        }
        C1370Uf c1370Uf = this.f61317c;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1306Te c1306Te = this.f61316b;
        if (c1306Te != null) {
            return c1306Te.m7043d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1306Te c1306Te = this.f61316b;
        if (c1306Te != null) {
            return c1306Te.m7044e();
        }
        return null;
    }

    @Override // p000.InterfaceC10007Zb2
    public ColorStateList getSupportButtonTintList() {
        C1631Ye c1631Ye = this.f61315a;
        if (c1631Ye != null) {
            return (ColorStateList) c1631Ye.f18706b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C1631Ye c1631Ye = this.f61315a;
        if (c1631Ye != null) {
            return (PorterDuff.Mode) c1631Ye.f18707c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f61317c.m7379d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f61317c.m7380e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().m34677c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1306Te c1306Te = this.f61316b;
        if (c1306Te != null) {
            c1306Te.m7049j();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1306Te c1306Te = this.f61316b;
        if (c1306Te != null) {
            c1306Te.m7050k(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C1631Ye c1631Ye = this.f61315a;
        if (c1631Ye != null) {
            if (c1631Ye.f18710f) {
                c1631Ye.f18710f = false;
            } else {
                c1631Ye.f18710f = true;
                c1631Ye.m8647a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f61317c;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f61317c;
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
        C1306Te c1306Te = this.f61316b;
        if (c1306Te != null) {
            c1306Te.m7053n(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1306Te c1306Te = this.f61316b;
        if (c1306Te != null) {
            c1306Te.m7054o(mode);
        }
    }

    @Override // p000.InterfaceC10007Zb2
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C1631Ye c1631Ye = this.f61315a;
        if (c1631Ye != null) {
            c1631Ye.f18706b = colorStateList;
            c1631Ye.f18708d = true;
            c1631Ye.m8647a();
        }
    }

    @Override // p000.InterfaceC10007Zb2
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C1631Ye c1631Ye = this.f61315a;
        if (c1631Ye != null) {
            c1631Ye.f18707c = mode;
            c1631Ye.f18709e = true;
            c1631Ye.m8647a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1370Uf c1370Uf = this.f61317c;
        c1370Uf.m7383h(colorStateList);
        c1370Uf.m7378b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1370Uf c1370Uf = this.f61317c;
        c1370Uf.m7384i(mode);
        c1370Uf.m7378b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }
}
