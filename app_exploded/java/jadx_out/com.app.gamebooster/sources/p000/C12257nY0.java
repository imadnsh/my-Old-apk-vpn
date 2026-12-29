package p000;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: nY0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12257nY0 {

    /* renamed from: a */
    public final Object f53295a;

    /* renamed from: b */
    public final Object f53296b;

    /* renamed from: c */
    public final InterfaceC12397oL1[] f53297c;

    /* renamed from: d */
    public boolean f53298d;

    /* renamed from: e */
    public boolean f53299e;

    /* renamed from: f */
    public C12422oY0 f53300f;

    /* renamed from: g */
    public boolean f53301g;

    /* renamed from: h */
    public final boolean[] f53302h;

    /* renamed from: i */
    public final UG1[] f53303i;

    /* renamed from: j */
    public final AbstractC10968fd2 f53304j;

    /* renamed from: k */
    public final GY0 f53305k;

    /* renamed from: l */
    public C12257nY0 f53306l;

    /* renamed from: m */
    public Vc2 f53307m;

    /* renamed from: n */
    public C11131gd2 f53308n;

    /* renamed from: o */
    public long f53309o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [uy] */
    public C12257nY0(UG1[] ug1Arr, long j, AbstractC10968fd2 abstractC10968fd2, C1091QM c1091qm, GY0 gy0, C12422oY0 c12422oY0, C11131gd2 c11131gd2) {
        this.f53303i = ug1Arr;
        this.f53309o = j;
        this.f53304j = abstractC10968fd2;
        this.f53305k = gy0;
        C12912rY0 c12912rY0 = c12422oY0.f54043a;
        this.f53296b = c12912rY0.f56196a;
        this.f53300f = c12422oY0;
        this.f53307m = Vc2.f16373d;
        this.f53308n = c11131gd2;
        this.f53297c = new InterfaceC12397oL1[ug1Arr.length];
        this.f53302h = new boolean[ug1Arr.length];
        long j2 = c12422oY0.f54044b;
        long j3 = c12422oY0.f54046d;
        gy0.getClass();
        Object obj = c12912rY0.f56196a;
        int i = AbstractC7862p0.f54520c;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        C12912rY0 m33836a = c12912rY0.m33836a(pair.second);
        EY0 ey0 = (EY0) Assertions.checkNotNull((EY0) gy0.f5057d.get(obj2));
        gy0.f5060g.add(ey0);
        DY0 dy0 = (DY0) gy0.f5059f.get(ey0);
        if (dy0 != null) {
            ((AbstractC0052Am) dy0.f2722a).m303m(dy0.f2723b);
        }
        ey0.f3459c.add(m33836a);
        C11764kW0 mo7024c = ey0.f3457a.mo7024c(m33836a, c1091qm, j2);
        gy0.f5056c.put(mo7024c, ey0);
        gy0.m2659c();
        this.f53295a = j3 != C1848C.TIME_UNSET ? new C8271uy(mo7024c, true, 0L, j3) : mo7024c;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, mY0] */
    /* renamed from: a */
    public final long m32753a(C11131gd2 c11131gd2, long j, boolean z, boolean[] zArr) {
        UG1[] ug1Arr;
        InterfaceC12397oL1[] interfaceC12397oL1Arr;
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= c11131gd2.f45713a) {
                break;
            }
            if (z || !c11131gd2.m29802a(this.f53308n, i)) {
                z2 = false;
            }
            this.f53302h[i] = z2;
            i++;
        }
        int i2 = 0;
        while (true) {
            ug1Arr = this.f53303i;
            int length = ug1Arr.length;
            interfaceC12397oL1Arr = this.f53297c;
            if (i2 >= length) {
                break;
            }
            if (((AbstractC0578Im) ug1Arr[i2]).f6582b == -2) {
                interfaceC12397oL1Arr[i2] = null;
            }
            i2++;
        }
        m32754b();
        this.f53308n = c11131gd2;
        m32755c();
        long mo5004b = this.f53295a.mo5004b(c11131gd2.f45715c, this.f53302h, this.f53297c, zArr, j);
        for (int i3 = 0; i3 < ug1Arr.length; i3++) {
            if (((AbstractC0578Im) ug1Arr[i3]).f6582b == -2 && this.f53308n.m29803b(i3)) {
                interfaceC12397oL1Arr[i3] = new C13483v00();
            }
        }
        this.f53299e = false;
        for (int i4 = 0; i4 < interfaceC12397oL1Arr.length; i4++) {
            if (interfaceC12397oL1Arr[i4] != null) {
                Assertions.checkState(c11131gd2.m29803b(i4));
                if (((AbstractC0578Im) ug1Arr[i4]).f6582b != -2) {
                    this.f53299e = true;
                }
            } else {
                Assertions.checkState(c11131gd2.f45715c[i4] == null);
            }
        }
        return mo5004b;
    }

    /* renamed from: b */
    public final void m32754b() {
        if (this.f53306l != null) {
            return;
        }
        int i = 0;
        while (true) {
            C11131gd2 c11131gd2 = this.f53308n;
            if (i >= c11131gd2.f45713a) {
                return;
            }
            boolean m29803b = c11131gd2.m29803b(i);
            InterfaceC10558d40 interfaceC10558d40 = this.f53308n.f45715c[i];
            if (m29803b && interfaceC10558d40 != null) {
                interfaceC10558d40.disable();
            }
            i++;
        }
    }

    /* renamed from: c */
    public final void m32755c() {
        if (this.f53306l != null) {
            return;
        }
        int i = 0;
        while (true) {
            C11131gd2 c11131gd2 = this.f53308n;
            if (i >= c11131gd2.f45713a) {
                return;
            }
            boolean m29803b = c11131gd2.m29803b(i);
            InterfaceC10558d40 interfaceC10558d40 = this.f53308n.f45715c[i];
            if (m29803b && interfaceC10558d40 != null) {
                interfaceC10558d40.enable();
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, tQ1] */
    /* renamed from: d */
    public final long m32756d() {
        if (!this.f53298d) {
            return this.f53300f.f54044b;
        }
        long mo4492p = this.f53299e ? this.f53295a.mo4492p() : Long.MIN_VALUE;
        return mo4492p == Long.MIN_VALUE ? this.f53300f.f54047e : mo4492p;
    }

    /* renamed from: e */
    public final long m32757e() {
        return this.f53300f.f54044b + this.f53309o;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, tQ1] */
    /* renamed from: f */
    public final boolean m32758f() {
        if (this.f53298d) {
            return !this.f53299e || this.f53295a.mo4492p() == Long.MIN_VALUE;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, mY0] */
    /* renamed from: g */
    public final void m32759g() {
        m32754b();
        ?? r0 = this.f53295a;
        try {
            boolean z = r0 instanceof C8271uy;
            GY0 gy0 = this.f53305k;
            if (z) {
                gy0.m2662f(((C8271uy) r0).f58748a);
            } else {
                gy0.m2662f(r0);
            }
        } catch (RuntimeException e) {
            Log.m10129e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v65 */
    /* renamed from: h */
    public final C11131gd2 m32760h(float f, Timeline timeline) {
        C6693hQ c6693hQ;
        TrackGroup trackGroup;
        Pair m32988h;
        boolean z;
        Object obj;
        boolean z2;
        boolean z3;
        C11081gG1 c11081gG1;
        C11081gG1 c11081gG12;
        int i;
        InterfaceC10558d40 c1270t5;
        int[] iArr;
        int i2;
        long[][] jArr;
        TrackGroup trackGroup2;
        int i3;
        int[] iArr2;
        Object c10394c40;
        int i4;
        int[] iArr3;
        C7469jQ c7469jQ;
        int[] iArr4;
        AbstractC10968fd2 abstractC10968fd2 = this.f53304j;
        UG1[] ug1Arr = this.f53303i;
        Vc2 vc2 = this.f53307m;
        C12912rY0 c12912rY0 = this.f53300f.f54043a;
        AbstractC10623dW0 abstractC10623dW0 = (AbstractC10623dW0) abstractC10968fd2;
        abstractC10623dW0.getClass();
        int i5 = 1;
        int[] iArr5 = new int[ug1Arr.length + 1];
        int length = ug1Arr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr6 = new int[ug1Arr.length + 1][][];
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = vc2.f16375a;
            trackGroupArr[i6] = new TrackGroup[i7];
            iArr6[i6] = new int[i7][];
        }
        int length2 = ug1Arr.length;
        int[] iArr7 = new int[length2];
        for (int i8 = 0; i8 < length2; i8++) {
            iArr7[i8] = ug1Arr[i8].mo3664i();
        }
        int i9 = 0;
        while (i9 < vc2.f16375a) {
            TrackGroup m7690a = vc2.m7690a(i9);
            int i10 = m7690a.type == 5 ? i5 : 0;
            int length3 = ug1Arr.length;
            int i11 = i5;
            int i12 = 0;
            int i13 = 0;
            while (i13 < ug1Arr.length) {
                UG1 ug1 = ug1Arr[i13];
                AbstractC10623dW0 abstractC10623dW02 = abstractC10623dW0;
                Vc2 vc22 = vc2;
                int i14 = i5;
                int i15 = 0;
                for (int i16 = 0; i16 < m7690a.length; i16++) {
                    i15 = Math.max(i15, ug1.mo2423e(m7690a.getFormat(i16)) & 7);
                }
                int i17 = iArr5[i13] == 0 ? i14 : 0;
                if (i15 > i12 || (i15 == i12 && i10 != 0 && i11 == 0 && i17 != 0)) {
                    i12 = i15;
                    i11 = i17;
                    length3 = i13;
                }
                i13++;
                i5 = i14;
                abstractC10623dW0 = abstractC10623dW02;
                vc2 = vc22;
            }
            AbstractC10623dW0 abstractC10623dW03 = abstractC10623dW0;
            Vc2 vc23 = vc2;
            int i18 = i5;
            if (length3 == ug1Arr.length) {
                iArr4 = new int[m7690a.length];
            } else {
                UG1 ug12 = ug1Arr[length3];
                int[] iArr8 = new int[m7690a.length];
                for (int i19 = 0; i19 < m7690a.length; i19++) {
                    iArr8[i19] = ug12.mo2423e(m7690a.getFormat(i19));
                }
                iArr4 = iArr8;
            }
            int i20 = iArr5[length3];
            trackGroupArr[length3][i20] = m7690a;
            iArr6[length3][i20] = iArr4;
            iArr5[length3] = i20 + 1;
            i9++;
            i5 = i18;
            abstractC10623dW0 = abstractC10623dW03;
            vc2 = vc23;
        }
        AbstractC10623dW0 abstractC10623dW04 = abstractC10623dW0;
        int i21 = i5;
        int i22 = 0;
        Vc2[] vc2Arr = new Vc2[ug1Arr.length];
        String[] strArr = new String[ug1Arr.length];
        int[] iArr9 = new int[ug1Arr.length];
        for (int i23 = 0; i23 < ug1Arr.length; i23++) {
            int i24 = iArr5[i23];
            vc2Arr[i23] = new Vc2((TrackGroup[]) Util.nullSafeArrayCopy(trackGroupArr[i23], i24));
            iArr6[i23] = (int[][]) Util.nullSafeArrayCopy(iArr6[i23], i24);
            strArr[i23] = ug1Arr[i23].getName();
            iArr9[i23] = ((AbstractC0578Im) ug1Arr[i23]).f6582b;
        }
        C10459cW0 c10459cW0 = new C10459cW0(iArr9, vc2Arr, iArr7, iArr6, new Vc2((TrackGroup[]) Util.nullSafeArrayCopy(trackGroupArr[ug1Arr.length], iArr5[ug1Arr.length])));
        C7804oQ c7804oQ = (C7804oQ) abstractC10623dW04;
        synchronized (c7804oQ.f53975c) {
            try {
                c6693hQ = c7804oQ.f53979g;
                if (c6693hQ.f46288e && Util.SDK_INT >= 32 && (c7469jQ = c7804oQ.f53980h) != null) {
                    Looper looper = (Looper) Assertions.checkStateNotNull(Looper.myLooper());
                    if (c7469jQ.f49991d == null && c7469jQ.f49990c == null) {
                        c7469jQ.f49991d = new C6758iQ(c7804oQ);
                        Handler handler = new Handler(looper);
                        c7469jQ.f49990c = handler;
                        c7469jQ.f49988a.addOnSpatializerStateChangedListener(new ExecutorC8221uC(handler, i21), c7469jQ.f49991d);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i25 = c10459cW0.f22559a;
        C10394c40[] c10394c40Arr = new C10394c40[i25];
        int i26 = 2;
        Pair m32988h2 = c6693hQ.audioOffloadPreferences.audioOffloadMode == 2 ? null : C7804oQ.m32988h(2, c10459cW0, iArr6, new C8585zg(8, c6693hQ, iArr7), new C8579za(8));
        int i27 = 4;
        if ((c6693hQ.isPrioritizeImageOverVideoEnabled || m32988h2 == null) && c6693hQ.audioOffloadPreferences.audioOffloadMode != 2) {
            trackGroup = null;
            m32988h = C7804oQ.m32988h(4, c10459cW0, iArr6, new C7647m(c6693hQ, 20), new C8579za(6));
        } else {
            m32988h = null;
            trackGroup = null;
        }
        if (m32988h != null) {
            c10394c40Arr[((Integer) m32988h.second).intValue()] = (C10394c40) m32988h.first;
        } else if (m32988h2 != null) {
            c10394c40Arr[((Integer) m32988h2.second).intValue()] = (C10394c40) m32988h2.first;
        }
        int i28 = 0;
        while (true) {
            if (i28 >= c10459cW0.f22559a) {
                z = false;
                break;
            }
            if (2 == iArr9[i28] && vc2Arr[i28].f16375a > 0) {
                z = true;
                break;
            }
            i28++;
        }
        Pair m32988h3 = C7804oQ.m32988h(1, c10459cW0, iArr6, new C1951bQ(c7804oQ, c6693hQ, z, iArr7), new C8579za(7));
        if (m32988h3 != null) {
            c10394c40Arr[((Integer) m32988h3.second).intValue()] = (C10394c40) m32988h3.first;
        }
        if (m32988h3 == null) {
            obj = trackGroup;
        } else {
            C10394c40 c10394c402 = (C10394c40) m32988h3.first;
            obj = c10394c402.f22246a.getFormat(c10394c402.f22247b[0]).language;
        }
        int i29 = 3;
        Pair m32988h4 = c6693hQ.audioOffloadPreferences.audioOffloadMode == 2 ? trackGroup : C7804oQ.m32988h(3, c10459cW0, iArr6, new C8585zg(9, c6693hQ, obj), new C8579za(9));
        if (m32988h4 != 0) {
            c10394c40Arr[((Integer) m32988h4.second).intValue()] = (C10394c40) m32988h4.first;
        }
        int i30 = 0;
        while (i30 < i25) {
            int i31 = iArr9[i30];
            if (i31 == i26 || i31 == 1 || i31 == i29 || i31 == i27) {
                i3 = i30;
                iArr2 = iArr9;
            } else {
                Vc2 vc24 = vc2Arr[i30];
                int[][] iArr10 = iArr6[i30];
                if (c6693hQ.audioOffloadPreferences.audioOffloadMode == i26) {
                    i3 = i30;
                    iArr2 = iArr9;
                } else {
                    int i32 = i22;
                    int i33 = i32;
                    TrackGroup trackGroup3 = trackGroup;
                    TrackGroup trackGroup4 = trackGroup3;
                    while (i32 < vc24.f16375a) {
                        TrackGroup m7690a2 = vc24.m7690a(i32);
                        int[] iArr11 = iArr10[i32];
                        int i34 = i30;
                        C6562fQ c6562fQ = trackGroup4;
                        int i35 = i33;
                        TrackGroup trackGroup5 = trackGroup3;
                        int i36 = i22;
                        while (i36 < m7690a2.length) {
                            Vc2 vc25 = vc24;
                            if (UG1.m7297a(iArr11[i36], c6693hQ.f46289f)) {
                                i4 = i36;
                                C6562fQ c6562fQ2 = new C6562fQ(m7690a2.getFormat(i36), iArr11[i4]);
                                if (c6562fQ != 0) {
                                    iArr3 = iArr9;
                                    if (AbstractC0817MA.f9205a.mo4081c(c6562fQ2.f44964b, c6562fQ.f44964b).mo4081c(c6562fQ2.f44963a, c6562fQ.f44963a).mo4083e() <= 0) {
                                    }
                                } else {
                                    iArr3 = iArr9;
                                }
                                c6562fQ = c6562fQ2;
                                trackGroup5 = m7690a2;
                                i35 = i4;
                            } else {
                                i4 = i36;
                                iArr3 = iArr9;
                            }
                            i36 = i4 + 1;
                            vc24 = vc25;
                            iArr9 = iArr3;
                            c6562fQ = c6562fQ;
                        }
                        i32++;
                        trackGroup3 = trackGroup5;
                        i33 = i35;
                        i30 = i34;
                        trackGroup4 = c6562fQ;
                    }
                    i3 = i30;
                    iArr2 = iArr9;
                    if (trackGroup3 != null) {
                        c10394c40 = new C10394c40(i22, trackGroup3, new int[]{i33});
                        c10394c40Arr[i3] = c10394c40;
                    }
                }
                c10394c40 = trackGroup;
                c10394c40Arr[i3] = c10394c40;
            }
            i30 = i3 + 1;
            iArr9 = iArr2;
            i22 = 0;
            i29 = 3;
            i26 = 2;
            i27 = 4;
        }
        int i37 = c10459cW0.f22559a;
        Vc2[] vc2Arr2 = c10459cW0.f22561c;
        HashMap hashMap = new HashMap();
        for (int i38 = 0; i38 < i37; i38++) {
            C7804oQ.m32984b(vc2Arr2[i38], c6693hQ, hashMap);
        }
        C7804oQ.m32984b(c10459cW0.f22564f, c6693hQ, hashMap);
        for (int i39 = 0; i39 < i37; i39++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) hashMap.get(Integer.valueOf(c10459cW0.f22560b[i39]));
            if (trackSelectionOverride != null) {
                c10394c40Arr[i39] = (trackSelectionOverride.trackIndices.isEmpty() || vc2Arr2[i39].m7691b(trackSelectionOverride.mediaTrackGroup) == -1) ? trackGroup : new C10394c40(0, trackSelectionOverride.mediaTrackGroup, Uv2.m7527r0(trackSelectionOverride.trackIndices));
            }
        }
        int i40 = c10459cW0.f22559a;
        for (int i41 = 0; i41 < i40; i41++) {
            Vc2 vc26 = c10459cW0.f22561c[i41];
            Map map = (Map) c6693hQ.f46291h.get(i41);
            if (map != null && map.containsKey(vc26)) {
                Map map2 = (Map) c6693hQ.f46291h.get(i41);
                if (map2 != null && map2.get(vc26) != null) {
                    throw new ClassCastException();
                }
                c10394c40Arr[i41] = trackGroup;
            }
        }
        for (int i42 = 0; i42 < i25; i42++) {
            int i43 = c10459cW0.f22560b[i42];
            if (c6693hQ.f46292i.get(i42) || c6693hQ.disabledTrackTypes.contains(Integer.valueOf(i43))) {
                c10394c40Arr[i42] = trackGroup;
            }
        }
        C1207S5 c1207s5 = c7804oQ.f53977e;
        InterfaceC1376Ul interfaceC1376Ul = (InterfaceC1376Ul) Assertions.checkStateNotNull(c7804oQ.f45085b);
        c1207s5.getClass();
        ArrayList arrayList = new ArrayList();
        int i44 = 0;
        while (i44 < c10394c40Arr.length) {
            C10394c40 c10394c403 = c10394c40Arr[i44];
            if (c10394c403 == 0 || c10394c403.f22247b.length <= 1) {
                trackGroup2 = trackGroup;
                arrayList.add(trackGroup2);
            } else {
                C11500is0 m32841n = AbstractC12315ns0.m32841n();
                m32841n.m29208a(new C1142R5(0L, 0L));
                arrayList.add(m32841n);
                trackGroup2 = trackGroup;
            }
            i44++;
            trackGroup = trackGroup2;
        }
        int length4 = c10394c40Arr.length;
        long[][] jArr2 = new long[length4][];
        int i45 = 0;
        while (i45 < c10394c40Arr.length) {
            C10394c40 c10394c404 = c10394c40Arr[i45];
            if (c10394c404 == 0) {
                jArr2[i45] = new long[0];
                jArr = jArr2;
            } else {
                int[] iArr12 = c10394c404.f22247b;
                jArr2[i45] = new long[iArr12.length];
                int i46 = 0;
                while (i46 < iArr12.length) {
                    int[] iArr13 = iArr12;
                    long[][] jArr3 = jArr2;
                    long j = c10394c404.f22246a.getFormat(iArr12[i46]).bitrate;
                    long[] jArr4 = jArr3[i45];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr4[i46] = j;
                    i46++;
                    jArr2 = jArr3;
                    iArr12 = iArr13;
                }
                jArr = jArr2;
                Arrays.sort(jArr[i45]);
            }
            i45++;
            jArr2 = jArr;
        }
        long[][] jArr5 = jArr2;
        int[] iArr14 = new int[length4];
        long[] jArr6 = new long[length4];
        for (int i47 = 0; i47 < length4; i47++) {
            long[] jArr7 = jArr5[i47];
            jArr6[i47] = jArr7.length == 0 ? 0L : jArr7[0];
        }
        C1270T5.m6930s(arrayList, jArr6);
        Cg2.m1353y(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(X61.f17411b);
        C10066a31 c10066a31 = new C10066a31();
        C10229b31 c10229b31 = new C10229b31(treeMap);
        c10229b31.f21642f = c10066a31;
        int i48 = 0;
        while (i48 < length4) {
            long[] jArr8 = jArr5[i48];
            int i49 = length4;
            if (jArr8.length <= 1) {
                iArr = iArr14;
                i2 = i48;
            } else {
                int length5 = jArr8.length;
                double[] dArr = new double[length5];
                int i50 = 0;
                while (true) {
                    long[] jArr9 = jArr5[i48];
                    iArr = iArr14;
                    int length6 = jArr9.length;
                    double d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    if (i50 >= length6) {
                        break;
                    }
                    int i51 = i48;
                    double[] dArr2 = dArr;
                    long j2 = jArr9[i50];
                    if (j2 != -1) {
                        d = Math.log(j2);
                    }
                    dArr2[i50] = d;
                    i50++;
                    i48 = i51;
                    iArr14 = iArr;
                    dArr = dArr2;
                }
                int i52 = i48;
                double[] dArr3 = dArr;
                int i53 = length5 - 1;
                double d2 = dArr3[i53] - dArr3[0];
                int i54 = 0;
                while (i54 < i53) {
                    double d3 = dArr3[i54];
                    i54++;
                    int i55 = i53;
                    Double valueOf = Double.valueOf(d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1.0d : (((d3 + dArr3[i54]) * 0.5d) - dArr3[0]) / d2);
                    int i56 = i52;
                    Integer valueOf2 = Integer.valueOf(i56);
                    double d4 = d2;
                    Map map3 = c10229b31.f21640d;
                    Collection collection = (Collection) map3.get(valueOf);
                    if (collection == null) {
                        Collection m10540c = c10229b31.m10540c();
                        if (!m10540c.add(valueOf2)) {
                            throw new AssertionError("New Collection violated the Collection spec");
                        }
                        c10229b31.f21641e++;
                        map3.put(valueOf, m10540c);
                    } else if (collection.add(valueOf2)) {
                        c10229b31.f21641e++;
                    }
                    i53 = i55;
                    i52 = i56;
                    d2 = d4;
                }
                i2 = i52;
            }
            i48 = i2 + 1;
            length4 = i49;
            iArr14 = iArr;
        }
        int[] iArr15 = iArr14;
        C0329F1 c0329f1 = c10229b31.f4729b;
        if (c0329f1 == null) {
            c0329f1 = new C0329F1(0, c10229b31);
            c10229b31.f4729b = c0329f1;
        }
        AbstractC12315ns0 m32843q = AbstractC12315ns0.m32843q(c0329f1);
        for (int i57 = 0; i57 < m32843q.size(); i57++) {
            int intValue = ((Integer) m32843q.get(i57)).intValue();
            int i58 = iArr15[intValue] + 1;
            iArr15[intValue] = i58;
            jArr6[intValue] = jArr5[intValue][i58];
            C1270T5.m6930s(arrayList, jArr6);
        }
        for (int i59 = 0; i59 < c10394c40Arr.length; i59++) {
            if (arrayList.get(i59) != null) {
                jArr6[i59] = jArr6[i59] * 2;
            }
        }
        C1270T5.m6930s(arrayList, jArr6);
        C11500is0 m32841n2 = AbstractC12315ns0.m32841n();
        for (int i60 = 0; i60 < arrayList.size(); i60++) {
            C11500is0 c11500is0 = (C11500is0) arrayList.get(i60);
            m32841n2.m29208a(c11500is0 == null ? C11081gG1.f45491e : c11500is0.m31341g());
        }
        C11081gG1 m31341g = m32841n2.m31341g();
        InterfaceC10558d40[] interfaceC10558d40Arr = new InterfaceC10558d40[c10394c40Arr.length];
        int i61 = 0;
        while (i61 < c10394c40Arr.length) {
            C10394c40 c10394c405 = c10394c40Arr[i61];
            if (c10394c405 != 0) {
                int[] iArr16 = c10394c405.f22247b;
                if (iArr16.length != 0) {
                    if (iArr16.length == 1) {
                        c1270t5 = new A80(c10394c405.f22246a, new int[]{iArr16[0]});
                        c11081gG12 = m31341g;
                        i = i61;
                    } else {
                        c11081gG12 = m31341g;
                        i = i61;
                        c1270t5 = new C1270T5(c10394c405.f22246a, iArr16, interfaceC1376Ul, c1207s5.f13626a, c1207s5.f13627b, c1207s5.f13628c, c1207s5.f13629d, c1207s5.f13630e, c1207s5.f13631f, c1207s5.f13632g, (AbstractC12315ns0) m31341g.get(i61), c1207s5.f13633h);
                    }
                    interfaceC10558d40Arr[i] = c1270t5;
                    i61 = i + 1;
                    m31341g = c11081gG12;
                }
            }
            c11081gG12 = m31341g;
            i = i61;
            i61 = i + 1;
            m31341g = c11081gG12;
        }
        VG1[] vg1Arr = new VG1[i25];
        for (int i62 = 0; i62 < i25; i62++) {
            vg1Arr[i62] = (c6693hQ.f46292i.get(i62) || c6693hQ.disabledTrackTypes.contains(Integer.valueOf(c10459cW0.f22560b[i62])) || (c10459cW0.f22560b[i62] != -2 && interfaceC10558d40Arr[i62] == null)) ? null : VG1.f16174c;
        }
        if (c6693hQ.audioOffloadPreferences.audioOffloadMode != 0) {
            int i63 = 0;
            int i64 = -1;
            int i65 = 0;
            while (true) {
                if (i65 < c10459cW0.f22559a) {
                    int i66 = c10459cW0.f22560b[i65];
                    InterfaceC10558d40 interfaceC10558d40 = interfaceC10558d40Arr[i65];
                    if (i66 != 1 && interfaceC10558d40 != null) {
                        break;
                    }
                    if (i66 == 1 && interfaceC10558d40 != null && interfaceC10558d40.length() == 1) {
                        if (C7804oQ.m32987g(c6693hQ, iArr6[i65][c10459cW0.f22561c[i65].m7691b(interfaceC10558d40.mo4789l())][interfaceC10558d40.mo4785e(0)], interfaceC10558d40.mo4792p())) {
                            i63++;
                            i64 = i65;
                        }
                    }
                    i65++;
                } else if (i63 == 1) {
                    int i67 = c6693hQ.audioOffloadPreferences.isGaplessSupportRequired ? 1 : 2;
                    VG1 vg1 = vg1Arr[i64];
                    vg1Arr[i64] = new VG1(i67, vg1 != null && vg1.f16176b);
                }
            }
        }
        Pair create = Pair.create(vg1Arr, interfaceC10558d40Arr);
        InterfaceC10558d40[] interfaceC10558d40Arr2 = (InterfaceC10558d40[]) create.second;
        List[] listArr = new List[interfaceC10558d40Arr2.length];
        for (int i68 = 0; i68 < interfaceC10558d40Arr2.length; i68++) {
            InterfaceC10558d40 interfaceC10558d402 = interfaceC10558d40Arr2[i68];
            if (interfaceC10558d402 != null) {
                c11081gG1 = AbstractC12315ns0.m32846u(interfaceC10558d402);
            } else {
                C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
                c11081gG1 = C11081gG1.f45491e;
            }
            listArr[i68] = c11081gG1;
        }
        C11500is0 c11500is02 = new C11500is0(4);
        int i69 = 0;
        while (true) {
            int i70 = c10459cW0.f22559a;
            Vc2[] vc2Arr3 = c10459cW0.f22561c;
            if (i69 >= i70) {
                break;
            }
            Vc2 vc27 = vc2Arr3[i69];
            List list = listArr[i69];
            int i71 = 0;
            while (i71 < vc27.f16375a) {
                TrackGroup m7690a3 = vc27.m7690a(i71);
                int i72 = vc2Arr3[i69].m7690a(i71).length;
                int[] iArr17 = new int[i72];
                int i73 = 0;
                int i74 = 0;
                while (i73 < i72) {
                    List[] listArr2 = listArr;
                    if ((c10459cW0.f22563e[i69][i71][i73] & 7) == 4) {
                        iArr17[i74] = i73;
                        i74++;
                    }
                    i73++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr17, i74);
                Vc2 vc28 = vc27;
                int i75 = 16;
                String str = null;
                int i76 = 0;
                boolean z4 = false;
                int i77 = 0;
                while (i76 < copyOf.length) {
                    int[] iArr18 = copyOf;
                    String str2 = vc2Arr3[i69].m7690a(i71).getFormat(copyOf[i76]).sampleMimeType;
                    int i78 = i77 + 1;
                    if (i77 == 0) {
                        str = str2;
                    } else {
                        z4 = (!Util.areEqual(str, str2)) | z4;
                    }
                    i75 = Math.min(i75, c10459cW0.f22563e[i69][i71][i76] & 24);
                    i76++;
                    i77 = i78;
                    copyOf = iArr18;
                }
                if (z4) {
                    i75 = Math.min(i75, c10459cW0.f22562d[i69]);
                }
                boolean z5 = i75 != 0;
                int i79 = m7690a3.length;
                int[] iArr19 = new int[i79];
                boolean[] zArr = new boolean[i79];
                for (int i80 = 0; i80 < m7690a3.length; i80++) {
                    iArr19[i80] = c10459cW0.f22563e[i69][i71][i80] & 7;
                    int i81 = 0;
                    while (true) {
                        if (i81 >= list.size()) {
                            z3 = false;
                            break;
                        }
                        InterfaceC10558d40 interfaceC10558d403 = (InterfaceC10558d40) list.get(i81);
                        if (interfaceC10558d403.mo4789l().equals(m7690a3) && interfaceC10558d403.mo4788j(i80) != -1) {
                            z3 = true;
                            break;
                        }
                        i81++;
                    }
                    zArr[i80] = z3;
                }
                c11500is02.m29208a(new Tracks.Group(m7690a3, z5, iArr19, zArr));
                i71++;
                listArr = listArr3;
                vc27 = vc28;
            }
            i69++;
        }
        Vc2 vc29 = c10459cW0.f22564f;
        for (int i82 = 0; i82 < vc29.f16375a; i82++) {
            TrackGroup m7690a4 = vc29.m7690a(i82);
            int[] iArr20 = new int[m7690a4.length];
            Arrays.fill(iArr20, 0);
            c11500is02.m29208a(new Tracks.Group(m7690a4, false, iArr20, new boolean[m7690a4.length]));
        }
        C11131gd2 c11131gd2 = new C11131gd2((VG1[]) create.first, (InterfaceC10558d40[]) create.second, new Tracks(c11500is02.m31341g()), c10459cW0);
        for (int i83 = 0; i83 < c11131gd2.f45713a; i83++) {
            if (c11131gd2.m29803b(i83)) {
                if (c11131gd2.f45715c[i83] == null && ((AbstractC0578Im) this.f53303i[i83]).f6582b != -2) {
                    z2 = false;
                    Assertions.checkState(z2);
                }
                z2 = true;
                Assertions.checkState(z2);
            } else {
                Assertions.checkState(c11131gd2.f45715c[i83] == null);
            }
        }
        for (InterfaceC10558d40 interfaceC10558d404 : c11131gd2.f45715c) {
            if (interfaceC10558d404 != null) {
                interfaceC10558d404.mo4787g(f);
            }
        }
        return c11131gd2;
    }

    /* renamed from: i */
    public final void m32761i() {
        Object obj = this.f53295a;
        if (obj instanceof C8271uy) {
            long j = this.f53300f.f54046d;
            if (j == C1848C.TIME_UNSET) {
                j = Long.MIN_VALUE;
            }
            C8271uy c8271uy = (C8271uy) obj;
            c8271uy.f58752e = 0L;
            c8271uy.f58753f = j;
        }
    }
}
