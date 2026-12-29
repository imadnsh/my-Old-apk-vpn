package p000;

import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.DataReader;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import java.io.EOFException;

/* renamed from: nL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C12232nL1 implements Yc2 {

    /* renamed from: A */
    public Format f53132A;

    /* renamed from: B */
    public Format f53133B;

    /* renamed from: C */
    public long f53134C;

    /* renamed from: E */
    public boolean f53136E;

    /* renamed from: F */
    public long f53137F;

    /* renamed from: G */
    public boolean f53138G;

    /* renamed from: a */
    public final C11743kL1 f53139a;

    /* renamed from: d */
    public final InterfaceC8308vX f53142d;

    /* renamed from: e */
    public final C8030rX f53143e;

    /* renamed from: f */
    public Object f53144f;

    /* renamed from: g */
    public Format f53145g;

    /* renamed from: h */
    public InterfaceC7815oX f53146h;

    /* renamed from: p */
    public int f53154p;

    /* renamed from: q */
    public int f53155q;

    /* renamed from: r */
    public int f53156r;

    /* renamed from: s */
    public int f53157s;

    /* renamed from: w */
    public boolean f53161w;

    /* renamed from: z */
    public boolean f53164z;

    /* renamed from: b */
    public final C1131Qu f53140b = new C1131Qu();

    /* renamed from: i */
    public int f53147i = 1000;

    /* renamed from: j */
    public long[] f53148j = new long[1000];

    /* renamed from: k */
    public long[] f53149k = new long[1000];

    /* renamed from: n */
    public long[] f53152n = new long[1000];

    /* renamed from: m */
    public int[] f53151m = new int[1000];

    /* renamed from: l */
    public int[] f53150l = new int[1000];

    /* renamed from: o */
    public Xc2[] f53153o = new Xc2[1000];

    /* renamed from: c */
    public final C0473H9 f53141c = new C0473H9(new C12088mV0(29));

    /* renamed from: t */
    public long f53158t = Long.MIN_VALUE;

    /* renamed from: u */
    public long f53159u = Long.MIN_VALUE;

    /* renamed from: v */
    public long f53160v = Long.MIN_VALUE;

    /* renamed from: y */
    public boolean f53163y = true;

    /* renamed from: x */
    public boolean f53162x = true;

    /* renamed from: D */
    public boolean f53135D = true;

    public C12232nL1(C1091QM c1091qm, InterfaceC8308vX interfaceC8308vX, C8030rX c8030rX) {
        this.f53142d = interfaceC8308vX;
        this.f53143e = c8030rX;
        this.f53139a = new C11743kL1(c1091qm);
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0140, code lost:
    
        if (((p000.C11906lL1) r0.valueAt(r0.size() - 1)).f51500a.equals(r16.f53133B) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000.Yc2
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo3878a(long r17, int r19, int r20, int r21, p000.Xc2 r22) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C12232nL1.mo3878a(long, int, int, int, Xc2):void");
    }

    @Override // p000.Yc2
    /* renamed from: b */
    public final void mo3879b(ParsableByteArray parsableByteArray, int i, int i2) {
        while (true) {
            C11743kL1 c11743kL1 = this.f53139a;
            if (i <= 0) {
                c11743kL1.getClass();
                return;
            }
            int m31916c = c11743kL1.m31916c(i);
            C11580jL1 c11580jL1 = c11743kL1.f50782f;
            C8417x7 c8417x7 = c11580jL1.f49951c;
            parsableByteArray.readBytes(c8417x7.f60135a, ((int) (c11743kL1.f50783g - c11580jL1.f49949a)) + c8417x7.f60136b, m31916c);
            i -= m31916c;
            long j = c11743kL1.f50783g + m31916c;
            c11743kL1.f50783g = j;
            C11580jL1 c11580jL12 = c11743kL1.f50782f;
            if (j == c11580jL12.f49950b) {
                c11743kL1.f50782f = c11580jL12.f49952d;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v26, types: [java.lang.Object, mL1] */
    @Override // p000.Yc2
    /* renamed from: c */
    public final void mo3880c(Format format) {
        Format mo4170j = mo4170j(format);
        boolean z = false;
        this.f53164z = false;
        this.f53132A = format;
        synchronized (this) {
            try {
                this.f53163y = false;
                if (!Util.areEqual(mo4170j, this.f53133B)) {
                    if (!(((SparseArray) this.f53141c.f5504c).size() == 0)) {
                        SparseArray sparseArray = (SparseArray) this.f53141c.f5504c;
                        if (((C11906lL1) sparseArray.valueAt(sparseArray.size() - 1)).f51500a.equals(mo4170j)) {
                            SparseArray sparseArray2 = (SparseArray) this.f53141c.f5504c;
                            this.f53133B = ((C11906lL1) sparseArray2.valueAt(sparseArray2.size() - 1)).f51500a;
                            boolean z2 = this.f53135D;
                            Format format2 = this.f53133B;
                            this.f53135D = z2 & MimeTypes.allSamplesAreSyncSamples(format2.sampleMimeType, format2.codecs);
                            this.f53136E = false;
                            z = true;
                        }
                    }
                    this.f53133B = mo4170j;
                    boolean z22 = this.f53135D;
                    Format format22 = this.f53133B;
                    this.f53135D = z22 & MimeTypes.allSamplesAreSyncSamples(format22.sampleMimeType, format22.codecs);
                    this.f53136E = false;
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ?? r5 = this.f53144f;
        if (r5 == 0 || !z) {
            return;
        }
        r5.mo4493q();
    }

    @Override // p000.Yc2
    /* renamed from: d */
    public final int mo3881d(DataReader dataReader, int i, boolean z) {
        C11743kL1 c11743kL1 = this.f53139a;
        int m31916c = c11743kL1.m31916c(i);
        C11580jL1 c11580jL1 = c11743kL1.f50782f;
        C8417x7 c8417x7 = c11580jL1.f49951c;
        int read = dataReader.read(c8417x7.f60135a, ((int) (c11743kL1.f50783g - c11580jL1.f49949a)) + c8417x7.f60136b, m31916c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = c11743kL1.f50783g + read;
        c11743kL1.f50783g = j;
        C11580jL1 c11580jL12 = c11743kL1.f50782f;
        if (j == c11580jL12.f49950b) {
            c11743kL1.f50782f = c11580jL12.f49952d;
        }
        return read;
    }

    /* renamed from: e */
    public final long m32677e(int i) {
        this.f53159u = Math.max(this.f53159u, m32682k(i));
        this.f53154p -= i;
        int i2 = this.f53155q + i;
        this.f53155q = i2;
        int i3 = this.f53156r + i;
        this.f53156r = i3;
        int i4 = this.f53147i;
        if (i3 >= i4) {
            this.f53156r = i3 - i4;
        }
        int i5 = this.f53157s - i;
        this.f53157s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.f53157s = 0;
        }
        C0473H9 c0473h9 = this.f53141c;
        SparseArray sparseArray = (SparseArray) c0473h9.f5504c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((C12088mV0) c0473h9.f5505d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = c0473h9.f5503b;
            if (i8 > 0) {
                c0473h9.f5503b = i8 - 1;
            }
            i6 = i7;
        }
        if (this.f53154p != 0) {
            return this.f53149k[this.f53156r];
        }
        int i9 = this.f53156r;
        if (i9 == 0) {
            i9 = this.f53147i;
        }
        return this.f53149k[i9 - 1] + this.f53150l[r7];
    }

    /* renamed from: f */
    public final void m32678f(long j, boolean z, boolean z2) {
        Throwable th;
        C11743kL1 c11743kL1 = this.f53139a;
        synchronized (this) {
            try {
                try {
                    int i = this.f53154p;
                    long j2 = -1;
                    if (i != 0) {
                        long[] jArr = this.f53152n;
                        int i2 = this.f53156r;
                        if (j >= jArr[i2]) {
                            if (z2) {
                                try {
                                    int i3 = this.f53157s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int m32681i = m32681i(i2, i, j, z);
                            if (m32681i != -1) {
                                j2 = m32677e(m32681i);
                            }
                            c11743kL1.m31915b(j2);
                        }
                    }
                    c11743kL1.m31915b(j2);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    /* renamed from: g */
    public final void m32679g() {
        long m32677e;
        C11743kL1 c11743kL1 = this.f53139a;
        synchronized (this) {
            int i = this.f53154p;
            m32677e = i == 0 ? -1L : m32677e(i);
        }
        c11743kL1.m31915b(m32677e);
    }

    /* renamed from: h */
    public final long m32680h(int i) {
        int i2 = this.f53155q;
        int i3 = this.f53154p;
        int i4 = (i2 + i3) - i;
        boolean z = false;
        Assertions.checkArgument(i4 >= 0 && i4 <= i3 - this.f53157s);
        int i5 = this.f53154p - i4;
        this.f53154p = i5;
        this.f53160v = Math.max(this.f53159u, m32682k(i5));
        if (i4 == 0 && this.f53161w) {
            z = true;
        }
        this.f53161w = z;
        C0473H9 c0473h9 = this.f53141c;
        SparseArray sparseArray = (SparseArray) c0473h9.f5504c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((C12088mV0) c0473h9.f5505d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        c0473h9.f5503b = sparseArray.size() > 0 ? Math.min(c0473h9.f5503b, sparseArray.size() - 1) : -1;
        int i6 = this.f53154p;
        if (i6 == 0) {
            return 0L;
        }
        return this.f53149k[m32684m(i6 - 1)] + this.f53150l[r9];
    }

    /* renamed from: i */
    public final int m32681i(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.f53152n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.f53151m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.f53147i) {
                i = 0;
            }
        }
        return i3;
    }

    /* renamed from: j */
    public Format mo4170j(Format format) {
        return (this.f53137F == 0 || format.subsampleOffsetUs == Long.MAX_VALUE) ? format : format.buildUpon().setSubsampleOffsetUs(format.subsampleOffsetUs + this.f53137F).build();
    }

    /* renamed from: k */
    public final long m32682k(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int m32684m = m32684m(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f53152n[m32684m]);
            if ((this.f53151m[m32684m] & 1) != 0) {
                return j;
            }
            m32684m--;
            if (m32684m == -1) {
                m32684m = this.f53147i - 1;
            }
        }
        return j;
    }

    /* renamed from: l */
    public final int m32683l() {
        return this.f53155q + this.f53157s;
    }

    /* renamed from: m */
    public final int m32684m(int i) {
        int i2 = this.f53156r + i;
        int i3 = this.f53147i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* renamed from: n */
    public final synchronized int m32685n(long j, boolean z) {
        try {
            try {
                int m32684m = m32684m(this.f53157s);
                int i = this.f53157s;
                int i2 = this.f53154p;
                if (!(i != i2) || j < this.f53152n[m32684m]) {
                    return 0;
                }
                if (j > this.f53160v && z) {
                    return i2 - i;
                }
                int m32681i = m32681i(m32684m, i2 - i, j, true);
                if (m32681i == -1) {
                    return 0;
                }
                return m32681i;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* renamed from: o */
    public final synchronized Format m32686o() {
        return this.f53163y ? null : this.f53133B;
    }

    /* renamed from: p */
    public final synchronized boolean m32687p(boolean z) {
        Format format;
        boolean z2 = false;
        if (this.f53157s != this.f53154p) {
            if (((C11906lL1) this.f53141c.m2991i(m32683l())).f51500a != this.f53145g) {
                return true;
            }
            return m32688q(m32684m(this.f53157s));
        }
        if (z || this.f53161w || ((format = this.f53133B) != null && format != this.f53145g)) {
            z2 = true;
        }
        return z2;
    }

    /* renamed from: q */
    public final boolean m32688q(int i) {
        InterfaceC7815oX interfaceC7815oX = this.f53146h;
        if (interfaceC7815oX == null || interfaceC7815oX.getState() == 4) {
            return true;
        }
        return (this.f53151m[i] & 1073741824) == 0 && this.f53146h.mo6567b();
    }

    /* renamed from: r */
    public final void m32689r(Format format, C11197gz2 c11197gz2) {
        Format format2 = this.f53145g;
        boolean z = format2 == null;
        DrmInitData drmInitData = format2 == null ? null : format2.drmInitData;
        this.f53145g = format;
        DrmInitData drmInitData2 = format.drmInitData;
        InterfaceC8308vX interfaceC8308vX = this.f53142d;
        c11197gz2.f45980c = interfaceC8308vX != null ? format.copyWithCryptoType(interfaceC8308vX.mo9254d(format)) : format;
        c11197gz2.f45979b = this.f53146h;
        if (interfaceC8308vX == null) {
            return;
        }
        if (z || !Util.areEqual(drmInitData, drmInitData2)) {
            InterfaceC7815oX interfaceC7815oX = this.f53146h;
            C8030rX c8030rX = this.f53143e;
            InterfaceC7815oX mo9253c = interfaceC8308vX.mo9253c(c8030rX, format);
            this.f53146h = mo9253c;
            c11197gz2.f45979b = mo9253c;
            if (interfaceC7815oX != null) {
                interfaceC7815oX.mo6569d(c8030rX);
            }
        }
    }

    /* renamed from: s */
    public final synchronized long m32690s() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.f53157s != this.f53154p ? this.f53148j[m32684m(this.f53157s)] : this.f53134C;
    }

    /* renamed from: t */
    public final int m32691t(C11197gz2 c11197gz2, C0616JM c0616jm, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        C1131Qu c1131Qu = this.f53140b;
        synchronized (this) {
            try {
                c0616jm.f7066f = false;
                i2 = -3;
                if (this.f53157s != this.f53154p) {
                    Format format = ((C11906lL1) this.f53141c.m2991i(m32683l())).f51500a;
                    if (!z2 && format == this.f53145g) {
                        int m32684m = m32684m(this.f53157s);
                        if (m32688q(m32684m)) {
                            c0616jm.f17139b = this.f53151m[m32684m];
                            if (this.f53157s == this.f53154p - 1 && (z || this.f53161w)) {
                                c0616jm.m7985e(C1848C.BUFFER_FLAG_LAST_SAMPLE);
                            }
                            c0616jm.f7067g = this.f53152n[m32684m];
                            c1131Qu.f12766b = this.f53150l[m32684m];
                            c1131Qu.f12765a = this.f53149k[m32684m];
                            c1131Qu.f12767c = this.f53153o[m32684m];
                            i2 = -4;
                        } else {
                            c0616jm.f7066f = true;
                        }
                    }
                    m32689r(format, c11197gz2);
                    i2 = -5;
                } else {
                    if (!z && !this.f53161w) {
                        Format format2 = this.f53133B;
                        if (format2 == null || (!z2 && format2 == this.f53145g)) {
                        }
                        m32689r((Format) Assertions.checkNotNull(format2), c11197gz2);
                        i2 = -5;
                    }
                    c0616jm.f17139b = 4;
                    c0616jm.f7067g = Long.MIN_VALUE;
                    i2 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == -4 && !c0616jm.m7988i(4)) {
            boolean z3 = (i & 1) != 0;
            if ((i & 4) == 0) {
                if (z3) {
                    C11743kL1 c11743kL1 = this.f53139a;
                    C11743kL1.m31913f(c11743kL1.f50781e, c0616jm, this.f53140b, c11743kL1.f50779c);
                } else {
                    C11743kL1 c11743kL12 = this.f53139a;
                    c11743kL12.f50781e = C11743kL1.m31913f(c11743kL12.f50781e, c0616jm, this.f53140b, c11743kL12.f50779c);
                }
            }
            if (!z3) {
                this.f53157s++;
            }
        }
        return i2;
    }

    /* renamed from: u */
    public final void m32692u(boolean z) {
        C11743kL1 c11743kL1 = this.f53139a;
        c11743kL1.m31914a(c11743kL1.f50780d);
        C11580jL1 c11580jL1 = c11743kL1.f50780d;
        int i = c11743kL1.f50778b;
        Assertions.checkState(c11580jL1.f49951c == null);
        c11580jL1.f49949a = 0L;
        c11580jL1.f49950b = i;
        C11580jL1 c11580jL12 = c11743kL1.f50780d;
        c11743kL1.f50781e = c11580jL12;
        c11743kL1.f50782f = c11580jL12;
        c11743kL1.f50783g = 0L;
        c11743kL1.f50777a.m6007b();
        this.f53154p = 0;
        this.f53155q = 0;
        this.f53156r = 0;
        this.f53157s = 0;
        this.f53162x = true;
        this.f53158t = Long.MIN_VALUE;
        this.f53159u = Long.MIN_VALUE;
        this.f53160v = Long.MIN_VALUE;
        this.f53161w = false;
        C0473H9 c0473h9 = this.f53141c;
        SparseArray sparseArray = (SparseArray) c0473h9.f5504c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((C12088mV0) c0473h9.f5505d).accept(sparseArray.valueAt(i2));
        }
        c0473h9.f5503b = -1;
        sparseArray.clear();
        if (z) {
            this.f53132A = null;
            this.f53133B = null;
            this.f53163y = true;
            this.f53135D = true;
        }
    }

    /* renamed from: v */
    public final synchronized boolean m32693v(int i) {
        synchronized (this) {
            this.f53157s = 0;
            C11743kL1 c11743kL1 = this.f53139a;
            c11743kL1.f50781e = c11743kL1.f50780d;
        }
        int i2 = this.f53155q;
        if (i >= i2 && i <= this.f53154p + i2) {
            this.f53158t = Long.MIN_VALUE;
            this.f53157s = i - i2;
            return true;
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: w */
    public final synchronized boolean m32694w(long j, boolean z) {
        Throwable th;
        C12232nL1 c12232nL1;
        long j2;
        int m32681i;
        try {
            synchronized (this) {
                try {
                    try {
                        this.f53157s = 0;
                        C11743kL1 c11743kL1 = this.f53139a;
                        c11743kL1.f50781e = c11743kL1.f50780d;
                        int m32684m = m32684m(0);
                        int i = this.f53157s;
                        int i2 = this.f53154p;
                        if (!(i != i2) || j < this.f53152n[m32684m] || (j > this.f53160v && !z)) {
                            return false;
                        }
                        if (this.f53135D) {
                            m32681i = i2 - i;
                            int i3 = 0;
                            while (true) {
                                if (i3 < m32681i) {
                                    try {
                                        if (this.f53152n[m32684m] >= j) {
                                            m32681i = i3;
                                            break;
                                        }
                                        m32684m++;
                                        if (m32684m == this.f53147i) {
                                            m32684m = 0;
                                        }
                                        i3++;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        throw th;
                                    }
                                } else if (!z) {
                                    m32681i = -1;
                                }
                            }
                            c12232nL1 = this;
                            j2 = j;
                        } else {
                            c12232nL1 = this;
                            j2 = j;
                            m32681i = c12232nL1.m32681i(m32684m, i2 - i, j2, true);
                        }
                        if (m32681i == -1) {
                            return false;
                        }
                        c12232nL1.f53158t = j2;
                        c12232nL1.f53157s += m32681i;
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* renamed from: x */
    public final synchronized void m32695x(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.f53157s + i <= this.f53154p) {
                    z = true;
                    Assertions.checkArgument(z);
                    this.f53157s += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        Assertions.checkArgument(z);
        this.f53157s += i;
    }
}
