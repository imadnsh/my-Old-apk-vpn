package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Assertions;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SZ0 implements InterfaceC12094mY0, InterfaceC11931lY0 {

    /* renamed from: a */
    public final InterfaceC12094mY0[] f13976a;

    /* renamed from: b */
    public final IdentityHashMap f13977b;

    /* renamed from: c */
    public final C14046yV0 f13978c;

    /* renamed from: d */
    public final ArrayList f13979d = new ArrayList();

    /* renamed from: e */
    public final HashMap f13980e = new HashMap();

    /* renamed from: f */
    public InterfaceC11931lY0 f13981f;

    /* renamed from: g */
    public Vc2 f13982g;

    /* renamed from: h */
    public InterfaceC12094mY0[] f13983h;

    /* renamed from: i */
    public C8009rC f13984i;

    public SZ0(C14046yV0 c14046yV0, long[] jArr, InterfaceC12094mY0... interfaceC12094mY0Arr) {
        this.f13978c = c14046yV0;
        this.f13976a = interfaceC12094mY0Arr;
        c14046yV0.getClass();
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        C11081gG1 c11081gG1 = C11081gG1.f45491e;
        this.f13984i = new C8009rC(c11081gG1, c11081gG1);
        this.f13977b = new IdentityHashMap();
        this.f13983h = new InterfaceC12094mY0[0];
        for (int i = 0; i < interfaceC12094mY0Arr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.f13976a[i] = new C9356Na2(interfaceC12094mY0Arr[i], j);
            }
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: b */
    public final long mo5004b(InterfaceC10558d40[] interfaceC10558d40Arr, boolean[] zArr, InterfaceC12397oL1[] interfaceC12397oL1Arr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        int[] iArr;
        int[] iArr2 = new int[interfaceC10558d40Arr.length];
        int[] iArr3 = new int[interfaceC10558d40Arr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = interfaceC10558d40Arr.length;
            identityHashMap = this.f13977b;
            if (i2 >= length) {
                break;
            }
            InterfaceC12397oL1 interfaceC12397oL1 = interfaceC12397oL1Arr[i2];
            Integer num = interfaceC12397oL1 == null ? null : (Integer) identityHashMap.get(interfaceC12397oL1);
            iArr2[i2] = num == null ? -1 : num.intValue();
            InterfaceC10558d40 interfaceC10558d40 = interfaceC10558d40Arr[i2];
            if (interfaceC10558d40 != null) {
                String str = interfaceC10558d40.mo4789l().f21176id;
                iArr3[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr3[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = interfaceC10558d40Arr.length;
        InterfaceC12397oL1[] interfaceC12397oL1Arr2 = new InterfaceC12397oL1[length2];
        InterfaceC12397oL1[] interfaceC12397oL1Arr3 = new InterfaceC12397oL1[interfaceC10558d40Arr.length];
        InterfaceC10558d40[] interfaceC10558d40Arr2 = new InterfaceC10558d40[interfaceC10558d40Arr.length];
        InterfaceC12094mY0[] interfaceC12094mY0Arr = this.f13976a;
        ArrayList arrayList = new ArrayList(interfaceC12094mY0Arr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < interfaceC12094mY0Arr.length) {
            int i4 = i;
            while (i4 < interfaceC10558d40Arr.length) {
                interfaceC12397oL1Arr3[i4] = iArr2[i4] == i3 ? interfaceC12397oL1Arr[i4] : null;
                if (iArr3[i4] == i3) {
                    InterfaceC10558d40 interfaceC10558d402 = (InterfaceC10558d40) Assertions.checkNotNull(interfaceC10558d40Arr[i4]);
                    iArr = iArr2;
                    interfaceC10558d40Arr2[i4] = new RZ0(interfaceC10558d402, (TrackGroup) Assertions.checkNotNull((TrackGroup) this.f13980e.get(interfaceC10558d402.mo4789l())));
                } else {
                    iArr = iArr2;
                    interfaceC10558d40Arr2[i4] = null;
                }
                i4++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr2;
            InterfaceC12094mY0[] interfaceC12094mY0Arr2 = interfaceC12094mY0Arr;
            int i5 = i3;
            long mo5004b = interfaceC12094mY0Arr2[i3].mo5004b(interfaceC10558d40Arr2, zArr, interfaceC12397oL1Arr3, zArr2, j2);
            if (i5 == 0) {
                j2 = mo5004b;
            } else if (mo5004b != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < interfaceC10558d40Arr.length; i6++) {
                if (iArr3[i6] == i5) {
                    InterfaceC12397oL1 interfaceC12397oL12 = (InterfaceC12397oL1) Assertions.checkNotNull(interfaceC12397oL1Arr3[i6]);
                    interfaceC12397oL1Arr2[i6] = interfaceC12397oL1Arr3[i6];
                    identityHashMap.put(interfaceC12397oL12, Integer.valueOf(i5));
                    z = true;
                } else if (iArr4[i6] == i5) {
                    Assertions.checkState(interfaceC12397oL1Arr3[i6] == null);
                }
            }
            if (z) {
                arrayList.add(interfaceC12094mY0Arr2[i5]);
            }
            i3 = i5 + 1;
            interfaceC12094mY0Arr = interfaceC12094mY0Arr2;
            iArr2 = iArr4;
            i = 0;
        }
        int i7 = i;
        System.arraycopy(interfaceC12397oL1Arr2, i7, interfaceC12397oL1Arr, i7, length2);
        this.f13983h = (InterfaceC12094mY0[]) arrayList.toArray(new InterfaceC12094mY0[i7]);
        AbstractList m10502J = AbstractC10216az0.m10502J(arrayList, new C0658Jr(17));
        this.f13978c.getClass();
        this.f13984i = new C8009rC(arrayList, m10502J);
        return j2;
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: c */
    public final long mo4485c() {
        return this.f13984i.mo4485c();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: d */
    public final long mo5005d(long j, WO1 wo1) {
        InterfaceC12094mY0[] interfaceC12094mY0Arr = this.f13983h;
        return (interfaceC12094mY0Arr.length > 0 ? interfaceC12094mY0Arr[0] : this.f13976a[0]).mo5005d(j, wo1);
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: f */
    public final long mo5006f(long j) {
        long mo5006f = this.f13983h[0].mo5006f(j);
        int i = 1;
        while (true) {
            InterfaceC12094mY0[] interfaceC12094mY0Arr = this.f13983h;
            if (i >= interfaceC12094mY0Arr.length) {
                return mo5006f;
            }
            if (interfaceC12094mY0Arr[i].mo5006f(mo5006f) != mo5006f) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: g */
    public final long mo5007g() {
        long j = -9223372036854775807L;
        for (InterfaceC12094mY0 interfaceC12094mY0 : this.f13983h) {
            long mo5007g = interfaceC12094mY0.mo5007g();
            if (mo5007g != C1848C.TIME_UNSET) {
                if (j == C1848C.TIME_UNSET) {
                    for (InterfaceC12094mY0 interfaceC12094mY02 : this.f13983h) {
                        if (interfaceC12094mY02 == interfaceC12094mY0) {
                            break;
                        }
                        if (interfaceC12094mY02.mo5006f(mo5007g) != mo5007g) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j = mo5007g;
                } else if (mo5007g != j) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j != C1848C.TIME_UNSET && interfaceC12094mY0.mo5006f(j) != j) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j;
    }

    @Override // p000.InterfaceC13223tQ1
    public final boolean isLoading() {
        return this.f13984i.isLoading();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: j */
    public final void mo5008j() {
        for (InterfaceC12094mY0 interfaceC12094mY0 : this.f13976a) {
            interfaceC12094mY0.mo5008j();
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: l */
    public final void mo5009l(InterfaceC11931lY0 interfaceC11931lY0, long j) {
        this.f13981f = interfaceC11931lY0;
        ArrayList arrayList = this.f13979d;
        InterfaceC12094mY0[] interfaceC12094mY0Arr = this.f13976a;
        Collections.addAll(arrayList, interfaceC12094mY0Arr);
        for (InterfaceC12094mY0 interfaceC12094mY0 : interfaceC12094mY0Arr) {
            interfaceC12094mY0.mo5009l(this, j);
        }
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: m */
    public final Vc2 mo5010m() {
        return (Vc2) Assertions.checkNotNull(this.f13982g);
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: o */
    public final boolean mo4491o(C12733qQ0 c12733qQ0) {
        ArrayList arrayList = this.f13979d;
        if (arrayList.isEmpty()) {
            return this.f13984i.mo4491o(c12733qQ0);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC12094mY0) arrayList.get(i)).mo4491o(c12733qQ0);
        }
        return false;
    }

    @Override // p000.InterfaceC13060sQ1
    public final void onContinueLoadingRequested(InterfaceC13223tQ1 interfaceC13223tQ1) {
        ((InterfaceC11931lY0) Assertions.checkNotNull(this.f13981f)).onContinueLoadingRequested(this);
    }

    @Override // p000.InterfaceC11931lY0
    public final void onPrepared(InterfaceC12094mY0 interfaceC12094mY0) {
        ArrayList arrayList = this.f13979d;
        arrayList.remove(interfaceC12094mY0);
        if (arrayList.isEmpty()) {
            InterfaceC12094mY0[] interfaceC12094mY0Arr = this.f13976a;
            int i = 0;
            for (InterfaceC12094mY0 interfaceC12094mY02 : interfaceC12094mY0Arr) {
                i += interfaceC12094mY02.mo5010m().f16375a;
            }
            TrackGroup[] trackGroupArr = new TrackGroup[i];
            int i2 = 0;
            for (int i3 = 0; i3 < interfaceC12094mY0Arr.length; i3++) {
                Vc2 mo5010m = interfaceC12094mY0Arr[i3].mo5010m();
                int i4 = mo5010m.f16375a;
                int i5 = 0;
                while (i5 < i4) {
                    TrackGroup m7690a = mo5010m.m7690a(i5);
                    Format[] formatArr = new Format[m7690a.length];
                    for (int i6 = 0; i6 < m7690a.length; i6++) {
                        Format format = m7690a.getFormat(i6);
                        Format.Builder buildUpon = format.buildUpon();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str = format.f21171id;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        formatArr[i6] = buildUpon.setId(sb.toString()).build();
                    }
                    TrackGroup trackGroup = new TrackGroup(i3 + ":" + m7690a.f21176id, formatArr);
                    this.f13980e.put(trackGroup, m7690a);
                    trackGroupArr[i2] = trackGroup;
                    i5++;
                    i2++;
                }
            }
            this.f13982g = new Vc2(trackGroupArr);
            ((InterfaceC11931lY0) Assertions.checkNotNull(this.f13981f)).onPrepared(this);
        }
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: p */
    public final long mo4492p() {
        return this.f13984i.mo4492p();
    }

    @Override // p000.InterfaceC12094mY0
    /* renamed from: r */
    public final void mo5011r(long j, boolean z) {
        for (InterfaceC12094mY0 interfaceC12094mY0 : this.f13983h) {
            interfaceC12094mY0.mo5011r(j, z);
        }
    }

    @Override // p000.InterfaceC13223tQ1
    /* renamed from: t */
    public final void mo4495t(long j) {
        this.f13984i.mo4495t(j);
    }
}
