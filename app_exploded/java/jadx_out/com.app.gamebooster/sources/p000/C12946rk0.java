package p000;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.C1848C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.FileTypes;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: rk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12946rk0 extends EX0 {

    /* renamed from: L */
    public static final AtomicInteger f56401L = new AtomicInteger();

    /* renamed from: A */
    public final boolean f56402A;

    /* renamed from: B */
    public final boolean f56403B;

    /* renamed from: C */
    public C8112sc f56404C;

    /* renamed from: D */
    public C9268Lk0 f56405D;

    /* renamed from: E */
    public int f56406E;

    /* renamed from: F */
    public boolean f56407F;

    /* renamed from: G */
    public volatile boolean f56408G;

    /* renamed from: H */
    public boolean f56409H;

    /* renamed from: I */
    public AbstractC12315ns0 f56410I;

    /* renamed from: J */
    public boolean f56411J;

    /* renamed from: K */
    public boolean f56412K;

    /* renamed from: k */
    public final int f56413k;

    /* renamed from: l */
    public final int f56414l;

    /* renamed from: m */
    public final Uri f56415m;

    /* renamed from: n */
    public final boolean f56416n;

    /* renamed from: o */
    public final int f56417o;

    /* renamed from: p */
    public final InterfaceC0955OJ f56418p;

    /* renamed from: q */
    public final C1221SJ f56419q;

    /* renamed from: r */
    public final C8112sc f56420r;

    /* renamed from: s */
    public final boolean f56421s;

    /* renamed from: t */
    public final boolean f56422t;

    /* renamed from: u */
    public final TimestampAdjuster f56423u;

    /* renamed from: v */
    public final InterfaceC12783qk0 f56424v;

    /* renamed from: w */
    public final List f56425w;

    /* renamed from: x */
    public final DrmInitData f56426x;

    /* renamed from: y */
    public final C8740Bq0 f56427y;

    /* renamed from: z */
    public final ParsableByteArray f56428z;

    public C12946rk0(InterfaceC12783qk0 interfaceC12783qk0, InterfaceC0955OJ interfaceC0955OJ, C1221SJ c1221sj, Format format, boolean z, InterfaceC0955OJ interfaceC0955OJ2, C1221SJ c1221sj2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, TimestampAdjuster timestampAdjuster, DrmInitData drmInitData, C8112sc c8112sc, C8740Bq0 c8740Bq0, ParsableByteArray parsableByteArray, boolean z6, C13451up1 c13451up1) {
        super(interfaceC0955OJ, c1221sj, format, i, obj, j, j2, j3);
        this.f56402A = z;
        this.f56417o = i2;
        this.f56412K = z3;
        this.f56414l = i3;
        this.f56419q = c1221sj2;
        this.f56418p = interfaceC0955OJ2;
        this.f56407F = c1221sj2 != null;
        this.f56403B = z2;
        this.f56415m = uri;
        this.f56421s = z5;
        this.f56423u = timestampAdjuster;
        this.f56422t = z4;
        this.f56424v = interfaceC12783qk0;
        this.f56425w = list;
        this.f56426x = drmInitData;
        this.f56420r = c8112sc;
        this.f56427y = c8740Bq0;
        this.f56428z = parsableByteArray;
        this.f56416n = z6;
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        this.f56410I = C11081gG1.f45491e;
        this.f56413k = f56401L.getAndIncrement();
    }

    /* renamed from: c */
    public static byte[] m33952c(String str) {
        if (AbstractC13019s81.m34111n0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // p000.InterfaceC10774eQ0
    /* renamed from: a */
    public final void mo8282a() {
        this.f56408G = true;
    }

    /* renamed from: b */
    public final void m33953b(InterfaceC0955OJ interfaceC0955OJ, C1221SJ c1221sj, boolean z, boolean z2) {
        C1221SJ m6676b;
        long j;
        long j2;
        if (z) {
            r0 = this.f56406E != 0;
            m6676b = c1221sj;
        } else {
            long j3 = this.f56406E;
            long j4 = c1221sj.f13786g;
            m6676b = c1221sj.m6676b(j3, j4 != -1 ? j4 - j3 : -1L);
        }
        try {
            C6756iO m33955e = m33955e(interfaceC0955OJ, m6676b, z2);
            if (r0) {
                m33955e.mo5279i(this.f56406E);
            }
            do {
                try {
                    try {
                        if (this.f56408G) {
                            break;
                        }
                    } catch (EOFException e) {
                        if ((this.f62126d.roleFlags & 16384) == 0) {
                            throw e;
                        }
                        ((InterfaceC12354o50) this.f56404C.f57088b).mo89c(0L, 0L);
                        j = m33955e.f47092d;
                        j2 = c1221sj.f13785f;
                    }
                } catch (Throwable th) {
                    this.f56406E = (int) (m33955e.f47092d - c1221sj.f13785f);
                    throw th;
                }
            } while (((InterfaceC12354o50) this.f56404C.f57088b).mo87a(m33955e, C8112sc.f57086f) == 0);
            j = m33955e.f47092d;
            j2 = c1221sj.f13785f;
            this.f56406E = (int) (j - j2);
        } finally {
            QF0.m5987s(interfaceC0955OJ);
        }
    }

    /* renamed from: d */
    public final int m33954d(int i) {
        Assertions.checkState(!this.f56416n);
        if (i >= this.f56410I.size()) {
            return 0;
        }
        return ((Integer) this.f56410I.get(i)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final C6756iO m33955e(InterfaceC0955OJ interfaceC0955OJ, C1221SJ c1221sj, boolean z) {
        int i;
        long j;
        long j2;
        int i2;
        C8112sc c8112sc;
        C8112sc c8112sc2;
        ArrayList arrayList;
        Object c7999r2;
        boolean z2;
        List list;
        C1162RP c1162rp;
        boolean z3;
        C1162RP c1162rp2;
        List list2;
        int i3;
        C1162RP c1162rp3;
        InterfaceC12354o50 c13490v21;
        long open = interfaceC0955OJ.open(c1221sj);
        if (z) {
            try {
                this.f56423u.sharedInitializeOrWait(this.f56421s, this.f62129g, 0L);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        C6756iO c6756iO = new C6756iO(interfaceC0955OJ, c1221sj.f13785f, open);
        int i4 = 1;
        if (this.f56404C == null) {
            ParsableByteArray parsableByteArray = this.f56428z;
            c6756iO.f47094f = 0;
            try {
                parsableByteArray.reset(10);
                c6756iO.mo5271a(parsableByteArray.getData(), 0, 10, false);
                if (parsableByteArray.readUnsignedInt24() == 4801587) {
                    parsableByteArray.skipBytes(3);
                    int readSynchSafeInt = parsableByteArray.readSynchSafeInt();
                    int i5 = readSynchSafeInt + 10;
                    if (i5 > parsableByteArray.capacity()) {
                        byte[] data = parsableByteArray.getData();
                        parsableByteArray.reset(i5);
                        System.arraycopy(data, 0, parsableByteArray.getData(), 0, 10);
                    }
                    c6756iO.mo5271a(parsableByteArray.getData(), 10, readSynchSafeInt, false);
                    Metadata m879c = this.f56427y.m879c(readSynchSafeInt, parsableByteArray.getData());
                    if (m879c != null) {
                        int length = m879c.length();
                        for (int i6 = 0; i6 < length; i6++) {
                            Metadata.Entry entry = m879c.get(i6);
                            if (entry instanceof C11012fs1) {
                                C11012fs1 c11012fs1 = (C11012fs1) entry;
                                if ("com.apple.streaming.transportStreamTimestamp".equals(c11012fs1.f45248b)) {
                                    System.arraycopy(c11012fs1.f45249c, 0, parsableByteArray.getData(), 0, 8);
                                    parsableByteArray.setPosition(0);
                                    parsableByteArray.setLimit(8);
                                    j = parsableByteArray.readLong() & 8589934591L;
                                    break;
                                }
                            }
                        }
                    }
                }
            } catch (EOFException unused2) {
            }
            j = C1848C.TIME_UNSET;
            c6756iO.f47094f = 0;
            C8112sc c8112sc3 = this.f56420r;
            if (c8112sc3 != null) {
                InterfaceC12354o50 interfaceC12354o50 = (InterfaceC12354o50) c8112sc3.f57088b;
                InterfaceC12354o50 mo8383e = interfaceC12354o50.mo8383e();
                Assertions.checkState(!((mo8383e instanceof C10158af2) || (mo8383e instanceof C9362Nd0)));
                Assertions.checkState(interfaceC12354o50.mo8383e() == interfaceC12354o50, "Can't recreate wrapped extractors. Outer type: " + interfaceC12354o50.getClass());
                if (interfaceC12354o50 instanceof As2) {
                    c13490v21 = new As2(((Format) c8112sc3.f57089c).language, (TimestampAdjuster) c8112sc3.f57090d, (C1162RP) c8112sc3.f57091e, c8112sc3.f57087a);
                } else if (interfaceC12354o50 instanceof C0008A6) {
                    c13490v21 = new C0008A6(0);
                } else if (interfaceC12354o50 instanceof C7999r2) {
                    c13490v21 = new C7999r2();
                } else if (interfaceC12354o50 instanceof C8211u2) {
                    c13490v21 = new C8211u2();
                } else {
                    if (!(interfaceC12354o50 instanceof C13490v21)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(interfaceC12354o50.getClass().getSimpleName()));
                    }
                    c13490v21 = new C13490v21(0);
                }
                c8112sc2 = new C8112sc(c13490v21, (Format) c8112sc3.f57089c, (TimestampAdjuster) c8112sc3.f57090d, (C1162RP) c8112sc3.f57091e, c8112sc3.f57087a);
                i2 = 1;
                i = 0;
                j2 = C1848C.TIME_UNSET;
            } else {
                Uri uri = c1221sj.f13780a;
                Map responseHeaders = interfaceC0955OJ.getResponseHeaders();
                C8233uO c8233uO = (C8233uO) this.f56424v;
                c8233uO.getClass();
                Format format = this.f62126d;
                int inferFileTypeFromMimeType = FileTypes.inferFileTypeFromMimeType(format.sampleMimeType);
                int inferFileTypeFromResponseHeaders = FileTypes.inferFileTypeFromResponseHeaders(responseHeaders);
                int inferFileTypeFromUri = FileTypes.inferFileTypeFromUri(uri);
                j2 = C1848C.TIME_UNSET;
                int i7 = 7;
                ArrayList arrayList2 = new ArrayList(7);
                C8233uO.m34881a(inferFileTypeFromMimeType, arrayList2);
                C8233uO.m34881a(inferFileTypeFromResponseHeaders, arrayList2);
                C8233uO.m34881a(inferFileTypeFromUri, arrayList2);
                for (int i8 = 0; i8 < 7; i8++) {
                    C8233uO.m34881a(C8233uO.f58403d[i8], arrayList2);
                }
                c6756iO.f47094f = 0;
                int i9 = 0;
                InterfaceC12354o50 interfaceC12354o502 = null;
                while (true) {
                    int size = arrayList2.size();
                    TimestampAdjuster timestampAdjuster = this.f56423u;
                    if (i9 >= size) {
                        i2 = i4;
                        i = 0;
                        c8112sc = new C8112sc((InterfaceC12354o50) Assertions.checkNotNull(interfaceC12354o502), format, timestampAdjuster, c8233uO.f58404b, c8233uO.f58405c);
                        break;
                    }
                    int intValue = ((Integer) arrayList2.get(i9)).intValue();
                    if (intValue == 0) {
                        i2 = i4;
                        arrayList = arrayList2;
                        c7999r2 = new C7999r2();
                    } else if (intValue != i4) {
                        i2 = i4;
                        if (intValue == 2) {
                            arrayList = arrayList2;
                            c7999r2 = new C0008A6(0);
                        } else if (intValue != i7) {
                            List list3 = this.f56425w;
                            C1162RP c1162rp4 = C1162RP.f13097b;
                            if (intValue == 8) {
                                arrayList = arrayList2;
                                C1162RP c1162rp5 = c8233uO.f58404b;
                                boolean z4 = c8233uO.f58405c;
                                Metadata metadata = format.metadata;
                                if (metadata == null) {
                                    list = list3;
                                    c1162rp = c1162rp5;
                                } else {
                                    list = list3;
                                    c1162rp = c1162rp5;
                                    int i10 = 0;
                                    while (i10 < metadata.length()) {
                                        Metadata.Entry entry2 = metadata.get(i10);
                                        int i11 = i10;
                                        if (entry2 instanceof C9376Nk0) {
                                            z3 = !((C9376Nk0) entry2).f10417c.isEmpty();
                                            break;
                                        }
                                        i10 = i11 + 1;
                                    }
                                }
                                z3 = false;
                                int i12 = z3 ? 4 : 0;
                                if (z4) {
                                    c1162rp2 = c1162rp;
                                } else {
                                    i12 |= 32;
                                    c1162rp2 = c1162rp4;
                                }
                                if (list != null) {
                                    list2 = list;
                                } else {
                                    C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
                                    list2 = C11081gG1.f45491e;
                                }
                                c7999r2 = new C9362Nd0(c1162rp2, i12, timestampAdjuster, list2);
                            } else if (intValue == 11) {
                                arrayList = arrayList2;
                                C1162RP c1162rp6 = c8233uO.f58404b;
                                boolean z5 = c8233uO.f58405c;
                                if (list3 != null) {
                                    i3 = 48;
                                } else {
                                    list3 = Collections.singletonList(new Format.Builder().setSampleMimeType(MimeTypes.APPLICATION_CEA608).build());
                                    i3 = 16;
                                }
                                String str = format.codecs;
                                if (TextUtils.isEmpty(str)) {
                                    c1162rp3 = c1162rp6;
                                } else {
                                    c1162rp3 = c1162rp6;
                                    if (!MimeTypes.containsCodecsCorrespondingToMimeType(str, MimeTypes.AUDIO_AAC)) {
                                        i3 |= 2;
                                    }
                                    if (!MimeTypes.containsCodecsCorrespondingToMimeType(str, "video/avc")) {
                                        i3 |= 4;
                                    }
                                }
                                C10158af2 c10158af2 = new C10158af2(2, !z5 ? 1 : 0, !z5 ? c1162rp4 : c1162rp3, timestampAdjuster, new C7888pQ(i3, list3));
                                timestampAdjuster = timestampAdjuster;
                                c7999r2 = c10158af2;
                            } else if (intValue != 13) {
                                arrayList = arrayList2;
                                c7999r2 = null;
                            } else {
                                arrayList = arrayList2;
                                c7999r2 = new As2(format.language, timestampAdjuster, c8233uO.f58404b, c8233uO.f58405c);
                            }
                        } else {
                            arrayList = arrayList2;
                            c7999r2 = new C13490v21(0L);
                        }
                    } else {
                        i2 = i4;
                        arrayList = arrayList2;
                        c7999r2 = new C8211u2();
                    }
                    InterfaceC12354o50 interfaceC12354o503 = (InterfaceC12354o50) Assertions.checkNotNull(c7999r2);
                    try {
                        z2 = interfaceC12354o503.mo88b(c6756iO);
                        i = 0;
                        c6756iO.f47094f = 0;
                    } catch (EOFException unused3) {
                        i = 0;
                        c6756iO.f47094f = 0;
                        z2 = false;
                    } catch (Throwable th) {
                        c6756iO.f47094f = 0;
                        throw th;
                    }
                    if (z2) {
                        c8112sc = new C8112sc(interfaceC12354o503, format, timestampAdjuster, c8233uO.f58404b, c8233uO.f58405c);
                        break;
                    }
                    InterfaceC12354o50 interfaceC12354o504 = interfaceC12354o502;
                    Format format2 = format;
                    if (interfaceC12354o504 != null || (intValue != inferFileTypeFromMimeType && intValue != inferFileTypeFromResponseHeaders && intValue != inferFileTypeFromUri && intValue != 11)) {
                        interfaceC12354o503 = interfaceC12354o504;
                    }
                    i9++;
                    format = format2;
                    arrayList2 = arrayList;
                    i7 = 7;
                    interfaceC12354o502 = interfaceC12354o503;
                    i4 = i2;
                }
                c8112sc2 = c8112sc;
            }
            this.f56404C = c8112sc2;
            InterfaceC12354o50 mo8383e2 = ((InterfaceC12354o50) c8112sc2.f57088b).mo8383e();
            if ((((mo8383e2 instanceof C0008A6) || (mo8383e2 instanceof C7999r2) || (mo8383e2 instanceof C8211u2) || (mo8383e2 instanceof C13490v21)) ? i2 : i) != 0) {
                C9268Lk0 c9268Lk0 = this.f56405D;
                long adjustTsTimestamp = j != j2 ? this.f56423u.adjustTsTimestamp(j) : this.f62129g;
                if (c9268Lk0.f8890V != adjustTsTimestamp) {
                    c9268Lk0.f8890V = adjustTsTimestamp;
                    C9214Kk0[] c9214Kk0Arr = c9268Lk0.f8914v;
                    int length2 = c9214Kk0Arr.length;
                    int i13 = i;
                    while (i13 < length2) {
                        C9214Kk0 c9214Kk0 = c9214Kk0Arr[i13];
                        if (c9214Kk0.f53137F != adjustTsTimestamp) {
                            c9214Kk0.f53137F = adjustTsTimestamp;
                            c9214Kk0.f53164z = i2;
                        }
                        i13++;
                        i2 = 1;
                    }
                }
            } else {
                C9268Lk0 c9268Lk02 = this.f56405D;
                if (c9268Lk02.f8890V != 0) {
                    c9268Lk02.f8890V = 0L;
                    C9214Kk0[] c9214Kk0Arr2 = c9268Lk02.f8914v;
                    int length3 = c9214Kk0Arr2.length;
                    for (int i14 = i; i14 < length3; i14++) {
                        C9214Kk0 c9214Kk02 = c9214Kk0Arr2[i14];
                        if (c9214Kk02.f53137F != 0) {
                            c9214Kk02.f53137F = 0L;
                            c9214Kk02.f53164z = true;
                        }
                    }
                }
            }
            this.f56405D.f8916x.clear();
            ((InterfaceC12354o50) this.f56404C.f57088b).mo90l(this.f56405D);
        } else {
            i = 0;
        }
        C9268Lk0 c9268Lk03 = this.f56405D;
        DrmInitData drmInitData = c9268Lk03.f8891W;
        DrmInitData drmInitData2 = this.f56426x;
        if (!Util.areEqual(drmInitData, drmInitData2)) {
            c9268Lk03.f8891W = drmInitData2;
            int i15 = i;
            while (true) {
                C9214Kk0[] c9214Kk0Arr3 = c9268Lk03.f8914v;
                if (i15 >= c9214Kk0Arr3.length) {
                    break;
                }
                if (c9268Lk03.f8883O[i15]) {
                    C9214Kk0 c9214Kk03 = c9214Kk0Arr3[i15];
                    c9214Kk03.f8157I = drmInitData2;
                    c9214Kk03.f53164z = true;
                }
                i15++;
            }
        }
        return c6756iO;
    }

    @Override // p000.InterfaceC10774eQ0
    public final void load() {
        C8112sc c8112sc;
        Assertions.checkNotNull(this.f56405D);
        if (this.f56404C == null && (c8112sc = this.f56420r) != null) {
            InterfaceC12354o50 mo8383e = ((InterfaceC12354o50) c8112sc.f57088b).mo8383e();
            if ((mo8383e instanceof C10158af2) || (mo8383e instanceof C9362Nd0)) {
                this.f56404C = this.f56420r;
                this.f56407F = false;
            }
        }
        C1221SJ c1221sj = this.f56419q;
        InterfaceC0955OJ interfaceC0955OJ = this.f56418p;
        if (this.f56407F) {
            Assertions.checkNotNull(interfaceC0955OJ);
            Assertions.checkNotNull(c1221sj);
            m33953b(interfaceC0955OJ, c1221sj, this.f56403B, false);
            this.f56406E = 0;
            this.f56407F = false;
        }
        if (this.f56408G) {
            return;
        }
        if (!this.f56422t) {
            m33953b(this.f62131i, this.f62124b, this.f56402A, true);
        }
        this.f56409H = !this.f56408G;
    }
}
