package p000;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UriUtil;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: pk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12620pk0 {

    /* renamed from: a */
    public final InterfaceC12783qk0 f55016a;

    /* renamed from: b */
    public final InterfaceC0955OJ f55017b;

    /* renamed from: c */
    public final InterfaceC0955OJ f55018c;

    /* renamed from: d */
    public final GU1 f55019d;

    /* renamed from: e */
    public final Uri[] f55020e;

    /* renamed from: f */
    public final Format[] f55021f;

    /* renamed from: g */
    public final C8434xO f55022g;

    /* renamed from: h */
    public final TrackGroup f55023h;

    /* renamed from: i */
    public final List f55024i;

    /* renamed from: k */
    public final C13451up1 f55026k;

    /* renamed from: l */
    public boolean f55027l;

    /* renamed from: n */
    public BehindLiveWindowException f55029n;

    /* renamed from: o */
    public Uri f55030o;

    /* renamed from: p */
    public boolean f55031p;

    /* renamed from: q */
    public InterfaceC10558d40 f55032q;

    /* renamed from: s */
    public boolean f55034s;

    /* renamed from: j */
    public final C13316ty2 f55025j = new C13316ty2(13);

    /* renamed from: m */
    public byte[] f55028m = Util.EMPTY_BYTE_ARRAY;

    /* renamed from: r */
    public long f55033r = C1848C.TIME_UNSET;

    public C12620pk0(InterfaceC12783qk0 interfaceC12783qk0, C8434xO c8434xO, Uri[] uriArr, Format[] formatArr, C8168tO c8168tO, InterfaceC13416ud2 interfaceC13416ud2, GU1 gu1, List list, C13451up1 c13451up1) {
        this.f55016a = interfaceC12783qk0;
        this.f55022g = c8434xO;
        this.f55020e = uriArr;
        this.f55021f = formatArr;
        this.f55019d = gu1;
        this.f55024i = list;
        this.f55026k = c13451up1;
        InterfaceC0955OJ createDataSource = c8168tO.f57682a.createDataSource();
        this.f55017b = createDataSource;
        if (interfaceC13416ud2 != null) {
            createDataSource.addTransferListener(interfaceC13416ud2);
        }
        this.f55018c = c8168tO.f57682a.createDataSource();
        this.f55023h = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < uriArr.length; i2++) {
            if ((formatArr[i2].roleFlags & 16384) == 0) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        TrackGroup trackGroup = this.f55023h;
        int[] m7527r0 = Uv2.m7527r0(arrayList);
        C12291nk0 c12291nk0 = new C12291nk0(trackGroup, m7527r0);
        Format format = trackGroup.getFormat(m7527r0[0]);
        while (true) {
            if (i >= c12291nk0.f9622b) {
                i = -1;
                break;
            } else if (c12291nk0.f9624d[i] == format) {
                break;
            } else {
                i++;
            }
        }
        c12291nk0.f53421g = i;
        this.f55032q = c12291nk0;
    }

    /* renamed from: a */
    public final FX0[] m33396a(C12946rk0 c12946rk0, long j) {
        List list;
        C12620pk0 c12620pk0 = this;
        C12946rk0 c12946rk02 = c12946rk0;
        int indexOf = c12946rk02 == null ? -1 : c12620pk0.f55023h.indexOf(c12946rk02.f62126d);
        int length = c12620pk0.f55032q.length();
        FX0[] fx0Arr = new FX0[length];
        boolean z = false;
        int i = 0;
        while (i < length) {
            int mo4785e = c12620pk0.f55032q.mo4785e(i);
            Uri uri = c12620pk0.f55020e[mo4785e];
            C8434xO c8434xO = c12620pk0.f55022g;
            if (c8434xO.m35748d(uri)) {
                C14086yk0 m35746b = c8434xO.m35746b(z, uri);
                Assertions.checkNotNull(m35746b);
                long j2 = m35746b.f61356h - c8434xO.f60349n;
                Pair m33398c = c12620pk0.m33398c(c12946rk02, mo4785e != indexOf ? true : z, m35746b, j2, j);
                long longValue = ((Long) m33398c.first).longValue();
                int intValue = ((Integer) m33398c.second).intValue();
                long j3 = m35746b.f61359k;
                AbstractC12315ns0 abstractC12315ns0 = m35746b.f61367s;
                AbstractC12315ns0 abstractC12315ns02 = m35746b.f61366r;
                int i2 = (int) (longValue - j3);
                if (i2 < 0 || abstractC12315ns02.size() < i2) {
                    C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
                    list = C11081gG1.f45491e;
                } else {
                    ArrayList arrayList = new ArrayList();
                    if (i2 < abstractC12315ns02.size()) {
                        if (intValue != -1) {
                            C13598vk0 c13598vk0 = (C13598vk0) abstractC12315ns02.get(i2);
                            if (intValue == 0) {
                                arrayList.add(c13598vk0);
                            } else if (intValue < c13598vk0.f59305m.size()) {
                                AbstractC12315ns0 abstractC12315ns03 = c13598vk0.f59305m;
                                arrayList.addAll(abstractC12315ns03.subList(intValue, abstractC12315ns03.size()));
                            }
                            i2++;
                        }
                        arrayList.addAll(abstractC12315ns02.subList(i2, abstractC12315ns02.size()));
                        intValue = 0;
                    }
                    if (m35746b.f61362n != C1848C.TIME_UNSET) {
                        if (intValue == -1) {
                            intValue = 0;
                        }
                        if (intValue < abstractC12315ns0.size()) {
                            arrayList.addAll(abstractC12315ns0.subList(intValue, abstractC12315ns0.size()));
                        }
                    }
                    list = Collections.unmodifiableList(arrayList);
                }
                fx0Arr[i] = new C12128mk0(j2, list);
            } else {
                fx0Arr[i] = FX0.f4297h9;
            }
            i++;
            c12620pk0 = this;
            c12946rk02 = c12946rk0;
            z = false;
        }
        return fx0Arr;
    }

    /* renamed from: b */
    public final int m33397b(C12946rk0 c12946rk0) {
        int i = c12946rk0.f56417o;
        if (i == -1) {
            return 1;
        }
        C14086yk0 c14086yk0 = (C14086yk0) Assertions.checkNotNull(this.f55022g.m35746b(false, this.f55020e[this.f55023h.indexOf(c12946rk0.f62126d)]));
        long j = c12946rk0.f3454j;
        long j2 = c14086yk0.f61359k;
        AbstractC12315ns0 abstractC12315ns0 = c14086yk0.f61366r;
        int i2 = (int) (j - j2);
        if (i2 < 0) {
            return 1;
        }
        AbstractC12315ns0 abstractC12315ns02 = i2 < abstractC12315ns0.size() ? ((C13598vk0) abstractC12315ns0.get(i2)).f59305m : c14086yk0.f61367s;
        if (i >= abstractC12315ns02.size()) {
            return 2;
        }
        C13272tk0 c13272tk0 = (C13272tk0) abstractC12315ns02.get(i);
        if (c13272tk0.f57960m) {
            return 0;
        }
        return Util.areEqual(Uri.parse(UriUtil.resolve(c14086yk0.f2870a, c13272tk0.f59917a)), c12946rk0.f62124b.f13780a) ? 1 : 2;
    }

    /* renamed from: c */
    public final Pair m33398c(C12946rk0 c12946rk0, boolean z, C14086yk0 c14086yk0, long j, long j2) {
        int i;
        if (c12946rk0 != null) {
            long j3 = c12946rk0.f3454j;
            int i2 = c12946rk0.f56417o;
            if (!z) {
                if (!c12946rk0.f56409H) {
                    return new Pair(Long.valueOf(j3), Integer.valueOf(i2));
                }
                if (i2 == -1) {
                    j3 = j3 != -1 ? j3 + 1 : -1L;
                }
                return new Pair(Long.valueOf(j3), Integer.valueOf(i2 != -1 ? i2 + 1 : -1));
            }
        }
        long j4 = c14086yk0.f61369u;
        AbstractC12315ns0 abstractC12315ns0 = c14086yk0.f61367s;
        long j5 = c14086yk0.f61359k;
        AbstractC12315ns0 abstractC12315ns02 = c14086yk0.f61366r;
        long j6 = j + j4;
        long j7 = (c12946rk0 == null || this.f55031p) ? j2 : c12946rk0.f62129g;
        if (!c14086yk0.f61363o && j7 >= j6) {
            return new Pair(Long.valueOf(j5 + abstractC12315ns02.size()), -1);
        }
        long j8 = j7 - j;
        int i3 = 0;
        int binarySearchFloor = Util.binarySearchFloor((List<? extends Comparable<? super Long>>) abstractC12315ns02, Long.valueOf(j8), true, !this.f55022g.f60348m || c12946rk0 == null);
        long j9 = binarySearchFloor + j5;
        if (binarySearchFloor >= 0) {
            C13598vk0 c13598vk0 = (C13598vk0) abstractC12315ns02.get(binarySearchFloor);
            AbstractC12315ns0 abstractC12315ns03 = j8 < c13598vk0.f59921e + c13598vk0.f59919c ? c13598vk0.f59305m : abstractC12315ns0;
            while (true) {
                if (i3 >= abstractC12315ns03.size()) {
                    break;
                }
                C13272tk0 c13272tk0 = (C13272tk0) abstractC12315ns03.get(i3);
                if (j8 >= c13272tk0.f59921e + c13272tk0.f59919c) {
                    i3++;
                } else if (c13272tk0.f57959l) {
                    j9 += abstractC12315ns03 == abstractC12315ns0 ? 1L : 0L;
                    i = i3;
                }
            }
        }
        i = -1;
        return new Pair(Long.valueOf(j9), Integer.valueOf(i));
    }

    /* renamed from: d */
    public final C11965lk0 m33399d(Uri uri, int i, boolean z) {
        if (uri == null) {
            return null;
        }
        C13316ty2 c13316ty2 = this.f55025j;
        byte[] bArr = (byte[]) ((C12928re0) c13316ty2.f58126a).remove(Assertions.checkNotNull(uri));
        if (bArr != null) {
            return null;
        }
        Map map = Collections.EMPTY_MAP;
        Assertions.checkStateNotNull(uri, "The uri must be set.");
        C1221SJ c1221sj = new C1221SJ(uri, 0L, 1, null, map, 0L, -1L, null, 1);
        Format format = this.f55021f[i];
        int mo104q = this.f55032q.mo104q();
        Object mo102h = this.f55032q.mo102h();
        byte[] bArr2 = this.f55028m;
        C11965lk0 c11965lk0 = new C11965lk0(this.f55018c, c1221sj, 3, format, mo104q, mo102h, C1848C.TIME_UNSET, C1848C.TIME_UNSET);
        if (bArr2 == null) {
            bArr2 = Util.EMPTY_BYTE_ARRAY;
        }
        c11965lk0.f51771j = bArr2;
        return c11965lk0;
    }
}
