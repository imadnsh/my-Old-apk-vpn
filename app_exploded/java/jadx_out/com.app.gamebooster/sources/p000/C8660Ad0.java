package p000;

import android.transition.Transition;
import android.view.View;
import java.util.ArrayList;

/* renamed from: Ad0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8660Ad0 implements Transition.TransitionListener {

    /* renamed from: a */
    public final /* synthetic */ View f369a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f370b;

    public C8660Ad0(View view, ArrayList arrayList) {
        this.f369a = view;
        this.f370b = arrayList;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
        this.f369a.setVisibility(8);
        ArrayList arrayList = this.f370b;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((View) arrayList.get(i)).setVisibility(0);
        }
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        transition.removeListener(this);
        transition.addListener(this);
    }
}
