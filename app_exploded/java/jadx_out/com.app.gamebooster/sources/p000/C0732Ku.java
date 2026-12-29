package p000;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: Ku */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0732Ku extends AbstractC14013yE1 {

    /* renamed from: a */
    public final Paint f8258a;

    /* renamed from: b */
    public final List f8259b;

    public C0732Ku() {
        Paint paint = new Paint();
        this.f8258a = paint;
        this.f8259b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // p000.AbstractC14013yE1
    /* renamed from: b */
    public final void mo4204b(Canvas canvas, RecyclerView recyclerView) {
        Canvas canvas2;
        float dimension = recyclerView.getResources().getDimension(2131165478);
        Paint paint = this.f8258a;
        paint.setStrokeWidth(dimension);
        Iterator it = this.f8259b.iterator();
        while (it.hasNext()) {
            ((YG0) it.next()).getClass();
            paint.setColor(AbstractC1459Vz.m7801b(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -65281, -16776961));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).m16432E0()) {
                canvas2 = canvas;
                canvas2.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f27079q.mo4574n(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f27079q.mo4570j(), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).f27079q.mo4571k(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, ((CarouselLayoutManager) recyclerView.getLayoutManager()).f27079q.mo4572l(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, paint);
            }
            canvas = canvas2;
        }
    }
}
