package p000;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Xi1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9913Xi1 {

    /* renamed from: a */
    public final EnumC9967Yi1 f17918a;

    /* renamed from: b */
    public final EnumC9766Uq0 f17919b;

    /* renamed from: c */
    public final boolean f17920c;

    /* renamed from: d */
    public final boolean f17921d;

    /* renamed from: e */
    public final int f17922e;

    /* renamed from: f */
    public final int f17923f;

    /* renamed from: g */
    public final float f17924g;

    /* renamed from: h */
    public final int f17925h;

    /* renamed from: i */
    public final int f17926i;

    /* renamed from: j */
    public final List f17927j;

    /* renamed from: k */
    public final List f17928k;

    /* renamed from: l */
    public final String f17929l;

    /* renamed from: m */
    public final boolean f17930m;

    /* renamed from: n */
    public final boolean f17931n;

    /* renamed from: o */
    public final EnumC9153Jg1 f17932o;

    /* renamed from: p */
    public final boolean f17933p;

    public C9913Xi1(EnumC9967Yi1 enumC9967Yi1, EnumC9766Uq0 enumC9766Uq0, boolean z, boolean z2, int i, int i2, float f, int i3, int i4, List list, List list2, String str, boolean z3, boolean z4, EnumC9153Jg1 enumC9153Jg1, boolean z5) {
        AbstractC10379bz0.m10865q(enumC9967Yi1, "menuPanel");
        AbstractC10379bz0.m10865q(enumC9766Uq0, "overlayState");
        AbstractC10379bz0.m10865q(list, "monitorTypes");
        AbstractC10379bz0.m10865q(list2, "availableMonitorTypes");
        AbstractC10379bz0.m10865q(enumC9153Jg1, "orientationState");
        this.f17918a = enumC9967Yi1;
        this.f17919b = enumC9766Uq0;
        this.f17920c = z;
        this.f17921d = z2;
        this.f17922e = i;
        this.f17923f = i2;
        this.f17924g = f;
        this.f17925h = i3;
        this.f17926i = i4;
        this.f17927j = list;
        this.f17928k = list2;
        this.f17929l = str;
        this.f17930m = z3;
        this.f17931n = z4;
        this.f17932o = enumC9153Jg1;
        this.f17933p = z5;
    }

    /* renamed from: a */
    public static C9913Xi1 m8237a(C9913Xi1 c9913Xi1, EnumC9967Yi1 enumC9967Yi1, EnumC9766Uq0 enumC9766Uq0, boolean z, boolean z2, int i, int i2, float f, int i3, int i4, List list, ArrayList arrayList, String str, boolean z3, EnumC9153Jg1 enumC9153Jg1, boolean z4, int i5) {
        EnumC9967Yi1 enumC9967Yi12 = (i5 & 1) != 0 ? c9913Xi1.f17918a : enumC9967Yi1;
        EnumC9766Uq0 enumC9766Uq02 = (i5 & 2) != 0 ? c9913Xi1.f17919b : enumC9766Uq0;
        boolean z5 = (i5 & 4) != 0 ? c9913Xi1.f17920c : z;
        boolean z6 = (i5 & 8) != 0 ? c9913Xi1.f17921d : z2;
        int i6 = (i5 & 16) != 0 ? c9913Xi1.f17922e : i;
        int i7 = (i5 & 32) != 0 ? c9913Xi1.f17923f : i2;
        float f2 = (i5 & 64) != 0 ? c9913Xi1.f17924g : f;
        int i8 = (i5 & 128) != 0 ? c9913Xi1.f17925h : i3;
        int i9 = (i5 & 256) != 0 ? c9913Xi1.f17926i : i4;
        List list2 = (i5 & 512) != 0 ? c9913Xi1.f17927j : list;
        List list3 = (i5 & 1024) != 0 ? c9913Xi1.f17928k : arrayList;
        String str2 = (i5 & 2048) != 0 ? c9913Xi1.f17929l : str;
        boolean z7 = (i5 & 4096) != 0 ? c9913Xi1.f17930m : false;
        boolean z8 = (i5 & 8192) != 0 ? c9913Xi1.f17931n : z3;
        boolean z9 = z5;
        EnumC9153Jg1 enumC9153Jg12 = (i5 & 16384) != 0 ? c9913Xi1.f17932o : enumC9153Jg1;
        boolean z10 = (i5 & 32768) != 0 ? c9913Xi1.f17933p : z4;
        c9913Xi1.getClass();
        AbstractC10379bz0.m10865q(enumC9967Yi12, "menuPanel");
        AbstractC10379bz0.m10865q(enumC9766Uq02, "overlayState");
        AbstractC10379bz0.m10865q(list2, "monitorTypes");
        AbstractC10379bz0.m10865q(list3, "availableMonitorTypes");
        AbstractC10379bz0.m10865q(enumC9153Jg12, "orientationState");
        return new C9913Xi1(enumC9967Yi12, enumC9766Uq02, z9, z6, i6, i7, f2, i8, i9, list2, list3, str2, z7, z8, enumC9153Jg12, z10);
    }

    /* renamed from: b */
    public final ArrayList m8238b() {
        List list = this.f17928k;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.f17927j.contains((EnumC12289nj1) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9913Xi1)) {
            return false;
        }
        C9913Xi1 c9913Xi1 = (C9913Xi1) obj;
        return this.f17918a == c9913Xi1.f17918a && this.f17919b == c9913Xi1.f17919b && this.f17920c == c9913Xi1.f17920c && this.f17921d == c9913Xi1.f17921d && this.f17922e == c9913Xi1.f17922e && this.f17923f == c9913Xi1.f17923f && Float.compare(this.f17924g, c9913Xi1.f17924g) == 0 && this.f17925h == c9913Xi1.f17925h && this.f17926i == c9913Xi1.f17926i && AbstractC10379bz0.m10859k(this.f17927j, c9913Xi1.f17927j) && AbstractC10379bz0.m10859k(this.f17928k, c9913Xi1.f17928k) && AbstractC10379bz0.m10859k(this.f17929l, c9913Xi1.f17929l) && this.f17930m == c9913Xi1.f17930m && this.f17931n == c9913Xi1.f17931n && this.f17932o == c9913Xi1.f17932o && this.f17933p == c9913Xi1.f17933p;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f17933p) + ((this.f17932o.hashCode() + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e(AbstractC13186t92.m34585c(AbstractC13186t92.m34586d(AbstractC13186t92.m34586d(GD0.m2519a(this.f17926i, GD0.m2519a(this.f17925h, AbstractC8432xM.m35716b(this.f17924g, GD0.m2519a(this.f17923f, GD0.m2519a(this.f17922e, AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((this.f17919b.hashCode() + (this.f17918a.hashCode() * 31)) * 31, 31, this.f17920c), 31, this.f17921d), 31), 31), 31), 31), 31), 31, this.f17927j), 31, this.f17928k), 31, this.f17929l), 31, this.f17930m), 31, this.f17931n)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverlayIdleUiState(menuPanel=");
        sb.append(this.f17918a);
        sb.append(", overlayState=");
        sb.append(this.f17919b);
        sb.append(", isMenuOpen=");
        sb.append(this.f17920c);
        sb.append(", isLocked=");
        sb.append(this.f17921d);
        sb.append(", opacityPercent=");
        AbstractC0804Lz.m4601r(this.f17922e, this.f17923f, ", sizePercent=", ", contentAlpha=", sb);
        sb.append(this.f17924g);
        sb.append(", posX=");
        sb.append(this.f17925h);
        sb.append(", posY=");
        sb.append(this.f17926i);
        sb.append(", monitorTypes=");
        sb.append(this.f17927j);
        sb.append(", availableMonitorTypes=");
        sb.append(this.f17928k);
        sb.append(", gameImage=");
        sb.append(this.f17929l);
        sb.append(", notifyMe=");
        sb.append(this.f17930m);
        sb.append(", autoHideEnabled=");
        sb.append(this.f17931n);
        sb.append(", orientationState=");
        sb.append(this.f17932o);
        sb.append(", floatingOverlayVisible=");
        sb.append(this.f17933p);
        sb.append(")");
        return sb.toString();
    }
}
