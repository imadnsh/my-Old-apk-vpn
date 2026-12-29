package p000;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* renamed from: tf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8186tf {

    /* renamed from: a */
    public final TextView f57878a;

    /* renamed from: b */
    public final Ow2 f57879b;

    public C8186tf(TextView textView) {
        this.f57878a = textView;
        Ow2 ow2 = new Ow2();
        ow2.f11278a = new C10709e00(textView);
        this.f57879b = ow2;
    }

    /* renamed from: a */
    public final InputFilter[] m34675a(InputFilter[] inputFilterArr) {
        return ((AbstractC11188gw2) this.f57879b.f11278a).mo28630y(inputFilterArr);
    }

    /* renamed from: b */
    public final void m34676b(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.f57878a.getContext().obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42927i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            m34678d(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: c */
    public final void m34677c(boolean z) {
        ((AbstractC11188gw2) this.f57879b.f11278a).mo28627T(z);
    }

    /* renamed from: d */
    public final void m34678d(boolean z) {
        ((AbstractC11188gw2) this.f57879b.f11278a).mo28628V(z);
    }
}
