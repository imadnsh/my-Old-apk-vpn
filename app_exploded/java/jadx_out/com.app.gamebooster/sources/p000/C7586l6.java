package p000;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: l6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7586l6 extends C13766wl2 {

    /* renamed from: h */
    public final /* synthetic */ int f51363h;

    /* renamed from: i */
    public final L41 f51364i;

    /* renamed from: j */
    public final int[] f51365j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7586l6(ReadableMap readableMap, L41 l41, int i) {
        super(null);
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        this.f51363h = i;
        switch (i) {
            case 1:
                super(null);
                this.f51364i = l41;
                ReadableArray array = readableMap.getArray("input");
                if (array == null) {
                    iArr = new int[0];
                } else {
                    int size = array.size();
                    int[] iArr5 = new int[size];
                    for (int i2 = 0; i2 < size; i2++) {
                        iArr5[i2] = array.getInt(i2);
                    }
                    iArr = iArr5;
                }
                this.f51365j = iArr;
                break;
            case 2:
                super(null);
                this.f51364i = l41;
                ReadableArray array2 = readableMap.getArray("input");
                if (array2 == null) {
                    iArr2 = new int[0];
                } else {
                    int size2 = array2.size();
                    int[] iArr6 = new int[size2];
                    for (int i3 = 0; i3 < size2; i3++) {
                        iArr6[i3] = array2.getInt(i3);
                    }
                    iArr2 = iArr6;
                }
                this.f51365j = iArr2;
                break;
            case 3:
                super(null);
                this.f51364i = l41;
                ReadableArray array3 = readableMap.getArray("input");
                if (array3 == null) {
                    iArr3 = new int[0];
                } else {
                    int size3 = array3.size();
                    int[] iArr7 = new int[size3];
                    for (int i4 = 0; i4 < size3; i4++) {
                        iArr7[i4] = array3.getInt(i4);
                    }
                    iArr3 = iArr7;
                }
                this.f51365j = iArr3;
                break;
            default:
                this.f51364i = l41;
                ReadableArray array4 = readableMap.getArray("input");
                if (array4 == null) {
                    iArr4 = new int[0];
                } else {
                    int size4 = array4.size();
                    int[] iArr8 = new int[size4];
                    for (int i5 = 0; i5 < size4; i5++) {
                        iArr8[i5] = array4.getInt(i5);
                    }
                    iArr4 = iArr8;
                }
                this.f51365j = iArr4;
                break;
        }
    }

    @Override // p000.C13766wl2, p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        switch (this.f51363h) {
            case 0:
                return "AdditionAnimatedNode[" + this.f2785d + "]: input nodes: " + AbstractC7626li.m32266D0(63, this.f51365j) + " - super: " + super.mo256c();
            case 1:
                return "DivisionAnimatedNode[" + this.f2785d + "]: input nodes: " + this.f51365j + " - super: " + super.mo256c();
            case 2:
                return "MultiplicationAnimatedNode[" + this.f2785d + "]: input nodes: " + this.f51365j + " - super: " + super.mo256c();
            default:
                return "SubtractionAnimatedNode[" + this.f2785d + "]: input nodes: " + this.f51365j + " - super: " + super.mo256c();
        }
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: d */
    public final void mo1428d() {
        switch (this.f51363h) {
            case 0:
                this.f59943e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                double d = 0.0d;
                for (int i : this.f51365j) {
                    AbstractC0239Dc m4250i = this.f51364i.m4250i(i);
                    if (!(m4250i instanceof C13766wl2)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.Add node");
                    }
                    d += ((C13766wl2) m4250i).m35503f();
                }
                this.f59943e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE + d;
                return;
            case 1:
                int[] iArr = this.f51365j;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = i3 + 1;
                    AbstractC0239Dc m4250i2 = this.f51364i.m4250i(iArr[i2]);
                    if (m4250i2 == null || !(m4250i2 instanceof C13766wl2)) {
                        throw new JSApplicationCausedNativeException(AbstractC9327Mm1.m4805l(this.f2785d, "Illegal node ID set as an input for Animated.divide node with Animated ID "));
                    }
                    double d2 = ((C13766wl2) m4250i2).f59943e;
                    if (i3 == 0) {
                        this.f59943e = d2;
                    } else {
                        if (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            throw new JSApplicationCausedNativeException(AbstractC9327Mm1.m4805l(this.f2785d, "Detected a division by zero in Animated.divide node with Animated ID "));
                        }
                        this.f59943e /= d2;
                    }
                    i2++;
                    i3 = i4;
                }
                return;
            case 2:
                this.f59943e = 1.0d;
                for (int i5 : this.f51365j) {
                    AbstractC0239Dc m4250i3 = this.f51364i.m4250i(i5);
                    if (m4250i3 == null || !(m4250i3 instanceof C13766wl2)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.multiply node");
                    }
                    this.f59943e *= ((C13766wl2) m4250i3).m35503f();
                }
                return;
            default:
                int[] iArr2 = this.f51365j;
                int length2 = iArr2.length;
                for (int i6 = 0; i6 < length2; i6++) {
                    AbstractC0239Dc m4250i4 = this.f51364i.m4250i(iArr2[i6]);
                    if (m4250i4 == null || !(m4250i4 instanceof C13766wl2)) {
                        throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.subtract node");
                    }
                    double m35503f = ((C13766wl2) m4250i4).m35503f();
                    if (i6 == 0) {
                        this.f59943e = m35503f;
                    } else {
                        this.f59943e -= m35503f;
                    }
                }
                return;
        }
    }
}
