package p000;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;

/* renamed from: sf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C8115sf extends EditText implements InterfaceC11296he1 {

    /* renamed from: a */
    public final C1306Te f57123a;

    /* renamed from: b */
    public final C1370Uf f57124b;

    /* renamed from: c */
    public final C9568Qz0 f57125c;

    /* renamed from: d */
    public final P92 f57126d;

    /* renamed from: e */
    public final C9076Hw0 f57127e;

    /* renamed from: f */
    public C8052rf f57128f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8115sf(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 2130969073);
        AbstractC9899Xb2.m8229a(context);
        R92.m6255a(this, getContext());
        C1306Te c1306Te = new C1306Te(this);
        this.f57123a = c1306Te;
        c1306Te.m7047h(attributeSet, 2130969073);
        C1370Uf c1370Uf = new C1370Uf(this);
        this.f57124b = c1370Uf;
        c1370Uf.m7381f(attributeSet, 2130969073);
        c1370Uf.m7378b();
        C9568Qz0 c9568Qz0 = new C9568Qz0();
        c9568Qz0.f12837a = this;
        this.f57125c = c9568Qz0;
        this.f57126d = new P92();
        C9076Hw0 c9076Hw0 = new C9076Hw0((EditText) this);
        this.f57127e = c9076Hw0;
        c9076Hw0.mo1272H(attributeSet, 2130969073);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener m3339E = c9076Hw0.m3339E(keyListener);
        if (m3339E == keyListener) {
            return;
        }
        super.setKeyListener(m3339E);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
        super.setClickable(isClickable);
        super.setLongClickable(isLongClickable);
    }

    private C8052rf getSuperCaller() {
        if (this.f57128f == null) {
            this.f57128f = new C8052rf(this);
        }
        return this.f57128f;
    }

    @Override // p000.InterfaceC11296he1
    /* renamed from: a */
    public final C1406VE mo30089a(C1406VE c1406ve) {
        this.f57126d.getClass();
        return P92.m5544a(this, c1406ve);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1306Te c1306Te = this.f57123a;
        if (c1306Te != null) {
            c1306Te.m7040a();
        }
        C1370Uf c1370Uf = this.f57124b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC13032sC2.m34171Y(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1306Te c1306Te = this.f57123a;
        if (c1306Te != null) {
            return c1306Te.m7043d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1306Te c1306Te = this.f57123a;
        if (c1306Te != null) {
            return c1306Te.m7044e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f57124b.m7379d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f57124b.m7380e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C9568Qz0 c9568Qz0;
        if (Build.VERSION.SDK_INT >= 28 || (c9568Qz0 = this.f57125c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) c9568Qz0.f12838b;
        return textClassifier == null ? AbstractC0978Of.m5305a((TextView) c9568Qz0.f12837a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] m35849i;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f57124b.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 && onCreateInputConnection != null) {
            Cg2.m1327i0(editorInfo, getText());
        }
        AbstractC11621je0.m31649J(onCreateInputConnection, editorInfo, this);
        if (onCreateInputConnection != null && i <= 30 && (m35849i = AbstractC13935xn2.m35849i(this)) != null) {
            editorInfo.contentMimeTypes = m35849i;
            onCreateInputConnection = new C8914Ew0(onCreateInputConnection, new C7647m(this, 27));
        }
        return this.f57127e.m3342I(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean z = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && AbstractC13935xn2.m35849i(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = AbstractC0045Af.m261a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        InterfaceC1216SE interfaceC1216SE;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || AbstractC13935xn2.m35849i(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                interfaceC1216SE = new C0941O5(primaryClip, 1);
            } else {
                C1279TE c1279te = new C1279TE();
                c1279te.f14589b = primaryClip;
                c1279te.f14590c = 1;
                interfaceC1216SE = c1279te;
            }
            interfaceC1216SE.mo5154f(i == 16908322 ? 0 : 1);
            AbstractC13935xn2.m35853m(this, interfaceC1216SE.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1306Te c1306Te = this.f57123a;
        if (c1306Te != null) {
            c1306Te.m7049j();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1306Te c1306Te = this.f57123a;
        if (c1306Te != null) {
            c1306Te.m7050k(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f57124b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1370Uf c1370Uf = this.f57124b;
        if (c1370Uf != null) {
            c1370Uf.m7378b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC13032sC2.m34172Z(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f57127e.m3349P(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f57127e.m3339E(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1306Te c1306Te = this.f57123a;
        if (c1306Te != null) {
            c1306Te.m7053n(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1306Te c1306Te = this.f57123a;
        if (c1306Te != null) {
            c1306Te.m7054o(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1370Uf c1370Uf = this.f57124b;
        c1370Uf.m7383h(colorStateList);
        c1370Uf.m7378b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1370Uf c1370Uf = this.f57124b;
        c1370Uf.m7384i(mode);
        c1370Uf.m7378b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1370Uf c1370Uf = this.f57124b;
        if (c1370Uf != null) {
            c1370Uf.m7382g(i, context);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C9568Qz0 c9568Qz0;
        if (Build.VERSION.SDK_INT >= 28 || (c9568Qz0 = this.f57125c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            c9568Qz0.f12838b = textClassifier;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
