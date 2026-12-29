package p000;

/* renamed from: cm2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC10505cm2 extends AbstractC10342bm2 {

    /* renamed from: a */
    public C9273Lm1[] f22767a;

    /* renamed from: b */
    public String f22768b;

    /* renamed from: c */
    public int f22769c;

    public AbstractC10505cm2() {
        this.f22767a = null;
        this.f22769c = 0;
    }

    public C9273Lm1[] getPathData() {
        return this.f22767a;
    }

    public String getPathName() {
        return this.f22768b;
    }

    public void setPathData(C9273Lm1[] c9273Lm1Arr) {
        if (!AbstractC6490eM.m29070k(this.f22767a, c9273Lm1Arr)) {
            this.f22767a = AbstractC6490eM.m29100z(c9273Lm1Arr);
            return;
        }
        C9273Lm1[] c9273Lm1Arr2 = this.f22767a;
        for (int i = 0; i < c9273Lm1Arr.length; i++) {
            c9273Lm1Arr2[i].f8942a = c9273Lm1Arr[i].f8942a;
            int i2 = 0;
            while (true) {
                float[] fArr = c9273Lm1Arr[i].f8943b;
                if (i2 < fArr.length) {
                    c9273Lm1Arr2[i].f8943b[i2] = fArr[i2];
                    i2++;
                }
            }
        }
    }

    public AbstractC10505cm2(AbstractC10505cm2 abstractC10505cm2) {
        this.f22767a = null;
        this.f22769c = 0;
        this.f22768b = abstractC10505cm2.f22768b;
        this.f22767a = AbstractC6490eM.m29100z(abstractC10505cm2.f22767a);
    }
}
