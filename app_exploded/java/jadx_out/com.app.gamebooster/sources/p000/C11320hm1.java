package p000;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* renamed from: hm1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11320hm1 extends R00 {

    /* renamed from: e */
    public final int f46586e;

    /* renamed from: f */
    public EditText f46587f;

    /* renamed from: g */
    public final ViewOnClickListenerC7924pv f46588g;

    public C11320hm1(Q00 q00, int i) {
        super(q00);
        this.f46586e = 2131230957;
        this.f46588g = new ViewOnClickListenerC7924pv(this, 10);
        if (i != 0) {
            this.f46586e = i;
        }
    }

    @Override // p000.R00
    /* renamed from: b */
    public final void mo6154b() {
        m6156q();
    }

    @Override // p000.R00
    /* renamed from: c */
    public final int mo3702c() {
        return 2131952192;
    }

    @Override // p000.R00
    /* renamed from: d */
    public final int mo3703d() {
        return this.f46586e;
    }

    @Override // p000.R00
    /* renamed from: f */
    public final View.OnClickListener mo3705f() {
        return this.f46588g;
    }

    @Override // p000.R00
    /* renamed from: k */
    public final boolean mo6155k() {
        return true;
    }

    @Override // p000.R00
    /* renamed from: l */
    public final boolean mo6052l() {
        EditText editText = this.f46587f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // p000.R00
    /* renamed from: m */
    public final void mo3707m(EditText editText) {
        this.f46587f = editText;
        m6156q();
    }

    @Override // p000.R00
    /* renamed from: r */
    public final void mo3709r() {
        EditText editText = this.f46587f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f46587f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // p000.R00
    /* renamed from: s */
    public final void mo3710s() {
        EditText editText = this.f46587f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
