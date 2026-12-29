package p000;

import android.net.ConnectivityManager;
import android.util.Log;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.turbomodule.vpn.NativeVpnModule;
import io.sentry.android.core.AbstractC6925S;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Nq2 {

    /* renamed from: a */
    public final InterfaceC12311nq2 f10469a;

    /* renamed from: b */
    public final P61 f10470b;

    /* renamed from: c */
    public final C11985lq2 f10471c;

    /* renamed from: d */
    public final C14106yq2 f10472d;

    /* renamed from: e */
    public final InterfaceC13254te0 f10473e;

    /* renamed from: f */
    public final ExecutorC0554IO f10474f;

    /* renamed from: g */
    public final AbstractC0685KG f10475g;

    /* renamed from: h */
    public final C8224uF f10476h;

    /* renamed from: i */
    public final C7496jr f10477i;

    /* renamed from: j */
    public C14217zZ1 f10478j;

    /* renamed from: k */
    public C14217zZ1 f10479k;

    /* renamed from: l */
    public boolean f10480l;

    /* renamed from: m */
    public boolean f10481m;

    /* renamed from: n */
    public C12148mq2 f10482n;

    /* renamed from: o */
    public boolean f10483o;

    /* renamed from: p */
    public String f10484p;

    /* renamed from: q */
    public long f10485q;

    /* renamed from: r */
    public int f10486r;

    /* renamed from: s */
    public int f10487s;

    public Nq2(InterfaceC12311nq2 interfaceC12311nq2, P61 p61, C11985lq2 c11985lq2, InterfaceC0560IU interfaceC0560IU) {
        C14106yq2 c14106yq2 = new C14106yq2();
        C12477oq2 c12477oq2 = C12477oq2.f54310b;
        AbstractC10379bz0.m10865q(interfaceC12311nq2, "host");
        this.f10469a = interfaceC12311nq2;
        this.f10470b = p61;
        this.f10471c = c11985lq2;
        this.f10472d = c14106yq2;
        this.f10473e = c12477oq2;
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        ExecutorC0554IO executorC0554IO = ExecutorC0554IO.f6345b;
        this.f10474f = executorC0554IO;
        AbstractC0685KG mo3538j0 = executorC0554IO.mo3538j0(1);
        this.f10475g = mo3538j0;
        C8224uF m8923b = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(AbstractC1609YI.m8520b(), mo3538j0).plus(new C0952OG("softrouter")));
        this.f10476h = m8923b;
        this.f10477i = AbstractC13426uh0.m34960a(Integer.MAX_VALUE, 6, null);
        AbstractC13263th0.m34687G(m8923b, null, null, new C12640pq2(this, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0085 -> B:11:0x0046). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0096 -> B:11:0x0046). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m5039a(p000.Nq2 r9, p000.AbstractC0017AF r10) {
        /*
            yq2 r0 = r9.f10472d
            boolean r1 = r10 instanceof p000.Dq2
            if (r1 == 0) goto L15
            r1 = r10
            Dq2 r1 = (p000.Dq2) r1
            int r2 = r1.f2962j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f2962j = r2
            goto L1a
        L15:
            Dq2 r1 = new Dq2
            r1.<init>(r9, r10)
        L1a:
            java.lang.Object r10 = r1.f2960h
            TG r2 = p000.EnumC1281TG.f14601a
            int r3 = r1.f2962j
            r4 = 2
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L41
            if (r3 == r6) goto L3b
            if (r3 != r4) goto L33
            int r3 = r1.f2959g
            int r7 = r1.f2958f
            p000.AbstractC13426uh0.m34954S(r10)
            r10 = r3
            r3 = r7
            goto L46
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            int r3 = r1.f2958f
            p000.AbstractC13426uh0.m34954S(r10)
            goto L84
        L41:
            p000.AbstractC13426uh0.m34954S(r10)
            r10 = r5
            r3 = r10
        L46:
            if (r10 != 0) goto L99
            lq2 r7 = r9.f10471c
            uD1 r7 = r7.f51872d
            g02 r7 = r7.f58302a
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L85
            P61 r7 = r9.f10470b     // Catch: java.lang.Exception -> L61
            boolean r7 = r7.m5539a()     // Catch: java.lang.Exception -> L61
            goto L62
        L61:
            r7 = r5
        L62:
            if (r7 == 0) goto L66
            r3 = r5
            goto L68
        L66:
            int r3 = r3 + 1
        L68:
            r0.getClass()
            r7 = 10
            if (r3 < r7) goto L85
            Eq2 r7 = new Eq2
            r8 = 0
            r7.<init>(r9, r8)
            r1.f2958f = r3
            r1.f2959g = r10
            r1.f2962j = r6
            java.lang.String r10 = "connection lost"
            java.lang.Object r10 = r9.m5047i(r10, r7, r1)
            if (r10 != r2) goto L84
            goto L9b
        L84:
            r10 = r6
        L85:
            if (r10 != 0) goto L46
            r0.getClass()
            r1.f2958f = r3
            r1.f2959g = r10
            r1.f2962j = r4
            r7 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = p000.FB1.m2152Y(r7, r1)
            if (r7 != r2) goto L46
            goto L9b
        L99:
            Ti2 r2 = p000.Ti2.f14964a
        L9b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Nq2.m5039a(Nq2, AF):java.lang.Object");
    }

    /* renamed from: b */
    public static final void m5040b(Nq2 nq2, InterfaceC13944xq2 interfaceC13944xq2) {
        String m35202m;
        InterfaceC12311nq2 interfaceC12311nq2 = nq2.f10469a;
        C11985lq2 c11985lq2 = nq2.f10471c;
        if (interfaceC13944xq2 instanceof C12966rq2) {
            nq2.m5042d(((C12966rq2) interfaceC13944xq2).f56491a);
            return;
        }
        if (AbstractC10379bz0.m10859k(interfaceC13944xq2, C13292tq2.f58021a)) {
            nq2.f10482n = null;
            SoftrouterService softrouterService = (SoftrouterService) interfaceC12311nq2;
            softrouterService.m16025d();
            nq2.m5046h(true);
            C11037g02 c11037g02 = c11985lq2.f51869a;
            Boolean bool = Boolean.FALSE;
            c11037g02.getClass();
            c11037g02.m29682k(null, bool);
            C11037g02 c11037g022 = c11985lq2.f51870b;
            c11037g022.getClass();
            c11037g022.m29682k(null, bool);
            softrouterService.f26615g.f45235e.mo30060l(Xp2.f18006a);
            Pq2 pq2 = Pq2.f11919d;
            NativeVpnModule.Companion.getClass();
            Q61.m5879d(pq2);
            interfaceC12311nq2.stopSelf();
            return;
        }
        if (AbstractC10379bz0.m10859k(interfaceC13944xq2, C13455uq2.f58677a)) {
            nq2.m5044f();
            return;
        }
        if (AbstractC10379bz0.m10859k(interfaceC13944xq2, C12803qq2.f55796a)) {
            if (c11985lq2.f51874f.f58302a.getValue() != EnumC11822kq2.f51183b) {
                return;
            }
            C11037g02 c11037g023 = c11985lq2.f51871c;
            EnumC11822kq2 enumC11822kq2 = EnumC11822kq2.f51184c;
            c11037g023.getClass();
            c11037g023.m29682k(null, enumC11822kq2);
            nq2.m5044f();
            return;
        }
        if (!(interfaceC13944xq2 instanceof C13618vq2)) {
            if (!AbstractC10379bz0.m10859k(interfaceC13944xq2, C13781wq2.f59991a)) {
                if (!AbstractC10379bz0.m10859k(interfaceC13944xq2, C13129sq2.f57270a)) {
                    throw new NoWhenBranchMatchedException();
                }
                nq2.f10483o = true;
                nq2.f10482n = null;
                ((SoftrouterService) interfaceC12311nq2).m16025d();
                nq2.m5046h(false);
                C11037g02 c11037g024 = c11985lq2.f51871c;
                EnumC11822kq2 enumC11822kq22 = EnumC11822kq2.f51182a;
                c11037g024.getClass();
                c11037g024.m29682k(null, enumC11822kq22);
                nq2.f10477i.m31798h(null);
                AbstractC1676ZI.m8932k(nq2.f10476h, null);
                return;
            }
            nq2.f10481m = false;
            if (nq2.f10478j == null) {
                C11037g02 c11037g025 = c11985lq2.f51871c;
                EnumC11822kq2 enumC11822kq23 = EnumC11822kq2.f51182a;
                c11037g025.getClass();
                c11037g025.m29682k(null, enumC11822kq23);
            }
            if (nq2.f10480l && !nq2.f10481m && nq2.f10478j == null) {
                nq2.f10480l = false;
                C12148mq2 c12148mq2 = nq2.f10482n;
                if (c12148mq2 == null) {
                    return;
                }
                nq2.f10482n = null;
                nq2.m5042d(c12148mq2);
                return;
            }
            return;
        }
        Object obj = ((C13618vq2) interfaceC13944xq2).f59370a;
        nq2.f10478j = null;
        if (!(obj instanceof C11411iI1)) {
            Log.i("Softrouter service", "Start client status: " + ((Number) obj).intValue());
        }
        if (nq2.f10480l) {
            ((SoftrouterService) interfaceC12311nq2).m16022a();
        } else {
            Throwable m31478a = C11574jI1.m31478a(obj);
            if (m31478a == null) {
                int intValue = ((Number) obj).intValue();
                m35202m = intValue != 0 ? AbstractC9327Mm1.m4805l(intValue, "startClient failed with code ") : null;
            } else {
                m35202m = AbstractC8323vk.m35202m("startClient threw ", m31478a.getMessage());
            }
            if (m35202m != null) {
                AbstractC6925S.m30751h("Softrouter service", m35202m);
                SoftrouterService softrouterService2 = (SoftrouterService) interfaceC12311nq2;
                softrouterService2.f26613e.f50403a.mo6630b(new C11496iq2(4, m35202m));
                softrouterService2.m16022a();
            }
        }
        Log.i("Softrouter service", "VPN finished");
        C11037g02 c11037g026 = c11985lq2.f51871c;
        EnumC11822kq2 enumC11822kq24 = EnumC11822kq2.f51182a;
        c11037g026.getClass();
        c11037g026.m29682k(null, enumC11822kq24);
        SoftrouterService softrouterService3 = (SoftrouterService) interfaceC12311nq2;
        softrouterService3.f26613e.f50403a.mo6630b(new C11496iq2(1, null));
        softrouterService3.stopForeground(true);
        if (nq2.f10480l && !nq2.f10481m && nq2.f10478j == null) {
            nq2.f10480l = false;
            C12148mq2 c12148mq22 = nq2.f10482n;
            if (c12148mq22 == null) {
                return;
            }
            nq2.f10482n = null;
            nq2.m5042d(c12148mq22);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        if (p000.FB1.m2152Y(1000, r0) == r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (r7.m5047i("statistics", r8, r0) != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        r7 = p000.EnumC1281TG.f14601a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0054 -> B:16:0x0036). Please report as a decompilation issue!!! */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m5041c(p000.Nq2 r7, p000.AbstractC0017AF r8) {
        /*
            boolean r0 = r8 instanceof p000.Iq2
            if (r0 == 0) goto L13
            r0 = r8
            Iq2 r0 = (p000.Iq2) r0
            int r1 = r0.f6632h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6632h = r1
            goto L18
        L13:
            Iq2 r0 = new Iq2
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f6630f
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f6632h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 == r4) goto L2f
            if (r2 != r3) goto L27
            goto L33
        L27:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L2f:
            p000.AbstractC13426uh0.m34954S(r8)
            goto L47
        L33:
            p000.AbstractC13426uh0.m34954S(r8)
        L36:
            Jq2 r8 = new Jq2
            r2 = 0
            r8.<init>(r7, r2)
            r0.f6632h = r4
            java.lang.String r2 = "statistics"
            java.lang.Object r8 = r7.m5047i(r2, r8, r0)
            if (r8 != r1) goto L47
            goto L56
        L47:
            yq2 r8 = r7.f10472d
            r8.getClass()
            r0.f6632h = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = p000.FB1.m2152Y(r5, r0)
            if (r8 != r1) goto L36
        L56:
            TG r7 = p000.EnumC1281TG.f14601a
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Nq2.m5041c(Nq2, AF):void");
    }

    /* renamed from: d */
    public final void m5042d(C12148mq2 c12148mq2) {
        if (this.f10483o) {
            return;
        }
        if (this.f10480l) {
            Log.i("Softrouter service", "Stop in progress; the new session starts when the previous one ends.");
            this.f10482n = c12148mq2;
            return;
        }
        if (this.f10478j != null) {
            Log.i("Softrouter service", "VPN already running; skipping start.");
            return;
        }
        SoftrouterService softrouterService = (SoftrouterService) this.f10469a;
        if (softrouterService.f26616h == null) {
            Object systemService = softrouterService.getApplication().getSystemService("connectivity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            connectivityManager.registerDefaultNetworkCallback(softrouterService.f26617i);
            softrouterService.f26616h = connectivityManager;
        }
        this.f10484p = null;
        this.f10485q = 0L;
        this.f10486r = 0;
        this.f10487s = 0;
        C11037g02 c11037g02 = this.f10471c.f51871c;
        EnumC11822kq2 enumC11822kq2 = EnumC11822kq2.f51183b;
        c11037g02.getClass();
        c11037g02.m29682k(null, enumC11822kq2);
        C11037g02 c11037g022 = this.f10471c.f51869a;
        Boolean bool = Boolean.FALSE;
        c11037g022.getClass();
        c11037g022.m29682k(null, bool);
        InterfaceC12311nq2 interfaceC12311nq2 = this.f10469a;
        Pq2 pq2 = Pq2.f11921f;
        ((SoftrouterService) interfaceC12311nq2).getClass();
        Q61 q61 = NativeVpnModule.Companion;
        q61.getClass();
        Q61.m5879d(pq2);
        C11659jq2 c11659jq2 = ((SoftrouterService) this.f10469a).f26613e;
        c11659jq2.f50403a.mo6630b(new C11496iq2(2, null));
        m5044f();
        C14217zZ1 c14217zZ1 = this.f10479k;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        this.f10479k = AbstractC13263th0.m34687G(this.f10476h, null, null, new Bq2(this, null), 3);
        AtomicReference atomicReference = new AtomicReference();
        C14217zZ1 m34687G = AbstractC13263th0.m34687G(this.f10476h, this.f10474f, null, new Cq2(atomicReference, this, c12148mq2, null), 2);
        m34687G.mo8849A(new UN1(13, atomicReference, this));
        this.f10478j = m34687G;
        InterfaceC12311nq2 interfaceC12311nq22 = this.f10469a;
        Pq2 pq22 = Pq2.f11920e;
        ((SoftrouterService) interfaceC12311nq22).getClass();
        q61.getClass();
        Q61.m5879d(pq22);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x004d, code lost:
    
        if (r0 == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5043e(p000.AbstractC0017AF r17) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Nq2.m5043e(AF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x009f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m5044f() {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Nq2.m5044f():void");
    }

    /* renamed from: g */
    public final void m5045g(InterfaceC13944xq2 interfaceC13944xq2) {
        if (this.f10477i.mo30060l(interfaceC13944xq2) instanceof C0864Mv) {
            AbstractC6925S.m30769z("Softrouter service", "Session manager destroyed; dropped " + interfaceC13944xq2);
        }
    }

    /* renamed from: h */
    public final void m5046h(boolean z) {
        C14217zZ1 c14217zZ1 = this.f10479k;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        this.f10479k = null;
        C14217zZ1 c14217zZ12 = this.f10478j;
        if (c14217zZ12 != null) {
            c14217zZ12.mo8854c(null);
        }
        C11037g02 c11037g02 = this.f10471c.f51871c;
        EnumC11822kq2 enumC11822kq2 = EnumC11822kq2.f51185d;
        c11037g02.getClass();
        c11037g02.m29682k(null, enumC11822kq2);
        Pq2 pq2 = Pq2.f11922g;
        SoftrouterService softrouterService = (SoftrouterService) this.f10469a;
        softrouterService.getClass();
        NativeVpnModule.Companion.getClass();
        Q61.m5879d(pq2);
        if (z) {
            m5044f();
        }
        softrouterService.stopForeground(true);
        if (this.f10480l) {
            Log.i("Softrouter service", "Stop already requested; skipping duplicate stop.");
            return;
        }
        this.f10480l = true;
        this.f10481m = true;
        AbstractC13263th0.m34687G(this.f10476h, this.f10474f.plus(C12859r91.f55981a), null, new Lq2(this, null), 2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|27|6|7|(0)(0)|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002b, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        throw r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0029, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0043, code lost:
    
        io.sentry.android.core.AbstractC6925S.m30752i("Softrouter service", r5 + " tick failed; the ticker continues", r6);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5047i(java.lang.String r5, kotlin.jvm.functions.Function1 r6, p000.AbstractC0017AF r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p000.Mq2
            if (r0 == 0) goto L13
            r0 = r7
            Mq2 r0 = (p000.Mq2) r0
            int r1 = r0.f9686i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9686i = r1
            goto L18
        L13:
            Mq2 r0 = new Mq2
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f9684g
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f9686i
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.String r5 = r0.f9683f
            p000.AbstractC13426uh0.m34954S(r7)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            goto L59
        L29:
            r6 = move-exception
            goto L43
        L2b:
            r5 = move-exception
            goto L5c
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f9683f = r5     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            r0.f9686i = r3     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            java.lang.Object r5 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L29 java.util.concurrent.CancellationException -> L2b
            if (r5 != r1) goto L59
            return r1
        L43:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            java.lang.String r5 = " tick failed; the ticker continues"
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            java.lang.String r7 = "Softrouter service"
            io.sentry.android.core.AbstractC6925S.m30752i(r7, r5, r6)
        L59:
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L5c:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.Nq2.m5047i(java.lang.String, kotlin.jvm.functions.Function1, AF):java.lang.Object");
    }
}
