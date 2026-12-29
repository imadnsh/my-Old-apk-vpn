package p000;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J82 implements TextWatcher {

    /* renamed from: a */
    public int f6852a;

    /* renamed from: b */
    public final /* synthetic */ EditText f6853b;

    /* renamed from: c */
    public final /* synthetic */ TextInputLayout f6854c;

    public J82(TextInputLayout textInputLayout, EditText editText) {
        this.f6854c = textInputLayout;
        this.f6853b = editText;
        this.f6852a = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f6854c;
        textInputLayout.m16475w(!textInputLayout.f27176B0, false);
        if (textInputLayout.f27221l) {
            textInputLayout.m16468p(editable);
        }
        if (textInputLayout.f27237t) {
            textInputLayout.m16476x(editable);
        }
        EditText editText = this.f6853b;
        int lineCount = editText.getLineCount();
        int i = this.f6852a;
        if (lineCount != i) {
            if (lineCount < i) {
                int minimumHeight = editText.getMinimumHeight();
                int i2 = textInputLayout.f27240u0;
                if (minimumHeight != i2) {
                    editText.setMinimumHeight(i2);
                }
            }
            this.f6852a = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
