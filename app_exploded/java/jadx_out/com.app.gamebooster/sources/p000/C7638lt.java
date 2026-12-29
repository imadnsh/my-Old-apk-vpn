package p000;

import com.ironsource.mediationsdk.logger.IronSourceError;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;

/* renamed from: lt */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7638lt {

    /* renamed from: a */
    public final C9576Rc0 f51921a;

    /* renamed from: b */
    public final C12352o41 f51922b;

    static {
        C12352o41 c12352o41 = AbstractC10954fY1.f45047f;
        C9576Rc0 c9576Rc0 = C9576Rc0.f13236c;
        AbstractC10075a61.m9137F0(c12352o41);
    }

    public C7638lt(C9576Rc0 c9576Rc0, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c9576Rc0, "packageName");
        this.f51921a = c9576Rc0;
        this.f51922b = c12352o41;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7638lt)) {
            return false;
        }
        C7638lt c7638lt = (C7638lt) obj;
        return AbstractC10379bz0.m10859k(this.f51921a, c7638lt.f51921a) && this.f51922b.equals(c7638lt.f51922b);
    }

    public final int hashCode() {
        return this.f51922b.hashCode() + ((this.f51921a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 961);
    }

    public final String toString() {
        return E12.m1731r0(this.f51921a.f13237a.f14001a, FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX) + "/" + this.f51922b;
    }
}
