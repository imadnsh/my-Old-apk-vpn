package p000;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y82 {

    /* renamed from: a */
    public final TextPaint f18288a;

    /* renamed from: b */
    public final TextUtils.TruncateAt f18289b;

    /* renamed from: c */
    public final boolean f18290c;

    /* renamed from: d */
    public final boolean f18291d;

    /* renamed from: e */
    public C1774aj f18292e;

    /* renamed from: f */
    public final Layout f18293f;

    /* renamed from: g */
    public final int f18294g;

    /* renamed from: h */
    public final int f18295h;

    /* renamed from: i */
    public final int f18296i;

    /* renamed from: j */
    public final float f18297j;

    /* renamed from: k */
    public final float f18298k;

    /* renamed from: l */
    public final boolean f18299l;

    /* renamed from: m */
    public final Paint.FontMetricsInt f18300m;

    /* renamed from: n */
    public final int f18301n;

    /* renamed from: o */
    public final C13055sO0[] f18302o;

    /* renamed from: p */
    public final Rect f18303p = new Rect();

    /* renamed from: q */
    public O02 f18304q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x032f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Y82(java.lang.CharSequence r22, float r23, android.text.TextPaint r24, int r25, android.text.TextUtils.TruncateAt r26, int r27, boolean r28, int r29, int r30, int r31, int r32, int r33, int r34, p000.C11738kJ0 r35) {
        /*
            Method dump skipped, instructions count: 849
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Y82.<init>(java.lang.CharSequence, float, android.text.TextPaint, int, android.text.TextUtils$TruncateAt, int, boolean, int, int, int, int, int, int, kJ0):void");
    }

    /* renamed from: a */
    public final int m8454a() {
        boolean z = this.f18291d;
        Layout layout = this.f18293f;
        return (z ? layout.getLineBottom(this.f18294g - 1) : layout.getHeight()) + this.f18295h + this.f18296i + this.f18301n;
    }

    /* renamed from: b */
    public final float m8455b(int i) {
        return i == this.f18294g + (-1) ? this.f18297j + this.f18298k : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: c */
    public final O02 m8456c() {
        O02 o02 = this.f18304q;
        if (o02 != null) {
            return o02;
        }
        O02 o022 = new O02();
        o022.f10593a = this.f18293f;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            int m35596H0 = AbstractC13814x12.m35596H0(((Layout) o022.f10593a).getText(), '\n', i, 4);
            i = m35596H0 < 0 ? ((Layout) o022.f10593a).getText().length() : m35596H0 + 1;
            arrayList.add(Integer.valueOf(i));
        } while (i < ((Layout) o022.f10593a).getText().length());
        o022.f10594b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        o022.f10595c = arrayList2;
        o022.f10596d = new boolean[((ArrayList) o022.f10594b).size()];
        ((ArrayList) o022.f10594b).size();
        this.f18304q = o022;
        return o022;
    }

    /* renamed from: d */
    public final float m8457d(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f18295h + ((i != this.f18294g + (-1) || (fontMetricsInt = this.f18300m) == null) ? this.f18293f.getLineBaseline(i) : m8460g(i) - fontMetricsInt.ascent);
    }

    /* renamed from: e */
    public final float m8458e(int i) {
        Paint.FontMetricsInt fontMetricsInt;
        int i2 = this.f18294g;
        int i3 = i2 - 1;
        Layout layout = this.f18293f;
        if (i != i3 || (fontMetricsInt = this.f18300m) == null) {
            return this.f18295h + layout.getLineBottom(i) + (i == i2 + (-1) ? this.f18296i : 0);
        }
        return layout.getLineBottom(i - 1) + fontMetricsInt.bottom;
    }

    /* renamed from: f */
    public final int m8459f(int i) {
        ThreadLocal threadLocal = AbstractC11064g92.f45403a;
        Layout layout = this.f18293f;
        return (layout.getEllipsisCount(i) <= 0 || this.f18289b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i) : layout.getText().length();
    }

    /* renamed from: g */
    public final float m8460g(int i) {
        return this.f18293f.getLineTop(i) + (i == 0 ? 0 : this.f18295h);
    }

    /* renamed from: h */
    public final float m8461h(int i, boolean z) {
        return m8455b(this.f18293f.getLineForOffset(i)) + m8456c().m5095d(i, true, z);
    }

    /* renamed from: i */
    public final float m8462i(int i, boolean z) {
        return m8455b(this.f18293f.getLineForOffset(i)) + m8456c().m5095d(i, false, z);
    }

    /* renamed from: j */
    public final C1774aj m8463j() {
        C1774aj c1774aj = this.f18292e;
        if (c1774aj != null) {
            return c1774aj;
        }
        Layout layout = this.f18293f;
        C1774aj c1774aj2 = new C1774aj(layout.getText(), layout.getText().length(), this.f18288a.getTextLocale());
        this.f18292e = c1774aj2;
        return c1774aj2;
    }
}
