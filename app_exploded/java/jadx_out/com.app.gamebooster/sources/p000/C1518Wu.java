package p000;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* renamed from: Wu */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1518Wu {

    /* renamed from: A */
    public static final boolean[] f17240A;

    /* renamed from: B */
    public static final int[] f17241B;

    /* renamed from: C */
    public static final int[] f17242C;

    /* renamed from: D */
    public static final int[] f17243D;

    /* renamed from: E */
    public static final int[] f17244E;

    /* renamed from: v */
    public static final int f17245v = m8036c(2, 2, 2, 0);

    /* renamed from: w */
    public static final int f17246w;

    /* renamed from: x */
    public static final int[] f17247x;

    /* renamed from: y */
    public static final int[] f17248y;

    /* renamed from: z */
    public static final int[] f17249z;

    /* renamed from: a */
    public final ArrayList f17250a = new ArrayList();

    /* renamed from: b */
    public final SpannableStringBuilder f17251b = new SpannableStringBuilder();

    /* renamed from: c */
    public boolean f17252c;

    /* renamed from: d */
    public boolean f17253d;

    /* renamed from: e */
    public int f17254e;

    /* renamed from: f */
    public boolean f17255f;

    /* renamed from: g */
    public int f17256g;

    /* renamed from: h */
    public int f17257h;

    /* renamed from: i */
    public int f17258i;

    /* renamed from: j */
    public int f17259j;

    /* renamed from: k */
    public int f17260k;

    /* renamed from: l */
    public int f17261l;

    /* renamed from: m */
    public int f17262m;

    /* renamed from: n */
    public int f17263n;

    /* renamed from: o */
    public int f17264o;

    /* renamed from: p */
    public int f17265p;

    /* renamed from: q */
    public int f17266q;

    /* renamed from: r */
    public int f17267r;

    /* renamed from: s */
    public int f17268s;

    /* renamed from: t */
    public int f17269t;

    /* renamed from: u */
    public int f17270u;

    static {
        int m8036c = m8036c(0, 0, 0, 0);
        f17246w = m8036c;
        int m8036c2 = m8036c(0, 0, 0, 3);
        f17247x = new int[]{0, 0, 0, 0, 0, 2, 0};
        f17248y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f17249z = new int[]{3, 3, 3, 3, 3, 3, 1};
        f17240A = new boolean[]{false, false, false, true, true, true, false};
        f17241B = new int[]{m8036c, m8036c2, m8036c, m8036c, m8036c2, m8036c, m8036c};
        f17242C = new int[]{0, 1, 2, 3, 4, 3, 4};
        f17243D = new int[]{0, 0, 0, 0, 0, 3, 3};
        f17244E = new int[]{m8036c, m8036c, m8036c, m8036c, m8036c, m8036c2, m8036c2};
    }

    public C1518Wu() {
        m8039d();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0025  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m8036c(int r4, int r5, int r6, int r7) {
        /*
            r0 = 0
            r1 = 4
            androidx.media3.common.util.Assertions.checkIndex(r4, r0, r1)
            androidx.media3.common.util.Assertions.checkIndex(r5, r0, r1)
            androidx.media3.common.util.Assertions.checkIndex(r6, r0, r1)
            androidx.media3.common.util.Assertions.checkIndex(r7, r0, r1)
            r1 = 1
            r2 = 255(0xff, float:3.57E-43)
            if (r7 == 0) goto L1b
            if (r7 == r1) goto L1b
            r3 = 2
            if (r7 == r3) goto L1f
            r3 = 3
            if (r7 == r3) goto L1d
        L1b:
            r7 = r2
            goto L21
        L1d:
            r7 = r0
            goto L21
        L1f:
            r7 = 127(0x7f, float:1.78E-43)
        L21:
            if (r4 <= r1) goto L25
            r4 = r2
            goto L26
        L25:
            r4 = r0
        L26:
            if (r5 <= r1) goto L2a
            r5 = r2
            goto L2b
        L2a:
            r5 = r0
        L2b:
            if (r6 <= r1) goto L2e
            r0 = r2
        L2e:
            int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1518Wu.m8036c(int, int, int, int):int");
    }

    /* renamed from: a */
    public final void m8037a(char c) {
        SpannableStringBuilder spannableStringBuilder = this.f17251b;
        if (c != '\n') {
            spannableStringBuilder.append(c);
            return;
        }
        SpannableString m8038b = m8038b();
        ArrayList arrayList = this.f17250a;
        arrayList.add(m8038b);
        spannableStringBuilder.clear();
        if (this.f17264o != -1) {
            this.f17264o = 0;
        }
        if (this.f17265p != -1) {
            this.f17265p = 0;
        }
        if (this.f17266q != -1) {
            this.f17266q = 0;
        }
        if (this.f17268s != -1) {
            this.f17268s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f17259j && arrayList.size() < 15) {
                this.f17270u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    /* renamed from: b */
    public final SpannableString m8038b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f17251b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f17264o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f17264o, length, 33);
            }
            if (this.f17265p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f17265p, length, 33);
            }
            if (this.f17266q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f17267r), this.f17266q, length, 33);
            }
            if (this.f17268s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17269t), this.f17268s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    /* renamed from: d */
    public final void m8039d() {
        this.f17250a.clear();
        this.f17251b.clear();
        this.f17264o = -1;
        this.f17265p = -1;
        this.f17266q = -1;
        this.f17268s = -1;
        this.f17270u = 0;
        this.f17252c = false;
        this.f17253d = false;
        this.f17254e = 4;
        this.f17255f = false;
        this.f17256g = 0;
        this.f17257h = 0;
        this.f17258i = 0;
        this.f17259j = 15;
        this.f17260k = 0;
        this.f17261l = 0;
        this.f17262m = 0;
        int i = f17246w;
        this.f17263n = i;
        this.f17267r = f17245v;
        this.f17269t = i;
    }

    /* renamed from: e */
    public final void m8040e(boolean z, boolean z2) {
        int i = this.f17264o;
        SpannableStringBuilder spannableStringBuilder = this.f17251b;
        if (i != -1) {
            if (!z) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f17264o, spannableStringBuilder.length(), 33);
                this.f17264o = -1;
            }
        } else if (z) {
            this.f17264o = spannableStringBuilder.length();
        }
        if (this.f17265p == -1) {
            if (z2) {
                this.f17265p = spannableStringBuilder.length();
            }
        } else {
            if (z2) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f17265p, spannableStringBuilder.length(), 33);
            this.f17265p = -1;
        }
    }

    /* renamed from: f */
    public final void m8041f(int i, int i2) {
        int i3 = this.f17266q;
        SpannableStringBuilder spannableStringBuilder = this.f17251b;
        if (i3 != -1 && this.f17267r != i) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f17267r), this.f17266q, spannableStringBuilder.length(), 33);
        }
        if (i != f17245v) {
            this.f17266q = spannableStringBuilder.length();
            this.f17267r = i;
        }
        if (this.f17268s != -1 && this.f17269t != i2) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17269t), this.f17268s, spannableStringBuilder.length(), 33);
        }
        if (i2 != f17246w) {
            this.f17268s = spannableStringBuilder.length();
            this.f17269t = i2;
        }
    }
}
