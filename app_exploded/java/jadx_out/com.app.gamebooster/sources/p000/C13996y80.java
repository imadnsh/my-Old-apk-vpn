package p000;

import android.graphics.Color;
import android.util.Log;
import android.util.SparseArray;
import com.unity3d.services.UnityAdsConstants;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;

/* renamed from: y80, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13996y80 implements InterfaceC8593zo, Nl2, InterfaceC11238hD1, InterfaceC10914fE1 {

    /* renamed from: d */
    public static volatile C13996y80 f60938d;

    /* renamed from: a */
    public final /* synthetic */ int f60940a;

    /* renamed from: b */
    public int f60941b;

    /* renamed from: c */
    public static final Object f60937c = new Object();

    /* renamed from: e */
    public static final String[] f60939e = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    public /* synthetic */ C13996y80(int i) {
        this.f60940a = i;
    }

    /* renamed from: h */
    public static C13996y80 m35989h() {
        C13996y80 c13996y80;
        synchronized (f60937c) {
            try {
                if (f60938d == null) {
                    f60938d = new C13996y80(3, 1);
                }
                c13996y80 = f60938d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c13996y80;
    }

    /* renamed from: l */
    public static String m35990l(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    @Override // p000.InterfaceC8593zo
    /* renamed from: a */
    public C0025AN mo6444a(int i, int i2, int i3) {
        return null;
    }

    @Override // p000.InterfaceC8593zo
    /* renamed from: b */
    public void mo6445b() {
    }

    @Override // p000.InterfaceC8593zo
    /* renamed from: c */
    public void mo6446c(C8097sN c8097sN, InterfaceC8528yo interfaceC8528yo, C8061ro c8061ro, int i) {
        C8097sN c8097sN2;
        InterfaceC8528yo interfaceC8528yo2;
        C8061ro c8061ro2;
        AbstractC10379bz0.m10865q(c8097sN, "bitmapFramePreparer");
        int i2 = this.f60941b;
        int i3 = 1;
        if (1 > i2) {
            return;
        }
        while (true) {
            int m35803T = (i + i3) % c8061ro.f56460c.m35803T();
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                AbstractC13498v50.m35067m(C13996y80.class, "Preparing frame %d, last drawn: %d", Integer.valueOf(m35803T), Integer.valueOf(i));
            }
            int hashCode = (c8061ro.hashCode() * 31) + m35803T;
            synchronized (((SparseArray) c8097sN.f56942f)) {
                if (((SparseArray) c8097sN.f56942f).get(hashCode) != null) {
                    AbstractC13498v50.m35066l(C8097sN.class, "Already scheduled decode job for frame %d", Integer.valueOf(m35803T));
                } else if (interfaceC8528yo.mo8822h(m35803T)) {
                    AbstractC13498v50.m35066l(C8097sN.class, "Frame %d is cached already.", Integer.valueOf(m35803T));
                } else {
                    c8097sN2 = c8097sN;
                    interfaceC8528yo2 = interfaceC8528yo;
                    c8061ro2 = c8061ro;
                    RunnableC8020rN runnableC8020rN = new RunnableC8020rN(c8097sN2, c8061ro2, interfaceC8528yo2, m35803T, hashCode);
                    ((SparseArray) c8097sN2.f56942f).put(hashCode, runnableC8020rN);
                    ((ExecutorService) c8097sN2.f56941e).execute(runnableC8020rN);
                }
                c8097sN2 = c8097sN;
                interfaceC8528yo2 = interfaceC8528yo;
                c8061ro2 = c8061ro;
            }
            if (i3 == i2) {
                return;
            }
            i3++;
            c8097sN = c8097sN2;
            c8061ro = c8061ro2;
            interfaceC8528yo = interfaceC8528yo2;
        }
    }

    @Override // p000.InterfaceC8593zo
    /* renamed from: d */
    public void mo6447d(int i, int i2) {
    }

    /* renamed from: e */
    public void m35991e(String str, String str2) {
        if (this.f60941b <= 3) {
            Log.d(str, str2);
        }
    }

    /* renamed from: f */
    public void m35992f(String str, String str2) {
        if (this.f60941b <= 6) {
            AbstractC6925S.m30751h(str, str2);
        }
    }

    /* renamed from: g */
    public void m35993g(String str, String str2, Throwable th) {
        if (this.f60941b <= 6) {
            AbstractC6925S.m30752i(str, str2, th);
        }
    }

    @Override // p000.InterfaceC11238hD1
    public Object getValue(Object obj, InterfaceC12711qF0 interfaceC12711qF0) {
        AbstractC6515ej abstractC6515ej = (AbstractC6515ej) obj;
        AbstractC10379bz0.m10865q(abstractC6515ej, "thisRef");
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
        return abstractC6515ej.f44338a.get(this.f60941b);
    }

    @Override // p000.Nl2
    /* renamed from: i */
    public Object mo3552i(AbstractC12704qC0 abstractC12704qC0, float f) {
        int i;
        int i2;
        int argb;
        float m36263f;
        ArrayList arrayList = new ArrayList();
        int i3 = 1;
        int i4 = 0;
        boolean z = abstractC12704qC0.mo2240g() == 1;
        if (z) {
            abstractC12704qC0.beginArray();
        }
        while (abstractC12704qC0.hasNext()) {
            arrayList.add(Float.valueOf((float) abstractC12704qC0.nextDouble()));
        }
        int i5 = 2;
        if (arrayList.size() == 4 && ((Float) arrayList.get(0)).floatValue() == 1.0f) {
            arrayList.set(0, Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
            arrayList.add(Float.valueOf(1.0f));
            arrayList.add((Float) arrayList.get(1));
            arrayList.add((Float) arrayList.get(2));
            arrayList.add((Float) arrayList.get(3));
            this.f60941b = 2;
        }
        if (z) {
            abstractC12704qC0.endArray();
        }
        if (this.f60941b == -1) {
            this.f60941b = arrayList.size() / 4;
        }
        int i6 = this.f60941b;
        float[] fArr = new float[i6];
        int[] iArr = new int[i6];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            i = this.f60941b * 4;
            if (i7 >= i) {
                break;
            }
            int i10 = i7 / 4;
            double floatValue = ((Float) arrayList.get(i7)).floatValue();
            int i11 = i4;
            int i12 = i7 % 4;
            if (i12 == 0) {
                if (i10 > 0) {
                    float f2 = (float) floatValue;
                    if (fArr[i10 - 1] >= f2) {
                        fArr[i10] = f2 + 0.01f;
                    }
                }
                fArr[i10] = (float) floatValue;
            } else if (i12 == i3) {
                i8 = (int) (floatValue * 255.0d);
            } else if (i12 == 2) {
                i9 = (int) (floatValue * 255.0d);
            } else if (i12 == 3) {
                iArr[i10] = Color.argb(255, i8, i9, (int) (floatValue * 255.0d));
            }
            i7++;
            i4 = i11;
            i3 = 1;
        }
        int i13 = i4;
        C11144gi0 c11144gi0 = new C11144gi0(fArr, iArr);
        if (arrayList.size() <= i) {
            return c11144gi0;
        }
        int size = (arrayList.size() - i) / 2;
        float[] fArr2 = new float[size];
        float[] fArr3 = new float[size];
        int i14 = i13;
        while (i < arrayList.size()) {
            if (i % 2 == 0) {
                fArr2[i14] = ((Float) arrayList.get(i)).floatValue();
            } else {
                fArr3[i14] = ((Float) arrayList.get(i)).floatValue();
                i14++;
            }
            i++;
        }
        float[] fArr4 = c11144gi0.f45773a;
        if (fArr4.length == 0) {
            fArr4 = fArr2;
        } else if (size != 0) {
            int length = fArr4.length + size;
            float[] fArr5 = new float[length];
            int i15 = i13;
            int i16 = i15;
            int i17 = i16;
            int i18 = i17;
            while (i15 < length) {
                float f3 = i17 < fArr4.length ? fArr4[i17] : Float.NaN;
                float f4 = i18 < size ? fArr2[i18] : Float.NaN;
                if (Float.isNaN(f4) || f3 < f4) {
                    fArr5[i15] = f3;
                    i17++;
                } else if (Float.isNaN(f3) || f4 < f3) {
                    fArr5[i15] = f4;
                    i18++;
                } else {
                    fArr5[i15] = f3;
                    i17++;
                    i18++;
                    i16++;
                }
                i15++;
            }
            fArr4 = i16 == 0 ? fArr5 : Arrays.copyOf(fArr5, length - i16);
        }
        int length2 = fArr4.length;
        int[] iArr2 = new int[length2];
        int i19 = i13;
        while (i19 < length2) {
            float f5 = fArr4[i19];
            int binarySearch = Arrays.binarySearch(fArr, f5);
            int binarySearch2 = Arrays.binarySearch(fArr2, f5);
            if (binarySearch < 0 || binarySearch2 > 0) {
                if (binarySearch2 < 0) {
                    binarySearch2 = -(binarySearch2 + 1);
                }
                float f6 = fArr3[binarySearch2];
                if (i6 >= 2 && f5 != fArr[i13]) {
                    for (int i20 = 1; i20 < i6; i20++) {
                        float f7 = fArr[i20];
                        if (f7 >= f5 || i20 == i6 - 1) {
                            if (i20 != i6 - 1 || f5 < f7) {
                                int i21 = i20 - 1;
                                float f8 = fArr[i21];
                                int m33613G = AbstractC12776qh2.m33613G((f5 - f8) / (f7 - f8), iArr[i21], iArr[i20]);
                                i2 = Color.argb((int) (f6 * 255.0f), Color.red(m33613G), Color.green(m33613G), Color.blue(m33613G));
                            } else {
                                i2 = Color.argb((int) (f6 * 255.0f), Color.red(iArr[i20]), Color.green(iArr[i20]), Color.blue(iArr[i20]));
                            }
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                i2 = iArr[i13];
                iArr2[i19] = i2;
            } else {
                int i22 = iArr[binarySearch];
                if (size >= i5 && f5 > fArr2[i13]) {
                    for (int i23 = 1; i23 < size; i23++) {
                        float f9 = fArr2[i23];
                        if (f9 >= f5 || i23 == size - 1) {
                            if (f9 <= f5) {
                                m36263f = fArr3[i23];
                            } else {
                                int i24 = i23 - 1;
                                float f10 = fArr2[i24];
                                m36263f = AbstractC14135z01.m36263f(fArr3[i24], fArr3[i23], (f5 - f10) / (f9 - f10));
                            }
                            argb = Color.argb((int) (m36263f * 255.0f), Color.red(i22), Color.green(i22), Color.blue(i22));
                        }
                    }
                    throw new IllegalArgumentException("Unreachable code.");
                }
                argb = Color.argb((int) (fArr3[i13] * 255.0f), Color.red(i22), Color.green(i22), Color.blue(i22));
                iArr2[i19] = argb;
            }
            i19++;
            i5 = 2;
        }
        return new C11144gi0(fArr4, iArr2);
    }

    /* renamed from: j */
    public int m35994j(int i) {
        int i2 = this.f60941b;
        int i3 = i % i2;
        Integer valueOf = Integer.valueOf(i3);
        if (valueOf.intValue() < 0) {
            valueOf = null;
        }
        return valueOf != null ? valueOf.intValue() : i3 + i2;
    }

    /* renamed from: k */
    public void m35995k(String str, String str2) {
        if (this.f60941b <= 4) {
            Log.i(str, str2);
        }
    }

    /* renamed from: m */
    public void m35996m(String str, String str2) {
        if (this.f60941b <= 5) {
            AbstractC6925S.m30769z(str, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x009d, code lost:
    
        r4 = (p000.C0723Kl) r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009f, code lost:
    
        r9 = new java.lang.StringBuilder();
        r9.append("Preparing BackupSoSource for the first time ");
        r4.getClass();
        r9.append("BackupSoSource");
        io.sentry.android.core.AbstractC6925S.m30751h("SoLoader", r9.toString());
        r4.mo3307d(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bb, code lost:
    
        r9 = r10.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00bc, code lost:
    
        if (r1 >= r9) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00be, code lost:
    
        r0 = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c2, code lost:
    
        if ((r0 instanceof p000.C2019cU) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c7, code lost:
    
        if ((r0 instanceof p000.C0723Kl) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ca, code lost:
    
        ((p000.C2019cU) r0).f22536b |= 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d1, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d5, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d6, code lost:
    
        r10 = new java.lang.StringBuilder("Encountered an exception while reunpacking BackupSoSource BackupSoSource for library ");
        r4.getClass();
        r10.append(r0);
        r10.append(": ");
        io.sentry.android.core.AbstractC6925S.m30752i("SoLoader", r10.toString(), r9);
     */
    @Override // p000.InterfaceC10914fE1
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo3364o(java.lang.UnsatisfiedLinkError r9, p000.AbstractC13237tX1[] r10) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13996y80.mo3364o(java.lang.UnsatisfiedLinkError, tX1[]):boolean");
    }

    @Override // p000.InterfaceC8593zo
    public void onStop() {
    }

    public String toString() {
        switch (this.f60940a) {
            case 7:
                return String.format(null, "Status: %d", Arrays.copyOf(new Object[]{Integer.valueOf(this.f60941b)}, 1));
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C13996y80(int i, int i2) {
        this.f60940a = i2;
        this.f60941b = i;
    }
}
