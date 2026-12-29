package p000;

import android.transition.Transition;
import java.util.ArrayList;

/* renamed from: Bd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8714Bd0 implements Transition.TransitionListener {

    /* renamed from: a */
    public final /* synthetic */ Object f1181a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f1182b;

    /* renamed from: c */
    public final /* synthetic */ Object f1183c;

    /* renamed from: d */
    public final /* synthetic */ ArrayList f1184d;

    /* renamed from: e */
    public final /* synthetic */ C8822Dd0 f1185e;

    public C8714Bd0(C8822Dd0 c8822Dd0, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f1185e = c8822Dd0;
        this.f1181a = obj;
        this.f1182b = arrayList;
        this.f1183c = obj2;
        this.f1184d = arrayList2;
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionEnd(Transition transition) {
        transition.removeListener(this);
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition.TransitionListener
    public final void onTransitionStart(Transition transition) {
        C8822Dd0 c8822Dd0 = this.f1185e;
        Object obj = this.f1181a;
        if (obj != null) {
            c8822Dd0.m1551A(obj, this.f1182b, null);
        }
        Object obj2 = this.f1183c;
        if (obj2 != null) {
            c8822Dd0.m1551A(obj2, this.f1184d, null);
        }
    }
}
