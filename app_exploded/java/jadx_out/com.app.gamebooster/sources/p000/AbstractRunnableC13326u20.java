package p000;

/* renamed from: u20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractRunnableC13326u20 implements Runnable, Comparable, InterfaceC1167RU {
    private volatile Object _heap;

    /* renamed from: a */
    public long f58159a;

    /* renamed from: b */
    public int f58160b = -1;

    public AbstractRunnableC13326u20(long j) {
        this.f58159a = j;
    }

    /* renamed from: b */
    public final int m34836b(long j, C13489v20 c13489v20, AbstractC13652w20 abstractC13652w20) {
        synchronized (this) {
            if (this._heap == C10987fk0.f45163f) {
                return 2;
            }
            synchronized (c13489v20) {
                try {
                    AbstractRunnableC13326u20[] abstractRunnableC13326u20Arr = c13489v20.f19068a;
                    AbstractRunnableC13326u20 abstractRunnableC13326u20 = abstractRunnableC13326u20Arr != null ? abstractRunnableC13326u20Arr[0] : null;
                    if (AbstractC13652w20.f59478h.get(abstractC13652w20) == 1) {
                        return 1;
                    }
                    if (abstractRunnableC13326u20 == null) {
                        c13489v20.f58795c = j;
                    } else {
                        long j2 = abstractRunnableC13326u20.f58159a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - c13489v20.f58795c > 0) {
                            c13489v20.f58795c = j;
                        }
                    }
                    long j3 = this.f58159a;
                    long j4 = c13489v20.f58795c;
                    if (j3 - j4 < 0) {
                        this.f58159a = j4;
                    }
                    c13489v20.m8845a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* renamed from: c */
    public final void m34837c(C13489v20 c13489v20) {
        if (this._heap == C10987fk0.f45163f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = c13489v20;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f58159a - ((AbstractRunnableC13326u20) obj).f58159a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    @Override // p000.InterfaceC1167RU
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                C7894pV c7894pV = C10987fk0.f45163f;
                if (obj == c7894pV) {
                    return;
                }
                C13489v20 c13489v20 = obj instanceof C13489v20 ? (C13489v20) obj : null;
                if (c13489v20 != null) {
                    synchronized (c13489v20) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof Z92 ? (Z92) obj2 : null) != null) {
                            c13489v20.m8846b(this.f58160b);
                        }
                    }
                }
                this._heap = c7894pV;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return AbstractC8432xM.m35721g(new StringBuilder("Delayed[nanos="), this.f58159a, ']');
    }
}
