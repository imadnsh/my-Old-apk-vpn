package p000;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: Lk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9268Lk0 implements InterfaceC10447cQ0, InterfaceC11263hQ0, InterfaceC13223tQ1, InterfaceC12846r50, InterfaceC12069mL1 {

    /* renamed from: Y */
    public static final Set f8868Y = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A */
    public int f8869A;

    /* renamed from: B */
    public int f8870B;

    /* renamed from: C */
    public boolean f8871C;

    /* renamed from: D */
    public boolean f8872D;

    /* renamed from: E */
    public int f8873E;

    /* renamed from: F */
    public Format f8874F;

    /* renamed from: G */
    public Format f8875G;

    /* renamed from: H */
    public boolean f8876H;

    /* renamed from: I */
    public Vc2 f8877I;

    /* renamed from: J */
    public Set f8878J;

    /* renamed from: K */
    public int[] f8879K;

    /* renamed from: L */
    public int f8880L;

    /* renamed from: M */
    public boolean f8881M;

    /* renamed from: N */
    public boolean[] f8882N;

    /* renamed from: O */
    public boolean[] f8883O;

    /* renamed from: P */
    public long f8884P;

    /* renamed from: Q */
    public long f8885Q;

    /* renamed from: R */
    public boolean f8886R;

    /* renamed from: S */
    public boolean f8887S;

    /* renamed from: T */
    public boolean f8888T;

    /* renamed from: U */
    public boolean f8889U;

    /* renamed from: V */
    public long f8890V;

    /* renamed from: W */
    public DrmInitData f8891W;

    /* renamed from: X */
    public C12946rk0 f8892X;

    /* renamed from: a */
    public final String f8893a;

    /* renamed from: b */
    public final int f8894b;

    /* renamed from: c */
    public final K71 f8895c;

    /* renamed from: d */
    public final C12620pk0 f8896d;

    /* renamed from: e */
    public final C1091QM f8897e;

    /* renamed from: f */
    public final Format f8898f;

    /* renamed from: g */
    public final InterfaceC8308vX f8899g;

    /* renamed from: h */
    public final C8030rX f8900h;

    /* renamed from: i */
    public final C1550XO f8901i;

    /* renamed from: j */
    public final C0495HS f8902j = new C0495HS("Loader:HlsSampleStreamWrapper");

    /* renamed from: k */
    public final C13727wY0 f8903k;

    /* renamed from: l */
    public final int f8904l;

    /* renamed from: m */
    public final C11437iV1 f8905m;

    /* renamed from: n */
    public final ArrayList f8906n;

    /* renamed from: o */
    public final List f8907o;

    /* renamed from: p */
    public final RunnableC9106Ik0 f8908p;

    /* renamed from: q */
    public final RunnableC9106Ik0 f8909q;

    /* renamed from: r */
    public final Handler f8910r;

    /* renamed from: s */
    public final ArrayList f8911s;

    /* renamed from: t */
    public final Map f8912t;

    /* renamed from: u */
    public AbstractC8601zw f8913u;

    /* renamed from: v */
    public C9214Kk0[] f8914v;

    /* renamed from: w */
    public int[] f8915w;

    /* renamed from: x */
    public final HashSet f8916x;

    /* renamed from: y */
    public final SparseIntArray f8917y;

    /* renamed from: z */
    public C9160Jk0 f8918z;

    /* JADX WARN: Type inference failed for: r1v12, types: [Ik0] */
    /* JADX WARN: Type inference failed for: r1v13, types: [Ik0] */
    public C9268Lk0(String str, int i, K71 k71, C12620pk0 c12620pk0, Map map, C1091QM c1091qm, long j, Format format, InterfaceC8308vX interfaceC8308vX, C8030rX c8030rX, C1550XO c1550xo, C13727wY0 c13727wY0, int i2) {
        this.f8893a = str;
        this.f8894b = i;
        this.f8895c = k71;
        this.f8896d = c12620pk0;
        this.f8912t = map;
        this.f8897e = c1091qm;
        this.f8898f = format;
        this.f8899g = interfaceC8308vX;
        this.f8900h = c8030rX;
        this.f8901i = c1550xo;
        this.f8903k = c13727wY0;
        this.f8904l = i2;
        C11437iV1 c11437iV1 = new C11437iV1(4);
        c11437iV1.f47148c = null;
        c11437iV1.f47147b = false;
        c11437iV1.f47149d = null;
        this.f8905m = c11437iV1;
        this.f8915w = new int[0];
        Set set = f8868Y;
        this.f8916x = new HashSet(set.size());
        this.f8917y = new SparseIntArray(set.size());
        this.f8914v = new C9214Kk0[0];
        this.f8883O = new boolean[0];
        this.f8882N = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f8906n = arrayList;
        this.f8907o = Collections.unmodifiableList(arrayList);
        this.f8911s = new ArrayList();
        final int i3 = 0;
        this.f8908p = new Runnable(this) { // from class: Ik0

            /* renamed from: b */
            public final /* synthetic */ C9268Lk0 f6566b;

            {
                this.f6566b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.f6566b.m4479C();
                        break;
                    default:
                        C9268Lk0 c9268Lk0 = this.f6566b;
                        c9268Lk0.f8871C = true;
                        c9268Lk0.m4479C();
                        break;
                }
            }
        };
        final int i4 = 1;
        this.f8909q = new Runnable(this) { // from class: Ik0

            /* renamed from: b */
            public final /* synthetic */ C9268Lk0 f6566b;

            {
                this.f6566b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        this.f6566b.m4479C();
                        break;
                    default:
                        C9268Lk0 c9268Lk0 = this.f6566b;
                        c9268Lk0.f8871C = true;
                        c9268Lk0.m4479C();
                        break;
                }
            }
        };
        this.f8910r = Util.createHandlerForCurrentLooper();
        this.f8884P = j;
        this.f8885Q = j;
    }

    /* renamed from: A */
    public static int m4475A(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    /* renamed from: v */
    public static C6500eU m4476v(int i, int i2) {
        Log.m10132w("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new C6500eU();
    }

    /* renamed from: x */
    public static Format m4477x(Format format, Format format2, boolean z) {
        String codecsCorrespondingToMimeType;
        String str;
        if (format == null) {
            return format2;
        }
        int trackType = MimeTypes.getTrackType(format2.sampleMimeType);
        if (Util.getCodecCountOfType(format.codecs, trackType) == 1) {
            codecsCorrespondingToMimeType = Util.getCodecsOfType(format.codecs, trackType);
            str = MimeTypes.getMediaMimeType(codecsCorrespondingToMimeType);
        } else {
            codecsCorrespondingToMimeType = MimeTypes.getCodecsCorrespondingToMimeType(format.codecs, format2.sampleMimeType);
            str = format2.sampleMimeType;
        }
        Format.Builder codecs = format2.buildUpon().setId(format.f21171id).setLabel(format.label).setLabels(format.labels).setLanguage(format.language).setSelectionFlags(format.selectionFlags).setRoleFlags(format.roleFlags).setAverageBitrate(z ? format.averageBitrate : -1).setPeakBitrate(z ? format.peakBitrate : -1).setCodecs(codecsCorrespondingToMimeType);
        if (trackType == 2) {
            codecs.setWidth(format.width).setHeight(format.height).setFrameRate(format.frameRate);
        }
        if (str != null) {
            codecs.setSampleMimeType(str);
        }
        int i = format.channelCount;
        if (i != -1 && trackType == 1) {
            codecs.setChannelCount(i);
        }
        Metadata metadata = format.metadata;
        if (metadata != null) {
            Metadata metadata2 = format2.metadata;
            if (metadata2 != null) {
                metadata = metadata2.copyWithAppendedEntriesFrom(metadata);
            }
            codecs.setMetadata(metadata);
        }
        return codecs.build();
    }

    /* renamed from: B */
    public final boolean m4478B() {
        return this.f8885Q != C1848C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: C */
    public final void m4479C() {
        int i;
        if (!this.f8876H && this.f8879K == null && this.f8871C) {
            int i2 = 0;
            for (C9214Kk0 c9214Kk0 : this.f8914v) {
                if (c9214Kk0.m32686o() == null) {
                    return;
                }
            }
            Vc2 vc2 = this.f8877I;
            if (vc2 != null) {
                int i3 = vc2.f16375a;
                int[] iArr = new int[i3];
                this.f8879K = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        C9214Kk0[] c9214Kk0Arr = this.f8914v;
                        if (i5 < c9214Kk0Arr.length) {
                            Format format = (Format) Assertions.checkStateNotNull(c9214Kk0Arr[i5].m32686o());
                            Format format2 = this.f8877I.m7690a(i4).getFormat(0);
                            String str = format.sampleMimeType;
                            String str2 = format2.sampleMimeType;
                            int trackType = MimeTypes.getTrackType(str);
                            if (trackType == 3) {
                                if (Util.areEqual(str, str2)) {
                                    if ((!MimeTypes.APPLICATION_CEA608.equals(str) && !MimeTypes.APPLICATION_CEA708.equals(str)) || format.accessibilityChannel == format2.accessibilityChannel) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (trackType == MimeTypes.getTrackType(str2)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.f8879K[i4] = i5;
                }
                Iterator it = this.f8911s.iterator();
                while (it.hasNext()) {
                    ((C9052Hk0) it.next()).m3315d();
                }
                return;
            }
            int length = this.f8914v.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                String str3 = ((Format) Assertions.checkStateNotNull(this.f8914v[i6].m32686o())).sampleMimeType;
                if (MimeTypes.isVideo(str3)) {
                    i9 = 2;
                } else if (!MimeTypes.isAudio(str3)) {
                    i9 = MimeTypes.isText(str3) ? 3 : -2;
                }
                if (m4475A(i9) > m4475A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            TrackGroup trackGroup = this.f8896d.f55023h;
            int i10 = trackGroup.length;
            this.f8880L = -1;
            this.f8879K = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.f8879K[i11] = i11;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[length];
            int i12 = 0;
            while (i12 < length) {
                Format format3 = (Format) Assertions.checkStateNotNull(this.f8914v[i12].m32686o());
                String str4 = this.f8893a;
                Format format4 = this.f8898f;
                if (i12 == i7) {
                    Format[] formatArr = new Format[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        Format format5 = trackGroup.getFormat(i13);
                        if (i8 == 1 && format4 != null) {
                            format5 = format5.withManifestFormatInfo(format4);
                        }
                        formatArr[i13] = i10 == 1 ? format3.withManifestFormatInfo(format5) : m4477x(format5, format3, true);
                    }
                    trackGroupArr[i12] = new TrackGroup(str4, formatArr);
                    this.f8880L = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !MimeTypes.isAudio(format3.sampleMimeType)) {
                        format4 = null;
                    }
                    StringBuilder m4816w = AbstractC9327Mm1.m4816w(str4, ":muxed:");
                    m4816w.append(i12 < i7 ? i12 : i12 - 1);
                    i = 0;
                    trackGroupArr[i12] = new TrackGroup(m4816w.toString(), m4477x(format4, format3, false));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.f8877I = m4497w(trackGroupArr);
            Assertions.checkState(this.f8878J == null ? 1 : i14);
            this.f8878J = Collections.EMPTY_SET;
            this.f8872D = true;
            this.f8895c.m3993u();
        }
    }

    /* renamed from: D */
    public final void m4480D() {
        C0495HS c0495hs = this.f8902j;
        IOException iOException = (IOException) c0495hs.f5795c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC10611dQ0 handlerC10611dQ0 = (HandlerC10611dQ0) c0495hs.f5794b;
        if (handlerC10611dQ0 != null) {
            int i = handlerC10611dQ0.f43352a;
            IOException iOException2 = handlerC10611dQ0.f43356e;
            if (iOException2 != null && handlerC10611dQ0.f43357f > i) {
                throw iOException2;
            }
        }
        C12620pk0 c12620pk0 = this.f8896d;
        BehindLiveWindowException behindLiveWindowException = c12620pk0.f55029n;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        Uri uri = c12620pk0.f55030o;
        if (uri == null || !c12620pk0.f55034s) {
            return;
        }
        C8365wO c8365wO = (C8365wO) c12620pk0.f55022g.f60339d.get(uri);
        C0495HS c0495hs2 = c8365wO.f59697b;
        IOException iOException3 = (IOException) c0495hs2.f5795c;
        if (iOException3 != null) {
            throw iOException3;
        }
        HandlerC10611dQ0 handlerC10611dQ02 = (HandlerC10611dQ0) c0495hs2.f5794b;
        if (handlerC10611dQ02 != null) {
            int i2 = handlerC10611dQ02.f43352a;
            IOException iOException4 = handlerC10611dQ02.f43356e;
            if (iOException4 != null && handlerC10611dQ02.f43357f > i2) {
                throw iOException4;
            }
        }
        IOException iOException5 = c8365wO.f59705j;
        if (iOException5 != null) {
            throw iOException5;
        }
    }

    /* renamed from: E */
    public final void m4481E(TrackGroup[] trackGroupArr, int... iArr) {
        this.f8877I = m4497w(trackGroupArr);
        this.f8878J = new HashSet();
        for (int i : iArr) {
            this.f8878J.add(this.f8877I.m7690a(i));
        }
        this.f8880L = 0;
        this.f8910r.post(new RunnableC1027PP(this.f8895c, 17));
        this.f8872D = true;
    }

    /* renamed from: F */
    public final void m4482F() {
        for (C9214Kk0 c9214Kk0 : this.f8914v) {
            c9214Kk0.m32692u(this.f8886R);
        }
        this.f8886R = false;
    }

    /* renamed from: G */
    public final boolean m4483G(long j, boolean z) {
        C12946rk0 c12946rk0;
        boolean z2;
        this.f8884P = j;
        if (m4478B()) {
            this.f8885Q = j;
            return true;
        }
        boolean z3 = this.f8896d.f55031p;
        ArrayList arrayList = this.f8906n;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                c12946rk0 = (C12946rk0) arrayList.get(i);
                if (c12946rk0.f62129g == j) {
                    break;
                }
            }
        }
        c12946rk0 = null;
        if (this.f8871C && !z) {
            int length = this.f8914v.length;
            for (int i2 = 0; i2 < length; i2++) {
                C9214Kk0 c9214Kk0 = this.f8914v[i2];
                if (!(c12946rk0 != null ? c9214Kk0.m32693v(c12946rk0.m33954d(i2)) : c9214Kk0.m32694w(j, false)) && (this.f8883O[i2] || !this.f8881M)) {
                    z2 = false;
                    break;
                }
            }
            z2 = true;
            if (z2) {
                return false;
            }
        }
        this.f8885Q = j;
        this.f8888T = false;
        arrayList.clear();
        C0495HS c0495hs = this.f8902j;
        if (!c0495hs.m3160I()) {
            c0495hs.f5795c = null;
            m4482F();
            return true;
        }
        if (this.f8871C) {
            for (C9214Kk0 c9214Kk02 : this.f8914v) {
                c9214Kk02.m32679g();
            }
        }
        c0495hs.m3186s();
        return true;
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: a */
    public final void mo4484a(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2, boolean z) {
        AbstractC8601zw abstractC8601zw = (AbstractC8601zw) interfaceC10774eQ0;
        this.f8913u = null;
        long j3 = abstractC8601zw.f62123a;
        Uri uri = abstractC8601zw.f62131i.f6153c;
        YP0 yp0 = new YP0(j2);
        this.f8901i.getClass();
        this.f8903k.m35462b(yp0, abstractC8601zw.f62125c, this.f8894b, abstractC8601zw.f62126d, abstractC8601zw.f62127e, abstractC8601zw.f62128f, abstractC8601zw.f62129g, abstractC8601zw.f62130h);
        if (z) {
            return;
        }
        if (m4478B() || this.f8873E == 0) {
            m4482F();
        }
        if (this.f8873E > 0) {
            this.f8895c.onContinueLoadingRequested(this);
        }
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        if (m4478B()) {
            return this.f8885Q;
        }
        if (this.f8888T) {
            return Long.MIN_VALUE;
        }
        return m4499z().f62130h;
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: e */
    public final void mo4486e(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2) {
        AbstractC8601zw abstractC8601zw = (AbstractC8601zw) interfaceC10774eQ0;
        this.f8913u = null;
        if (abstractC8601zw instanceof C11965lk0) {
            C11965lk0 c11965lk0 = (C11965lk0) abstractC8601zw;
            byte[] bArr = c11965lk0.f51771j;
            C12620pk0 c12620pk0 = this.f8896d;
            c12620pk0.f55028m = bArr;
        }
        long j3 = abstractC8601zw.f62123a;
        Uri uri = abstractC8601zw.f62131i.f6153c;
        YP0 yp0 = new YP0(j2);
        this.f8901i.getClass();
        this.f8903k.m35464d(yp0, abstractC8601zw.f62125c, this.f8894b, abstractC8601zw.f62126d, abstractC8601zw.f62127e, abstractC8601zw.f62128f, abstractC8601zw.f62129g, abstractC8601zw.f62130h);
        if (this.f8872D) {
            this.f8895c.onContinueLoadingRequested(this);
            return;
        }
        C12570pQ0 c12570pQ0 = new C12570pQ0();
        c12570pQ0.f54804a = this.f8884P;
        mo4491o(new C12733qQ0(c12570pQ0));
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: h */
    public final void mo4487h(VO1 vo1) {
    }

    @Override // p000.InterfaceC11263hQ0
    /* renamed from: i */
    public final void mo4488i() {
        for (C9214Kk0 c9214Kk0 : this.f8914v) {
            c9214Kk0.m32692u(true);
            InterfaceC7815oX interfaceC7815oX = c9214Kk0.f53146h;
            if (interfaceC7815oX != null) {
                interfaceC7815oX.mo6569d(c9214Kk0.f53143e);
                c9214Kk0.f53146h = null;
                c9214Kk0.f53145g = null;
            }
        }
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return this.f8902j.m3160I();
    }

    @Override // p000.InterfaceC12846r50
    /* renamed from: k */
    public final void mo4489k() {
        this.f8889U = true;
        this.f8910r.post(this.f8909q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [Kk0[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [Kk0[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [Yc2] */
    /* JADX WARN: Type inference failed for: r5v4, types: [Kk0, java.lang.Object, nL1] */
    /* JADX WARN: Type inference failed for: r5v6, types: [eU] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // p000.InterfaceC12846r50
    /* renamed from: n */
    public final Yc2 mo4490n(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = f8868Y;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.f8916x;
        SparseIntArray sparseIntArray = this.f8917y;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            Assertions.checkArgument(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.f8915w[i3] = i;
                }
                r5 = this.f8915w[i3] == i ? this.f8914v[i3] : m4476v(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.f8914v;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.f8915w[i4] == i) {
                    r5 = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (r5 == 0) {
            if (this.f8889U) {
                return m4476v(i, i2);
            }
            int length = this.f8914v.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new C9214Kk0(this.f8897e, this.f8899g, this.f8900h, this.f8912t);
            r5.f53158t = this.f8884P;
            if (z) {
                r5.f8157I = this.f8891W;
                r5.f53164z = true;
            }
            long j = this.f8890V;
            if (r5.f53137F != j) {
                r5.f53137F = j;
                r5.f53164z = true;
            }
            if (this.f8892X != null) {
                r5.f53134C = r1.f56413k;
            }
            r5.f53144f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.f8915w, i5);
            this.f8915w = copyOf;
            copyOf[length] = i;
            this.f8914v = (C9214Kk0[]) Util.nullSafeArrayAppend(this.f8914v, r5);
            boolean[] copyOf2 = Arrays.copyOf(this.f8883O, i5);
            this.f8883O = copyOf2;
            copyOf2[length] = z;
            this.f8881M |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (m4475A(i2) > m4475A(this.f8869A)) {
                this.f8870B = length;
                this.f8869A = i2;
            }
            this.f8882N = Arrays.copyOf(this.f8882N, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        if (this.f8918z == null) {
            this.f8918z = new C9160Jk0(r5, this.f8904l);
        }
        return this.f8918z;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x04d1  */
    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo4491o(p000.C12733qQ0 r71) {
        /*
            Method dump skipped, instructions count: 1397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9268Lk0.mo4491o(qQ0):boolean");
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        long j;
        ArrayList arrayList = this.f8906n;
        if (this.f8888T) {
            return Long.MIN_VALUE;
        }
        if (m4478B()) {
            return this.f8885Q;
        }
        long j2 = this.f8884P;
        C12946rk0 m4499z = m4499z();
        if (!m4499z.f56409H) {
            m4499z = arrayList.size() > 1 ? (C12946rk0) AbstractC8323vk.m35196g(2, arrayList) : null;
        }
        if (m4499z != null) {
            j2 = Math.max(j2, m4499z.f62130h);
        }
        if (this.f8871C) {
            for (C9214Kk0 c9214Kk0 : this.f8914v) {
                synchronized (c9214Kk0) {
                    j = c9214Kk0.f53160v;
                }
                j2 = Math.max(j2, j);
            }
        }
        return j2;
    }

    @Override // p000.InterfaceC12069mL1
    /* renamed from: q */
    public final void mo4493q() {
        this.f8910r.post(this.f8908p);
    }

    @Override // p000.InterfaceC10447cQ0
    /* renamed from: s */
    public final XP0 mo4494s(InterfaceC10774eQ0 interfaceC10774eQ0, long j, long j2, IOException iOException, int i) {
        boolean z;
        XP0 xp0;
        int i2;
        AbstractC8601zw abstractC8601zw = (AbstractC8601zw) interfaceC10774eQ0;
        boolean z2 = abstractC8601zw instanceof C12946rk0;
        if (z2 && !((C12946rk0) abstractC8601zw).f56412K && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i2 = ((HttpDataSource$InvalidResponseCodeException) iOException).f21181d) == 410 || i2 == 404)) {
            return C0495HS.f5789g;
        }
        long j3 = abstractC8601zw.f62131i.f6152b;
        Uri uri = abstractC8601zw.f62131i.f6153c;
        YP0 yp0 = new YP0(j2);
        Util.usToMs(abstractC8601zw.f62129g);
        Util.usToMs(abstractC8601zw.f62130h);
        C6454dm c6454dm = new C6454dm(iOException, i, 10);
        C12620pk0 c12620pk0 = this.f8896d;
        C8189ti m11073a = AbstractC10478cd2.m11073a(c12620pk0.f55032q);
        this.f8901i.getClass();
        XP0 m8199a = C1550XO.m8199a(m11073a, c6454dm);
        if (m8199a == null || m8199a.f17643a != 2) {
            z = false;
        } else {
            long j4 = m8199a.f17644b;
            InterfaceC10558d40 interfaceC10558d40 = c12620pk0.f55032q;
            z = interfaceC10558d40.mo4786f(interfaceC10558d40.mo4788j(c12620pk0.f55023h.indexOf(abstractC8601zw.f62126d)), j4);
        }
        if (z) {
            if (z2 && j3 == 0) {
                ArrayList arrayList = this.f8906n;
                Assertions.checkState(((C12946rk0) arrayList.remove(arrayList.size() - 1)) == abstractC8601zw);
                if (arrayList.isEmpty()) {
                    this.f8885Q = this.f8884P;
                } else {
                    ((C12946rk0) AbstractC13032sC2.m34149C(arrayList)).f56411J = true;
                }
            }
            xp0 = C0495HS.f5790h;
        } else {
            long m8200c = C1550XO.m8200c(c6454dm);
            xp0 = m8200c != C1848C.TIME_UNSET ? new XP0(0, m8200c, false) : C0495HS.f5791i;
        }
        XP0 xp02 = xp0;
        int i3 = xp02.f17643a;
        boolean z3 = i3 == 0 || i3 == 1;
        this.f8903k.m35466f(yp0, abstractC8601zw.f62125c, this.f8894b, abstractC8601zw.f62126d, abstractC8601zw.f62127e, abstractC8601zw.f62128f, abstractC8601zw.f62129g, abstractC8601zw.f62130h, iOException, !z3);
        if (!z3) {
            this.f8913u = null;
        }
        if (z) {
            if (!this.f8872D) {
                C12570pQ0 c12570pQ0 = new C12570pQ0();
                c12570pQ0.f54804a = this.f8884P;
                mo4491o(new C12733qQ0(c12570pQ0));
                return xp02;
            }
            this.f8895c.onContinueLoadingRequested(this);
        }
        return xp02;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
        C0495HS c0495hs = this.f8902j;
        if (((IOException) c0495hs.f5795c) == null && !m4478B()) {
            boolean m3160I = c0495hs.m3160I();
            C12620pk0 c12620pk0 = this.f8896d;
            List list = this.f8907o;
            if (m3160I) {
                Assertions.checkNotNull(this.f8913u);
                if (c12620pk0.f55029n != null ? false : c12620pk0.f55032q.mo6432c(j, this.f8913u, list)) {
                    c0495hs.m3186s();
                    return;
                }
                return;
            }
            int size = list.size();
            while (size > 0 && c12620pk0.m33397b((C12946rk0) list.get(size - 1)) == 2) {
                size--;
            }
            if (size < list.size()) {
                m4498y(size);
            }
            int size2 = (c12620pk0.f55029n != null || c12620pk0.f55032q.length() < 2) ? list.size() : c12620pk0.f55032q.mo4790n(j, list);
            if (size2 < this.f8906n.size()) {
                m4498y(size2);
            }
        }
    }

    /* renamed from: u */
    public final void m4496u() {
        Assertions.checkState(this.f8872D);
        Assertions.checkNotNull(this.f8877I);
        Assertions.checkNotNull(this.f8878J);
    }

    /* renamed from: w */
    public final Vc2 m4497w(TrackGroup[] trackGroupArr) {
        for (int i = 0; i < trackGroupArr.length; i++) {
            TrackGroup trackGroup = trackGroupArr[i];
            Format[] formatArr = new Format[trackGroup.length];
            for (int i2 = 0; i2 < trackGroup.length; i2++) {
                Format format = trackGroup.getFormat(i2);
                formatArr[i2] = format.copyWithCryptoType(this.f8899g.mo9254d(format));
            }
            trackGroupArr[i] = new TrackGroup(trackGroup.f21176id, formatArr);
        }
        return new Vc2(trackGroupArr);
    }

    /* renamed from: y */
    public final void m4498y(int i) {
        ArrayList arrayList;
        long j;
        Assertions.checkState(!this.f8902j.m3160I());
        int i2 = i;
        loop0: while (true) {
            arrayList = this.f8906n;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            }
            int i3 = i2;
            while (true) {
                if (i3 >= arrayList.size()) {
                    C12946rk0 c12946rk0 = (C12946rk0) arrayList.get(i2);
                    for (int i4 = 0; i4 < this.f8914v.length; i4++) {
                        if (this.f8914v[i4].m32683l() > c12946rk0.m33954d(i4)) {
                            break;
                        }
                    }
                    break loop0;
                }
                if (((C12946rk0) arrayList.get(i3)).f56416n) {
                    break;
                } else {
                    i3++;
                }
            }
            i2++;
        }
        if (i2 == -1) {
            return;
        }
        long j2 = m4499z().f62130h;
        C12946rk0 c12946rk02 = (C12946rk0) arrayList.get(i2);
        Util.removeRange(arrayList, i2, arrayList.size());
        int i5 = 0;
        while (i5 < this.f8914v.length) {
            int m33954d = c12946rk02.m33954d(i5);
            C9214Kk0 c9214Kk0 = this.f8914v[i5];
            C11743kL1 c11743kL1 = c9214Kk0.f53139a;
            long m32680h = c9214Kk0.m32680h(m33954d);
            int i6 = c11743kL1.f50778b;
            Assertions.checkArgument(m32680h <= c11743kL1.f50783g);
            c11743kL1.f50783g = m32680h;
            if (m32680h != 0) {
                C11580jL1 c11580jL1 = c11743kL1.f50780d;
                if (m32680h != c11580jL1.f49949a) {
                    while (c11743kL1.f50783g > c11580jL1.f49950b) {
                        c11580jL1 = c11580jL1.f49952d;
                    }
                    C11580jL1 c11580jL12 = (C11580jL1) Assertions.checkNotNull(c11580jL1.f49952d);
                    c11743kL1.m31914a(c11580jL12);
                    C11580jL1 c11580jL13 = new C11580jL1(c11580jL1.f49950b, i6);
                    c11580jL1.f49952d = c11580jL13;
                    j = j2;
                    if (c11743kL1.f50783g == c11580jL1.f49950b) {
                        c11580jL1 = c11580jL13;
                    }
                    c11743kL1.f50782f = c11580jL1;
                    if (c11743kL1.f50781e == c11580jL12) {
                        c11743kL1.f50781e = c11580jL13;
                    }
                    i5++;
                    j2 = j;
                }
            }
            j = j2;
            c11743kL1.m31914a(c11743kL1.f50780d);
            C11580jL1 c11580jL14 = new C11580jL1(c11743kL1.f50783g, i6);
            c11743kL1.f50780d = c11580jL14;
            c11743kL1.f50781e = c11580jL14;
            c11743kL1.f50782f = c11580jL14;
            i5++;
            j2 = j;
        }
        long j3 = j2;
        if (arrayList.isEmpty()) {
            this.f8885Q = this.f8884P;
        } else {
            ((C12946rk0) AbstractC13032sC2.m34149C(arrayList)).f56411J = true;
        }
        this.f8888T = false;
        this.f8903k.m35470j(new C11279hY0(1, this.f8869A, null, 3, null, Util.usToMs(c12946rk02.f62129g), Util.usToMs(j3)));
    }

    /* renamed from: z */
    public final C12946rk0 m4499z() {
        return (C12946rk0) AbstractC8323vk.m35196g(1, this.f8906n);
    }
}
