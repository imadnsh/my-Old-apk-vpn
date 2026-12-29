package p000;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* renamed from: zN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14193zN1 implements AN1 {

    /* renamed from: a */
    public final ScrollFeedbackProvider f61801a;

    public C14193zN1(NestedScrollView nestedScrollView) {
        this.f61801a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // p000.AN1
    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.f61801a.onScrollLimit(i, i2, i3, z);
    }

    @Override // p000.AN1
    public final void onScrollProgress(int i, int i2, int i3, int i4) {
        this.f61801a.onScrollProgress(i, i2, i3, i4);
    }
}
