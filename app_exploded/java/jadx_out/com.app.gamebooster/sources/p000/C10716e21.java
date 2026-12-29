package p000;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import org.apache.commons.p027io.IOUtils;

/* renamed from: e21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10716e21 {

    /* renamed from: a */
    public final C10456cU1 f43769a = new C10456cU1(0);

    /* renamed from: b */
    public final C10456cU1 f43770b = new C10456cU1(0);

    /* renamed from: a */
    public static C10716e21 m28995a(int i, Context context) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (loadAnimator instanceof AnimatorSet) {
                return m28996b(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return m28996b(arrayList);
        } catch (Exception e) {
            AbstractC6925S.m30742A("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i), e);
            return null;
        }
    }

    /* renamed from: b */
    public static C10716e21 m28996b(ArrayList arrayList) {
        C10716e21 c10716e21 = new C10716e21();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Animator animator = (Animator) arrayList.get(i);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c10716e21.f43770b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            C10879f21 c10879f21 = new C10879f21();
            c10879f21.f44599d = 0;
            c10879f21.f44600e = 1;
            c10879f21.f44596a = startDelay;
            c10879f21.f44597b = duration;
            c10879f21.f44598c = interpolator;
            c10879f21.f44599d = objectAnimator.getRepeatCount();
            c10879f21.f44600e = objectAnimator.getRepeatMode();
            c10716e21.f43769a.put(propertyName, c10879f21);
        }
        return c10716e21;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10716e21) {
            return this.f43769a.equals(((C10716e21) obj).f43769a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f43769a.hashCode();
    }

    public final String toString() {
        return IOUtils.LINE_SEPARATOR_UNIX + C10716e21.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f43769a + "}\n";
    }
}
