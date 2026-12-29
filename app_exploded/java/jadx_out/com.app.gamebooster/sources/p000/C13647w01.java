package p000;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: w01, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13647w01 extends View {

    /* renamed from: a */
    public final Paint f59460a;

    /* renamed from: b */
    public final float[] f59461b;

    /* renamed from: c */
    public final int[] f59462c;

    /* renamed from: d */
    public final float f59463d;

    /* renamed from: e */
    public final float f59464e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13647w01(Context context) {
        super(context, null, 0);
        AbstractC10379bz0.m10865q(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.f59460a = paint;
        float[] fArr = new float[6];
        for (int i = 0; i < 6; i++) {
            fArr[i] = 0.4f;
        }
        this.f59461b = fArr;
        int[] iArr = new int[6];
        for (int i2 = 0; i2 < 6; i2++) {
            iArr[i2] = context.getColor(2131100843);
        }
        this.f59462c = iArr;
        this.f59463d = getResources().getDisplayMetrics().density * 6.0f;
        this.f59464e = getResources().getDisplayMetrics().density * 3.0f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float[] fArr = this.f59461b;
        float f = this.f59464e;
        float length = (width - ((fArr.length - 1) * f)) / fArr.length;
        if (length < 1.0f) {
            length = 1.0f;
        }
        float min = Math.min(this.f59463d, length / 2.0f);
        int length2 = fArr.length;
        int i = 0;
        float f2 = 0.0f;
        while (i < length2) {
            float f3 = fArr[i] * height;
            if (f3 < 2.0f) {
                f3 = 2.0f;
            }
            float f4 = height - f3;
            int i2 = this.f59462c[i];
            Paint paint = this.f59460a;
            paint.setColor(i2);
            Canvas canvas2 = canvas;
            canvas2.drawRoundRect(f2, f4, f2 + length, height, min, min, paint);
            f2 += length + f;
            i++;
            canvas = canvas2;
        }
    }

    public final void setHealthStates(List<? extends EnumC8288vD> list) {
        AbstractC10379bz0.m10865q(list, "states");
        List m34820p1 = AbstractC8207tz.m34820p1(list, 6);
        float[] fArr = this.f59461b;
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            EnumC8288vD enumC8288vD = (EnumC8288vD) AbstractC8207tz.m34798T0(i, m34820p1);
            if (enumC8288vD == null) {
                enumC8288vD = EnumC8288vD.f58903c;
            }
            int ordinal = enumC8288vD.ordinal();
            int[] iArr = this.f59462c;
            if (ordinal == 0) {
                fArr[i] = 0.18f;
                iArr[i] = getContext().getColor(2131099885);
            } else if (ordinal == 1) {
                fArr[i] = 0.35f;
                iArr[i] = getContext().getColor(2131100777);
            } else if (ordinal == 2) {
                fArr[i] = 0.55f;
                iArr[i] = getContext().getColor(2131100843);
            } else if (ordinal == 3) {
                fArr[i] = 0.75f;
                iArr[i] = getContext().getColor(2131099882);
            } else {
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                fArr[i] = 0.95f;
                iArr[i] = getContext().getColor(2131099882);
            }
        }
        invalidate();
    }
}
