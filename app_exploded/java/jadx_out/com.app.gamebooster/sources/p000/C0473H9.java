package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.media3.common.C1848C;
import androidx.media3.common.util.ParsableByteArray;
import com.ironsource.C5126m4;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.p027io.FileUtils;

/* renamed from: H9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0473H9 implements InterfaceC1124Qn {

    /* renamed from: a */
    public final /* synthetic */ int f5502a;

    /* renamed from: b */
    public int f5503b;

    /* renamed from: c */
    public Object f5504c;

    /* renamed from: d */
    public Object f5505d;

    public /* synthetic */ C0473H9(int i) {
        this.f5502a = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e4, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01dc, code lost:
    
        if (r13.size() <= 0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01de, code lost:
    
        r0 = new p000.C9076Hw0(r13, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01e5, code lost:
    
        if (r0 == null) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01f7, code lost:
    
        if (r11 == 1) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01fa, code lost:
    
        if (r11 == 2) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fc, code lost:
    
        r16 = (int[]) r0.f6090b;
        r17 = (float[]) r0.f6091c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x020a, code lost:
    
        if (r10 == 1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x020c, code lost:
    
        if (r10 == 2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020e, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0221, code lost:
    
        r11 = new android.graphics.LinearGradient(r21, r22, r26, r27, r16, r17, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x026a, code lost:
    
        return new p000.C0473H9(r11, (android.content.res.ColorStateList) null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x021b, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x021e, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0225, code lost:
    
        r11 = new android.graphics.SweepGradient(r8, r9, (int[]) r0.f6090b, (float[]) r0.f6091c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0237, code lost:
    
        if (r25 <= com.unity3d.services.UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0239, code lost:
    
        r20 = (int[]) r0.f6090b;
        r21 = (float[]) r0.f6091c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0248, code lost:
    
        if (r10 == 1) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x024b, code lost:
    
        if (r10 == 2) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x024d, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x025e, code lost:
    
        r11 = new android.graphics.RadialGradient(r8, r9, r25, r20, r21, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0258, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x025b, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0272, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e9, code lost:
    
        if (r20 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01eb, code lost:
    
        r0 = new p000.C9076Hw0(r6, r5, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01f1, code lost:
    
        r0 = new p000.C9076Hw0(r6, r12);
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C0473H9 m2983f(int r30, android.content.res.Resources.Theme r31, android.content.res.Resources r32) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0473H9.m2983f(int, android.content.res.Resources$Theme, android.content.res.Resources):H9");
    }

    /* renamed from: a */
    public void m2985a(int i, InterfaceC13864xL0 interfaceC13864xL0) {
        if (i < 0) {
            AbstractC13634vw0.m35244a("size should be >=0");
        }
        if (i == 0) {
            return;
        }
        C9512Py0 c9512Py0 = new C9512Py0(this.f5503b, i, interfaceC13864xL0);
        this.f5503b += i;
        ((X31) this.f5504c).m8107b(c9512Py0);
    }

    @Override // p000.InterfaceC1124Qn
    /* renamed from: b */
    public C1053Pn mo2986b(InterfaceC12520p50 interfaceC12520p50, long j) {
        long position = interfaceC12520p50.getPosition();
        long m2989g = m2989g(interfaceC12520p50);
        long mo5275e = interfaceC12520p50.mo5275e();
        interfaceC12520p50.mo5276f(Math.max(6, ((H80) this.f5504c).f5489c));
        long m2989g2 = m2989g(interfaceC12520p50);
        return (m2989g > j || m2989g2 <= j) ? m2989g2 <= j ? new C1053Pn(-2, m2989g2, interfaceC12520p50.mo5275e()) : new C1053Pn(-1, m2989g, position) : new C1053Pn(0, C1848C.TIME_UNSET, mo5275e);
    }

    /* renamed from: c */
    public void m2987c() {
        C7923pu c7923pu;
        ImageView imageView = (ImageView) this.f5504c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC1493WW.m7952a(drawable);
        }
        if (drawable == null || (c7923pu = (C7923pu) this.f5505d) == null) {
            return;
        }
        C7972qf.m33570e(drawable, c7923pu, imageView.getDrawableState());
    }

    /* renamed from: e */
    public void m2988e() {
        Iterator it = ((ArrayList) this.f5505d).iterator();
        while (it.hasNext()) {
            Iterator it2 = ((ArrayList) it.next()).iterator();
            while (it2.hasNext()) {
                Long l = (Long) it2.next();
                StringBuilder sb = new StringBuilder();
                sb.append(l);
                sb.append(",");
            }
        }
    }

    /* renamed from: g */
    public long m2989g(InterfaceC12520p50 interfaceC12520p50) {
        int mo5277g;
        E80 e80 = (E80) this.f5505d;
        H80 h80 = (H80) this.f5504c;
        while (interfaceC12520p50.mo5275e() < interfaceC12520p50.getLength() - 6) {
            int i = this.f5503b;
            long mo5275e = interfaceC12520p50.mo5275e();
            byte[] bArr = new byte[2];
            int i2 = 0;
            boolean m10790l = false;
            interfaceC12520p50.mo5274d(0, bArr, 2);
            if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
                interfaceC12520p50.mo5272b();
                interfaceC12520p50.mo5276f((int) (mo5275e - interfaceC12520p50.getPosition()));
            } else {
                ParsableByteArray parsableByteArray = new ParsableByteArray(16);
                System.arraycopy(bArr, 0, parsableByteArray.getData(), 0, 2);
                byte[] data = parsableByteArray.getData();
                while (i2 < 14 && (mo5277g = interfaceC12520p50.mo5277g(2 + i2, data, 14 - i2)) != -1) {
                    i2 += mo5277g;
                }
                parsableByteArray.setLimit(i2);
                interfaceC12520p50.mo5272b();
                interfaceC12520p50.mo5276f((int) (mo5275e - interfaceC12520p50.getPosition()));
                m10790l = AbstractC10369bv2.m10790l(parsableByteArray, h80, i, e80);
            }
            if (m10790l) {
                break;
            }
            interfaceC12520p50.mo5276f(1);
        }
        if (interfaceC12520p50.mo5275e() < interfaceC12520p50.getLength() - 6) {
            return e80.f3157a;
        }
        interfaceC12520p50.mo5276f((int) (interfaceC12520p50.getLength() - interfaceC12520p50.mo5275e()));
        return h80.f5496j;
    }

    /* renamed from: h */
    public C9512Py0 m2990h(int i) {
        if (i < 0 || i >= this.f5503b) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "Index ", ", size ");
            m4814u.append(this.f5503b);
            AbstractC13634vw0.m35248e(m4814u.toString());
        }
        C9512Py0 c9512Py0 = (C9512Py0) this.f5505d;
        if (c9512Py0 != null) {
            int i2 = c9512Py0.f12069a;
            if (i < c9512Py0.f12070b + i2 && i2 <= i) {
                return c9512Py0;
            }
        }
        X31 x31 = (X31) this.f5504c;
        C9512Py0 c9512Py02 = (C9512Py0) x31.f17378a[Cg2.m1328j(i, x31)];
        this.f5505d = c9512Py02;
        return c9512Py02;
    }

    /* renamed from: i */
    public Object m2991i(int i) {
        SparseArray sparseArray = (SparseArray) this.f5504c;
        if (this.f5503b == -1) {
            this.f5503b = 0;
        }
        while (true) {
            int i2 = this.f5503b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.f5503b--;
        }
        while (this.f5503b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.f5503b + 1)) {
            this.f5503b++;
        }
        return sparseArray.valueAt(this.f5503b);
    }

    /* renamed from: j */
    public synchronized int m2992j() {
        return ((LinkedHashMap) this.f5505d).size();
    }

    /* renamed from: k */
    public int m2993k(Object obj) {
        A31 a31 = (A31) this.f5504c;
        int m71d = a31.m71d(obj);
        if (m71d >= 0) {
            return a31.f39c[m71d];
        }
        return -1;
    }

    /* renamed from: l */
    public Object m2994l(int i) {
        Object[] objArr = (Object[]) this.f5505d;
        int i2 = i - this.f5503b;
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    /* renamed from: m */
    public synchronized ArrayList m2995m(C7647m c7647m) {
        ArrayList arrayList;
        arrayList = new ArrayList(((LinkedHashMap) this.f5505d).entrySet().size());
        for (Map.Entry entry : ((LinkedHashMap) this.f5505d).entrySet()) {
            if (c7647m.mo36879apply(entry.getKey())) {
                arrayList.add(entry);
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public String m2996n() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.f5503b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.f5504c)[i2];
            if (obj instanceof AQ1) {
                AQ1 aq1 = (AQ1) obj;
                if (!AbstractC10379bz0.m10859k(aq1.mo106b(), H12.f5432g)) {
                    int i3 = ((int[]) this.f5505d)[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(aq1.mo110f(i3));
                    }
                } else if (((int[]) this.f5505d)[i2] != -1) {
                    sb.append(C5126m4.j.f36037d);
                    sb.append(((int[]) this.f5505d)[i2]);
                    sb.append(C5126m4.j.f36039e);
                }
            } else if (obj != W81.f16754f) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: o */
    public synchronized int m2997o() {
        return this.f5503b;
    }

    /* renamed from: p */
    public void m2998p(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, int i7) {
        long[] jArr = (long[]) this.f5504c;
        int i8 = this.f5503b;
        int i9 = i8 + 3;
        this.f5503b = i9;
        int length = jArr.length;
        if (length <= i9) {
            int max = Math.max(length * 2, i9);
            long[] copyOf = Arrays.copyOf(jArr, max);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            this.f5504c = copyOf;
            long[] copyOf2 = Arrays.copyOf((long[]) this.f5505d, max);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            this.f5505d = copyOf2;
        }
        long[] jArr2 = (long[]) this.f5504c;
        jArr2[i8] = (i2 << 32) | (i3 & 4294967295L);
        jArr2[i8 + 1] = (i4 << 32) | (i5 & 4294967295L);
        int i10 = i6 & 33554431;
        jArr2[i8 + 2] = ((z3 ? 1L : 0L) << 63) | ((z2 ? 1L : 0L) << 62) | ((z ? 1L : 0L) << 61) | (1 << 60) | (Math.min(0, 1023) << 50) | (i10 << 25) | (i & 33554431);
        if (i6 < 0) {
            return;
        }
        for (int i11 = i7 != -1 ? i7 : i8 - 3; i11 >= 0; i11 -= 3) {
            int i12 = i11 + 2;
            long j = jArr2[i12];
            if ((((int) j) & 33554431) == i10) {
                jArr2[i12] = (j & AbstractC11566jE1.f49887a) | (Math.min((i8 - i11) / 3, 1023) << 50);
                return;
            }
        }
    }

    /* renamed from: r */
    public boolean m2999r() {
        ColorStateList colorStateList;
        return ((Shader) this.f5504c) == null && (colorStateList = (ColorStateList) this.f5505d) != null && colorStateList.isStateful();
    }

    /* renamed from: s */
    public void m3000s(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.f5504c;
        Context context = imageView.getContext();
        int[] iArr = AbstractC10535cw1.f42924f;
        C12555pI1 m33194n = C12555pI1.m33194n(i, 0, context, attributeSet, iArr);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        AbstractC13935xn2.m35856p(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) m33194n.f54707c, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC12602pe0.m33386y(resourceId, imageView.getContext())) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC1493WW.m7952a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(m33194n.m33196f(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AbstractC1493WW.m7954c(typedArray.getInt(3, -1), null));
            }
            m33194n.m33204p();
        } catch (Throwable th) {
            m33194n.m33204p();
            throw th;
        }
    }

    /* renamed from: t */
    public synchronized void m3001t(Object obj, Object obj2) {
        Object remove = ((LinkedHashMap) this.f5505d).remove(obj);
        this.f5503b -= remove == null ? 0 : ((Q71) this.f5504c).mo1386g(remove);
        ((LinkedHashMap) this.f5505d).put(obj, obj2);
        this.f5503b += ((Q71) this.f5504c).mo1386g(obj2);
    }

    public String toString() {
        switch (this.f5502a) {
            case 7:
                return m2996n();
            case 18:
                StringBuilder sb = new StringBuilder("NetResponse{code=");
                sb.append(this.f5503b);
                sb.append(",error='");
                sb.append((String) this.f5505d);
                sb.append("',body='");
                return AbstractC0804Lz.m4595l((String) this.f5504c, "'}", sb);
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public synchronized Object m3002u(Object obj) {
        Object remove;
        remove = ((LinkedHashMap) this.f5505d).remove(obj);
        this.f5503b -= remove == null ? 0 : ((Q71) this.f5504c).mo1386g(remove);
        return remove;
    }

    /* renamed from: v */
    public synchronized ArrayList m3003v(InterfaceC9605Rq1 interfaceC9605Rq1) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.f5505d).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (interfaceC9605Rq1.mo36879apply(entry.getKey())) {
                arrayList.add(entry.getValue());
                int i = this.f5503b;
                Object value = entry.getValue();
                this.f5503b = i - (value == null ? 0 : ((Q71) this.f5504c).mo1386g(value));
                it.remove();
            }
        }
        return arrayList;
    }

    /* renamed from: w */
    public void m3004w(int i, boolean z) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.f5504c;
        int i3 = this.f5503b;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            int i5 = i4 + 2;
            long j = jArr[i5];
            if ((((int) j) & 33554431) == i2) {
                long j2 = z ? 1L : 0L;
                jArr[i5] = (j2 * Long.MIN_VALUE) | (8070450532247928831L & j) | (FileUtils.ONE_EB * j2);
                return;
            }
        }
    }

    /* renamed from: x */
    public void m3005x(int i, int i2, long j) {
        int i3;
        char c;
        char c2;
        long[] jArr = (long[]) this.f5504c;
        long[] jArr2 = (long[]) this.f5505d;
        jArr2[0] = j;
        int i4 = 1;
        while (i4 > 0) {
            i4--;
            long j2 = jArr2[i4];
            int i5 = 33554431;
            int i6 = ((int) j2) & 33554431;
            char c3 = 25;
            int i7 = ((int) (j2 >> 25)) & 33554431;
            char c4 = '2';
            int i8 = ((int) (j2 >> 50)) & 1023;
            int i9 = i8 == 1023 ? this.f5503b : (i8 * 3) + i7;
            if (i7 < 0) {
                return;
            }
            while (i7 < jArr.length - 2 && i7 < i9) {
                int i10 = i7 + 2;
                long j3 = jArr[i10];
                if ((((int) (j3 >> c3)) & i5) == i6) {
                    long j4 = jArr[i7];
                    int i11 = i7 + 1;
                    i3 = i5;
                    c = c3;
                    long j5 = jArr[i11];
                    c2 = c4;
                    jArr[i7] = ((((int) j4) + i2) & 4294967295L) | ((((int) (j4 >> 32)) + i) << 32);
                    jArr[i11] = ((((int) j5) + i2) & 4294967295L) | ((((int) (j5 >> 32)) + i) << 32);
                    jArr[i10] = (((j3 >> 63) & 1) << 60) | j3;
                    if ((((int) (j3 >> c2)) & 1023) > 0) {
                        jArr2[i4] = (AbstractC11566jE1.f49888b & j3) | (((i7 + 3) & i3) << c);
                        i4++;
                    }
                } else {
                    i3 = i5;
                    c = c3;
                    c2 = c4;
                }
                i7 += 3;
                i5 = i3;
                c3 = c;
                c4 = c2;
            }
        }
    }

    /* renamed from: y */
    public void m3006y(int i, InterfaceC9094Ie0 interfaceC9094Ie0) {
        int i2 = i & 33554431;
        long[] jArr = (long[]) this.f5504c;
        int i3 = this.f5503b;
        for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
            if ((((int) jArr[i4 + 2]) & 33554431) == i2) {
                long j = jArr[i4];
                long j2 = jArr[i4 + 1];
                interfaceC9094Ie0.invoke(Integer.valueOf((int) (j >> 32)), Integer.valueOf((int) j), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) j2));
                return;
            }
        }
    }

    public /* synthetic */ C0473H9(Object obj, int i, Serializable serializable, int i2) {
        this.f5502a = i2;
        this.f5504c = obj;
        this.f5503b = i;
        this.f5505d = serializable;
    }

    public C0473H9(ArrayList arrayList, int i, MotionEvent motionEvent) {
        this.f5502a = 0;
        this.f5504c = arrayList;
        this.f5503b = i;
        this.f5505d = motionEvent;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("changes cannot be empty");
        }
    }

    public C0473H9(Q71 q71) {
        this.f5502a = 4;
        this.f5505d = new LinkedHashMap();
        this.f5503b = 0;
        this.f5504c = q71;
    }

    public C0473H9(C12722qK1 c12722qK1) {
        this.f5502a = 13;
        this.f5504c = new WeakReference(c12722qK1);
        this.f5503b = 1;
        this.f5505d = new LinkedHashMap();
    }

    public C0473H9(ImageView imageView) {
        this.f5502a = 1;
        this.f5503b = 0;
        this.f5504c = imageView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d0, code lost:
    
        if (r9 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0473H9(p000.C8754Bx0 r13, p000.FB1 r14) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C0473H9.<init>(Bx0, FB1):void");
    }

    public C0473H9(C12088mV0 c12088mV0) {
        this.f5502a = 15;
        this.f5504c = new SparseArray();
        this.f5505d = c12088mV0;
        this.f5503b = -1;
    }

    public C0473H9(Shader shader, ColorStateList colorStateList, int i) {
        this.f5502a = 3;
        this.f5504c = shader;
        this.f5505d = colorStateList;
        this.f5503b = i;
    }

    public C0473H9(H80 h80, int i) {
        this.f5502a = 6;
        this.f5504c = h80;
        this.f5503b = i;
        this.f5505d = new E80();
    }

    public C0473H9() {
        this.f5502a = 9;
        this.f5504c = new X31(new C9512Py0[16]);
    }

    public C0473H9(Bn2 bn2) {
        this.f5502a = 2;
        this.f5504c = bn2;
    }

    public C0473H9(C13642vy2 c13642vy2) {
        this.f5502a = 5;
        this.f5505d = AbstractC10075a61.m9133D0(FTPReply.FILE_STATUS_OK, new K71(this, 14));
        this.f5504c = c13642vy2;
    }
}
