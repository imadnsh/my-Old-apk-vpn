package p000;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class P00 {

    /* renamed from: a */
    public final /* synthetic */ Q00 f11304a;

    public P00(Q00 q00) {
        this.f11304a = q00;
    }

    /* renamed from: a */
    public final void m5484a(TextInputLayout textInputLayout) {
        Q00 q00 = this.f11304a;
        O00 o00 = q00.f12143v;
        if (q00.f12140s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = q00.f12140s;
        if (editText != null) {
            editText.removeTextChangedListener(o00);
            if (q00.f12140s.getOnFocusChangeListener() == q00.m5799b().mo3704e()) {
                q00.f12140s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        q00.f12140s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(o00);
        }
        q00.m5799b().mo3707m(q00.f12140s);
        q00.m5808k(q00.m5799b());
    }
}
