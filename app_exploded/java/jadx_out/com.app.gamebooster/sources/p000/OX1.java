package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class OX1 {

    /* renamed from: e */
    public static final int[] f10930e = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048};

    /* renamed from: a */
    public final float f10931a;

    /* renamed from: b */
    public final float[] f10932b;

    /* renamed from: c */
    public int f10933c;

    /* renamed from: d */
    public boolean f10934d;

    public OX1(float[] fArr, float f) {
        this.f10931a = f;
        this.f10932b = fArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float m5259a(int r6) {
        /*
            r5 = this;
            r0 = 4
            if (r6 == r0) goto Lc
            r0 = 5
            if (r6 == r0) goto Lc
            switch(r6) {
                case 9: goto Lc;
                case 10: goto Lc;
                case 11: goto Lc;
                default: goto L9;
            }
        L9:
            float r0 = r5.f10931a
            goto Le
        Lc:
            r0 = 2143289344(0x7fc00000, float:NaN)
        Le:
            int r1 = r5.f10933c
            if (r1 != 0) goto L13
            goto L3e
        L13:
            int[] r2 = p000.OX1.f10930e
            r3 = r2[r6]
            r3 = r3 & r1
            float[] r4 = r5.f10932b
            if (r3 == 0) goto L1f
            r6 = r4[r6]
            return r6
        L1f:
            boolean r3 = r5.f10934d
            if (r3 == 0) goto L3e
            r3 = 1
            if (r6 == r3) goto L2b
            r3 = 3
            if (r6 == r3) goto L2b
            r6 = 6
            goto L2c
        L2b:
            r6 = 7
        L2c:
            r3 = r2[r6]
            r3 = r3 & r1
            if (r3 == 0) goto L34
            r6 = r4[r6]
            return r6
        L34:
            r6 = 8
            r2 = r2[r6]
            r1 = r1 & r2
            if (r1 == 0) goto L3e
            r6 = r4[r6]
            return r6
        L3e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.OX1.m5259a(int):float");
    }

    /* renamed from: b */
    public final void m5260b(float f, int i) {
        float[] fArr = this.f10932b;
        if (LV1.m4407u(fArr[i], f)) {
            return;
        }
        fArr[i] = f;
        boolean m10731c = AbstractC10351bp2.m10731c(f);
        int[] iArr = f10930e;
        int i2 = m10731c ? this.f10933c & (~iArr[i]) : this.f10933c | iArr[i];
        this.f10933c = i2;
        this.f10934d = ((iArr[8] & i2) == 0 && (iArr[7] & i2) == 0 && (iArr[6] & i2) == 0 && (i2 & iArr[9]) == 0) ? false : true;
    }

    public OX1(float f) {
        this(new float[]{Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN, Float.NaN}, f);
    }
}
