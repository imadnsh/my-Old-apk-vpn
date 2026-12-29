package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class IZ1 extends Ig2 {

    /* renamed from: a */
    public final /* synthetic */ int f6465a = 0;

    /* renamed from: b */
    public final Object f6466b;

    /* renamed from: c */
    public final Object f6467c;

    public IZ1(AbstractC13206tI0 abstractC13206tI0, Rl2 rl2) {
        if (rl2 == null) {
            m3606e(0);
            throw null;
        }
        if (abstractC13206tI0 == null) {
            m3606e(1);
            throw null;
        }
        this.f6466b = rl2;
        this.f6467c = abstractC13206tI0;
    }

    /* renamed from: e */
    public static /* synthetic */ void m3606e(int i) {
        String str = (i == 4 || i == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 4 || i == 5) ? 2 : 3];
        switch (i) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "type";
                break;
            case 4:
            case 5:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
                break;
            case 6:
                objArr[0] = "kotlinTypeRefiner";
                break;
            default:
                objArr[0] = "projection";
                break;
        }
        if (i == 4) {
            objArr[1] = "getProjectionKind";
        } else if (i != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeProjectionImpl";
        } else {
            objArr[1] = "getType";
        }
        if (i == 3) {
            objArr[2] = "replaceType";
        } else if (i != 4 && i != 5) {
            if (i != 6) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "refine";
            }
        }
        String format = String.format(str, objArr);
        if (i != 4 && i != 5) {
            throw new IllegalArgumentException(format);
        }
        throw new IllegalStateException(format);
    }

    @Override // p000.Ig2
    /* renamed from: a */
    public final Rl2 mo3230a() {
        switch (this.f6465a) {
            case 0:
                return Rl2.f13335e;
            default:
                Rl2 rl2 = (Rl2) this.f6466b;
                if (rl2 != null) {
                    return rl2;
                }
                m3606e(4);
                throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.Ig2
    /* renamed from: b */
    public final AbstractC13206tI0 mo3231b() {
        switch (this.f6465a) {
            case 0:
                return (AbstractC13206tI0) this.f6467c.getValue();
            default:
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) this.f6467c;
                if (abstractC13206tI0 != null) {
                    return abstractC13206tI0;
                }
                m3606e(5);
                throw null;
        }
    }

    @Override // p000.Ig2
    /* renamed from: c */
    public final boolean mo3232c() {
        switch (this.f6465a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // p000.Ig2
    /* renamed from: d */
    public final Ig2 mo3233d(C14182zI0 c14182zI0) {
        switch (this.f6465a) {
            case 0:
                AbstractC10379bz0.m10865q(c14182zI0, "kotlinTypeRefiner");
                return this;
            default:
                if (c14182zI0 == null) {
                    m3606e(6);
                    throw null;
                }
                Rl2 rl2 = (Rl2) this.f6466b;
                AbstractC13206tI0 abstractC13206tI0 = (AbstractC13206tI0) this.f6467c;
                c14182zI0.getClass();
                AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
                return new IZ1(abstractC13206tI0, rl2);
        }
    }

    public IZ1(Eg2 eg2) {
        AbstractC10379bz0.m10865q(eg2, "typeParameter");
        this.f6466b = eg2;
        this.f6467c = AbstractC13019s81.m34079V(OM0.f10862b, new C13541vM1(this, 2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IZ1(AbstractC13206tI0 abstractC13206tI0) {
        this(abstractC13206tI0, Rl2.f13333c);
        if (abstractC13206tI0 != null) {
        } else {
            m3606e(2);
            throw null;
        }
    }
}
