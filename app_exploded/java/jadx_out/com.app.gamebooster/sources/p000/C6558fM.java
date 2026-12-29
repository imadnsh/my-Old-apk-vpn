package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: fM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6558fM extends View {

    /* renamed from: a */
    public final Paint f44905a;

    /* renamed from: b */
    public final HashMap f44906b;

    /* renamed from: c */
    public final HashMap f44907c;

    /* renamed from: d */
    public final Paint f44908d;

    /* renamed from: e */
    public List f44909e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6558fM(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        Paint paint = new Paint();
        this.f44905a = paint;
        this.f44906b = new HashMap();
        this.f44907c = new HashMap();
        Paint paint2 = new Paint();
        this.f44908d = paint2;
        this.f44909e = new ArrayList();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(6.0f);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(-859248897);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        AbstractC10379bz0.m10865q(canvas, "canvas");
        super.onDraw(canvas);
        for (Object obj : this.f44906b.values()) {
            AbstractC10379bz0.m10864p(obj, "next(...)");
            Mc2 mc2 = (Mc2) obj;
            int i = mc2.f9440c;
            Paint paint = this.f44905a;
            paint.setColor(i);
            canvas.drawRect(mc2.f9439b, paint);
            int i2 = mc2.f9438a;
            RunnableC0042Ae runnableC0042Ae = new RunnableC0042Ae(this, i2, 5);
            Integer valueOf = Integer.valueOf(i2);
            HashMap hashMap = this.f44907c;
            if (!hashMap.containsKey(valueOf)) {
                hashMap.put(Integer.valueOf(i2), runnableC0042Ae);
                UiThreadUtil.runOnUiThread(runnableC0042Ae, 2000L);
            }
        }
        Iterator it = this.f44909e.iterator();
        while (it.hasNext()) {
            canvas.drawRect((RectF) it.next(), this.f44908d);
        }
    }

    public final void setHighlightedElementsRectangles(List<RectF> list) {
        AbstractC10379bz0.m10865q(list, "elementsRectangles");
        this.f44909e = list;
        invalidate();
    }

    public final void setTraceUpdates(List<Mc2> list) {
        AbstractC10379bz0.m10865q(list, "traceUpdates");
        for (Mc2 mc2 : list) {
            int i = mc2.f9438a;
            Integer valueOf = Integer.valueOf(i);
            HashMap hashMap = this.f44907c;
            if (hashMap.containsKey(valueOf)) {
                Runnable runnable = (Runnable) hashMap.get(Integer.valueOf(i));
                if (runnable != null) {
                    UiThreadUtil.removeOnUiThread(runnable);
                }
                hashMap.remove(Integer.valueOf(i));
            }
            this.f44906b.put(Integer.valueOf(i), mc2);
        }
        invalidate();
    }
}
