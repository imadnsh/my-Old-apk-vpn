package p000;

import android.graphics.Matrix;
import android.graphics.Rect;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class UL1 extends Uv2 {

    /* renamed from: h */
    public static final UL1 f15346h = new UL1(0);

    /* renamed from: i */
    public static final UL1 f15347i = new UL1(1);

    /* renamed from: j */
    public static final UL1 f15348j = new UL1(2);

    /* renamed from: k */
    public static final UL1 f15349k = new UL1(3);

    /* renamed from: l */
    public static final UL1 f15350l = new UL1(4);

    /* renamed from: m */
    public static final UL1 f15351m = new UL1(5);

    /* renamed from: g */
    public final /* synthetic */ int f15352g;

    public /* synthetic */ UL1(int i) {
        this.f15352g = i;
    }

    @Override // p000.Uv2
    /* renamed from: L */
    public final void mo7303L(Matrix matrix, Rect rect, int i, int i2, float f, float f2, float f3, float f4) {
        float f5;
        float height;
        switch (this.f15352g) {
            case 0:
                AbstractC10379bz0.m10865q(matrix, "outTransform");
                AbstractC10379bz0.m10865q(rect, "parentRect");
                float min = Math.min(f3, f4);
                if (min > 1.0f) {
                    min = 1.0f;
                }
                float f6 = rect.left;
                float f7 = rect.top;
                matrix.setScale(min, min);
                matrix.postTranslate(Math.round(f6), Math.round(f7));
                break;
            case 1:
                matrix.setTranslate((int) (((rect.width() - i) * 0.5f) + rect.left + 0.5f), (int) (((rect.height() - i2) * 0.5f) + rect.top + 0.5f));
                break;
            case 2:
                if (f4 > f3) {
                    f5 = ((rect.width() - (i * f4)) * 0.5f) + rect.left;
                    height = rect.top;
                    f3 = f4;
                } else {
                    f5 = rect.left;
                    height = ((rect.height() - (i2 * f3)) * 0.5f) + rect.top;
                }
                matrix.setScale(f3, f3);
                matrix.postTranslate((int) (f5 + 0.5f), (int) (height + 0.5f));
                break;
            case 3:
                float min2 = Math.min(Math.min(f3, f4), 1.0f);
                float width = ((rect.width() - (i * min2)) * 0.5f) + rect.left;
                float height2 = ((rect.height() - (i2 * min2)) * 0.5f) + rect.top;
                matrix.setScale(min2, min2);
                matrix.postTranslate((int) (width + 0.5f), (int) (height2 + 0.5f));
                break;
            case 4:
                float min3 = Math.min(f3, f4);
                float width2 = ((rect.width() - (i * min3)) * 0.5f) + rect.left;
                float height3 = ((rect.height() - (i2 * min3)) * 0.5f) + rect.top;
                matrix.setScale(min3, min3);
                matrix.postTranslate((int) (width2 + 0.5f), (int) (height3 + 0.5f));
                break;
            default:
                float f8 = rect.left;
                float f9 = rect.top;
                matrix.setScale(f3, f4);
                matrix.postTranslate((int) (f8 + 0.5f), (int) (f9 + 0.5f));
                break;
        }
    }

    public final String toString() {
        switch (this.f15352g) {
            case 0:
                return "start_inside";
            case 1:
                return "center";
            case 2:
                return "center_crop";
            case 3:
                return "center_inside";
            case 4:
                return "fit_center";
            default:
                return "fit_xy";
        }
    }
}
