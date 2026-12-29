package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class P10 implements InterfaceC12389oH1, InterfaceC11572jH1 {

    /* renamed from: a */
    public final Object f11309a;

    /* renamed from: b */
    public final InterfaceC12389oH1 f11310b;

    /* renamed from: c */
    public volatile InterfaceC11572jH1 f11311c;

    /* renamed from: d */
    public volatile InterfaceC11572jH1 f11312d;

    /* renamed from: e */
    public int f11313e = 3;

    /* renamed from: f */
    public int f11314f = 3;

    public P10(Object obj, InterfaceC12389oH1 interfaceC12389oH1) {
        this.f11309a = obj;
        this.f11310b = interfaceC12389oH1;
    }

    @Override // p000.InterfaceC12389oH1, p000.InterfaceC11572jH1
    /* renamed from: a */
    public final boolean mo1537a() {
        boolean z;
        synchronized (this.f11309a) {
            try {
                z = this.f11311c.mo1537a() || this.f11312d.mo1537a();
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: b */
    public final boolean mo1538b() {
        boolean z;
        synchronized (this.f11309a) {
            try {
                z = this.f11313e == 4 || this.f11314f == 4;
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: c */
    public final boolean mo1539c(InterfaceC11572jH1 interfaceC11572jH1) {
        boolean z;
        synchronized (this.f11309a) {
            InterfaceC12389oH1 interfaceC12389oH1 = this.f11310b;
            z = (interfaceC12389oH1 == null || interfaceC12389oH1.mo1539c(this)) && interfaceC11572jH1.equals(this.f11311c);
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    public final void clear() {
        synchronized (this.f11309a) {
            try {
                this.f11313e = 3;
                this.f11311c.clear();
                if (this.f11314f != 3) {
                    this.f11314f = 3;
                    this.f11312d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: d */
    public final boolean mo1540d() {
        boolean z;
        synchronized (this.f11309a) {
            try {
                z = this.f11313e == 3 && this.f11314f == 3;
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: e */
    public final boolean mo1541e(InterfaceC11572jH1 interfaceC11572jH1) {
        if (interfaceC11572jH1 instanceof P10) {
            P10 p10 = (P10) interfaceC11572jH1;
            if (this.f11311c.mo1541e(p10.f11311c) && this.f11312d.mo1541e(p10.f11312d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: f */
    public final void mo1542f(InterfaceC11572jH1 interfaceC11572jH1) {
        synchronized (this.f11309a) {
            try {
                if (interfaceC11572jH1.equals(this.f11312d)) {
                    this.f11314f = 5;
                    InterfaceC12389oH1 interfaceC12389oH1 = this.f11310b;
                    if (interfaceC12389oH1 != null) {
                        interfaceC12389oH1.mo1542f(this);
                    }
                    return;
                }
                this.f11313e = 5;
                if (this.f11314f != 1) {
                    this.f11314f = 1;
                    this.f11312d.mo1546j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: g */
    public final void mo1543g(InterfaceC11572jH1 interfaceC11572jH1) {
        synchronized (this.f11309a) {
            try {
                if (interfaceC11572jH1.equals(this.f11311c)) {
                    this.f11313e = 4;
                } else if (interfaceC11572jH1.equals(this.f11312d)) {
                    this.f11314f = 4;
                }
                InterfaceC12389oH1 interfaceC12389oH1 = this.f11310b;
                if (interfaceC12389oH1 != null) {
                    interfaceC12389oH1.mo1543g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC12389oH1
    public final InterfaceC12389oH1 getRoot() {
        InterfaceC12389oH1 root;
        synchronized (this.f11309a) {
            try {
                InterfaceC12389oH1 interfaceC12389oH1 = this.f11310b;
                root = interfaceC12389oH1 != null ? interfaceC12389oH1.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: h */
    public final boolean mo1544h(InterfaceC11572jH1 interfaceC11572jH1) {
        boolean z;
        int i;
        synchronized (this.f11309a) {
            InterfaceC12389oH1 interfaceC12389oH1 = this.f11310b;
            z = false;
            if (interfaceC12389oH1 == null || interfaceC12389oH1.mo1544h(this)) {
                if (this.f11313e != 5 ? interfaceC11572jH1.equals(this.f11311c) : interfaceC11572jH1.equals(this.f11312d) && ((i = this.f11314f) == 4 || i == 5)) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: i */
    public final boolean mo1545i(InterfaceC11572jH1 interfaceC11572jH1) {
        boolean z;
        synchronized (this.f11309a) {
            InterfaceC12389oH1 interfaceC12389oH1 = this.f11310b;
            z = interfaceC12389oH1 == null || interfaceC12389oH1.mo1545i(this);
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f11309a) {
            try {
                z = true;
                if (this.f11313e != 1 && this.f11314f != 1) {
                    z = false;
                }
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: j */
    public final void mo1546j() {
        synchronized (this.f11309a) {
            try {
                if (this.f11313e != 1) {
                    this.f11313e = 1;
                    this.f11311c.mo1546j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC11572jH1
    public final void pause() {
        synchronized (this.f11309a) {
            try {
                if (this.f11313e == 1) {
                    this.f11313e = 2;
                    this.f11311c.pause();
                }
                if (this.f11314f == 1) {
                    this.f11314f = 2;
                    this.f11312d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
