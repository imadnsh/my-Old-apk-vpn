package p000;

import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L82 extends C0134C2 {

    /* renamed from: d */
    public final TextInputLayout f8451d;

    public L82(TextInputLayout textInputLayout) {
        this.f8451d = textInputLayout;
    }

    @Override // p000.C0134C2
    /* renamed from: d */
    public final void mo990d(C1592Y2 c1592y2, View view) {
        CharSequence charSequence;
        CharSequence charSequence2;
        AccessibilityNodeInfo accessibilityNodeInfo = c1592y2.f18207a;
        this.f1542a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        TextInputLayout textInputLayout = this.f8451d;
        EditText editText = textInputLayout.getEditText();
        CharSequence text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence helperText = textInputLayout.getHelperText();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean isEmpty = TextUtils.isEmpty(text);
        boolean isEmpty2 = TextUtils.isEmpty(hint);
        boolean z = textInputLayout.f27242v0;
        boolean isEmpty3 = TextUtils.isEmpty(error);
        boolean z2 = (isEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String charSequence3 = !isEmpty2 ? hint.toString() : "";
        if (TextUtils.isEmpty(helperText)) {
            charSequence = error;
            charSequence2 = counterOverflowDescription;
        } else {
            C9504Pu0 c9504Pu0 = textInputLayout.f27219k;
            charSequence = error;
            charSequence2 = counterOverflowDescription;
            if (c9504Pu0.f12017o == 2 && c9504Pu0.f12027y != null && !TextUtils.isEmpty(c9504Pu0.f12025w)) {
                if (TextUtils.isEmpty(charSequence3)) {
                    charSequence3 = helperText.toString();
                } else {
                    charSequence3 = charSequence3 + ", " + ((Object) helperText);
                }
            }
        }
        LZ1 lz1 = textInputLayout.f27201b;
        C1634Yf c1634Yf = lz1.f8751b;
        if (c1634Yf.getVisibility() == 0) {
            accessibilityNodeInfo.setLabelFor(c1634Yf);
            accessibilityNodeInfo.setTraversalAfter(c1634Yf);
        } else {
            accessibilityNodeInfo.setTraversalAfter(lz1.f8753d);
        }
        if (!isEmpty) {
            c1592y2.m8379v(text);
        } else if (!TextUtils.isEmpty(charSequence3)) {
            c1592y2.m8379v(charSequence3);
            if (!z && placeholderText != null) {
                c1592y2.m8379v(charSequence3 + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            c1592y2.m8379v(placeholderText);
        }
        if (!TextUtils.isEmpty(charSequence3)) {
            accessibilityNodeInfo.setHintText(charSequence3);
            accessibilityNodeInfo.setShowingHintText(isEmpty);
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z2) {
            accessibilityNodeInfo.setError(!isEmpty3 ? charSequence : charSequence2);
        }
        textInputLayout.f27203c.m5799b().mo6053n(c1592y2);
    }

    @Override // p000.C0134C2
    /* renamed from: e */
    public final void mo991e(View view, AccessibilityEvent accessibilityEvent) {
        super.mo991e(view, accessibilityEvent);
        this.f8451d.f27203c.m5799b().mo6054o(accessibilityEvent);
    }
}
