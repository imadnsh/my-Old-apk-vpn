package p000;

import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: kx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7576kx {

    /* renamed from: a */
    public final C9576Rc0 f51275a;

    /* renamed from: b */
    public final C9576Rc0 f51276b;

    /* renamed from: c */
    public final boolean f51277c;

    public C7576kx(C9576Rc0 c9576Rc0, C9576Rc0 c9576Rc02, boolean z) {
        AbstractC10379bz0.m10865q(c9576Rc0, "packageFqName");
        AbstractC10379bz0.m10865q(c9576Rc02, "relativeClassName");
        this.f51275a = c9576Rc0;
        this.f51276b = c9576Rc02;
        this.f51277c = z;
        c9576Rc02.f13237a.m6760c();
    }

    /* renamed from: c */
    public static final String m32094c(C9576Rc0 c9576Rc0) {
        String str = c9576Rc0.f13237a.f14001a;
        return AbstractC13814x12.m35632z0(str, IOUtils.DIR_SEPARATOR_UNIX) ? AbstractC9327Mm1.m4803j('`', "`", str) : str;
    }

    /* renamed from: a */
    public final C9576Rc0 m32095a() {
        C9576Rc0 c9576Rc0 = this.f51275a;
        boolean m6760c = c9576Rc0.f13237a.m6760c();
        C9576Rc0 c9576Rc02 = this.f51276b;
        if (m6760c) {
            return c9576Rc02;
        }
        return new C9576Rc0(c9576Rc0.f13237a.f14001a + FilenameUtils.EXTENSION_SEPARATOR + c9576Rc02.f13237a.f14001a);
    }

    /* renamed from: b */
    public final String m32096b() {
        C9576Rc0 c9576Rc0 = this.f51275a;
        boolean m6760c = c9576Rc0.f13237a.m6760c();
        C9576Rc0 c9576Rc02 = this.f51276b;
        if (m6760c) {
            return m32094c(c9576Rc02);
        }
        return E12.m1731r0(c9576Rc0.f13237a.f14001a, FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX) + "/" + m32094c(c9576Rc02);
    }

    /* renamed from: d */
    public final C7576kx m32097d(C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return new C7576kx(this.f51275a, this.f51276b.m6438a(c12352o41), this.f51277c);
    }

    /* renamed from: e */
    public final C7576kx m32098e() {
        C9576Rc0 m6439b = this.f51276b.m6439b();
        if (m6439b.f13237a.m6760c()) {
            return null;
        }
        return new C7576kx(this.f51275a, m6439b, this.f51277c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7576kx)) {
            return false;
        }
        C7576kx c7576kx = (C7576kx) obj;
        return AbstractC10379bz0.m10859k(this.f51275a, c7576kx.f51275a) && AbstractC10379bz0.m10859k(this.f51276b, c7576kx.f51276b) && this.f51277c == c7576kx.f51277c;
    }

    /* renamed from: f */
    public final C12352o41 m32099f() {
        return this.f51276b.f13237a.m6762f();
    }

    /* renamed from: g */
    public final boolean m32100g() {
        return !this.f51276b.m6439b().f13237a.m6760c();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f51277c) + ((this.f51276b.hashCode() + (this.f51275a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        if (!this.f51275a.f13237a.m6760c()) {
            return m32096b();
        }
        return "/" + m32096b();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7576kx(C9576Rc0 c9576Rc0, C12352o41 c12352o41) {
        this(c9576Rc0, AbstractC10075a61.m9137F0(c12352o41), false);
        AbstractC10379bz0.m10865q(c9576Rc0, "packageFqName");
        AbstractC10379bz0.m10865q(c12352o41, "topLevelName");
        C9576Rc0 c9576Rc02 = C9576Rc0.f13236c;
    }
}
