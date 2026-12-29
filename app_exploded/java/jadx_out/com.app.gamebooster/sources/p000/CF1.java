package p000;

import java.lang.annotation.Annotation;
import java.util.Collection;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CF1 extends AbstractC12875rF1 implements InterfaceC10249bA0 {

    /* renamed from: a */
    public final AF1 f1752a;

    /* renamed from: b */
    public final Annotation[] f1753b;

    /* renamed from: c */
    public final String f1754c;

    /* renamed from: d */
    public final boolean f1755d;

    public CF1(AF1 af1, Annotation[] annotationArr, String str, boolean z) {
        AbstractC10379bz0.m10865q(annotationArr, "reflectAnnotations");
        this.f1752a = af1;
        this.f1753b = annotationArr;
        this.f1754c = str;
        this.f1755d = z;
    }

    @Override // p000.InterfaceC10249bA0
    /* renamed from: a */
    public final C10590dF1 mo132a(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "fqName");
        return AbstractC14007yB2.m36042s(this.f1753b, c9576Rc0);
    }

    @Override // p000.InterfaceC10249bA0
    public final Collection getAnnotations() {
        return AbstractC14007yB2.m36043t(this.f1753b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CF1.class.getName());
        sb.append(": ");
        sb.append(this.f1755d ? "vararg " : "");
        String str = this.f1754c;
        sb.append(str != null ? C12352o41.m32907d(str) : null);
        sb.append(": ");
        sb.append(this.f1752a);
        return sb.toString();
    }
}
