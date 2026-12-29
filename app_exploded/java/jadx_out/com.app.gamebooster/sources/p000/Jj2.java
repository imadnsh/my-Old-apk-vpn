package p000;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Jj2 implements Spannable {

    /* renamed from: a */
    public boolean f7363a = false;

    /* renamed from: b */
    public Spannable f7364b;

    public Jj2(Spannable spannable) {
        this.f7364b = spannable;
    }

    /* renamed from: a */
    public final void m3877a() {
        Spannable spannable = this.f7364b;
        if (!this.f7363a) {
            if ((Build.VERSION.SDK_INT < 28 ? new C10737e91() : new Ij2()).mo3661l(spannable)) {
                this.f7364b = new SpannableString(spannable);
            }
        }
        this.f7363a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f7364b.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f7364b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f7364b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f7364b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f7364b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f7364b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.f7364b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f7364b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.f7364b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        m3877a();
        this.f7364b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        m3877a();
        this.f7364b.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f7364b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f7364b.toString();
    }
}
