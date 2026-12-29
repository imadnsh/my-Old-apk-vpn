package p000;

import androidx.appcompat.widget.ActionBarContextView;

/* renamed from: s */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8073s implements Mo2 {

    /* renamed from: a */
    public int f56612a;

    /* renamed from: b */
    public boolean f56613b;

    /* renamed from: c */
    public final Object f56614c;

    public C8073s(KU1 ku1, int i, boolean z) {
        this.f56614c = ku1;
        this.f56612a = i;
        this.f56613b = z;
    }

    @Override // p000.Mo2
    /* renamed from: a */
    public void mo4824a() {
        this.f56613b = true;
    }

    @Override // p000.Mo2
    /* renamed from: b */
    public void mo4825b() {
        super/*android.view.View*/.setVisibility(0);
        this.f56613b = false;
    }

    @Override // p000.Mo2
    /* renamed from: c */
    public void mo4826c() {
        if (this.f56613b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f56614c;
        actionBarContextView.f20430f = null;
        super/*android.view.View*/.setVisibility(this.f56612a);
    }

    public C8073s(ActionBarContextView actionBarContextView) {
        this.f56614c = actionBarContextView;
        this.f56613b = false;
    }
}
