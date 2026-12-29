package p000;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SX1 extends SpannableStringBuilder {

    /* renamed from: a */
    public final Class f13960a;

    /* renamed from: b */
    public final ArrayList f13961b;

    public SX1(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f13961b = new ArrayList();
        AbstractC12776qh2.m33656q(cls, "watcherClass cannot be null");
        this.f13960a = cls;
    }

    /* renamed from: a */
    public final void m6738a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f13961b;
            if (i >= arrayList.size()) {
                return;
            }
            ((RX1) arrayList.get(i)).f13204b.incrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* renamed from: b */
    public final void m6739b() {
        m6742e();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f13961b;
            if (i >= arrayList.size()) {
                return;
            }
            ((RX1) arrayList.get(i)).onTextChanged(this, 0, length(), length());
            i++;
        }
    }

    /* renamed from: c */
    public final RX1 m6740c(Object obj) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f13961b;
            if (i >= arrayList.size()) {
                return null;
            }
            RX1 rx1 = (RX1) arrayList.get(i);
            if (rx1.f13203a == obj) {
                return rx1;
            }
            i++;
        }
    }

    /* renamed from: d */
    public final boolean m6741d(Object obj) {
        if (obj != null) {
            return this.f13960a == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    /* renamed from: e */
    public final void m6742e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f13961b;
            if (i >= arrayList.size()) {
                return;
            }
            ((RX1) arrayList.get(i)).f13204b.decrementAndGet();
            i++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        RX1 m6740c;
        if (m6741d(obj) && (m6740c = m6740c(obj)) != null) {
            obj = m6740c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        RX1 m6740c;
        if (m6741d(obj) && (m6740c = m6740c(obj)) != null) {
            obj = m6740c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        RX1 m6740c;
        if (m6741d(obj) && (m6740c = m6740c(obj)) != null) {
            obj = m6740c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        if (this.f13960a != cls) {
            return super.getSpans(i, i2, cls);
        }
        RX1[] rx1Arr = (RX1[]) super.getSpans(i, i2, RX1.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, rx1Arr.length);
        for (int i3 = 0; i3 < rx1Arr.length; i3++) {
            objArr[i3] = rx1Arr[i3].f13203a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        if (cls == null || this.f13960a == cls) {
            cls = RX1.class;
        }
        return super.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        RX1 rx1;
        if (m6741d(obj)) {
            rx1 = m6740c(obj);
            if (rx1 != null) {
                obj = rx1;
            }
        } else {
            rx1 = null;
        }
        super.removeSpan(obj);
        if (rx1 != null) {
            this.f13961b.remove(rx1);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence) {
        replace(i, i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        if (m6741d(obj)) {
            RX1 rx1 = new RX1(obj);
            this.f13961b.add(rx1);
            obj = rx1;
        }
        super.setSpan(obj, i, i2, i3);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return new SX1(this.f13960a, this, i, i2);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i, int i2) {
        super.delete(i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence) {
        super.insert(i, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        replace(i, i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence) {
        m6738a();
        super.replace(i, i2, charSequence);
        m6742e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i, CharSequence charSequence, int i2, int i3) {
        super.insert(i, charSequence, i2, i3);
        return this;
    }

    public SX1(Class cls, SX1 sx1, int i, int i2) {
        super(sx1, i, i2);
        this.f13961b = new ArrayList();
        AbstractC12776qh2.m33656q(cls, "watcherClass cannot be null");
        this.f13960a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        m6738a();
        super.replace(i, i2, charSequence, i3, i4);
        m6742e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        super.append(charSequence, i, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i) {
        super.append(charSequence, obj, i);
        return this;
    }
}
