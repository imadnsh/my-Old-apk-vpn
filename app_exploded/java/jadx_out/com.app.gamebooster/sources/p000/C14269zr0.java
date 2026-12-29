package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import java.util.Set;

/* renamed from: zr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14269zr0 {

    /* renamed from: a */
    public final C8167tN f62064a;

    /* renamed from: b */
    public final C14046yV0 f62065b;

    /* renamed from: c */
    public final C8364wN f62066c;

    /* renamed from: d */
    public final Context f62067d;

    /* renamed from: e */
    public final EnumC0099BV f62068e;

    /* renamed from: f */
    public final C8175tU f62069f;

    /* renamed from: g */
    public final C6560fO f62070g;

    /* renamed from: h */
    public final C8097sN f62071h;

    /* renamed from: i */
    public final X81 f62072i;

    /* renamed from: j */
    public final C1088QJ f62073j;

    /* renamed from: k */
    public final C7538kU f62074k;

    /* renamed from: l */
    public final Y81 f62075l;

    /* renamed from: m */
    public final Cg2 f62076m;

    /* renamed from: n */
    public final C6773ig f62077n;

    /* renamed from: o */
    public final GU1 f62078o;

    /* renamed from: p */
    public final Set f62079p;

    /* renamed from: q */
    public final C13972y00 f62080q;

    /* renamed from: r */
    public final C13972y00 f62081r;

    /* renamed from: s */
    public final boolean f62082s;

    /* renamed from: t */
    public final C7538kU f62083t;

    /* renamed from: u */
    public final C12273ne0 f62084u;

    /* renamed from: v */
    public final boolean f62085v;

    /* renamed from: w */
    public final TA1 f62086w;

    /* renamed from: x */
    public final W81 f62087x;

    public C14269zr0(C14107yr0 c14107yr0) {
        C8364wN c8364wN;
        X81 x81;
        AbstractC12602pe0.m33331F();
        C11437iV1 c11437iV1 = c14107yr0.f61447g;
        c11437iV1.getClass();
        C12273ne0 c12273ne0 = new C12273ne0();
        c11437iV1.getClass();
        c12273ne0.f53351b = new Y81(25);
        c12273ne0.f53352c = (C6762iU) c11437iV1.f47148c;
        c12273ne0.f53353d = (C10900f91) c11437iV1.f47149d;
        c12273ne0.f53350a = c11437iV1.f47147b;
        this.f62084u = c12273ne0;
        Object systemService = c14107yr0.f61441a.getSystemService("activity");
        if (systemService == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f62064a = new C8167tN((ActivityManager) systemService);
        this.f62065b = new C14046yV0(13);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        synchronized (C8364wN.class) {
            try {
                if (C8364wN.f59679b == null) {
                    C8364wN.f59679b = new C8364wN(0);
                }
                c8364wN = C8364wN.f59679b;
            } finally {
            }
        }
        AbstractC10379bz0.m10864p(c8364wN, "getInstance(...)");
        this.f62066c = c8364wN;
        Context context = c14107yr0.f61441a;
        if (context == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f62067d = context;
        this.f62068e = c14107yr0.f61442b;
        this.f62070g = new C6560fO();
        synchronized (X81.class) {
            try {
                if (X81.f17436b == null) {
                    X81.f17436b = new X81(0);
                }
                x81 = X81.f17436b;
            } finally {
            }
        }
        AbstractC10379bz0.m10864p(x81, "getInstance(...)");
        this.f62072i = x81;
        this.f62073j = Uv2.f15873e;
        Context context2 = c14107yr0.f61441a;
        AbstractC12602pe0.m33331F();
        C7538kU c7538kU = new C7538kU(new C7473jU(context2));
        this.f62074k = c7538kU;
        Y81 m8446r = Y81.m8446r();
        AbstractC10379bz0.m10864p(m8446r, "getInstance(...)");
        this.f62075l = m8446r;
        int i = c14107yr0.f61446f;
        i = i < 0 ? 30000 : i;
        AbstractC12602pe0.m33331F();
        Cg2 cg2 = c14107yr0.f61443c;
        this.f62076m = cg2 == null ? new C8892El0(i) : cg2;
        C12147mq1 c12147mq1 = new C12147mq1(new C9695Th1());
        C6773ig c6773ig = new C6773ig();
        c6773ig.f47235a = c12147mq1;
        this.f62077n = c6773ig;
        this.f62078o = new GU1(0);
        Set set = c14107yr0.f61444d;
        this.f62079p = set == null ? C13972y00.f60869a : set;
        C13972y00 c13972y00 = C13972y00.f60869a;
        this.f62080q = c13972y00;
        this.f62081r = c13972y00;
        this.f62082s = c14107yr0.f61445e;
        this.f62083t = c7538kU;
        this.f62071h = new C8097sN(c12147mq1.f52763c.f53548d);
        this.f62085v = c14107yr0.f61448h;
        this.f62086w = c14107yr0.f61449i;
        this.f62087x = new W81(17);
        this.f62069f = new C8175tU(new C8364wN(20), this);
        AbstractC12602pe0.m33331F();
    }
}
