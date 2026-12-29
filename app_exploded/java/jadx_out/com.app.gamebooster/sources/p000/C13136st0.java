package p000;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.WeakHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.C0034AW;
import p000.Vr2;

/* renamed from: st0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13136st0 {

    /* renamed from: w */
    public static final int f57292w;

    /* renamed from: x */
    public static final int f57293x;

    /* renamed from: a */
    public WebView f57294a;

    /* renamed from: b */
    public final C10525ct0 f57295b;

    /* renamed from: c */
    public final boolean f57296c;

    /* renamed from: d */
    public final boolean f57297d;

    /* renamed from: e */
    public C9199Kc1 f57298e;

    /* renamed from: f */
    public Activity f57299f;

    /* renamed from: g */
    public int f57300g;

    /* renamed from: h */
    public final int f57301h;

    /* renamed from: i */
    public final int f57302i;

    /* renamed from: j */
    public final int f57303j;

    /* renamed from: k */
    public final int f57304k;

    /* renamed from: l */
    public final Vr2.EnumC1451c f57305l;

    /* renamed from: m */
    public final double f57306m;

    /* renamed from: n */
    public final boolean f57307n;

    /* renamed from: o */
    public boolean f57308o;

    /* renamed from: p */
    public boolean f57309p;

    /* renamed from: q */
    public RelativeLayout f57310q;

    /* renamed from: r */
    public C0034AW f57311r;

    /* renamed from: s */
    public Zr2 f57312s;

    /* renamed from: t */
    public boolean f57313t;

    /* renamed from: u */
    public boolean f57314u;

    /* renamed from: v */
    public final C8132b f57315v;

    /* renamed from: st0$a */
    public static final class C8131a {
        public /* synthetic */ C8131a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C8131a() {
        }
    }

    /* renamed from: st0$b */
    public static final class C8132b implements InterfaceC9145Jc1 {
        public C8132b() {
        }
    }

    static {
        new C8131a(null);
        f57292w = Color.parseColor("#BB000000");
        C11493ip2.f49568a.getClass();
        f57293x = C11493ip2.m31334a(4);
    }

    public C13136st0(WebView webView, C10525ct0 c10525ct0, boolean z, boolean z2) {
        AbstractC10379bz0.m10865q(c10525ct0, "messageContent");
        boolean z3 = c10525ct0.f42869b;
        this.f57294a = webView;
        this.f57295b = c10525ct0;
        this.f57296c = z;
        this.f57297d = z2;
        this.f57300g = c10525ct0.f42874g;
        C11493ip2.f49568a.getClass();
        this.f57301h = C11493ip2.m31334a(24);
        this.f57302i = C11493ip2.m31334a(24);
        this.f57303j = C11493ip2.m31334a(24);
        this.f57304k = C11493ip2.m31334a(24);
        Vr2.EnumC1451c enumC1451c = c10525ct0.f42872e;
        AbstractC10379bz0.m10862n(enumC1451c);
        this.f57305l = enumC1451c;
        Double d = c10525ct0.f42873f;
        this.f57306m = d == null ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d.doubleValue();
        int i = Wr2.f17218a[enumC1451c.ordinal()];
        this.f57307n = !(i == 1 || i == 2);
        this.f57315v = new C8132b();
        boolean z4 = c10525ct0.f42870c;
        this.f57303j = z3 ? C11493ip2.m31334a(24) : 0;
        this.f57304k = z3 ? C11493ip2.m31334a(24) : 0;
        this.f57301h = z4 ? C11493ip2.m31334a(24) : 0;
        this.f57302i = z4 ? C11493ip2.m31334a(24) : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
    
        if (r11.m34457e(r0) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005f, code lost:
    
        if (p000.FB1.m2152Y(((long) r7) * 1000, r0) == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m34453a(p000.C13136st0 r11, p000.AbstractC0017AF r12) {
        /*
            r11.getClass()
            boolean r0 = r12 instanceof p000.C8746Bt0
            if (r0 == 0) goto L16
            r0 = r12
            Bt0 r0 = (p000.C8746Bt0) r0
            int r1 = r0.f1367i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f1367i = r1
            goto L1b
        L16:
            Bt0 r0 = new Bt0
            r0.<init>(r11, r12)
        L1b:
            java.lang.Object r12 = r0.f1365g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f1367i
            r3 = 0
            r4 = 2
            Ti2 r5 = p000.Ti2.f14964a
            r6 = 1
            if (r2 == 0) goto L40
            if (r2 == r6) goto L3a
            if (r2 != r4) goto L32
            st0 r11 = r0.f1364f
            p000.AbstractC13426uh0.m34954S(r12)
            goto L8c
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            st0 r11 = r0.f1364f
            p000.AbstractC13426uh0.m34954S(r12)
            goto L62
        L40:
            p000.AbstractC13426uh0.m34954S(r12)
            double r7 = r11.f57306m
            r9 = 0
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 <= 0) goto L91
            boolean r12 = r11.f57313t
            if (r12 == 0) goto L50
            goto L91
        L50:
            r11.f57313t = r6
            long r7 = (long) r7
            r12 = 1000(0x3e8, float:1.401E-42)
            long r9 = (long) r12
            long r7 = r7 * r9
            r0.f1364f = r11
            r0.f1367i = r6
            java.lang.Object r12 = p000.FB1.m2152Y(r7, r0)
            if (r12 != r1) goto L62
            goto L8b
        L62:
            boolean r12 = r11.f57314u
            if (r12 == 0) goto L69
            r11.f57314u = r3
            return r5
        L69:
            Zr2 r12 = r11.f57312s
            if (r12 == 0) goto L7d
            Vr2 r12 = r12.f19655b
            Em0 r2 = r12.f16522d
            Ys0 r12 = r12.f16519a
            Rl0 r2 = (p000.C9594Rl0) r2
            Pl0 r7 = new Pl0
            r7.<init>(r12)
            r2.m2065a(r7)
        L7d:
            android.app.Activity r12 = r11.f57299f
            if (r12 == 0) goto L8f
            r0.f1364f = r11
            r0.f1367i = r4
            java.lang.Object r12 = r11.m34457e(r0)
            if (r12 != r1) goto L8c
        L8b:
            return r1
        L8c:
            r11.f57313t = r3
            return r5
        L8f:
            r11.f57308o = r6
        L91:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13136st0.m34453a(st0, AF):java.lang.Object");
    }

    /* renamed from: b */
    public static ValueAnimator m34454b(RelativeLayout relativeLayout, int i, int i2, C13462ut0 c13462ut0) {
        C13092se1.f57117a.getClass();
        AbstractC10379bz0.m10865q(relativeLayout, AdaptyUiEventListener.VIEW);
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(400);
        valueAnimator.setIntValues(i, i2);
        valueAnimator.setEvaluator(new ArgbEvaluator());
        valueAnimator.addUpdateListener(new C1551XP(relativeLayout, 4));
        if (c13462ut0 != null) {
            valueAnimator.addListener(c13462ut0);
        }
        return valueAnimator;
    }

    /* renamed from: c */
    public final C0034AW.b m34455c(int i, Vr2.EnumC1451c enumC1451c, boolean z) {
        C0034AW.b bVar = new C0034AW.b();
        bVar.f257d = this.f57302i;
        bVar.f255b = this.f57303j;
        bVar.f260g = z;
        bVar.f258e = i;
        m34459g();
        int i2 = AbstractC13299tt0.f58058a[enumC1451c.ordinal()];
        int i3 = f57293x;
        if (i2 == 1) {
            bVar.f256c = this.f57303j - i3;
        } else if (i2 == 2) {
            bVar.f254a = m34459g() - i;
            bVar.f256c = this.f57304k + i3;
        } else if (i2 == 3) {
            int m34459g = (m34459g() / 2) - (i / 2);
            bVar.f256c = i3 + m34459g;
            bVar.f255b = m34459g;
            bVar.f254a = m34459g;
        } else if (i2 == 4) {
            int m34459g2 = m34459g() - (this.f57304k + this.f57303j);
            bVar.f258e = m34459g2;
            int m34459g3 = (m34459g() / 2) - (m34459g2 / 2);
            bVar.f256c = i3 + m34459g3;
            bVar.f255b = m34459g3;
            bVar.f254a = m34459g3;
        }
        bVar.f259f = enumC1451c == Vr2.EnumC1451c.TOP_BANNER ? 0 : 1;
        return bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m34456d(android.app.Activity r14, p000.AbstractC0017AF r15) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13136st0.m34456d(android.app.Activity, AF):java.lang.Object");
    }

    /* renamed from: e */
    public final Object m34457e(AbstractC0017AF abstractC0017AF) {
        C0034AW c0034aw = this.f57311r;
        Ti2 ti2 = Ti2.f14964a;
        if (c0034aw == null) {
            PS0.m5636c("No host presenter to trigger dismiss animation, counting as dismissed already", null);
            this.f57310q = null;
            this.f57311r = null;
            this.f57294a = null;
            return ti2;
        }
        c0034aw.f252c = true;
        Dn2 dn2 = c0034aw.f251b;
        AbstractC10379bz0.m10862n(dn2);
        int left = c0034aw.getLeft();
        C0034AW.b bVar = c0034aw.f253d;
        AbstractC10379bz0.m10862n(bVar);
        dn2.m1640r(c0034aw, left, bVar.f262i);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        c0034aw.postInvalidateOnAnimation();
        Object m34458f = m34458f(abstractC0017AF);
        return m34458f == EnumC1281TG.f14601a ? m34458f : ti2;
    }

    /* renamed from: f */
    public final Object m34458f(AbstractC0017AF abstractC0017AF) {
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        Object m34711c0 = AbstractC13263th0.m34711c0(AbstractC11925lV0.f51611a, new C13951xt0(this, null), abstractC0017AF);
        return m34711c0 == EnumC1281TG.f14601a ? m34711c0 : Ti2.f14964a;
    }

    /* renamed from: g */
    public final int m34459g() {
        C11493ip2 c11493ip2 = C11493ip2.f49568a;
        Activity activity = this.f57299f;
        AbstractC10379bz0.m10862n(activity);
        c11493ip2.getClass();
        return C11493ip2.m31336c(activity);
    }

    /* renamed from: h */
    public final void m34460h() {
        PS0.m5634a("InAppMessageView.removeAllViews()", null);
        C9199Kc1 c9199Kc1 = this.f57298e;
        if (c9199Kc1 != null) {
            c9199Kc1.f8075b = Boolean.TRUE;
        }
        if (this.f57313t) {
            this.f57314u = true;
        }
        C0034AW c0034aw = this.f57311r;
        if (c0034aw != null) {
            c0034aw.removeAllViews();
        }
        C9199Kc1 c9199Kc12 = this.f57298e;
        if (c9199Kc12 != null) {
            c9199Kc12.dismiss();
        }
        this.f57310q = null;
        this.f57311r = null;
        this.f57294a = null;
    }

    public final String toString() {
        return "InAppMessageView{currentActivity=" + this.f57299f + ", pageWidth=-1, pageHeight=" + this.f57300g + ", displayDuration=" + this.f57306m + ", hasBackground=" + this.f57307n + ", shouldDismissWhenActive=" + this.f57308o + ", isDragging=" + this.f57309p + ", disableDragDismiss=" + this.f57296c + ", displayLocation=" + this.f57305l + ", webView=" + this.f57294a + '}';
    }
}
