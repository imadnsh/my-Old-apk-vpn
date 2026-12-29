package p000;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import java.util.ArrayList;

/* renamed from: Tu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1322Tu {

    /* renamed from: a */
    public final ArrayList f15067a;

    /* renamed from: b */
    public final ArrayList f15068b;

    /* renamed from: c */
    public final StringBuilder f15069c;

    /* renamed from: d */
    public int f15070d;

    /* renamed from: e */
    public int f15071e;

    /* renamed from: f */
    public int f15072f;

    /* renamed from: g */
    public int f15073g;

    /* renamed from: h */
    public int f15074h;

    public C1322Tu(int i, int i2) {
        ArrayList arrayList = new ArrayList();
        this.f15067a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f15068b = arrayList2;
        StringBuilder sb = new StringBuilder();
        this.f15069c = sb;
        this.f15073g = i;
        arrayList.clear();
        arrayList2.clear();
        sb.setLength(0);
        this.f15070d = 15;
        this.f15071e = 0;
        this.f15072f = 0;
        this.f15074h = i2;
    }

    /* renamed from: a */
    public final void m7159a(char c) {
        StringBuilder sb = this.f15069c;
        if (sb.length() < 32) {
            sb.append(c);
        }
    }

    /* renamed from: b */
    public final void m7160b() {
        StringBuilder sb = this.f15069c;
        int length = sb.length();
        if (length > 0) {
            sb.delete(length - 1, length);
            ArrayList arrayList = this.f15067a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C1258Su c1258Su = (C1258Su) arrayList.get(size);
                int i = c1258Su.f14220c;
                if (i != length) {
                    return;
                }
                c1258Su.f14220c = i - 1;
            }
        }
    }

    /* renamed from: c */
    public final Cue m7161c(int i) {
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f15068b;
            if (i2 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i2));
            spannableStringBuilder.append('\n');
            i2++;
        }
        spannableStringBuilder.append((CharSequence) m7162d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i3 = this.f15071e + this.f15072f;
        int length = (32 - i3) - spannableStringBuilder.length();
        int i4 = i3 - length;
        if (i == Integer.MIN_VALUE) {
            i = (this.f15073g != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.f15073g != 2 || i4 <= 0) ? 0 : 2 : 1;
        }
        if (i != 1) {
            if (i == 2) {
                i3 = 32 - length;
            }
            f = ((i3 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f = 0.5f;
        }
        int i5 = this.f15070d;
        if (i5 > 7) {
            i5 -= 17;
        } else if (this.f15073g == 1) {
            i5 -= this.f15074h - 1;
        }
        return new Cue.Builder().setText(spannableStringBuilder).setTextAlignment(Layout.Alignment.ALIGN_NORMAL).setLine(i5, 1).setPosition(f).setPositionAnchor(i).build();
    }

    /* renamed from: d */
    public final SpannableString m7162d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f15069c);
        int length = spannableStringBuilder.length();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.f15067a;
            if (i5 >= arrayList.size()) {
                break;
            }
            C1258Su c1258Su = (C1258Su) arrayList.get(i5);
            boolean z2 = c1258Su.f14219b;
            int i7 = c1258Su.f14218a;
            if (i7 != 8) {
                boolean z3 = i7 == 7;
                if (i7 != 7) {
                    i4 = C1385Uu.f15827B[i7];
                }
                z = z3;
            }
            int i8 = c1258Su.f14220c;
            i5++;
            if (i8 != (i5 < arrayList.size() ? ((C1258Su) arrayList.get(i5)).f14220c : length)) {
                if (i != -1 && !z2) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i, i8, 33);
                    i = -1;
                } else if (i == -1 && z2) {
                    i = i8;
                }
                if (i2 != -1 && !z) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i2, i8, 33);
                    i2 = -1;
                } else if (i2 == -1 && z) {
                    i2 = i8;
                }
                if (i4 != i3) {
                    if (i3 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, i8, 33);
                    }
                    i3 = i4;
                    i6 = i8;
                }
            }
        }
        if (i != -1 && i != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, length, 33);
        }
        if (i2 != -1 && i2 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i2, length, 33);
        }
        if (i6 != length && i3 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i6, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    /* renamed from: e */
    public final boolean m7163e() {
        return this.f15067a.isEmpty() && this.f15068b.isEmpty() && this.f15069c.length() == 0;
    }
}
