package p000;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;

/* renamed from: VZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1427VZ extends InputConnectionWrapper {

    /* renamed from: a */
    public final EditText f16332a;

    /* renamed from: b */
    public final X81 f16333b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1427VZ(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        X81 x81 = new X81(20);
        this.f16332a = editText;
        this.f16333b = x81;
        if (C0972OZ.m5262d()) {
            C0972OZ.m5261a().m5269i(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.f16332a.getEditableText();
        this.f16333b.getClass();
        return X81.m8137o(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.f16332a.getEditableText();
        this.f16333b.getClass();
        return X81.m8137o(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
