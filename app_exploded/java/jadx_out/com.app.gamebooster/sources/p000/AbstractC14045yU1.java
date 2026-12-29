package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.Assertions;
import androidx.media3.decoder.DecoderException;
import java.util.ArrayDeque;

/* renamed from: yU1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC14045yU1 implements InterfaceC0489HM {

    /* renamed from: a */
    public final C8974Fz0 f61177a;

    /* renamed from: e */
    public final C0616JM[] f61181e;

    /* renamed from: f */
    public final AbstractC0691KM[] f61182f;

    /* renamed from: g */
    public int f61183g;

    /* renamed from: h */
    public int f61184h;

    /* renamed from: i */
    public C0616JM f61185i;

    /* renamed from: j */
    public DecoderException f61186j;

    /* renamed from: k */
    public boolean f61187k;

    /* renamed from: l */
    public boolean f61188l;

    /* renamed from: b */
    public final Object f61178b = new Object();

    /* renamed from: m */
    public long f61189m = C1848C.TIME_UNSET;

    /* renamed from: c */
    public final ArrayDeque f61179c = new ArrayDeque();

    /* renamed from: d */
    public final ArrayDeque f61180d = new ArrayDeque();

    public AbstractC14045yU1(C0616JM[] c0616jmArr, AbstractC0691KM[] abstractC0691KMArr) {
        this.f61181e = c0616jmArr;
        this.f61183g = c0616jmArr.length;
        for (int i = 0; i < this.f61183g; i++) {
            this.f61181e[i] = mo6032f();
        }
        this.f61182f = abstractC0691KMArr;
        this.f61184h = abstractC0691KMArr.length;
        for (int i2 = 0; i2 < this.f61184h; i2++) {
            this.f61182f[i2] = mo6033g();
        }
        C8974Fz0 c8974Fz0 = new C8974Fz0(this);
        this.f61177a = c8974Fz0;
        c8974Fz0.start();
    }

    @Override // p000.InterfaceC0489HM
    /* renamed from: d */
    public final void mo3063d(long j) {
        boolean z;
        synchronized (this.f61178b) {
            try {
                if (this.f61183g != this.f61181e.length && !this.f61187k) {
                    z = false;
                    Assertions.checkState(z);
                    this.f61189m = j;
                }
                z = true;
                Assertions.checkState(z);
                this.f61189m = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0489HM
    /* renamed from: e */
    public final Object mo3064e() {
        C0616JM c0616jm;
        synchronized (this.f61178b) {
            try {
                DecoderException decoderException = this.f61186j;
                if (decoderException != null) {
                    throw decoderException;
                }
                Assertions.checkState(this.f61185i == null);
                int i = this.f61183g;
                if (i == 0) {
                    c0616jm = null;
                } else {
                    C0616JM[] c0616jmArr = this.f61181e;
                    int i2 = i - 1;
                    this.f61183g = i2;
                    c0616jm = c0616jmArr[i2];
                }
                this.f61185i = c0616jm;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0616jm;
    }

    /* renamed from: f */
    public abstract C0616JM mo6032f();

    @Override // p000.InterfaceC0489HM
    public final void flush() {
        synchronized (this.f61178b) {
            try {
                this.f61187k = true;
                C0616JM c0616jm = this.f61185i;
                if (c0616jm != null) {
                    c0616jm.mo3790t();
                    C0616JM[] c0616jmArr = this.f61181e;
                    int i = this.f61183g;
                    this.f61183g = i + 1;
                    c0616jmArr[i] = c0616jm;
                    this.f61185i = null;
                }
                while (!this.f61179c.isEmpty()) {
                    C0616JM c0616jm2 = (C0616JM) this.f61179c.removeFirst();
                    c0616jm2.mo3790t();
                    C0616JM[] c0616jmArr2 = this.f61181e;
                    int i2 = this.f61183g;
                    this.f61183g = i2 + 1;
                    c0616jmArr2[i2] = c0616jm2;
                }
                while (!this.f61180d.isEmpty()) {
                    ((AbstractC0691KM) this.f61180d.removeFirst()).mo4114u();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: g */
    public abstract AbstractC0691KM mo6033g();

    /* renamed from: h */
    public abstract DecoderException mo6034h(Throwable th);

    /* renamed from: i */
    public abstract DecoderException mo6035i(C0616JM c0616jm, AbstractC0691KM abstractC0691KM, boolean z);

    /* renamed from: j */
    public final boolean m36099j() {
        boolean z;
        DecoderException mo6034h;
        synchronized (this.f61178b) {
            while (!this.f61188l) {
                try {
                    if (!this.f61179c.isEmpty() && this.f61184h > 0) {
                        break;
                    }
                    this.f61178b.wait();
                } finally {
                }
            }
            if (this.f61188l) {
                return false;
            }
            C0616JM c0616jm = (C0616JM) this.f61179c.removeFirst();
            AbstractC0691KM[] abstractC0691KMArr = this.f61182f;
            int i = this.f61184h - 1;
            this.f61184h = i;
            AbstractC0691KM abstractC0691KM = abstractC0691KMArr[i];
            boolean z2 = this.f61187k;
            this.f61187k = false;
            if (c0616jm.m7988i(4)) {
                abstractC0691KM.m7985e(4);
            } else {
                abstractC0691KM.f7874c = c0616jm.f7067g;
                if (c0616jm.m7988i(C1848C.BUFFER_FLAG_FIRST_SAMPLE)) {
                    abstractC0691KM.m7985e(C1848C.BUFFER_FLAG_FIRST_SAMPLE);
                }
                long j = c0616jm.f7067g;
                synchronized (this.f61178b) {
                    long j2 = this.f61189m;
                    if (j2 != C1848C.TIME_UNSET && j < j2) {
                        z = false;
                    }
                    z = true;
                }
                if (!z) {
                    abstractC0691KM.f7875d = true;
                }
                try {
                    mo6034h = mo6035i(c0616jm, abstractC0691KM, z2);
                } catch (OutOfMemoryError e) {
                    mo6034h = mo6034h(e);
                } catch (RuntimeException e2) {
                    mo6034h = mo6034h(e2);
                }
                if (mo6034h != null) {
                    synchronized (this.f61178b) {
                        this.f61186j = mo6034h;
                    }
                    return false;
                }
            }
            synchronized (this.f61178b) {
                try {
                    if (this.f61187k) {
                        abstractC0691KM.mo4114u();
                    } else if (abstractC0691KM.f7875d) {
                        abstractC0691KM.mo4114u();
                    } else {
                        this.f61180d.addLast(abstractC0691KM);
                    }
                    c0616jm.mo3790t();
                    C0616JM[] c0616jmArr = this.f61181e;
                    int i2 = this.f61183g;
                    this.f61183g = i2 + 1;
                    c0616jmArr[i2] = c0616jm;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // p000.InterfaceC0489HM
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final AbstractC0691KM mo3061b() {
        synchronized (this.f61178b) {
            try {
                DecoderException decoderException = this.f61186j;
                if (decoderException != null) {
                    throw decoderException;
                }
                if (this.f61180d.isEmpty()) {
                    return null;
                }
                return (AbstractC0691KM) this.f61180d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.InterfaceC0489HM
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void mo3062c(C0616JM c0616jm) {
        synchronized (this.f61178b) {
            try {
                DecoderException decoderException = this.f61186j;
                if (decoderException != null) {
                    throw decoderException;
                }
                Assertions.checkArgument(c0616jm == this.f61185i);
                this.f61179c.addLast(c0616jm);
                if (!this.f61179c.isEmpty() && this.f61184h > 0) {
                    this.f61178b.notify();
                }
                this.f61185i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: m */
    public final void m36102m(AbstractC0691KM abstractC0691KM) {
        synchronized (this.f61178b) {
            abstractC0691KM.mo4113t();
            AbstractC0691KM[] abstractC0691KMArr = this.f61182f;
            int i = this.f61184h;
            this.f61184h = i + 1;
            abstractC0691KMArr[i] = abstractC0691KM;
            if (!this.f61179c.isEmpty() && this.f61184h > 0) {
                this.f61178b.notify();
            }
        }
    }

    @Override // p000.InterfaceC0489HM
    public final void release() {
        synchronized (this.f61178b) {
            this.f61188l = true;
            this.f61178b.notify();
        }
        try {
            this.f61177a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
