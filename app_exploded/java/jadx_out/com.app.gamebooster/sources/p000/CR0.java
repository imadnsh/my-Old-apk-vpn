package p000;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.apache.commons.p027io.FileUtils;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CR0 {

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1890e = AtomicReferenceFieldUpdater.newUpdater(CR0.class, Object.class, "_next$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f1891f = AtomicLongFieldUpdater.newUpdater(CR0.class, "_state$volatile");

    /* renamed from: g */
    public static final C7894pV f1892g = new C7894pV("REMOVE_FROZEN", 2);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a */
    public final int f1893a;

    /* renamed from: b */
    public final boolean f1894b;

    /* renamed from: c */
    public final int f1895c;

    /* renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f1896d;

    public CR0(int i, boolean z) {
        this.f1893a = i;
        this.f1894b = z;
        int i2 = i - 1;
        this.f1895c = i2;
        this.f1896d = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* renamed from: a */
    public final int m1182a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1891f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.f1895c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            boolean z = this.f1894b;
            AtomicReferenceArray atomicReferenceArray = this.f1896d;
            if (z || atomicReferenceArray.get(i2 & i3) == null) {
                if (f1891f.compareAndSet(this, j, ((-1152921503533105153L) & j) | (((i2 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i2 & i3, obj);
                    CR0 cr0 = this;
                    while ((atomicLongFieldUpdater.get(cr0) & FileUtils.ONE_EB) != 0) {
                        cr0 = cr0.m1184c();
                        AtomicReferenceArray atomicReferenceArray2 = cr0.f1896d;
                        int i4 = cr0.f1895c & i2;
                        Object obj2 = atomicReferenceArray2.get(i4);
                        if ((obj2 instanceof BR0) && ((BR0) obj2).f1063a == i2) {
                            atomicReferenceArray2.set(i4, obj);
                        } else {
                            cr0 = null;
                        }
                        if (cr0 == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i5 = this.f1893a;
                if (i5 < 1024 || ((i2 - i) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m1183b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f1891f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((FileUtils.ONE_EB & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, 2305843009213693952L | j));
        return true;
    }

    /* renamed from: c */
    public final CR0 m1184c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        CR0 cr0;
        while (true) {
            atomicLongFieldUpdater = f1891f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & FileUtils.ONE_EB) != 0) {
                cr0 = this;
                break;
            }
            long j2 = FileUtils.ONE_EB | j;
            cr0 = this;
            if (atomicLongFieldUpdater.compareAndSet(cr0, j, j2)) {
                j = j2;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1890e;
            CR0 cr02 = (CR0) atomicReferenceFieldUpdater.get(this);
            if (cr02 != null) {
                return cr02;
            }
            CR0 cr03 = new CR0(cr0.f1893a * 2, cr0.f1894b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = cr0.f1895c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = cr0.f1896d.get(i4);
                if (obj == null) {
                    obj = new BR0(i);
                }
                cr03.f1896d.set(cr03.f1895c & i, obj);
                i++;
            }
            atomicLongFieldUpdater.set(cr03, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, cr03) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    /* renamed from: d */
    public final Object m1185d() {
        CR0 cr0 = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f1891f;
            long j = atomicLongFieldUpdater.get(cr0);
            if ((j & FileUtils.ONE_EB) != 0) {
                return f1892g;
            }
            int i = (int) (j & 1073741823);
            int i2 = cr0.f1895c;
            int i3 = i & i2;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i2) == i3) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = cr0.f1896d;
            Object obj = atomicReferenceArray.get(i3);
            boolean z = cr0.f1894b;
            if (obj == null) {
                if (z) {
                    break;
                }
            } else {
                if (obj instanceof BR0) {
                    break;
                }
                long j2 = (i + 1) & 1073741823;
                if (f1891f.compareAndSet(cr0, j, (j & (-1073741824)) | j2)) {
                    atomicReferenceArray.set(i3, null);
                    return obj;
                }
                cr0 = this;
                if (z) {
                    while (true) {
                        long j3 = atomicLongFieldUpdater.get(cr0);
                        int i4 = (int) (j3 & 1073741823);
                        if ((j3 & FileUtils.ONE_EB) != 0) {
                            cr0 = cr0.m1184c();
                        } else {
                            CR0 cr02 = cr0;
                            if (f1891f.compareAndSet(cr02, j3, (j3 & (-1073741824)) | j2)) {
                                cr02.f1896d.set(i4 & cr02.f1895c, null);
                                cr0 = null;
                            } else {
                                cr0 = cr02;
                            }
                        }
                        if (cr0 == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
