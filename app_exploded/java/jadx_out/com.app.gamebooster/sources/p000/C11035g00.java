package p000;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* renamed from: g00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11035g00 implements TextWatcher {

    /* renamed from: a */
    public final EditText f45331a;

    /* renamed from: b */
    public RunnableC10872f00 f45332b;

    /* renamed from: c */
    public boolean f45333c = true;

    public C11035g00(EditText editText) {
        this.f45331a = editText;
    }

    /* renamed from: a */
    public static void m29678a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0972OZ m5261a = C0972OZ.m5261a();
            if (editableText == null) {
                length = 0;
            } else {
                m5261a.getClass();
                length = editableText.length();
            }
            m5261a.m5267g(0, length, 0, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.f45331a;
        if (!editText.isInEditMode() && this.f45333c && C0972OZ.m5262d() && i2 <= i3 && (charSequence instanceof Spannable)) {
            int m5264c = C0972OZ.m5261a().m5264c();
            if (m5264c != 0) {
                if (m5264c == 1) {
                    C0972OZ.m5261a().m5267g(i, i3 + i, 0, (Spannable) charSequence);
                    return;
                } else if (m5264c != 3) {
                    return;
                }
            }
            C0972OZ m5261a = C0972OZ.m5261a();
            if (this.f45332b == null) {
                this.f45332b = new RunnableC10872f00(editText);
            }
            m5261a.m5268h(this.f45332b);
        }
    }
}
