package p000;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* renamed from: XZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1561XZ implements InputFilter {

    /* renamed from: a */
    public final TextView f17734a;

    /* renamed from: b */
    public RunnableC1496WZ f17735b;

    public C1561XZ(TextView textView) {
        this.f17734a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        TextView textView = this.f17734a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int m5264c = C0972OZ.m5261a().m5264c();
        if (m5264c != 0) {
            if (m5264c == 1) {
                if ((i4 == 0 && i3 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i != 0 || i2 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i, i2);
                }
                return C0972OZ.m5261a().m5267g(0, charSequence.length(), 0, charSequence);
            }
            if (m5264c != 3) {
                return charSequence;
            }
        }
        C0972OZ m5261a = C0972OZ.m5261a();
        if (this.f17735b == null) {
            this.f17735b = new RunnableC1496WZ(textView, this);
        }
        m5261a.m5268h(this.f17735b);
        return charSequence;
    }
}
