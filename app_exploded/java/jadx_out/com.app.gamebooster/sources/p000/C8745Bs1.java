package p000;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: Bs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8745Bs1 {

    /* renamed from: a */
    public final ContentResolver f1336a;

    /* renamed from: b */
    public final C13949xs1 f1337b;

    /* renamed from: c */
    public final Cg2 f1338c;

    /* renamed from: d */
    public final boolean f1339d;

    /* renamed from: e */
    public final HU1 f1340e;

    /* renamed from: f */
    public final EnumC0099BV f1341f;

    /* renamed from: g */
    public final boolean f1342g;

    /* renamed from: h */
    public final InterfaceC9498Pr0 f1343h;

    /* renamed from: i */
    public final Set f1344i;

    /* renamed from: j */
    public final LinkedHashMap f1345j;

    /* renamed from: k */
    public final C13497v42 f1346k;

    /* renamed from: l */
    public final C13497v42 f1347l;

    /* renamed from: m */
    public final C13497v42 f1348m;

    /* renamed from: n */
    public final C13497v42 f1349n;

    /* renamed from: o */
    public final C13497v42 f1350o;

    /* renamed from: p */
    public final C13497v42 f1351p;

    /* renamed from: q */
    public final C13497v42 f1352q;

    /* renamed from: r */
    public final C13497v42 f1353r;

    /* renamed from: s */
    public final C13497v42 f1354s;

    /* renamed from: t */
    public final C13497v42 f1355t;

    /* renamed from: u */
    public final C13497v42 f1356u;

    /* renamed from: v */
    public final C13497v42 f1357v;

    /* renamed from: w */
    public final C13497v42 f1358w;

    /* renamed from: x */
    public final C13497v42 f1359x;

    /* renamed from: y */
    public final C13497v42 f1360y;

    public C8745Bs1(ContentResolver contentResolver, C13949xs1 c13949xs1, Cg2 cg2, boolean z, HU1 hu1, EnumC0099BV enumC0099BV, boolean z2, J21 j21, Set set) {
        AbstractC10379bz0.m10865q(contentResolver, "contentResolver");
        AbstractC10379bz0.m10865q(c13949xs1, "producerFactory");
        AbstractC10379bz0.m10865q(cg2, "networkFetcher");
        AbstractC10379bz0.m10865q(hu1, "threadHandoffProducerQueue");
        AbstractC10379bz0.m10865q(enumC0099BV, "downsampleMode");
        AbstractC10379bz0.m10865q(j21, "imageTranscoderFactory");
        this.f1336a = contentResolver;
        this.f1337b = c13949xs1;
        this.f1338c = cg2;
        this.f1339d = z;
        this.f1340e = hu1;
        this.f1341f = enumC0099BV;
        this.f1342g = z2;
        this.f1343h = j21;
        this.f1344i = set;
        this.f1345j = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        final int i = 0;
        AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i2 = 17;
        AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i2) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i3 = 1;
        AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i3) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i4 = 2;
        this.f1346k = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i4) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i5 = 3;
        this.f1347l = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i5) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i6 = 4;
        this.f1348m = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i6) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i7 = 5;
        this.f1349n = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i7) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i8 = 6;
        this.f1350o = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i8) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i9 = 7;
        this.f1351p = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i9) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i10 = 8;
        this.f1352q = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i10) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i11 = 9;
        this.f1353r = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i11) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i12 = 10;
        this.f1354s = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i12) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i13 = 11;
        this.f1355t = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i13) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i14 = 12;
        this.f1356u = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i14) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i15 = 13;
        this.f1357v = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i15) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i16 = 14;
        this.f1358w = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i16) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i17 = 15;
        this.f1359x = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i17) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
        final int i18 = 16;
        this.f1360y = AbstractC13019s81.m34078U(new InterfaceC13254te0(this) { // from class: As1

            /* renamed from: b */
            public final /* synthetic */ C8745Bs1 f609b;

            {
                this.f609b = this;
            }

            @Override // p000.InterfaceC13254te0
            public final Object invoke() {
                EH1 m35889a;
                boolean z3 = false;
                switch (i18) {
                    case 0:
                        C8745Bs1 c8745Bs1 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value = c8745Bs1.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value, 1);
                    case 1:
                        C8745Bs1 c8745Bs12 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value2 = c8745Bs12.f1352q.getValue();
                        AbstractC10379bz0.m10864p(value2, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value2, 1);
                    case 2:
                        C8745Bs1 c8745Bs13 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        return c8745Bs13.m886e((InterfaceC13460us1) c8745Bs13.f1349n.getValue());
                    case 3:
                        C8745Bs1 c8745Bs14 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs12 = c8745Bs14.f1337b;
                        InterfaceC13460us1 interfaceC13460us1 = (InterfaceC13460us1) c8745Bs14.f1349n.getValue();
                        HU1 hu12 = c8745Bs14.f1340e;
                        c13949xs12.getClass();
                        return new W92(interfaceC13460us1, hu12);
                    case 4:
                        C8745Bs1 c8745Bs15 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs13 = c8745Bs15.f1337b;
                        Object value3 = c8745Bs15.f1347l.getValue();
                        AbstractC10379bz0.m10864p(value3, "getValue(...)");
                        c13949xs13.getClass();
                        return new C6606g6((InterfaceC13460us1) value3, 2);
                    case 5:
                        C8745Bs1 c8745Bs16 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Cg2 cg22 = c8745Bs16.f1338c;
                        synchronized (c8745Bs16) {
                            try {
                                AbstractC10379bz0.m10865q(cg22, "networkFetcher");
                                AbstractC12602pe0.m33331F();
                                C13949xs1 c13949xs14 = c8745Bs16.f1337b;
                                C6606g6 c6606g6 = new C6606g6(c8745Bs16.m888g(new C7678mU(c13949xs14.f60712j, c13949xs14.f60706d, cg22, 2)), 0);
                                C13949xs1 c13949xs15 = c8745Bs16.f1337b;
                                if (c8745Bs16.f1339d && c8745Bs16.f1341f != EnumC0099BV.f1107c) {
                                    z3 = true;
                                }
                                m35889a = c13949xs15.m35889a(c6606g6, z3, c8745Bs16.f1343h);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        return m35889a;
                    case 6:
                        C8745Bs1 c8745Bs17 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs16 = c8745Bs17.f1337b;
                        Object value4 = c8745Bs17.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value4, "getValue(...)");
                        c13949xs16.getClass();
                        return new C6606g6((InterfaceC13460us1) value4, 2);
                    case 7:
                        C8745Bs1 c8745Bs18 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs17 = c8745Bs18.f1337b;
                        ExecutorService executorService = (ExecutorService) ((C8097sN) c13949xs17.f60711i).f56941e;
                        C9076Hw0 c9076Hw0 = c13949xs17.f60712j;
                        AbstractC10379bz0.m10865q(executorService, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw0, "pooledByteBufferFactory");
                        return new W92(c8745Bs18.m888g(new C8360wJ(executorService, c9076Hw0, 1)), c8745Bs18.f1340e);
                    case 8:
                        C8745Bs1 c8745Bs19 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        C13949xs1 c13949xs18 = c8745Bs19.f1337b;
                        return new W92(c8745Bs19.m888g(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs18.f60711i).f56941e, c13949xs18.f60712j, c13949xs18.f60703a, 0)), c8745Bs19.f1340e);
                    case 9:
                        C8745Bs1 c8745Bs110 = this.f609b;
                        C13949xs1 c13949xs19 = c8745Bs110.f1337b;
                        ExecutorService executorService2 = (ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e;
                        C9076Hw0 c9076Hw02 = c13949xs19.f60712j;
                        AbstractC10379bz0.m10865q(executorService2, "executor");
                        AbstractC10379bz0.m10865q(c9076Hw02, "pooledByteBufferFactory");
                        return c8745Bs110.m887f(new C8360wJ(executorService2, c9076Hw02, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs19.f60711i).f56941e, c13949xs19.f60712j, c13949xs19.f60703a)});
                    case 10:
                        C8745Bs1 c8745Bs111 = this.f609b;
                        C13949xs1 c13949xs110 = c8745Bs111.f1337b;
                        return c8745Bs111.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs110.f60711i).f56941e, c13949xs110.f60703a, 1));
                    case 11:
                        C8745Bs1 c8745Bs112 = this.f609b;
                        C13949xs1 c13949xs111 = c8745Bs112.f1337b;
                        ExecutorService executorService3 = (ExecutorService) ((C8097sN) c13949xs111.f60711i).f56941e;
                        C9076Hw0 c9076Hw03 = c13949xs111.f60712j;
                        C13385uQ0 c13385uQ0 = new C13385uQ0(executorService3, c9076Hw03, c13949xs111.f60703a, 0);
                        V20 v20 = c13949xs111.f60711i;
                        ExecutorService executorService4 = (ExecutorService) ((C8097sN) v20).f56941e;
                        ContentResolver contentResolver2 = c13949xs111.f60703a;
                        return c8745Bs112.m887f(c13385uQ0, new InterfaceC8708Ba2[]{new C13548vQ0(executorService4, c9076Hw03, contentResolver2), new C13874xQ0((ExecutorService) ((C8097sN) v20).f56941e, c9076Hw03, contentResolver2)});
                    case 12:
                        C8745Bs1 c8745Bs113 = this.f609b;
                        if (Build.VERSION.SDK_INT < 29) {
                            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
                        }
                        C13949xs1 c13949xs112 = c8745Bs113.f1337b;
                        return c8745Bs113.m885d(new FQ0((ExecutorService) ((C8097sN) c13949xs112.f60711i).f56939c, c13949xs112.f60703a, 0));
                    case 13:
                        C8745Bs1 c8745Bs114 = this.f609b;
                        C13949xs1 c13949xs113 = c8745Bs114.f1337b;
                        return c8745Bs114.m887f(new C13385uQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a, 1), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs113.f60711i).f56941e, c13949xs113.f60712j, c13949xs113.f60703a)});
                    case 14:
                        C8745Bs1 c8745Bs115 = this.f609b;
                        C13949xs1 c13949xs114 = c8745Bs115.f1337b;
                        return c8745Bs115.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60704b), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs114.f60711i).f56941e, c13949xs114.f60712j, c13949xs114.f60703a)});
                    case 15:
                        C8745Bs1 c8745Bs116 = this.f609b;
                        C13949xs1 c13949xs115 = c8745Bs116.f1337b;
                        return c8745Bs116.m887f(new C13059sQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60705c), new InterfaceC8708Ba2[]{new C13874xQ0((ExecutorService) ((C8097sN) c13949xs115.f60711i).f56941e, c13949xs115.f60712j, c13949xs115.f60703a)});
                    case 16:
                        C8745Bs1 c8745Bs117 = this.f609b;
                        C13949xs1 c13949xs116 = c8745Bs117.f1337b;
                        return c8745Bs117.m886e(c13949xs116.m35889a(new C6606g6(new C8360wJ(C1257St.f14184a, c13949xs116.f60712j, 0), 0), true, c8745Bs117.f1343h));
                    default:
                        C8745Bs1 c8745Bs118 = this.f609b;
                        AbstractC12602pe0.m33331F();
                        Object value5 = c8745Bs118.f1351p.getValue();
                        AbstractC10379bz0.m10864p(value5, "getValue(...)");
                        return new C6606g6((InterfaceC13460us1) value5, 1);
                }
            }
        });
    }

    /* renamed from: a */
    public final InterfaceC13460us1 m882a(C9120Ir0 c9120Ir0) {
        AbstractC12602pe0.m33331F();
        Uri uri = c9120Ir0.f6636b;
        AbstractC10379bz0.m10864p(uri, "getSourceUri(...)");
        int i = c9120Ir0.f6637c;
        if (i == 0) {
            return (InterfaceC13460us1) this.f1346k.getValue();
        }
        C13497v42 c13497v42 = this.f1354s;
        C13497v42 c13497v422 = this.f1356u;
        switch (i) {
            case 2:
                return c9120Ir0.m3682a() ? (InterfaceC13460us1) c13497v422.getValue() : (InterfaceC13460us1) c13497v42.getValue();
            case 3:
                return c9120Ir0.m3682a() ? (InterfaceC13460us1) c13497v422.getValue() : (InterfaceC13460us1) this.f1353r.getValue();
            case 4:
                if (c9120Ir0.m3682a()) {
                    return (InterfaceC13460us1) c13497v422.getValue();
                }
                String type = this.f1336a.getType(uri);
                Object obj = KY0.f8031a;
                return type != null ? E12.m1735v0(type, "video/", false) : false ? (InterfaceC13460us1) c13497v42.getValue() : (InterfaceC13460us1) this.f1355t.getValue();
            case 5:
                return (InterfaceC13460us1) this.f1359x.getValue();
            case 6:
                return (InterfaceC13460us1) this.f1358w.getValue();
            case 7:
                return (InterfaceC13460us1) this.f1360y.getValue();
            case 8:
                return (InterfaceC13460us1) this.f1357v.getValue();
            default:
                Set set = this.f1344i;
                if (set != null) {
                    Iterator it = set.iterator();
                    if (it.hasNext()) {
                        throw GD0.m2522d(it);
                    }
                }
                throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unsupported uri scheme! Uri is: ", C9701Tk1.m7090a(uri)));
        }
    }

    /* renamed from: b */
    public final InterfaceC13460us1 m883b(C9120Ir0 c9120Ir0) {
        if (!(c9120Ir0.f6646l.f6018a <= 3)) {
            throw new IllegalArgumentException();
        }
        int i = c9120Ir0.f6637c;
        if (i == 0) {
            Object value = this.f1348m.getValue();
            AbstractC10379bz0.m10864p(value, "getValue(...)");
            return (InterfaceC13460us1) value;
        }
        if (i == 2 || i == 3) {
            Object value2 = this.f1350o.getValue();
            AbstractC10379bz0.m10864p(value2, "getValue(...)");
            return (InterfaceC13460us1) value2;
        }
        Uri uri = c9120Ir0.f6636b;
        AbstractC10379bz0.m10864p(uri, "getSourceUri(...)");
        throw new IllegalArgumentException(AbstractC8323vk.m35202m("Unsupported uri scheme for encoded image fetch! Uri is: ", C9701Tk1.m7090a(uri)));
    }

    /* renamed from: c */
    public final synchronized InterfaceC13460us1 m884c(InterfaceC13460us1 interfaceC13460us1) {
        InterfaceC13460us1 interfaceC13460us12;
        interfaceC13460us12 = (InterfaceC13460us1) this.f1345j.get(interfaceC13460us1);
        if (interfaceC13460us12 == null) {
            C13949xs1 c13949xs1 = this.f1337b;
            C7678mU c7678mU = new C7678mU(interfaceC13460us1, c13949xs1.f60717o, (ExecutorService) ((C8097sN) c13949xs1.f60711i).f56939c);
            C13949xs1 c13949xs12 = this.f1337b;
            C7678mU c7678mU2 = new C7678mU(c13949xs12.f60715m, c13949xs12.f60716n, c7678mU, 3);
            this.f1345j.put(interfaceC13460us1, c7678mU2);
            interfaceC13460us12 = c7678mU2;
        }
        return interfaceC13460us12;
    }

    /* renamed from: d */
    public final InterfaceC13460us1 m885d(InterfaceC13460us1 interfaceC13460us1) {
        C13949xs1 c13949xs1 = this.f1337b;
        C11197gz2 c11197gz2 = c13949xs1.f60715m;
        C8364wN c8364wN = c13949xs1.f60716n;
        W92 w92 = new W92(new C0380Fo(c8364wN, new C0517Ho(c11197gz2, c8364wN, interfaceC13460us1, 0)), this.f1340e);
        C11197gz2 c11197gz22 = c13949xs1.f60715m;
        AbstractC10379bz0.m10865q(c11197gz22, "memoryCache");
        AbstractC10379bz0.m10865q(c8364wN, "cacheKeyFactory");
        return new C0251Do(c11197gz22, c8364wN, w92, 0);
    }

    /* renamed from: e */
    public final InterfaceC13460us1 m886e(InterfaceC13460us1 interfaceC13460us1) {
        AbstractC10379bz0.m10865q(interfaceC13460us1, "inputProducer");
        AbstractC12602pe0.m33331F();
        C13949xs1 c13949xs1 = this.f1337b;
        return m885d(new C0351FM(c13949xs1.f60706d, (ExecutorService) ((C8097sN) c13949xs1.f60711i).f56938b, c13949xs1.f60707e, c13949xs1.f60708f, c13949xs1.f60709g, c13949xs1.f60710h, interfaceC13460us1, c13949xs1.f60719q, c13949xs1.f60718p));
    }

    /* renamed from: f */
    public final InterfaceC13460us1 m887f(AbstractC14198zQ0 abstractC14198zQ0, InterfaceC8708Ba2[] interfaceC8708Ba2Arr) {
        C6606g6 c6606g6 = new C6606g6(m888g(abstractC14198zQ0), 0);
        C13949xs1 c13949xs1 = this.f1337b;
        InterfaceC9498Pr0 interfaceC9498Pr0 = this.f1343h;
        return m886e(new W92(c13949xs1.m35889a(new C6606g6(interfaceC8708Ba2Arr), true, interfaceC9498Pr0), new C12755qa2((ExecutorService) ((C8097sN) c13949xs1.f60711i).f56940d, c13949xs1.m35889a(c6606g6, true, interfaceC9498Pr0))));
    }

    /* renamed from: g */
    public final C0380Fo m888g(InterfaceC13460us1 interfaceC13460us1) {
        boolean z = this.f1342g;
        C13949xs1 c13949xs1 = this.f1337b;
        if (z) {
            AbstractC12602pe0.m33331F();
            InterfaceC12024m32 interfaceC12024m32 = c13949xs1.f60713k;
            C8364wN c8364wN = c13949xs1.f60716n;
            interfaceC13460us1 = new C7678mU(interfaceC12024m32, c8364wN, new C7678mU(interfaceC12024m32, c8364wN, interfaceC13460us1, 1), 0);
        }
        C11197gz2 c11197gz2 = c13949xs1.f60714l;
        C8364wN c8364wN2 = c13949xs1.f60716n;
        return new C0380Fo(c8364wN2, (InterfaceC13460us1) new C0517Ho(c11197gz2, c8364wN2, interfaceC13460us1, 1));
    }
}
