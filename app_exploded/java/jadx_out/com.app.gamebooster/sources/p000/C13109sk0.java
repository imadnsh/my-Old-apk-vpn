package p000;

import android.net.Uri;
import android.util.SparseArray;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.Label;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: sk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13109sk0 implements InterfaceC12094mY0, InterfaceC8998Gk0 {

    /* renamed from: a */
    public final InterfaceC12783qk0 f57180a;

    /* renamed from: b */
    public final C8434xO f57181b;

    /* renamed from: c */
    public final C8168tO f57182c;

    /* renamed from: d */
    public final InterfaceC13416ud2 f57183d;

    /* renamed from: e */
    public final InterfaceC8308vX f57184e;

    /* renamed from: f */
    public final C8030rX f57185f;

    /* renamed from: g */
    public final C1550XO f57186g;

    /* renamed from: h */
    public final C13727wY0 f57187h;

    /* renamed from: i */
    public final C1091QM f57188i;

    /* renamed from: j */
    public final IdentityHashMap f57189j;

    /* renamed from: k */
    public final GU1 f57190k;

    /* renamed from: l */
    public final C14046yV0 f57191l;

    /* renamed from: m */
    public final boolean f57192m;

    /* renamed from: n */
    public final int f57193n;

    /* renamed from: o */
    public final C13451up1 f57194o;

    /* renamed from: p */
    public final K71 f57195p = new K71(this, 16);

    /* renamed from: q */
    public InterfaceC11931lY0 f57196q;

    /* renamed from: r */
    public int f57197r;

    /* renamed from: s */
    public Vc2 f57198s;

    /* renamed from: t */
    public C9268Lk0[] f57199t;

    /* renamed from: u */
    public C9268Lk0[] f57200u;

    /* renamed from: v */
    public int f57201v;

    /* renamed from: w */
    public C8009rC f57202w;

    public C13109sk0(InterfaceC12783qk0 interfaceC12783qk0, C8434xO c8434xO, C8168tO c8168tO, InterfaceC13416ud2 interfaceC13416ud2, InterfaceC8308vX interfaceC8308vX, C8030rX c8030rX, C1550XO c1550xo, C13727wY0 c13727wY0, C1091QM c1091qm, C14046yV0 c14046yV0, boolean z, int i, C13451up1 c13451up1) {
        this.f57180a = interfaceC12783qk0;
        this.f57181b = c8434xO;
        this.f57182c = c8168tO;
        this.f57183d = interfaceC13416ud2;
        this.f57184e = interfaceC8308vX;
        this.f57185f = c8030rX;
        this.f57186g = c1550xo;
        this.f57187h = c13727wY0;
        this.f57188i = c1091qm;
        this.f57191l = c14046yV0;
        this.f57192m = z;
        this.f57193n = i;
        this.f57194o = c13451up1;
        c14046yV0.getClass();
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        C11081gG1 c11081gG1 = C11081gG1.f45491e;
        this.f57202w = new C8009rC(c11081gG1, c11081gG1);
        this.f57189j = new IdentityHashMap();
        this.f57190k = new GU1(3);
        this.f57199t = new C9268Lk0[0];
        this.f57200u = new C9268Lk0[0];
    }

    /* renamed from: i */
    public static Format m34411i(Format format, Format format2, boolean z) {
        Metadata metadata;
        int i;
        String str;
        String str2;
        List<Label> list;
        int i2;
        int i3;
        String str3;
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        C11081gG1 c11081gG1 = C11081gG1.f45491e;
        if (format2 != null) {
            str2 = format2.codecs;
            metadata = format2.metadata;
            i2 = format2.channelCount;
            i = format2.selectionFlags;
            i3 = format2.roleFlags;
            str = format2.language;
            str3 = format2.label;
            list = format2.labels;
        } else {
            String codecsOfType = Util.getCodecsOfType(format.codecs, 1);
            metadata = format.metadata;
            if (z) {
                i2 = format.channelCount;
                i = format.selectionFlags;
                i3 = format.roleFlags;
                str = format.language;
                str3 = format.label;
                str2 = codecsOfType;
                list = format.labels;
            } else {
                i = 0;
                str = null;
                str2 = codecsOfType;
                list = c11081gG1;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        return new Format.Builder().setId(format.f21171id).setLabel(str3).setLabels(list).setContainerMimeType(format.containerMimeType).setSampleMimeType(MimeTypes.getMediaMimeType(str2)).setCodecs(str2).setMetadata(metadata).setAverageBitrate(z ? format.averageBitrate : -1).setPeakBitrate(z ? format.peakBitrate : -1).setChannelCount(i2).setSelectionFlags(i).setRoleFlags(i3).setLanguage(str).build();
    }

    @Override // p000.InterfaceC8998Gk0
    /* renamed from: a */
    public final void mo2785a() {
        for (C9268Lk0 c9268Lk0 : this.f57199t) {
            C0495HS c0495hs = c9268Lk0.f8902j;
            ArrayList arrayList = c9268Lk0.f8906n;
            if (!arrayList.isEmpty()) {
                C12946rk0 c12946rk0 = (C12946rk0) AbstractC13032sC2.m34149C(arrayList);
                int m33397b = c9268Lk0.f8896d.m33397b(c12946rk0);
                if (m33397b == 1) {
                    c12946rk0.f56412K = true;
                } else if (m33397b == 0) {
                    c9268Lk0.f8910r.post(new RunnableC1614YN(11, c9268Lk0, c12946rk0));
                } else if (m33397b == 2 && !c9268Lk0.f8888T && c0495hs.m3160I()) {
                    c0495hs.m3186s();
                }
            }
        }
        this.f57196q.onContinueLoadingRequested(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x011e, code lost:
    
        if (r44 != r3.f8884P) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ac  */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mo5004b(p000.InterfaceC10558d40[] r40, boolean[] r41, p000.InterfaceC12397oL1[] r42, boolean[] r43, long r44) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13109sk0.mo5004b(d40[], boolean[], oL1[], boolean[], long):long");
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        return this.f57202w.mo4485c();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        C9268Lk0[] c9268Lk0Arr = this.f57200u;
        int length = c9268Lk0Arr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            C9268Lk0 c9268Lk0 = c9268Lk0Arr[i];
            if (c9268Lk0.f8869A == 2) {
                C12620pk0 c12620pk0 = c9268Lk0.f8896d;
                C8434xO c8434xO = c12620pk0.f55022g;
                int mo101b = c12620pk0.f55032q.mo101b();
                Uri[] uriArr = c12620pk0.f55020e;
                C14086yk0 m35746b = (mo101b >= uriArr.length || mo101b == -1) ? null : c8434xO.m35746b(true, uriArr[c12620pk0.f55032q.mo4791o()]);
                if (m35746b != null) {
                    AbstractC12315ns0 abstractC12315ns0 = m35746b.f61366r;
                    if (!abstractC12315ns0.isEmpty() && m35746b.f2872c) {
                        long j2 = m35746b.f61356h - c8434xO.f60349n;
                        long j3 = j - j2;
                        int binarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) abstractC12315ns0, Long.valueOf(j3), true, true);
                        long j4 = ((C13598vk0) abstractC12315ns0.get(binarySearchFloor)).f59921e;
                        return wo1.m7933a(j3, j4, binarySearchFloor != abstractC12315ns0.size() - 1 ? ((C13598vk0) abstractC12315ns0.get(binarySearchFloor + 1)).f59921e : j4) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0090, code lost:
    
        if ((((p000.C8365wO) r9.f55022g.f60339d.get(r18)) != null ? !p000.C8365wO.m35385b(r4, r13) : false) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0056 A[SYNTHETIC] */
    @Override // p000.InterfaceC8998Gk0
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo2786e(android.net.Uri r18, p000.C6454dm r19, boolean r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            Lk0[] r2 = r0.f57199t
            int r3 = r2.length
            r6 = 0
            r7 = 1
        L9:
            if (r6 >= r3) goto La3
            r8 = r2[r6]
            pk0 r9 = r8.f8896d
            android.net.Uri[] r10 = r9.f55020e
            boolean r11 = androidx.media3.common.util.Util.contains(r10, r1)
            if (r11 != 0) goto L1e
            r8 = r19
            r4 = 1
            r16 = 1
            goto L9e
        L1e:
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r20 != 0) goto L40
            XO r8 = r8.f8901i
            d40 r13 = r9.f55032q
            ti r13 = p000.AbstractC10478cd2.m11073a(r13)
            r8.getClass()
            r8 = r19
            XP0 r13 = p000.C1550XO.m8199a(r13, r8)
            if (r13 == 0) goto L42
            int r14 = r13.f17643a
            r15 = 2
            if (r14 != r15) goto L42
            long r13 = r13.f17644b
            goto L43
        L40:
            r8 = r19
        L42:
            r13 = r11
        L43:
            r15 = 0
            r16 = 1
        L46:
            int r4 = r10.length
            r5 = -1
            if (r15 >= r4) goto L56
            r4 = r10[r15]
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L53
            goto L57
        L53:
            int r15 = r15 + 1
            goto L46
        L56:
            r15 = r5
        L57:
            if (r15 != r5) goto L5c
        L59:
            r4 = r16
            goto L94
        L5c:
            d40 r4 = r9.f55032q
            int r4 = r4.mo4788j(r15)
            if (r4 != r5) goto L65
            goto L59
        L65:
            boolean r5 = r9.f55034s
            android.net.Uri r10 = r9.f55030o
            boolean r10 = r1.equals(r10)
            r5 = r5 | r10
            r9.f55034s = r5
            int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r5 == 0) goto L59
            d40 r5 = r9.f55032q
            boolean r4 = r5.mo4786f(r4, r13)
            if (r4 == 0) goto L93
            xO r4 = r9.f55022g
            java.util.HashMap r4 = r4.f60339d
            java.lang.Object r4 = r4.get(r1)
            wO r4 = (p000.C8365wO) r4
            if (r4 == 0) goto L8f
            boolean r4 = p000.C8365wO.m35385b(r4, r13)
            r4 = r4 ^ 1
            goto L90
        L8f:
            r4 = 0
        L90:
            if (r4 == 0) goto L93
            goto L59
        L93:
            r4 = 0
        L94:
            if (r4 == 0) goto L9d
            int r4 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r4 == 0) goto L9d
            r4 = r16
            goto L9e
        L9d:
            r4 = 0
        L9e:
            r7 = r7 & r4
            int r6 = r6 + 1
            goto L9
        La3:
            lY0 r1 = r0.f57196q
            r1.onContinueLoadingRequested(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13109sk0.mo2786e(android.net.Uri, dm, boolean):boolean");
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    public final long mo5006f(long j) {
        C9268Lk0[] c9268Lk0Arr = this.f57200u;
        if (c9268Lk0Arr.length > 0) {
            boolean m4483G = c9268Lk0Arr[0].m4483G(j, false);
            int i = 1;
            while (true) {
                C9268Lk0[] c9268Lk0Arr2 = this.f57200u;
                if (i >= c9268Lk0Arr2.length) {
                    break;
                }
                c9268Lk0Arr2[i].m4483G(j, m4483G);
                i++;
            }
            if (m4483G) {
                ((SparseArray) this.f57190k.f5026a).clear();
            }
        }
        return j;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        return C1848C.TIME_UNSET;
    }

    /* renamed from: h */
    public final C9268Lk0 m34412h(String str, int i, Uri[] uriArr, Format[] formatArr, Format format, List list, Map map, long j) {
        return new C9268Lk0(str, i, this.f57195p, new C12620pk0(this.f57180a, this.f57181b, uriArr, formatArr, this.f57182c, this.f57183d, this.f57190k, list, this.f57194o), map, this.f57188i, j, format, this.f57184e, this.f57185f, this.f57186g, this.f57187h, this.f57193n);
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return this.f57202w.isLoading();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
        for (C9268Lk0 c9268Lk0 : this.f57199t) {
            c9268Lk0.m4480D();
            if (c9268Lk0.f8888T && !c9268Lk0.f8872D) {
                throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        InterfaceC12783qk0 interfaceC12783qk0;
        boolean z;
        List list;
        List list2;
        int i;
        boolean z2;
        boolean z3;
        int i2;
        boolean z4;
        Uri[] uriArr;
        this.f57196q = interfaceC11931lY0;
        C8434xO c8434xO = this.f57181b;
        c8434xO.getClass();
        Assertions.checkNotNull(this);
        c8434xO.f60340e.add(this);
        C8782Ck0 c8782Ck0 = (C8782Ck0) Assertions.checkNotNull(c8434xO.f60345j);
        Map map = Collections.EMPTY_MAP;
        List list3 = c8782Ck0.f2181e;
        List list4 = c8782Ck0.f2183g;
        boolean isEmpty = list3.isEmpty();
        List list5 = c8782Ck0.f2184h;
        int i3 = 0;
        this.f57197r = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC12783qk0 interfaceC12783qk02 = this.f57180a;
        boolean z5 = this.f57192m;
        if (isEmpty) {
            interfaceC12783qk0 = interfaceC12783qk02;
            z = z5;
            list = list4;
            list2 = list5;
        } else {
            List list6 = c8782Ck0.f2181e;
            Format format = c8782Ck0.f2186j;
            int size = list6.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            while (true) {
                list2 = list5;
                if (i4 >= list6.size()) {
                    break;
                }
                Format format2 = ((C8728Bk0) list6.get(i4)).f1261b;
                if (format2.height > 0 || Util.getCodecsOfType(format2.codecs, 2) != null) {
                    iArr[i4] = 2;
                    i5++;
                } else if (Util.getCodecsOfType(format2.codecs, 1) != null) {
                    iArr[i4] = 1;
                    i3++;
                } else {
                    iArr[i4] = -1;
                }
                i4++;
                list5 = list2;
            }
            if (i5 > 0) {
                z3 = false;
                z4 = z5;
                i2 = i5;
                z2 = true;
            } else {
                if (i3 < size) {
                    z2 = false;
                    i2 = size - i3;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                    i2 = size;
                }
                z4 = z5;
            }
            Uri[] uriArr2 = new Uri[i2];
            boolean z6 = z3;
            Format[] formatArr = new Format[i2];
            int[] iArr2 = new int[i2];
            int i6 = 0;
            boolean z7 = z2;
            int i7 = 0;
            while (i7 < list6.size()) {
                if (z7) {
                    uriArr = uriArr2;
                    if (iArr[i7] != 2) {
                        i7++;
                        uriArr2 = uriArr;
                    }
                } else {
                    uriArr = uriArr2;
                }
                if (!z6 || iArr[i7] != 1) {
                    C8728Bk0 c8728Bk0 = (C8728Bk0) list6.get(i7);
                    uriArr[i6] = c8728Bk0.f1260a;
                    formatArr[i6] = c8728Bk0.f1261b;
                    iArr2[i6] = i7;
                    i6++;
                }
                i7++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str = formatArr[0].codecs;
            int codecCountOfType = Util.getCodecCountOfType(str, 2);
            int codecCountOfType2 = Util.getCodecCountOfType(str, 1);
            boolean z8 = (codecCountOfType2 == 1 || (codecCountOfType2 == 0 && list4.isEmpty())) && codecCountOfType <= 1 && codecCountOfType2 + codecCountOfType > 0;
            z = z4;
            list = list4;
            interfaceC12783qk0 = interfaceC12783qk02;
            C9268Lk0 m34412h = m34412h(C5126m4.i.f35958c0, (z7 || codecCountOfType2 <= 0) ? 0 : 1, uriArr3, formatArr, c8782Ck0.f2186j, c8782Ck0.f2187k, map, j);
            arrayList.add(m34412h);
            arrayList2.add(iArr2);
            if (z && z8) {
                ArrayList arrayList3 = new ArrayList();
                if (codecCountOfType > 0) {
                    Format[] formatArr2 = new Format[i2];
                    int i8 = 0;
                    while (i8 < i2) {
                        Format format3 = formatArr[i8];
                        String codecsOfType = Util.getCodecsOfType(format3.codecs, 2);
                        formatArr2[i8] = new Format.Builder().setId(format3.f21171id).setLabel(format3.label).setLabels(format3.labels).setContainerMimeType(format3.containerMimeType).setSampleMimeType(MimeTypes.getMediaMimeType(codecsOfType)).setCodecs(codecsOfType).setMetadata(format3.metadata).setAverageBitrate(format3.averageBitrate).setPeakBitrate(format3.peakBitrate).setWidth(format3.width).setHeight(format3.height).setFrameRate(format3.frameRate).setSelectionFlags(format3.selectionFlags).setRoleFlags(format3.roleFlags).build();
                        i8++;
                        formatArr = formatArr;
                    }
                    Format[] formatArr3 = formatArr;
                    arrayList3.add(new TrackGroup(C5126m4.i.f35958c0, formatArr2));
                    if (codecCountOfType2 > 0 && (format != null || list.isEmpty())) {
                        arrayList3.add(new TrackGroup("main:audio", m34411i(formatArr3[0], format, false)));
                    }
                    List list7 = c8782Ck0.f2187k;
                    if (list7 != null) {
                        for (int i9 = 0; i9 < list7.size(); i9++) {
                            arrayList3.add(new TrackGroup(AbstractC9327Mm1.m4805l(i9, "main:cc:"), ((C8233uO) interfaceC12783qk0).m34882b((Format) list7.get(i9))));
                        }
                    }
                } else {
                    Format[] formatArr4 = new Format[i2];
                    for (int i10 = 0; i10 < i2; i10++) {
                        formatArr4[i10] = m34411i(formatArr[i10], format, true);
                    }
                    arrayList3.add(new TrackGroup(C5126m4.i.f35958c0, formatArr4));
                }
                TrackGroup trackGroup = new TrackGroup("main:id3", new Format.Builder().setId("ID3").setSampleMimeType(MimeTypes.APPLICATION_ID3).build());
                arrayList3.add(trackGroup);
                m34412h.m4481E((TrackGroup[]) arrayList3.toArray(new TrackGroup[0]), arrayList3.indexOf(trackGroup));
            }
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        ArrayList arrayList5 = new ArrayList(list.size());
        ArrayList arrayList6 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        int i11 = 0;
        while (i11 < list.size()) {
            List list8 = list;
            String str2 = ((C8674Ak0) list8.get(i11)).f482c;
            if (hashSet.add(str2)) {
                arrayList4.clear();
                arrayList5.clear();
                arrayList6.clear();
                boolean z9 = true;
                for (int i12 = 0; i12 < list8.size(); i12++) {
                    if (Util.areEqual(str2, ((C8674Ak0) list8.get(i12)).f482c)) {
                        C8674Ak0 c8674Ak0 = (C8674Ak0) list8.get(i12);
                        arrayList6.add(Integer.valueOf(i12));
                        Uri uri = c8674Ak0.f480a;
                        Format format4 = c8674Ak0.f481b;
                        arrayList4.add(uri);
                        arrayList5.add(format4);
                        z9 &= Util.getCodecCountOfType(format4.codecs, 1) == 1;
                    }
                }
                String concat = "audio:".concat(str2);
                list = list8;
                i = i11;
                C9268Lk0 m34412h2 = m34412h(concat, 1, (Uri[]) arrayList4.toArray((Uri[]) Util.castNonNullTypeArray(new Uri[0])), (Format[]) arrayList5.toArray(new Format[0]), null, Collections.EMPTY_LIST, map, j);
                arrayList2.add(Uv2.m7527r0(arrayList6));
                arrayList.add(m34412h2);
                if (z && z9) {
                    m34412h2.m4481E(new TrackGroup[]{new TrackGroup(concat, (Format[]) arrayList5.toArray(new Format[0]))}, new int[0]);
                }
            } else {
                i = i11;
                list = list8;
            }
            i11 = i + 1;
        }
        this.f57201v = arrayList.size();
        for (int i13 = 0; i13 < list2.size(); i13++) {
            C8674Ak0 c8674Ak02 = (C8674Ak0) list2.get(i13);
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i13, "subtitle:", ":");
            m4814u.append(c8674Ak02.f482c);
            String sb = m4814u.toString();
            Format format5 = c8674Ak02.f481b;
            C9268Lk0 m34412h3 = m34412h(sb, 3, new Uri[]{c8674Ak02.f480a}, new Format[]{format5}, null, Collections.EMPTY_LIST, map, j);
            arrayList2.add(new int[]{i13});
            arrayList.add(m34412h3);
            m34412h3.m4481E(new TrackGroup[]{new TrackGroup(sb, ((C8233uO) interfaceC12783qk0).m34882b(format5))}, new int[0]);
        }
        this.f57199t = (C9268Lk0[]) arrayList.toArray(new C9268Lk0[0]);
        this.f57197r = this.f57199t.length;
        for (int i14 = 0; i14 < this.f57201v; i14++) {
            this.f57199t[i14].f8896d.f55027l = true;
        }
        for (C9268Lk0 c9268Lk0 : this.f57199t) {
            if (!c9268Lk0.f8872D) {
                C12570pQ0 c12570pQ0 = new C12570pQ0();
                c12570pQ0.f54804a = c9268Lk0.f8884P;
                c9268Lk0.mo4491o(new C12733qQ0(c12570pQ0));
            }
        }
        this.f57200u = this.f57199t;
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        return (Vc2) Assertions.checkNotNull(this.f57198s);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        if (this.f57198s != null) {
            return this.f57202w.mo4491o(c12733qQ0);
        }
        for (C9268Lk0 c9268Lk0 : this.f57199t) {
            if (!c9268Lk0.f8872D) {
                C12570pQ0 c12570pQ0 = new C12570pQ0();
                c12570pQ0.f54804a = c9268Lk0.f8884P;
                c9268Lk0.mo4491o(new C12733qQ0(c12570pQ0));
            }
        }
        return false;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        return this.f57202w.mo4492p();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
        for (C9268Lk0 c9268Lk0 : this.f57200u) {
            if (c9268Lk0.f8871C && !c9268Lk0.m4478B()) {
                int length = c9268Lk0.f8914v.length;
                for (int i = 0; i < length; i++) {
                    c9268Lk0.f8914v[i].m32678f(j, z, c9268Lk0.f8882N[i]);
                }
            }
        }
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
        this.f57202w.mo4495t(j);
    }
}
