package p000;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.C1895g;
import com.google.android.material.carousel.CarouselLayoutManager;

/* renamed from: Ju */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0661Ju extends C1895g {

    /* renamed from: q */
    public final /* synthetic */ int f7499q = 1;

    public /* synthetic */ C0661Ju(Context context) {
        super(context);
    }

    @Override // androidx.recyclerview.widget.C1895g
    /* renamed from: b */
    public int mo3922b(View view, int i) {
        switch (this.f7499q) {
            case 0:
                return 0;
            default:
                return super.mo3922b(view, i);
        }
    }

    @Override // androidx.recyclerview.widget.C1895g
    /* renamed from: c */
    public int mo3923c(View view, int i) {
        switch (this.f7499q) {
            case 0:
                return 0;
            default:
                return super.mo3923c(view, i);
        }
    }

    @Override // androidx.recyclerview.widget.C1895g
    /* renamed from: d */
    public float mo3924d(DisplayMetrics displayMetrics) {
        switch (this.f7499q) {
            case 1:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.mo3924d(displayMetrics);
        }
    }

    @Override // androidx.recyclerview.widget.C1895g
    /* renamed from: f */
    public PointF mo3925f(int i) {
        switch (this.f7499q) {
            case 0:
                return null;
            default:
                return super.mo3925f(i);
        }
    }

    public C0661Ju(CarouselLayoutManager carouselLayoutManager, Context context) {
        super(context);
    }
}
