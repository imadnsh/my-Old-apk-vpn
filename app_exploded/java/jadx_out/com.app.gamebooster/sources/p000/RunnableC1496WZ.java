package p000;

import android.os.Handler;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: WZ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1496WZ extends AbstractC0842MZ implements Runnable {

    /* renamed from: a */
    public final WeakReference f17017a;

    /* renamed from: b */
    public final WeakReference f17018b;

    public RunnableC1496WZ(TextView textView, C1561XZ c1561xz) {
        this.f17017a = new WeakReference(textView);
        this.f17018b = new WeakReference(c1561xz);
    }

    @Override // p000.AbstractC0842MZ
    /* renamed from: b */
    public final void mo2574b() {
        Handler handler;
        TextView textView = (TextView) this.f17017a.get();
        if (textView == null || (handler = textView.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f17017a.get();
        InputFilter inputFilter = (InputFilter) this.f17018b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C0972OZ m5261a = C0972OZ.m5261a();
                    if (text == null) {
                        length = 0;
                    } else {
                        m5261a.getClass();
                        length = text.length();
                    }
                    CharSequence m5267g = m5261a.m5267g(0, length, 0, text);
                    if (text == m5267g) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(m5267g);
                    int selectionEnd = Selection.getSelectionEnd(m5267g);
                    textView.setText(m5267g);
                    if (m5267g instanceof Spannable) {
                        Spannable spannable = (Spannable) m5267g;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}
