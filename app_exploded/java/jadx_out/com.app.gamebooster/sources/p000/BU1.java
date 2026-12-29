package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BU1 extends AbstractC11039g11 implements InterfaceC12227nJ0, OP1 {

    /* renamed from: a */
    public float f1092a;

    /* renamed from: b */
    public float f1093b;

    /* renamed from: c */
    public float f1094c;

    /* renamed from: d */
    public float f1095d;

    /* renamed from: e */
    public float f1096e;

    /* renamed from: f */
    public float f1097f;

    /* renamed from: g */
    public long f1098g;

    /* renamed from: h */
    public AS1 f1099h;

    /* renamed from: i */
    public boolean f1100i;

    /* renamed from: j */
    public long f1101j;

    /* renamed from: k */
    public long f1102k;

    /* renamed from: l */
    public int f1103l;

    /* renamed from: m */
    public C9739Uc1 f1104m;

    @Override // p000.OP1
    /* renamed from: J */
    public final void mo643J(YP1 yp1) {
        if (this.f1100i) {
            WP1.m7943f(yp1, this.f1099h);
        }
    }

    @Override // p000.OP1
    /* renamed from: a */
    public final boolean mo644a() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s, reason: not valid java name */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, mo936P.f44410b, C13157t00.f57499a, new C6471e3(18, mo936P, this));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.f1092a);
        sb.append(", scaleY=");
        sb.append(this.f1093b);
        sb.append(", alpha = ");
        sb.append(this.f1094c);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.f1095d);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.f1096e);
        sb.append(", cameraDistance=");
        sb.append(this.f1097f);
        sb.append(", transformOrigin=");
        sb.append((Object) Gd2.m2744d(this.f1098g));
        sb.append(", shape=");
        sb.append(this.f1099h);
        sb.append(", clip=");
        sb.append(this.f1100i);
        sb.append(", renderEffect=null, ambientShadowColor=");
        GD0.m2536r(this.f1101j, ", spotShadowColor=", sb);
        GD0.m2536r(this.f1102k, ", compositingStrategy=CompositingStrategy(value=0), blendMode=", sb);
        sb.append((Object) C0989Oo.m5384a(this.f1103l));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}
