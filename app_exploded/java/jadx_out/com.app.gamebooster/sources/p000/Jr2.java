package p000;

import android.R;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import com.app.gamebooster.turbomodule.webview.WebViewActivity;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Jr2 extends View {

    /* renamed from: a */
    public final Paint f7472a;

    /* renamed from: b */
    public final Paint f7473b;

    /* renamed from: c */
    public final Paint f7474c;

    public Jr2(WebViewActivity webViewActivity) {
        super(webViewActivity);
        float f = webViewActivity.getResources().getDisplayMetrics().density;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(AbstractC1459Vz.m7804e(-1, 38));
        this.f7472a = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(1.72f * f);
        paint2.setColor(AbstractC1459Vz.m7804e(-1, 63));
        this.f7473b = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(f * 2.0f);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setColor(-1);
        this.f7474c = paint3;
        setClickable(true);
        setFocusable(true);
        setContentDescription(webViewActivity.getString(R.string.cancel));
        setWillNotDraw(false);
        TypedValue typedValue = new TypedValue();
        webViewActivity.getTheme().resolveAttribute(R.attr.selectableItemBackgroundBorderless, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            setBackgroundResource(i);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        Paint paint = this.f7473b;
        float min = (Math.min(getWidth(), getHeight()) / 2.0f) - paint.getStrokeWidth();
        canvas.drawCircle(width, height, min, this.f7472a);
        canvas.drawCircle(width, height, min, paint);
        float f = min * 0.38f;
        float f2 = width - f;
        float f3 = height - f;
        float f4 = width + f;
        float f5 = height + f;
        Paint paint2 = this.f7474c;
        canvas.drawLine(f2, f3, f4, f5, paint2);
        canvas.drawLine(f4, f3, f2, f5, paint2);
    }
}
