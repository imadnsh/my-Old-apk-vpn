package p000;

import android.content.Context;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: Ui1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C9751Ui1 implements Function1 {

    /* renamed from: a */
    public final /* synthetic */ int f15675a;

    /* renamed from: b */
    public final /* synthetic */ Object f15676b;

    /* renamed from: c */
    public final /* synthetic */ float f15677c;

    public /* synthetic */ C9751Ui1(float f, int i, Object obj) {
        this.f15675a = i;
        this.f15676b = obj;
        this.f15677c = f;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15675a) {
            case 0:
                Context context = (Context) this.f15676b;
                AbstractC10379bz0.m10865q((Context) obj, "it");
                ImageView imageView = new ImageView(context);
                float f = 20;
                float f2 = context.getResources().getDisplayMetrics().density * f;
                float f3 = this.f15677c;
                imageView.setLayoutParams(new LinearLayout.LayoutParams((int) ((f2 * f3) + 0.5f), (int) ((f * context.getResources().getDisplayMetrics().density * f3) + 0.5f)));
                return imageView;
            case 1:
                Context context2 = (Context) this.f15676b;
                AbstractC10379bz0.m10865q((Context) obj, "it");
                C13647w01 c13647w01 = new C13647w01(context2);
                float f4 = 30 * context2.getResources().getDisplayMetrics().density;
                float f5 = this.f15677c;
                c13647w01.setLayoutParams(new LinearLayout.LayoutParams((int) ((f4 * f5) + 0.5f), (int) ((12 * context2.getResources().getDisplayMetrics().density * f5) + 0.5f)));
                return c13647w01;
            default:
                C10645de2 c10645de2 = (C10645de2) this.f15676b;
                long longValue = ((Long) obj).longValue();
                boolean m28851g = c10645de2.m28851g();
                C9325Ml1 c9325Ml1 = c10645de2.f43507g;
                if (!m28851g) {
                    if (c9325Ml1.m4778h() == Long.MIN_VALUE) {
                        c9325Ml1.m4779i(longValue);
                        ((C9433Ol1) c10645de2.f43501a.f12837a).setValue(Boolean.TRUE);
                    }
                    long m4778h = longValue - c9325Ml1.m4778h();
                    float f6 = this.f15677c;
                    if (f6 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        m4778h = C10987fk0.m29578m0(m4778h / f6);
                    }
                    if (c10645de2.f43502b == null) {
                        c10645de2.f43506f.m4779i(m4778h);
                    }
                    c10645de2.m28852h(m4778h, f6 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                return Ti2.f14964a;
        }
    }
}
