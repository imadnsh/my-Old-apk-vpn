package p000;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.util.concurrent.ExecutorService;

/* renamed from: xs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13949xs1 {

    /* renamed from: a */
    public final ContentResolver f60703a;

    /* renamed from: b */
    public final Resources f60704b;

    /* renamed from: c */
    public final AssetManager f60705c;

    /* renamed from: d */
    public final C9960Yf0 f60706d;

    /* renamed from: e */
    public final InterfaceC10519cr0 f60707e;

    /* renamed from: f */
    public final GU1 f60708f;

    /* renamed from: g */
    public final EnumC0099BV f60709g;

    /* renamed from: h */
    public final boolean f60710h;

    /* renamed from: i */
    public final V20 f60711i;

    /* renamed from: j */
    public final C9076Hw0 f60712j;

    /* renamed from: k */
    public final InterfaceC12024m32 f60713k;

    /* renamed from: l */
    public final C11197gz2 f60714l;

    /* renamed from: m */
    public final C11197gz2 f60715m;

    /* renamed from: n */
    public final C8364wN f60716n;

    /* renamed from: o */
    public final AbstractC12141mo1 f60717o;

    /* renamed from: p */
    public final T41 f60718p;

    /* renamed from: q */
    public final int f60719q;

    public C13949xs1(Context context, C9960Yf0 c9960Yf0, C8500yQ c8500yQ, GU1 gu1, EnumC0099BV enumC0099BV, boolean z, V20 v20, C9076Hw0 c9076Hw0, C11197gz2 c11197gz2, C11197gz2 c11197gz22, InterfaceC12024m32 interfaceC12024m32, C8364wN c8364wN, AbstractC12141mo1 abstractC12141mo1, T41 t41) {
        this.f60703a = context.getApplicationContext().getContentResolver();
        this.f60704b = context.getApplicationContext().getResources();
        this.f60705c = context.getApplicationContext().getAssets();
        this.f60706d = c9960Yf0;
        this.f60707e = c8500yQ;
        this.f60708f = gu1;
        this.f60709g = enumC0099BV;
        this.f60710h = z;
        this.f60711i = v20;
        this.f60712j = c9076Hw0;
        this.f60715m = c11197gz2;
        this.f60714l = c11197gz22;
        this.f60713k = interfaceC12024m32;
        this.f60716n = c8364wN;
        this.f60717o = abstractC12141mo1;
        new Y81();
        new Y81();
        this.f60719q = 2048;
        this.f60718p = t41;
    }

    /* renamed from: a */
    public final EH1 m35889a(InterfaceC13460us1 interfaceC13460us1, boolean z, InterfaceC9498Pr0 interfaceC9498Pr0) {
        return new EH1((ExecutorService) ((C8097sN) this.f60711i).f56939c, this.f60712j, interfaceC13460us1, z, interfaceC9498Pr0);
    }
}
