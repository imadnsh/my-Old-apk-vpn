package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* renamed from: Zc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class RunnableC10008Zc0 extends AnimationSet implements Runnable {

    /* renamed from: a */
    public final ViewGroup f19429a;

    /* renamed from: b */
    public final View f19430b;

    /* renamed from: c */
    public boolean f19431c;

    /* renamed from: d */
    public boolean f19432d;

    /* renamed from: e */
    public boolean f19433e;

    public RunnableC10008Zc0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f19433e = true;
        this.f19429a = viewGroup;
        this.f19430b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f19433e = true;
        if (this.f19431c) {
            return !this.f19432d;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f19431c = true;
            ViewTreeObserverOnPreDrawListenerC12766qe1.m33564a(this.f19429a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.f19431c;
        ViewGroup viewGroup = this.f19429a;
        if (z || !this.f19433e) {
            viewGroup.endViewTransition(this.f19430b);
            this.f19432d = true;
        } else {
            this.f19433e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f) {
        this.f19433e = true;
        if (this.f19431c) {
            return !this.f19432d;
        }
        if (!super.getTransformation(j, transformation, f)) {
            this.f19431c = true;
            ViewTreeObserverOnPreDrawListenerC12766qe1.m33564a(this.f19429a, this);
        }
        return true;
    }
}
