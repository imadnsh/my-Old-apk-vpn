package p000;

import java.util.Arrays;
import java.util.Random;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VT1 implements WT1 {

    /* renamed from: a */
    public final Random f16270a;

    /* renamed from: b */
    public final int[] f16271b;

    /* renamed from: c */
    public final int[] f16272c;

    public VT1() {
        this(new Random());
    }

    /* renamed from: a */
    public final VT1 m7627a(int i, int i2) {
        int[] iArr;
        Random random;
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        int i3 = 0;
        while (true) {
            iArr = this.f16271b;
            random = this.f16270a;
            if (i3 >= i2) {
                break;
            }
            iArr2[i3] = random.nextInt(iArr.length + 1);
            int i4 = i3 + 1;
            int nextInt = random.nextInt(i4);
            iArr3[i3] = iArr3[nextInt];
            iArr3[nextInt] = i3 + i;
            i3 = i4;
        }
        Arrays.sort(iArr2);
        int[] iArr4 = new int[iArr.length + i2];
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < iArr.length + i2; i7++) {
            if (i5 >= i2 || i6 != iArr2[i5]) {
                int i8 = i6 + 1;
                int i9 = iArr[i6];
                iArr4[i7] = i9;
                if (i9 >= i) {
                    iArr4[i7] = i9 + i2;
                }
                i6 = i8;
            } else {
                iArr4[i7] = iArr3[i5];
                i5++;
            }
        }
        return new VT1(iArr4, new Random(random.nextLong()));
    }

    public VT1(int[] iArr, Random random) {
        this.f16271b = iArr;
        this.f16270a = random;
        this.f16272c = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            this.f16272c[iArr[i]] = i;
        }
    }

    public VT1(Random random) {
        this(new int[0], random);
    }
}
