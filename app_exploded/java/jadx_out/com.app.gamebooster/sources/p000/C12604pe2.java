package p000;

import android.content.ComponentName;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: pe2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12604pe2 {

    /* renamed from: a */
    public final Context f54953a;

    /* renamed from: b */
    public final int f54954b;

    /* renamed from: c */
    public final boolean f54955c;

    /* renamed from: d */
    public final XI0 f54956d;

    /* renamed from: e */
    public final int f54957e;

    /* renamed from: f */
    public final boolean f54958f;

    /* renamed from: g */
    public final AtomicInteger f54959g;

    /* renamed from: h */
    public final C9454Ow0 f54960h;

    /* renamed from: i */
    public final AtomicBoolean f54961i;

    /* renamed from: j */
    public final long f54962j;

    /* renamed from: k */
    public final int f54963k;

    /* renamed from: l */
    public final boolean f54964l;

    /* renamed from: m */
    public final Integer f54965m;

    /* renamed from: n */
    public final ComponentName f54966n;

    public C12604pe2(Context context, int i, boolean z, XI0 xi0, int i2, boolean z2, AtomicInteger atomicInteger, C9454Ow0 c9454Ow0, AtomicBoolean atomicBoolean, long j, int i3, boolean z3, Integer num, ComponentName componentName) {
        this.f54953a = context;
        this.f54954b = i;
        this.f54955c = z;
        this.f54956d = xi0;
        this.f54957e = i2;
        this.f54958f = z2;
        this.f54959g = atomicInteger;
        this.f54960h = c9454Ow0;
        this.f54961i = atomicBoolean;
        this.f54962j = j;
        this.f54963k = i3;
        this.f54964l = z3;
        this.f54965m = num;
        this.f54966n = componentName;
    }

    /* renamed from: a */
    public static C12604pe2 m33389a(C12604pe2 c12604pe2, int i, AtomicInteger atomicInteger, C9454Ow0 c9454Ow0, AtomicBoolean atomicBoolean, long j, Integer num, int i2) {
        return new C12604pe2(c12604pe2.f54953a, c12604pe2.f54954b, c12604pe2.f54955c, c12604pe2.f54956d, (i2 & 16) != 0 ? c12604pe2.f54957e : i, (i2 & 32) != 0 ? c12604pe2.f54958f : true, (i2 & 64) != 0 ? c12604pe2.f54959g : atomicInteger, (i2 & 128) != 0 ? c12604pe2.f54960h : c9454Ow0, (i2 & 256) != 0 ? c12604pe2.f54961i : atomicBoolean, (i2 & 512) != 0 ? c12604pe2.f54962j : j, (i2 & 1024) != 0 ? c12604pe2.f54963k : 0, (i2 & 4096) != 0 ? c12604pe2.f54964l : true, (i2 & 8192) != 0 ? c12604pe2.f54965m : num, c12604pe2.f54966n);
    }

    /* renamed from: b */
    public final C12604pe2 m33390b(C9454Ow0 c9454Ow0, int i) {
        return m33389a(this, i, null, c9454Ow0, null, 0L, null, 32623);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12604pe2) {
            C12604pe2 c12604pe2 = (C12604pe2) obj;
            if (this.f54953a.equals(c12604pe2.f54953a) && this.f54954b == c12604pe2.f54954b && this.f54955c == c12604pe2.f54955c && this.f54956d.equals(c12604pe2.f54956d) && this.f54957e == c12604pe2.f54957e && this.f54958f == c12604pe2.f54958f && AbstractC10379bz0.m10859k(this.f54959g, c12604pe2.f54959g) && AbstractC10379bz0.m10859k(this.f54960h, c12604pe2.f54960h) && AbstractC10379bz0.m10859k(this.f54961i, c12604pe2.f54961i) && this.f54962j == c12604pe2.f54962j && this.f54963k == c12604pe2.f54963k && this.f54964l == c12604pe2.f54964l && AbstractC10379bz0.m10859k(this.f54965m, c12604pe2.f54965m) && AbstractC10379bz0.m10859k(this.f54966n, c12604pe2.f54966n)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(GD0.m2519a(-1, GD0.m2519a(this.f54963k, AbstractC9327Mm1.m4799f((this.f54961i.hashCode() + ((this.f54960h.hashCode() + ((this.f54959g.hashCode() + AbstractC13186t92.m34587e(GD0.m2519a(this.f54957e, (this.f54956d.hashCode() + AbstractC13186t92.m34587e(GD0.m2519a(this.f54954b, this.f54953a.hashCode() * 31, 31), 31, this.f54955c)) * 31, 31), 31, this.f54958f)) * 31)) * 31)) * 31, 31, this.f54962j), 31), 31), 31, this.f54964l);
        Integer num = this.f54965m;
        int hashCode = (m34587e + (num == null ? 0 : num.hashCode())) * 31;
        ComponentName componentName = this.f54966n;
        return hashCode + (componentName != null ? componentName.hashCode() : 0);
    }

    public final String toString() {
        return "TranslationContext(context=" + this.f54953a + ", appWidgetId=" + this.f54954b + ", isRtl=" + this.f54955c + ", layoutConfiguration=" + this.f54956d + ", itemPosition=" + this.f54957e + ", isLazyCollectionDescendant=" + this.f54958f + ", lastViewId=" + this.f54959g + ", parentContext=" + this.f54960h + ", isBackgroundSpecified=" + this.f54961i + ", layoutSize=" + ((Object) C0625JV.m3803c(this.f54962j)) + ", layoutCollectionViewId=" + this.f54963k + ", layoutCollectionItemId=-1, canUseSelectableGroup=" + this.f54964l + ", actionTargetId=" + this.f54965m + ", actionBroadcastReceiver=" + this.f54966n + ')';
    }
}
