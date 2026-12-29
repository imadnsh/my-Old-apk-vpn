package p000;

import androidx.compose.p003ui.node.LayoutNode;

/* renamed from: yJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14022yJ0 {

    /* renamed from: a */
    public final LayoutNode f61006a;

    /* renamed from: b */
    public boolean f61007b;

    /* renamed from: c */
    public boolean f61008c;

    /* renamed from: e */
    public boolean f61010e;

    /* renamed from: f */
    public boolean f61011f;

    /* renamed from: g */
    public boolean f61012g;

    /* renamed from: h */
    public int f61013h;

    /* renamed from: i */
    public int f61014i;

    /* renamed from: j */
    public boolean f61015j;

    /* renamed from: k */
    public boolean f61016k;

    /* renamed from: l */
    public int f61017l;

    /* renamed from: m */
    public boolean f61018m;

    /* renamed from: n */
    public boolean f61019n;

    /* renamed from: o */
    public int f61020o;

    /* renamed from: q */
    public C10782eU0 f61022q;

    /* renamed from: d */
    public EnumC12882rJ0 f61009d = EnumC12882rJ0.f56057e;

    /* renamed from: p */
    public final C12092mX0 f61021p = new C12092mX0(this);

    public C14022yJ0(LayoutNode layoutNode) {
        this.f61006a = layoutNode;
    }

    /* renamed from: a */
    public final AbstractC11715k91 m36055a() {
        return (AbstractC11715k91) this.f61006a.f20651G.f55490e;
    }

    /* renamed from: b */
    public final void m36056b() {
        EnumC12882rJ0 enumC12882rJ0 = this.f61006a.f20652H.f61009d;
        if (enumC12882rJ0 == EnumC12882rJ0.f56055c || enumC12882rJ0 == EnumC12882rJ0.f56056d) {
            if (this.f61021p.f52537z) {
                m36061g(true);
            } else {
                m36060f(true);
            }
        }
        if (enumC12882rJ0 == EnumC12882rJ0.f56056d) {
            C10782eU0 c10782eU0 = this.f61022q;
            if (c10782eU0 == null || !c10782eU0.f44128t) {
                m36062h(true);
            } else {
                m36063i(true);
            }
        }
    }

    /* renamed from: c */
    public final void m36057c(long j) {
        C10782eU0 c10782eU0 = this.f61022q;
        if (c10782eU0 != null) {
            EnumC12882rJ0 enumC12882rJ0 = EnumC12882rJ0.f56054b;
            C14022yJ0 c14022yJ0 = c10782eU0.f44114f;
            c14022yJ0.f61009d = enumC12882rJ0;
            C12092mX0 c12092mX0 = c14022yJ0.f61021p;
            LayoutNode layoutNode = c14022yJ0.f61006a;
            c14022yJ0.f61010e = false;
            c10782eU0.f44132x = j;
            C9321Mj1 snapshotObserver = AbstractC13860xJ0.m35710a(layoutNode).getSnapshotObserver();
            C10619dU0 c10619dU0 = c10782eU0.f44133y;
            snapshotObserver.f9584a.m32751c(layoutNode, snapshotObserver.f9585b, c10619dU0);
            c14022yJ0.f61011f = true;
            c14022yJ0.f61012g = true;
            if (AbstractC10216az0.m10528x(layoutNode)) {
                c12092mX0.f52532u = true;
                c12092mX0.f52533v = true;
            } else {
                c12092mX0.f52531t = true;
            }
            c14022yJ0.f61009d = EnumC12882rJ0.f56057e;
        }
    }

    /* renamed from: d */
    public final void m36058d(int i) {
        int i2 = this.f61017l;
        this.f61017l = i;
        if ((i2 == 0) != (i == 0)) {
            LayoutNode m9509w = this.f61006a.m9509w();
            C14022yJ0 c14022yJ0 = m9509w != null ? m9509w.f20652H : null;
            if (c14022yJ0 != null) {
                if (i == 0) {
                    c14022yJ0.m36058d(c14022yJ0.f61017l - 1);
                } else {
                    c14022yJ0.m36058d(c14022yJ0.f61017l + 1);
                }
            }
        }
    }

    /* renamed from: e */
    public final void m36059e(int i) {
        int i2 = this.f61020o;
        this.f61020o = i;
        if ((i2 == 0) != (i == 0)) {
            LayoutNode m9509w = this.f61006a.m9509w();
            C14022yJ0 c14022yJ0 = m9509w != null ? m9509w.f20652H : null;
            if (c14022yJ0 != null) {
                if (i == 0) {
                    c14022yJ0.m36059e(c14022yJ0.f61020o - 1);
                } else {
                    c14022yJ0.m36059e(c14022yJ0.f61020o + 1);
                }
            }
        }
    }

    /* renamed from: f */
    public final void m36060f(boolean z) {
        if (this.f61016k != z) {
            this.f61016k = z;
            if (z && !this.f61015j) {
                m36058d(this.f61017l + 1);
            } else {
                if (z || this.f61015j) {
                    return;
                }
                m36058d(this.f61017l - 1);
            }
        }
    }

    /* renamed from: g */
    public final void m36061g(boolean z) {
        if (this.f61015j != z) {
            this.f61015j = z;
            if (z && !this.f61016k) {
                m36058d(this.f61017l + 1);
            } else {
                if (z || this.f61016k) {
                    return;
                }
                m36058d(this.f61017l - 1);
            }
        }
    }

    /* renamed from: h */
    public final void m36062h(boolean z) {
        if (this.f61019n != z) {
            this.f61019n = z;
            if (z && !this.f61018m) {
                m36059e(this.f61020o + 1);
            } else {
                if (z || this.f61018m) {
                    return;
                }
                m36059e(this.f61020o - 1);
            }
        }
    }

    /* renamed from: i */
    public final void m36063i(boolean z) {
        if (this.f61018m != z) {
            this.f61018m = z;
            if (z && !this.f61019n) {
                m36059e(this.f61020o + 1);
            } else {
                if (z || this.f61019n) {
                    return;
                }
                m36059e(this.f61020o - 1);
            }
        }
    }

    /* renamed from: j */
    public final void m36064j() {
        C12092mX0 c12092mX0 = this.f61021p;
        C14022yJ0 c14022yJ0 = c12092mX0.f52517f;
        Object obj = c12092mX0.f52528q;
        LayoutNode layoutNode = this.f61006a;
        if ((obj != null || c14022yJ0.m36055a().mo3081t() != null) && c12092mX0.f52527p) {
            c12092mX0.f52527p = false;
            c12092mX0.f52528q = c14022yJ0.m36055a().mo3081t();
            LayoutNode m9509w = layoutNode.m9509w();
            if (m9509w != null) {
                LayoutNode.m9457Y(m9509w, false, 7);
            }
        }
        C10782eU0 c10782eU0 = this.f61022q;
        if (c10782eU0 != null) {
            C14022yJ0 c14022yJ02 = c10782eU0.f44114f;
            if (c10782eU0.f44131w == null) {
                AbstractC10129aU0 mo1419S0 = c14022yJ02.m36055a().mo1419S0();
                AbstractC10379bz0.m10862n(mo1419S0);
                if (mo1419S0.f20069o.mo3081t() == null) {
                    return;
                }
            }
            if (c10782eU0.f44130v) {
                c10782eU0.f44130v = false;
                AbstractC10129aU0 mo1419S02 = c14022yJ02.m36055a().mo1419S0();
                AbstractC10379bz0.m10862n(mo1419S02);
                c10782eU0.f44131w = mo1419S02.f20069o.mo3081t();
                if (AbstractC10216az0.m10528x(layoutNode)) {
                    LayoutNode m9509w2 = layoutNode.m9509w();
                    if (m9509w2 != null) {
                        LayoutNode.m9457Y(m9509w2, false, 7);
                        return;
                    }
                    return;
                }
                LayoutNode m9509w3 = layoutNode.m9509w();
                if (m9509w3 != null) {
                    LayoutNode.m9456W(m9509w3, false, 7);
                }
            }
        }
    }
}
