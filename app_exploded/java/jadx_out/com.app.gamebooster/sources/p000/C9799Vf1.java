package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: Vf1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9799Vf1 implements InterfaceC9976Yn0, InterfaceC10839ep0 {

    /* renamed from: a */
    public final C9745Uf1 f16394a;

    /* renamed from: b */
    public final C7875pD f16395b;

    /* renamed from: c */
    public final M81 f16396c;

    /* renamed from: d */
    public final QD0 f16397d;

    /* renamed from: e */
    public final C9550Qq0 f16398e;

    /* renamed from: f */
    public final C13497v42 f16399f;

    /* renamed from: g */
    public final LinkedHashMap f16400g;

    /* renamed from: h */
    public final ArrayList f16401h;

    /* renamed from: i */
    public final Uq2 f16402i;

    /* renamed from: j */
    public final Uq2 f16403j;

    /* renamed from: k */
    public boolean f16404k;

    /* renamed from: l */
    public final C1079QA f16405l;

    /* renamed from: m */
    public int f16406m;

    /* renamed from: Vf1$c */
    public static final class C1436c extends EI0 implements InterfaceC13254te0 {

        /* renamed from: i */
        public static final C1436c f16413i = new C1436c();

        public C1436c() {
            super(0);
        }

        @Override // p000.InterfaceC13254te0
        public final Object invoke() {
            return AbstractC1676ZI.m8923b(new U20(Executors.unconfigurableExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC2030cd(new AtomicInteger())))));
        }
    }

    public C9799Vf1(List<? extends InterfaceC9922Xn0> list, C9745Uf1 c9745Uf1, C7875pD c7875pD, InterfaceC11817kp0 interfaceC11817kp0, M81 m81, QD0 qd0, C9550Qq0 c9550Qq0) {
        AbstractC10379bz0.m10865q(list, "executors");
        AbstractC10379bz0.m10865q(c9745Uf1, "_operationModelStore");
        AbstractC10379bz0.m10865q(c7875pD, "_configModelStore");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(m81, "_newRecordState");
        AbstractC10379bz0.m10865q(qd0, "_jwtTokenStore");
        AbstractC10379bz0.m10865q(c9550Qq0, "_identityVerificationService");
        this.f16394a = c9745Uf1;
        this.f16395b = c7875pD;
        this.f16396c = m81;
        this.f16397d = qd0;
        this.f16398e = c9550Qq0;
        this.f16399f = AbstractC13019s81.m34078U(C1436c.f16413i);
        this.f16401h = new ArrayList();
        this.f16402i = new Uq2();
        this.f16403j = new Uq2();
        this.f16405l = C90.m1075a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InterfaceC9922Xn0 interfaceC9922Xn0 : list) {
            Iterator it = interfaceC9922Xn0.mo1453b().iterator();
            while (it.hasNext()) {
                linkedHashMap.put((String) it.next(), interfaceC9922Xn0);
            }
        }
        this.f16400g = linkedHashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0062, code lost:
    
        if (r0.m7719k(r2) == r3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0159, code lost:
    
        if (r0.m7714f(r1, r2) == r3) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x017f, code lost:
    
        if (r0.m7719k(r2) == r3) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x017f -> B:13:0x0182). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m7709a(p000.C9799Vf1 r16, p000.AbstractC0017AF r17) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9799Vf1.m7709a(Vf1, AF):java.lang.Object");
    }

    /* renamed from: b */
    public final Object m7710b(int i, Integer num, C10323bg1 c10323bg1) {
        PS0.m5634a("retryAfterSeconds: " + num, null);
        long max = Math.max(((C7791oD) this.f16395b.m32482a()).getOpRepoDefaultFailRetryBackoff() * i, (num != null ? num.intValue() : 0L) * 1000);
        if (max >= 1) {
            PS0.m5634a("Operations being delay for: " + max + " ms", null);
            Object m1100m0 = C90.m1100m0(max, new C9907Xf1(this, null), c10323bg1);
            if (m1100m0 == EnumC1281TG.f14601a) {
                return m1100m0;
            }
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7711c(long r5, p000.AbstractC0017AF r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p000.C9961Yf1
            if (r0 == 0) goto L13
            r0 = r7
            Yf1 r0 = (p000.C9961Yf1) r0
            int r1 = r0.f18753j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18753j = r1
            goto L18
        L13:
            Yf1 r0 = new Yf1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f18751h
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f18753j
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            long r5 = r0.f18750g
            Vf1 r0 = r0.f18749f
            p000.AbstractC13426uh0.m34954S(r7)
            goto L44
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            p000.AbstractC13426uh0.m34954S(r7)
            r0.f18749f = r4
            r0.f18750g = r5
            r0.f18753j = r3
            java.lang.Object r7 = p000.FB1.m2152Y(r5, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            r0 = r4
        L44:
            java.util.ArrayList r7 = r0.f16401h
            monitor-enter(r7)
            java.util.ArrayList r1 = r0.f16401h     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto L5d
            Uq2 r0 = r0.f16402i     // Catch: java.lang.Throwable -> L5b
            Vf1$a r1 = new Vf1$a     // Catch: java.lang.Throwable -> L5b
            r2 = 0
            r1.<init>(r2, r5)     // Catch: java.lang.Throwable -> L5b
            r0.m7429a(r1)     // Catch: java.lang.Throwable -> L5b
            goto L5d
        L5b:
            r5 = move-exception
            goto L61
        L5d:
            monitor-exit(r7)
            Ti2 r5 = p000.Ti2.f14964a
            return r5
        L61:
            monitor-exit(r7)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9799Vf1.m7711c(long, AF):java.lang.Object");
    }

    /* renamed from: d */
    public final void m7712d(List list) {
        List list2 = list;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            this.f16394a.m10934k(((C1435b) it.next()).f16409a.getId(), "NORMAL");
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            Uq2 uq2 = ((C1435b) it2.next()).f16410b;
            if (uq2 != null) {
                uq2.m7429a(Boolean.FALSE);
            }
        }
    }

    /* renamed from: e */
    public final void m7713e(AbstractC9637Sf1 abstractC9637Sf1, boolean z) {
        if (m7718j(abstractC9637Sf1)) {
            return;
        }
        PS0.m5637d(EnumC10941fS0.DEBUG, "OperationRepo.enqueue(operation: " + abstractC9637Sf1 + ", flush: " + z + ')');
        String uuid = UUID.randomUUID().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        abstractC9637Sf1.m5843z(uuid);
        AbstractC13263th0.m34687G((InterfaceC1218SG) this.f16399f.getValue(), null, null, new C10015Zf1(this, abstractC9637Sf1, z, null), 3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:19|20))(9:21|22|23|24|25|(1:27)|14|15|16))(4:34|35|36|37))(4:189|190|191|(6:193|(2:196|194)|197|198|(1:200)|29)(2:201|202))|38|39|(8:41|(2:44|42)|45|46|10a|55|(2:58|56)|59)|64|65))|206|6|7|(0)(0)|38|39|(0)|64|65|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0105, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x003d, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0381, code lost:
    
        if (r0 == r5) goto L168;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01cf A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0215 A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0272 A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x028b A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02bc A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0365 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #7 {all -> 0x003d, blocks: (B:13:0x0038, B:25:0x0361, B:27:0x0365), top: B:7:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02fc A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0168 A[Catch: all -> 0x0105, TryCatch #3 {all -> 0x0105, blocks: (B:39:0x00ce, B:41:0x00ea, B:42:0x00f1, B:44:0x00f7, B:46:0x0108, B:47:0x010a, B:54:0x0127, B:55:0x0128, B:56:0x0134, B:58:0x013a, B:62:0x0155, B:63:0x0156, B:64:0x0157, B:65:0x0162, B:67:0x02f8, B:69:0x02fc, B:70:0x02fe, B:77:0x0346, B:81:0x0348, B:82:0x0349, B:83:0x034a, B:86:0x0168, B:87:0x0185, B:89:0x018b, B:92:0x0195, B:97:0x019b, B:98:0x019d, B:106:0x01cb, B:110:0x01cd, B:111:0x01ce, B:112:0x01cf, B:113:0x01e5, B:125:0x0210, B:129:0x0213, B:130:0x0214, B:131:0x0215, B:133:0x0224, B:134:0x0229, B:135:0x022b, B:153:0x026d, B:158:0x0270, B:159:0x0271, B:160:0x0272, B:161:0x028b, B:163:0x0293, B:166:0x02a3, B:167:0x02bc, B:168:0x02c3, B:170:0x02c9, B:172:0x02db, B:173:0x02e2, B:175:0x02e8, B:178:0x02f2, B:72:0x02ff, B:73:0x030b, B:75:0x0311, B:49:0x010b, B:50:0x0111, B:52:0x0117, B:100:0x019e, B:101:0x01ab, B:103:0x01b1, B:115:0x01e6, B:116:0x01f4, B:118:0x01fa, B:122:0x0208, B:137:0x022c, B:138:0x0238, B:140:0x023e, B:143:0x024b, B:148:0x0251, B:149:0x025b, B:151:0x0261), top: B:38:0x00ce, inners: #1, #2, #5, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [Vf1] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7714f(java.util.ArrayList r23, p000.AbstractC0017AF r24) {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9799Vf1.m7714f(java.util.ArrayList, AF):java.lang.Object");
    }

    /* renamed from: g */
    public final void m7715g() {
        this.f16403j.m7429a(new C1434a(true, 0L, 2, null));
        this.f16402i.m7429a(new C1434a(false, 0L, 2, null));
    }

    /* renamed from: h */
    public final ArrayList m7716h(C1435b c1435b) {
        ArrayList m7487V = Uv2.m7487V(c1435b);
        AbstractC9637Sf1 abstractC9637Sf1 = c1435b.f16409a;
        if (abstractC9637Sf1.getGroupComparisonType() != EnumC9156Ji0.NONE) {
            String createComparisonKey = abstractC9637Sf1.getGroupComparisonType() == EnumC9156Ji0.CREATE ? abstractC9637Sf1.getCreateComparisonKey() : abstractC9637Sf1.getModifyComparisonKey();
            ArrayList arrayList = this.f16401h;
            for (C1435b c1435b2 : AbstractC8207tz.m34825u1(arrayList)) {
                String createComparisonKey2 = abstractC9637Sf1.getGroupComparisonType() == EnumC9156Ji0.CREATE ? c1435b2.f16409a.getCreateComparisonKey() : c1435b2.f16409a.getModifyComparisonKey();
                if (AbstractC10379bz0.m10859k(createComparisonKey2, "") && AbstractC10379bz0.m10859k(createComparisonKey, "")) {
                    throw new Exception("Both comparison keys can not be blank!");
                }
                if (this.f16396c.m4644a(c1435b2.f16409a.getApplyToRecordId()) && AbstractC10379bz0.m10859k(createComparisonKey2, createComparisonKey)) {
                    arrayList.remove(c1435b2);
                    m7487V.add(c1435b2);
                }
            }
        }
        return m7487V;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0112 A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #0 {all -> 0x000f, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x0055, B:11:0x005b, B:12:0x0061, B:14:0x0067, B:17:0x0074, B:21:0x0089, B:23:0x008d, B:25:0x009f, B:27:0x00aa, B:29:0x00b0, B:30:0x00fe, B:32:0x0102, B:34:0x0106, B:36:0x0112, B:41:0x010b, B:42:0x00df, B:49:0x0121, B:51:0x0132, B:55:0x012b, B:56:0x0012, B:57:0x0016, B:59:0x001c, B:62:0x0034), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010b A[Catch: all -> 0x000f, TryCatch #0 {all -> 0x000f, blocks: (B:4:0x0003, B:6:0x0008, B:9:0x0055, B:11:0x005b, B:12:0x0061, B:14:0x0067, B:17:0x0074, B:21:0x0089, B:23:0x008d, B:25:0x009f, B:27:0x00aa, B:29:0x00b0, B:30:0x00fe, B:32:0x0102, B:34:0x0106, B:36:0x0112, B:41:0x010b, B:42:0x00df, B:49:0x0121, B:51:0x0132, B:55:0x012b, B:56:0x0012, B:57:0x0016, B:59:0x001c, B:62:0x0034), top: B:3:0x0003 }] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m7717i(p000.C9799Vf1.C1435b r8, boolean r9, boolean r10, java.lang.Integer r11) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9799Vf1.m7717i(Vf1$b, boolean, boolean, java.lang.Integer):void");
    }

    /* renamed from: j */
    public final boolean m7718j(AbstractC9637Sf1 abstractC9637Sf1) {
        boolean z = false;
        if (!this.f16398e.m6103b() || (abstractC9637Sf1 instanceof C12412oT0)) {
            return false;
        }
        if (((C7791oD) this.f16395b.m32482a()).getUseIdentityVerification$com_onesignal_core() == ND0.REQUIRED && abstractC9637Sf1.getExternalId() == null) {
            z = true;
        }
        if (z) {
            PS0.m5634a("OperationRepo: suppressing anonymous op under IV-required: " + abstractC9637Sf1, null);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x008e, code lost:
    
        if (r11 == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x008e -> B:11:0x0091). Please report as a decompilation issue!!! */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7719k(p000.AbstractC0017AF r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof p000.C11139gg1
            if (r0 == 0) goto L13
            r0 = r11
            gg1 r0 = (p000.C11139gg1) r0
            int r1 = r0.f45753k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45753k = r1
            goto L18
        L13:
            gg1 r0 = new gg1
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f45751i
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.f45753k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            YE1 r2 = r0.f45749g
            Vf1 r4 = r0.f45748f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L91
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L36:
            YE1 r2 = r0.f45750h
            YE1 r4 = r0.f45749g
            Vf1 r5 = r0.f45748f
            p000.AbstractC13426uh0.m34954S(r11)
            goto L5d
        L40:
            p000.AbstractC13426uh0.m34954S(r11)
            YE1 r2 = new YE1
            r2.<init>()
            r0.f45748f = r10
            r0.f45749g = r2
            r0.f45750h = r2
            r0.f45753k = r4
            Uq2 r11 = r10.f16402i
            jr r11 = r11.f15767a
            java.lang.Object r11 = r11.mo129d(r0)
            if (r11 != r1) goto L5b
            goto L90
        L5b:
            r5 = r10
            r4 = r2
        L5d:
            r2.f18428a = r11
            pD r11 = r5.f16395b
            Q01 r11 = r11.m32482a()
            oD r11 = (p000.C7791oD) r11
            long r6 = r11.getOpRepoExecutionInterval()
            java.lang.Object r11 = r4.f18428a
            Vf1$a r11 = (p000.C9799Vf1.C1434a) r11
            long r8 = r11.f16408b
            long r6 = r6 - r8
            r2 = r4
            r4 = r5
        L74:
            java.lang.Object r11 = r2.f18428a
            Vf1$a r11 = (p000.C9799Vf1.C1434a) r11
            boolean r11 = r11.f16407a
            if (r11 != 0) goto La1
            hg1 r11 = new hg1
            r5 = 0
            r11.<init>(r2, r4, r5)
            r0.f45748f = r4
            r0.f45749g = r2
            r0.f45750h = r5
            r0.f45753k = r3
            java.lang.Object r11 = p000.C90.m1100m0(r6, r11, r0)
            if (r11 != r1) goto L91
        L90:
            return r1
        L91:
            if (r11 != 0) goto L94
            goto La1
        L94:
            pD r11 = r4.f16395b
            Q01 r11 = r11.m32482a()
            oD r11 = (p000.C7791oD) r11
            long r6 = r11.getOpRepoExecutionInterval()
            goto L74
        La1:
            Ti2 r11 = p000.Ti2.f14964a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C9799Vf1.m7719k(AF):java.lang.Object");
    }

    @Override // p000.InterfaceC10839ep0
    public final void start() {
        this.f16404k = false;
        C9550Qq0 c9550Qq0 = this.f16398e;
        C10813eg1 c10813eg1 = new C10813eg1(this);
        synchronized (c9550Qq0.f12711c) {
            c9550Qq0.f12712d = c10813eg1;
        }
        AbstractC13263th0.m34687G((InterfaceC1218SG) this.f16399f.getValue(), null, null, new C10976fg1(this, null), 3);
    }

    /* renamed from: Vf1$a */
    public static final class C1434a {

        /* renamed from: a */
        public final boolean f16407a;

        /* renamed from: b */
        public final long f16408b;

        public C1434a(boolean z, long j) {
            this.f16407a = z;
            this.f16408b = j;
        }

        public /* synthetic */ C1434a(boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? 0L : j);
        }
    }

    /* renamed from: Vf1$b */
    public static final class C1435b {

        /* renamed from: a */
        public final AbstractC9637Sf1 f16409a;

        /* renamed from: b */
        public Uq2 f16410b;

        /* renamed from: c */
        public final int f16411c;

        /* renamed from: d */
        public int f16412d;

        public C1435b(AbstractC9637Sf1 abstractC9637Sf1, Uq2 uq2, int i, int i2) {
            AbstractC10379bz0.m10865q(abstractC9637Sf1, "operation");
            this.f16409a = abstractC9637Sf1;
            this.f16410b = uq2;
            this.f16411c = i;
            this.f16412d = i2;
        }

        public final String toString() {
            return "bucket:" + this.f16411c + ", retries:" + this.f16412d + ", operation:" + this.f16409a + '\n';
        }

        public /* synthetic */ C1435b(AbstractC9637Sf1 abstractC9637Sf1, Uq2 uq2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(abstractC9637Sf1, (i3 & 2) != 0 ? null : uq2, i, (i3 & 8) != 0 ? 0 : i2);
        }
    }
}
