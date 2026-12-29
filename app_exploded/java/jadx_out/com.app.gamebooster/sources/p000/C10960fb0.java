package p000;

import android.graphics.Rect;
import java.util.Comparator;

/* renamed from: fb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10960fb0 implements Comparator {

    /* renamed from: a */
    public final Rect f45061a = new Rect();

    /* renamed from: b */
    public final Rect f45062b = new Rect();

    /* renamed from: c */
    public final boolean f45063c;

    /* renamed from: d */
    public final V81 f45064d;

    public C10960fb0(boolean z, V81 v81) {
        this.f45063c = z;
        this.f45064d = v81;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f45064d.getClass();
        Rect rect = this.f45061a;
        ((C1592Y2) obj).m8365g(rect);
        Rect rect2 = this.f45062b;
        ((C1592Y2) obj2).m8365g(rect2);
        int i = rect.top;
        int i2 = rect2.top;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        int i3 = rect.left;
        int i4 = rect2.left;
        boolean z = this.f45063c;
        if (i3 < i4) {
            return z ? 1 : -1;
        }
        if (i3 > i4) {
            return z ? -1 : 1;
        }
        int i5 = rect.bottom;
        int i6 = rect2.bottom;
        if (i5 < i6) {
            return -1;
        }
        if (i5 > i6) {
            return 1;
        }
        int i7 = rect.right;
        int i8 = rect2.right;
        if (i7 < i8) {
            return z ? 1 : -1;
        }
        if (i7 > i8) {
            return z ? -1 : 1;
        }
        return 0;
    }
}
