package p000;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: uN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13380uN1 extends RecyclerView.OnScrollListener {

    /* renamed from: a */
    public C14100yo2 f58391a;

    /* renamed from: b */
    public final Go2 f58392b;

    /* renamed from: c */
    public final Eo2 f58393c;

    /* renamed from: d */
    public final LinearLayoutManager f58394d;

    /* renamed from: e */
    public int f58395e;

    /* renamed from: f */
    public int f58396f;

    /* renamed from: g */
    public final C13217tN1 f58397g;

    /* renamed from: h */
    public int f58398h;

    /* renamed from: i */
    public int f58399i;

    /* renamed from: j */
    public boolean f58400j;

    /* renamed from: k */
    public boolean f58401k;

    /* renamed from: l */
    public boolean f58402l;

    public C13380uN1(Go2 go2) {
        this.f58392b = go2;
        Eo2 eo2 = go2.f5268j;
        this.f58393c = eo2;
        this.f58394d = (LinearLayoutManager) eo2.getLayoutManager();
        this.f58397g = new C13217tN1();
        m34879b();
    }

    /* renamed from: a */
    public final void m34878a(int i) {
        if ((this.f58395e == 3 && this.f58396f == 0) || this.f58396f == i) {
            return;
        }
        this.f58396f = i;
        C14100yo2 c14100yo2 = this.f58391a;
        if (c14100yo2 != null) {
            c14100yo2.onPageScrollStateChanged(i);
        }
    }

    /* renamed from: b */
    public final void m34879b() {
        this.f58395e = 0;
        this.f58396f = 0;
        C13217tN1 c13217tN1 = this.f58397g;
        c13217tN1.f57680b = -1;
        c13217tN1.f57679a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        c13217tN1.f57681c = 0;
        this.f58398h = -1;
        this.f58399i = -1;
        this.f58400j = false;
        this.f58401k = false;
        this.f58402l = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0138, code lost:
    
        r1 = r0.m10428v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x013c, code lost:
    
        if (r3 >= r1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0146, code lost:
    
        if (p000.C1695Zb.m9014a(r0.m10427u(r3)) != false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0148, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0152, code lost:
    
        throw new java.lang.IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0153, code lost:
    
        r1 = java.util.Locale.US;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0162, code lost:
    
        throw new java.lang.IllegalStateException(p000.AbstractC9327Mm1.m4805l(r2.f57681c, "Page can only be offset by a positive amount, not by "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012f, code lost:
    
        if (r5[r1 - 1][1] >= r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0136, code lost:
    
        if (r0.m10428v() <= 1) goto L63;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m34880c() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13380uN1.m34880c():void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        C14100yo2 c14100yo2;
        C14100yo2 c14100yo22;
        int i2 = this.f58395e;
        if (!(i2 == 1 && this.f58396f == 1) && i == 1) {
            this.f58395e = 1;
            int i3 = this.f58399i;
            if (i3 != -1) {
                this.f58398h = i3;
                this.f58399i = -1;
            } else if (this.f58398h == -1) {
                this.f58398h = this.f58394d.m10299N0();
            }
            m34878a(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.f58401k) {
                m34878a(2);
                this.f58400j = true;
                return;
            }
            return;
        }
        C13217tN1 c13217tN1 = this.f58397g;
        if ((i2 == 1 || i2 == 4) && i == 0) {
            m34880c();
            if (!this.f58401k) {
                int i4 = c13217tN1.f57680b;
                if (i4 != -1 && (c14100yo22 = this.f58391a) != null) {
                    c14100yo22.onPageScrolled(i4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
                }
            } else if (c13217tN1.f57681c == 0) {
                int i5 = this.f58398h;
                int i6 = c13217tN1.f57680b;
                if (i5 != i6 && (c14100yo2 = this.f58391a) != null) {
                    c14100yo2.onPageSelected(i6);
                }
            }
            m34878a(0);
            m34879b();
        }
        if (this.f58395e == 2 && i == 0 && this.f58402l) {
            m34880c();
            if (c13217tN1.f57681c == 0) {
                int i7 = this.f58399i;
                int i8 = c13217tN1.f57680b;
                if (i7 != i8) {
                    if (i8 == -1) {
                        i8 = 0;
                    }
                    C14100yo2 c14100yo23 = this.f58391a;
                    if (c14100yo23 != null) {
                        c14100yo23.onPageSelected(i8);
                    }
                }
                m34878a(0);
                m34879b();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if ((r7 < 0) == (r5.f58392b.f5265g.m10410C() == 1)) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r6, int r7, int r8) {
        /*
            r5 = this;
            r6 = 1
            r5.f58401k = r6
            r5.m34880c()
            boolean r0 = r5.f58400j
            r1 = -1
            tN1 r2 = r5.f58397g
            r3 = 0
            if (r0 == 0) goto L40
            r5.f58400j = r3
            if (r8 > 0) goto L28
            if (r8 != 0) goto L30
            if (r7 >= 0) goto L18
            r7 = r6
            goto L19
        L18:
            r7 = r3
        L19:
            Go2 r8 = r5.f58392b
            Ao2 r8 = r8.f5265g
            int r8 = r8.m10410C()
            if (r8 != r6) goto L25
            r8 = r6
            goto L26
        L25:
            r8 = r3
        L26:
            if (r7 != r8) goto L30
        L28:
            int r7 = r2.f57681c
            if (r7 == 0) goto L30
            int r7 = r2.f57680b
            int r7 = r7 + r6
            goto L32
        L30:
            int r7 = r2.f57680b
        L32:
            r5.f58399i = r7
            int r8 = r5.f58398h
            if (r8 == r7) goto L50
            yo2 r8 = r5.f58391a
            if (r8 == 0) goto L50
            r8.onPageSelected(r7)
            goto L50
        L40:
            int r7 = r5.f58395e
            if (r7 != 0) goto L50
            int r7 = r2.f57680b
            if (r7 != r1) goto L49
            r7 = r3
        L49:
            yo2 r8 = r5.f58391a
            if (r8 == 0) goto L50
            r8.onPageSelected(r7)
        L50:
            int r7 = r2.f57680b
            if (r7 != r1) goto L55
            r7 = r3
        L55:
            float r8 = r2.f57679a
            int r0 = r2.f57681c
            yo2 r4 = r5.f58391a
            if (r4 == 0) goto L60
            r4.onPageScrolled(r7, r8, r0)
        L60:
            int r7 = r2.f57680b
            int r8 = r5.f58399i
            if (r7 == r8) goto L68
            if (r8 != r1) goto L76
        L68:
            int r7 = r2.f57681c
            if (r7 != 0) goto L76
            int r7 = r5.f58396f
            if (r7 == r6) goto L76
            r5.m34878a(r3)
            r5.m34879b()
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13380uN1.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }
}
