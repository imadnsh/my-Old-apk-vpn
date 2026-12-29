package p000;

import android.graphics.drawable.Drawable;
import com.google.android.material.button.MaterialButton;

/* renamed from: vW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* synthetic */ class RunnableC13560vW0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f59090a;

    /* renamed from: b */
    public final /* synthetic */ MaterialButton f59091b;

    /* renamed from: c */
    public final /* synthetic */ Drawable f59092c;

    public /* synthetic */ RunnableC13560vW0(MaterialButton materialButton, Drawable drawable, int i) {
        this.f59090a = i;
        this.f59091b = materialButton;
        this.f59092c = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f59090a;
        Drawable drawable = this.f59092c;
        MaterialButton materialButton = this.f59091b;
        switch (i) {
            case 0:
                int[] iArr = MaterialButton.f27032N;
                materialButton.setIcon(drawable);
                break;
            default:
                int[] iArr2 = MaterialButton.f27032N;
                materialButton.setIcon(drawable);
                break;
        }
    }
}
