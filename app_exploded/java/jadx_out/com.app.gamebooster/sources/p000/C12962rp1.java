package p000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: rp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12962rp1 extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f56476a;

    /* renamed from: b */
    public final /* synthetic */ C12307np1 f56477b;

    /* renamed from: c */
    public final /* synthetic */ C13125sp1 f56478c;

    public /* synthetic */ C12962rp1(C13125sp1 c13125sp1, C12307np1 c12307np1, int i) {
        this.f56476a = i;
        this.f56478c = c13125sp1;
        this.f56477b = c12307np1;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f56476a) {
            case 0:
                C13125sp1 c13125sp1 = this.f56478c;
                c13125sp1.m34436i(1);
                if (c13125sp1.f57236B) {
                    this.f56477b.post(c13125sp1.f57256s);
                    c13125sp1.f57236B = false;
                    break;
                }
                break;
            case 1:
                C13125sp1 c13125sp12 = this.f56478c;
                c13125sp12.m34436i(2);
                if (c13125sp12.f57236B) {
                    this.f56477b.post(c13125sp12.f57256s);
                    c13125sp12.f57236B = false;
                    break;
                }
                break;
            default:
                C13125sp1 c13125sp13 = this.f56478c;
                c13125sp13.m34436i(2);
                if (c13125sp13.f57236B) {
                    this.f56477b.post(c13125sp13.f57256s);
                    c13125sp13.f57236B = false;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f56476a) {
            case 0:
                this.f56478c.m34436i(3);
                break;
            case 1:
                this.f56478c.m34436i(3);
                break;
            default:
                this.f56478c.m34436i(3);
                break;
        }
    }
}
