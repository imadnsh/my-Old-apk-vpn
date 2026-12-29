package p000;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.MultiAutoCompleteTextView;

/* renamed from: wf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8382wf extends MultiAutoCompleteTextView {

    /* renamed from: d */
    public static final int[] f59844d = {R.attr.popupBackground};

    /* renamed from: a */
    public final C1306Te f59845a;

    /* renamed from: b */
    public final C1370Uf f59846b;

    /* renamed from: c */
    public final C9076Hw0 f59847c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8382wf(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968654);
        AbstractC9899Xb2.m8229a(context);
        R92.m6255a(this, getContext());
        C12555pI1 m33194n = C12555pI1.m33194n(2130968654, 0, getContext(), attributeSet, f59844d);
        if (((TypedArray) m33194n.f54707c).hasValue(0)) {
            setDropDownBackgroundDrawable(m33194n.m33197h(0));
        }
        m33194n.m33204p();
        C1306Te c1306Te = new C1306Te(this);
        this.f59845a = c1306Te;
        c1306Te.m7047h(attributeSet, 2130968654);
        C1370Uf c1370Uf = new C1370Uf(this);
        this.f59846b = c1370Uf;
        c1370Uf.m7381f(attributeSet, 2130968654);
        c1370Uf.m7378b();
        C9076Hw0 c9076Hw0 = new C9076Hw0((EditText) this);
        this.f59847c = c9076Hw0;
        c9076Hw0.mo1272H(attributeSet, 2130968654);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener m3339E = c9076Hw0.m3339E(keyListener);
        if (m3339E == keyListener) {
            return;
        }
        super.setKeyListener(m3339E);
        setRawInputType(inputType);
        setFocusable(isFocusable);
        setClickable(isClickable);
        setLongClickable(isLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1306Te c1306Te = this.f59845a;
        if (c1306Te != null) {
            c1306Te.m7040a();
        }
        C1370Uf c1370Uf = this.f59846b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1306Te c1306Te = this.f59845a;
        if (c1306Te != null) {
            return c1306Te.m7043d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1306Te c1306Te = this.f59845a;
        if (c1306Te != null) {
            return c1306Te.m7044e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f59846b.m7379d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f59846b.m7380e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC11621je0.m31649J(onCreateInputConnection, editorInfo, this);
        return this.f59847c.m3342I(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1306Te c1306Te = this.f59845a;
        if (c1306Te != null) {
            c1306Te.m7049j();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1306Te c1306Te = this.f59845a;
        if (c1306Te != null) {
            c1306Te.m7050k(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f59846b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f59846b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f59847c.m3349P(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f59847c.m3339E(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1306Te c1306Te = this.f59845a;
        if (c1306Te != null) {
            c1306Te.m7053n(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1306Te c1306Te = this.f59845a;
        if (c1306Te != null) {
            c1306Te.m7054o(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1370Uf c1370Uf = this.f59846b;
        c1370Uf.m7383h(colorStateList);
        c1370Uf.m7378b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1370Uf c1370Uf = this.f59846b;
        c1370Uf.m7384i(mode);
        c1370Uf.m7378b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1370Uf c1370Uf = this.f59846b;
        if (c1370Uf != null) {
            c1370Uf.m7382g(i, context);
        }
    }
}
