package p000;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class MC0 implements InterfaceC6596fx {

    /* renamed from: g */
    public static final C12352o41 f9229g;

    /* renamed from: h */
    public static final C7576kx f9230h;

    /* renamed from: a */
    public final C13161t11 f9231a;

    /* renamed from: b */
    public final Function1 f9232b;

    /* renamed from: c */
    public final C13550vR0 f9233c;

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC12711qF0[] f9227e = {IF1.f6249a.mo3774h(new C8963Ft1(MC0.class, "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;", 0))};

    /* renamed from: d */
    public static final Y81 f9226d = new Y81(26);

    /* renamed from: f */
    public static final C9576Rc0 f9228f = GZ1.f5082l;

    static {
        C9630Sc0 c9630Sc0 = FZ1.f4343c;
        f9229g = c9630Sc0.m6762f();
        C9576Rc0 m6763g = c9630Sc0.m6763g();
        f9230h = new C7576kx(m6763g.m6439b(), m6763g.f13237a.m6762f());
    }

    public MC0(C14038yR0 c14038yR0, C13161t11 c13161t11) {
        C10 c10 = C10.f1518h;
        this.f9231a = c13161t11;
        this.f9232b = c10;
        this.f9233c = new C13550vR0(c14038yR0, new C7713n2(7, this, c14038yR0));
    }

    @Override // p000.InterfaceC6596fx
    /* renamed from: a */
    public final InterfaceC6464dx mo4679a(C7576kx c7576kx) {
        AbstractC10379bz0.m10865q(c7576kx, "classId");
        if (!c7576kx.equals(f9230h)) {
            return null;
        }
        return (C6662gx) R81.m6211I(this.f9233c, f9227e[0]);
    }

    @Override // p000.InterfaceC6596fx
    /* renamed from: b */
    public final Collection mo4680b(C9576Rc0 c9576Rc0) {
        AbstractC10379bz0.m10865q(c9576Rc0, "packageFqName");
        if (!c9576Rc0.equals(f9228f)) {
            return C13972y00.f60869a;
        }
        return AbstractC13019s81.m34095f0((C6662gx) R81.m6211I(this.f9233c, f9227e[0]));
    }

    @Override // p000.InterfaceC6596fx
    /* renamed from: c */
    public final boolean mo4681c(C9576Rc0 c9576Rc0, C12352o41 c12352o41) {
        AbstractC10379bz0.m10865q(c9576Rc0, "packageFqName");
        AbstractC10379bz0.m10865q(c12352o41, "name");
        return c12352o41.equals(f9229g) && c9576Rc0.equals(f9228f);
    }
}
