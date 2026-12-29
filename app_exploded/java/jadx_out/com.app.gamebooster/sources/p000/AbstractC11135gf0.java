package p000;

import org.apache.commons.p027io.FilenameUtils;

/* renamed from: gf0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC11135gf0 {

    /* renamed from: a */
    public final C9576Rc0 f45727a;

    /* renamed from: b */
    public final String f45728b;

    public AbstractC11135gf0(C9576Rc0 c9576Rc0, String str) {
        AbstractC10379bz0.m10865q(c9576Rc0, "packageFqName");
        this.f45727a = c9576Rc0;
        this.f45728b = str;
    }

    /* renamed from: a */
    public final C12352o41 m29805a(int i) {
        return C12352o41.m32908e(this.f45728b + i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f45727a);
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        return GD0.m2531m(sb, this.f45728b, 'N');
    }
}
