package p000;

/* renamed from: Da2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8816Da2 implements InterfaceC12389oH1, InterfaceC11572jH1 {

    /* renamed from: a */
    public final InterfaceC12389oH1 f2764a;

    /* renamed from: b */
    public final Object f2765b;

    /* renamed from: c */
    public volatile WU1 f2766c;

    /* renamed from: d */
    public volatile InterfaceC11572jH1 f2767d;

    /* renamed from: e */
    public int f2768e = 3;

    /* renamed from: f */
    public int f2769f = 3;

    /* renamed from: g */
    public boolean f2770g;

    public C8816Da2(Object obj, InterfaceC12389oH1 interfaceC12389oH1) {
        this.f2765b = obj;
        this.f2764a = interfaceC12389oH1;
    }

    @Override // p000.InterfaceC12389oH1, p000.InterfaceC11572jH1
    /* renamed from: a */
    public final boolean mo1537a() {
        boolean z;
        synchronized (this.f2765b) {
            try {
                z = this.f2767d.mo1537a() || this.f2766c.mo1537a();
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: b */
    public final boolean mo1538b() {
        boolean z;
        synchronized (this.f2765b) {
            z = this.f2768e == 4;
        }
        return z;
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: c */
    public final boolean mo1539c(InterfaceC11572jH1 interfaceC11572jH1) {
        boolean z;
        synchronized (this.f2765b) {
            try {
                InterfaceC12389oH1 interfaceC12389oH1 = this.f2764a;
                z = (interfaceC12389oH1 == null || interfaceC12389oH1.mo1539c(this)) && interfaceC11572jH1.equals(this.f2766c) && this.f2768e != 2;
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    public final void clear() {
        synchronized (this.f2765b) {
            this.f2770g = false;
            this.f2768e = 3;
            this.f2769f = 3;
            this.f2767d.clear();
            this.f2766c.clear();
        }
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: d */
    public final boolean mo1540d() {
        boolean z;
        synchronized (this.f2765b) {
            z = this.f2768e == 3;
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: e */
    public final boolean mo1541e(InterfaceC11572jH1 interfaceC11572jH1) {
        if (!(interfaceC11572jH1 instanceof C8816Da2)) {
            return false;
        }
        C8816Da2 c8816Da2 = (C8816Da2) interfaceC11572jH1;
        if (this.f2766c == null) {
            if (c8816Da2.f2766c != null) {
                return false;
            }
        } else if (!this.f2766c.mo1541e(c8816Da2.f2766c)) {
            return false;
        }
        return this.f2767d == null ? c8816Da2.f2767d == null : this.f2767d.mo1541e(c8816Da2.f2767d);
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: f */
    public final void mo1542f(InterfaceC11572jH1 interfaceC11572jH1) {
        synchronized (this.f2765b) {
            try {
                if (!interfaceC11572jH1.equals(this.f2766c)) {
                    this.f2769f = 5;
                    return;
                }
                this.f2768e = 5;
                InterfaceC12389oH1 interfaceC12389oH1 = this.f2764a;
                if (interfaceC12389oH1 != null) {
                    interfaceC12389oH1.mo1542f(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: g */
    public final void mo1543g(InterfaceC11572jH1 interfaceC11572jH1) {
        synchronized (this.f2765b) {
            try {
                if (interfaceC11572jH1.equals(this.f2767d)) {
                    this.f2769f = 4;
                    return;
                }
                this.f2768e = 4;
                InterfaceC12389oH1 interfaceC12389oH1 = this.f2764a;
                if (interfaceC12389oH1 != null) {
                    interfaceC12389oH1.mo1543g(this);
                }
                if (!AbstractC9327Mm1.m4796c(this.f2769f)) {
                    this.f2767d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC12389oH1
    public final InterfaceC12389oH1 getRoot() {
        InterfaceC12389oH1 root;
        synchronized (this.f2765b) {
            try {
                InterfaceC12389oH1 interfaceC12389oH1 = this.f2764a;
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
        synchronized (this.f2765b) {
            try {
                InterfaceC12389oH1 interfaceC12389oH1 = this.f2764a;
                z = (interfaceC12389oH1 == null || interfaceC12389oH1.mo1544h(this)) && interfaceC11572jH1.equals(this.f2766c) && !mo1537a();
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC12389oH1
    /* renamed from: i */
    public final boolean mo1545i(InterfaceC11572jH1 interfaceC11572jH1) {
        boolean z;
        synchronized (this.f2765b) {
            try {
                InterfaceC12389oH1 interfaceC12389oH1 = this.f2764a;
                z = (interfaceC12389oH1 == null || interfaceC12389oH1.mo1545i(this)) && (interfaceC11572jH1.equals(this.f2766c) || this.f2768e != 4);
            } finally {
            }
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f2765b) {
            z = true;
            if (this.f2768e != 1) {
                z = false;
            }
        }
        return z;
    }

    @Override // p000.InterfaceC11572jH1
    /* renamed from: j */
    public final void mo1546j() {
        synchronized (this.f2765b) {
            try {
                this.f2770g = true;
                try {
                    if (this.f2768e != 4 && this.f2769f != 1) {
                        this.f2769f = 1;
                        this.f2767d.mo1546j();
                    }
                    if (this.f2770g && this.f2768e != 1) {
                        this.f2768e = 1;
                        this.f2766c.mo1546j();
                    }
                    this.f2770g = false;
                } catch (Throwable th) {
                    this.f2770g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p000.InterfaceC11572jH1
    public final void pause() {
        synchronized (this.f2765b) {
            try {
                if (!AbstractC9327Mm1.m4796c(this.f2769f)) {
                    this.f2769f = 2;
                    this.f2767d.pause();
                }
                if (!AbstractC9327Mm1.m4796c(this.f2768e)) {
                    this.f2768e = 2;
                    this.f2766c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
