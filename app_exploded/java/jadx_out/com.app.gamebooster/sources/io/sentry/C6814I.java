package io.sentry;

import io.sentry.logger.InterfaceC7237a;
import io.sentry.protocol.C7279I;
import io.sentry.protocol.C7292k;
import io.sentry.protocol.C7295n;
import io.sentry.protocol.C7305u;
import io.sentry.protocol.C7307w;
import io.sentry.util.AbstractC7395k;
import java.util.HashMap;
import p000.AbstractC9327Mm1;

/* renamed from: io.sentry.I */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6814I implements InterfaceC6877Y, InterfaceC7237a {

    /* renamed from: a */
    public final C6828L1 f47447a;

    public /* synthetic */ C6814I(C6828L1 c6828l1) {
        this.f47447a = c6828l1;
    }

    /* renamed from: a */
    public HashMap m30500a(C7157d c7157d, String str, Object... objArr) {
        HashMap hashMap = new HashMap();
        C6828L1 c6828l1 = this.f47447a;
        for (C6863U1 c6863u1 : c6828l1.f47479f.getAttributes().values()) {
            String str2 = c6863u1.f47556a;
            Object obj = c6863u1.f47557b;
            hashMap.put(str2, new C7295n(EnumC6867V1.inferFrom(obj), obj));
        }
        String str3 = c7157d.f48659a;
        if (!"manual".equalsIgnoreCase(str3)) {
            hashMap.put("sentry.origin", new C7295n(EnumC6867V1.STRING, str3));
        }
        int i = 0;
        for (Object obj2 : objArr) {
            hashMap.put(AbstractC9327Mm1.m4805l(i, "sentry.message.parameter."), new C7295n(EnumC6867V1.inferFrom(obj2), obj2));
            i++;
        }
        if (i > 0 && hashMap.get("sentry.message.template") == null) {
            hashMap.put("sentry.message.template", new C7295n(EnumC6867V1.STRING, str));
        }
        C7305u sdkVersion = c6828l1.mo30560j().getSdkVersion();
        if (sdkVersion != null) {
            EnumC6867V1 enumC6867V1 = EnumC6867V1.STRING;
            hashMap.put("sentry.sdk.name", new C7295n(enumC6867V1, sdkVersion.f49147a));
            hashMap.put("sentry.sdk.version", new C7295n(enumC6867V1.apiName(), sdkVersion.f49148b));
        }
        String environment = c6828l1.mo30560j().getEnvironment();
        if (environment != null) {
            hashMap.put("sentry.environment", new C7295n(EnumC6867V1.STRING, environment));
        }
        C7307w mo30489p = c6828l1.f47479f.mo30489p();
        C7307w c7307w = C7307w.f49159b;
        if (c7307w.equals(mo30489p)) {
            C7307w mo30436p = c6828l1.mo30560j().getReplayController().mo30436p();
            if (!c7307w.equals(mo30436p)) {
                hashMap.put("sentry.replay_id", new C7295n(EnumC6867V1.STRING, mo30436p.m31222a()));
                hashMap.put("sentry._internal.replay_is_buffering", new C7295n(EnumC6867V1.BOOLEAN, Boolean.TRUE));
            }
        } else {
            hashMap.put("sentry.replay_id", new C7295n(EnumC6867V1.STRING, mo30489p.m31222a()));
        }
        String release = c6828l1.mo30560j().getRelease();
        if (release != null) {
            hashMap.put("sentry.release", new C7295n(EnumC6867V1.STRING, release));
        }
        if (!AbstractC7395k.f49425a) {
            C6864U2 mo30560j = c6828l1.mo30560j();
            String serverName = mo30560j.getServerName();
            if (serverName != null) {
                hashMap.put("server.address", new C7295n(EnumC6867V1.STRING, serverName));
            } else if (mo30560j.isAttachServerName()) {
                C6838O m30586a = C6838O.m30586a();
                if (m30586a.f47504c < System.currentTimeMillis() && m30586a.f47505d.compareAndSet(false, true)) {
                    m30586a.m30587b();
                }
                String str4 = m30586a.f47503b;
                if (str4 != null) {
                    hashMap.put("server.address", new C7295n(EnumC6867V1.STRING, str4));
                }
            }
        }
        C7279I mo30456C = c6828l1.f47479f.mo30456C();
        if (mo30456C == null) {
            String distinctId = c6828l1.mo30560j().getDistinctId();
            if (distinctId != null) {
                hashMap.put("user.id", new C7295n(EnumC6867V1.STRING, distinctId));
                return hashMap;
            }
        } else {
            String str5 = mo30456C.f48969b;
            if (str5 != null) {
                hashMap.put("user.id", new C7295n(EnumC6867V1.STRING, str5));
            }
            String str6 = mo30456C.f48970c;
            if (str6 != null) {
                hashMap.put("user.name", new C7295n(EnumC6867V1.STRING, str6));
            }
            String str7 = mo30456C.f48968a;
            if (str7 != null) {
                hashMap.put("user.email", new C7295n(EnumC6867V1.STRING, str7));
            }
        }
        return hashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x0020, B:10:0x0028, B:15:0x003a, B:18:0x005d, B:20:0x0067, B:22:0x0073, B:24:0x0080, B:25:0x008b, B:27:0x0085, B:28:0x0078, B:33:0x004d, B:30:0x0047), top: B:2:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073 A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x0020, B:10:0x0028, B:15:0x003a, B:18:0x005d, B:20:0x0067, B:22:0x0073, B:24:0x0080, B:25:0x008b, B:27:0x0085, B:28:0x0078, B:33:0x004d, B:30:0x0047), top: B:2:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080 A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x0020, B:10:0x0028, B:15:0x003a, B:18:0x005d, B:20:0x0067, B:22:0x0073, B:24:0x0080, B:25:0x008b, B:27:0x0085, B:28:0x0078, B:33:0x004d, B:30:0x0047), top: B:2:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085 A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x0020, B:10:0x0028, B:15:0x003a, B:18:0x005d, B:20:0x0067, B:22:0x0073, B:24:0x0080, B:25:0x008b, B:27:0x0085, B:28:0x0078, B:33:0x004d, B:30:0x0047), top: B:2:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078 A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:3:0x0008, B:5:0x000f, B:8:0x0020, B:10:0x0028, B:15:0x003a, B:18:0x005d, B:20:0x0067, B:22:0x0073, B:24:0x0080, B:25:0x008b, B:27:0x0085, B:28:0x0078, B:33:0x004d, B:30:0x0047), top: B:2:0x0008, inners: #0 }] */
    @Override // io.sentry.logger.InterfaceC7237a
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo30501e(io.sentry.EnumC7421x2 r12, io.sentry.C7157d r13, java.lang.String r14, java.lang.Object... r15) {
        /*
            r11 = this;
            io.sentry.L1 r0 = r11.f47447a
            io.sentry.U2 r1 = r0.mo30560j()
            io.sentry.n r2 = r0.f47479f
            boolean r3 = r0.isEnabled()     // Catch: java.lang.Throwable -> L1d
            r4 = 0
            if (r3 != 0) goto L20
            io.sentry.ILogger r12 = r1.getLogger()     // Catch: java.lang.Throwable -> L1d
            io.sentry.t2 r13 = io.sentry.EnumC7361t2.WARNING     // Catch: java.lang.Throwable -> L1d
            java.lang.String r14 = "Instance is disabled and this 'logger' call is a no-op."
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L1d
            r12.mo30505i(r13, r14, r15)     // Catch: java.lang.Throwable -> L1d
            return
        L1d:
            r12 = move-exception
            goto Lb9
        L20:
            io.sentry.M2 r3 = r1.getLogs()     // Catch: java.lang.Throwable -> L1d
            boolean r3 = r3.f47489a     // Catch: java.lang.Throwable -> L1d
            if (r3 != 0) goto L36
            io.sentry.ILogger r12 = r1.getLogger()     // Catch: java.lang.Throwable -> L1d
            io.sentry.t2 r13 = io.sentry.EnumC7361t2.WARNING     // Catch: java.lang.Throwable -> L1d
            java.lang.String r14 = "Sentry Log is disabled and this 'logger' call is a no-op."
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L1d
            r12.mo30505i(r13, r14, r15)     // Catch: java.lang.Throwable -> L1d
            return
        L36:
            if (r14 != 0) goto L3a
            goto Lc4
        L3a:
            io.sentry.c2 r3 = r1.getDateProvider()     // Catch: java.lang.Throwable -> L1d
            io.sentry.b2 r3 = r3.now()     // Catch: java.lang.Throwable -> L1d
            int r4 = r15.length     // Catch: java.lang.Throwable -> L1d
            if (r4 != 0) goto L47
        L45:
            r0 = r14
            goto L5d
        L47:
            java.lang.String r0 = java.lang.String.format(r14, r15)     // Catch: java.lang.Throwable -> L4c
            goto L5d
        L4c:
            r4 = move-exception
            io.sentry.U2 r0 = r0.mo30560j()     // Catch: java.lang.Throwable -> L1d
            io.sentry.ILogger r0 = r0.getLogger()     // Catch: java.lang.Throwable -> L1d
            io.sentry.t2 r5 = io.sentry.EnumC7361t2.ERROR     // Catch: java.lang.Throwable -> L1d
            java.lang.String r6 = "Error while running log through String.format"
            r0.mo30504f(r5, r6, r4)     // Catch: java.lang.Throwable -> L1d
            goto L45
        L5d:
            yQ r4 = r2.mo30465L()     // Catch: java.lang.Throwable -> L1d
            io.sentry.p0 r5 = r2.mo30478c()     // Catch: java.lang.Throwable -> L1d
            if (r5 != 0) goto L71
            io.sentry.android.core.g r6 = new io.sentry.android.core.g     // Catch: java.lang.Throwable -> L1d
            r7 = 10
            r6.<init>(r7, r2, r1)     // Catch: java.lang.Throwable -> L1d
            r2.mo30473T(r6)     // Catch: java.lang.Throwable -> L1d
        L71:
            if (r5 != 0) goto L78
            java.lang.Object r6 = r4.f61103b     // Catch: java.lang.Throwable -> L1d
            io.sentry.protocol.w r6 = (io.sentry.protocol.C7307w) r6     // Catch: java.lang.Throwable -> L1d
            goto L7e
        L78:
            io.sentry.h3 r6 = r5.mo31090t()     // Catch: java.lang.Throwable -> L1d
            io.sentry.protocol.w r6 = r6.f48759a     // Catch: java.lang.Throwable -> L1d
        L7e:
            if (r5 != 0) goto L85
            java.lang.Object r4 = r4.f61104c     // Catch: java.lang.Throwable -> L1d
            io.sentry.j3 r4 = (io.sentry.C7226j3) r4     // Catch: java.lang.Throwable -> L1d
            goto L8b
        L85:
            io.sentry.h3 r4 = r5.mo31090t()     // Catch: java.lang.Throwable -> L1d
            io.sentry.j3 r4 = r4.f48760b     // Catch: java.lang.Throwable -> L1d
        L8b:
            io.sentry.v2 r5 = new io.sentry.v2     // Catch: java.lang.Throwable -> L1d
            long r7 = r3.mo30442d()     // Catch: java.lang.Throwable -> L1d
            double r7 = (double) r7     // Catch: java.lang.Throwable -> L1d
            r9 = 4741671816366391296(0x41cdcd6500000000, double:1.0E9)
            double r7 = r7 / r9
            java.lang.Double r3 = java.lang.Double.valueOf(r7)     // Catch: java.lang.Throwable -> L1d
            r5.<init>(r6, r3, r0, r12)     // Catch: java.lang.Throwable -> L1d
            r5.f49444b = r4     // Catch: java.lang.Throwable -> L1d
            java.util.HashMap r13 = r11.m30500a(r13, r14, r15)     // Catch: java.lang.Throwable -> L1d
            r5.f49449g = r13     // Catch: java.lang.Throwable -> L1d
            int r12 = r12.getSeverityNumber()     // Catch: java.lang.Throwable -> L1d
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> L1d
            r5.f49448f = r12     // Catch: java.lang.Throwable -> L1d
            io.sentry.k0 r12 = r2.mo30467N()     // Catch: java.lang.Throwable -> L1d
            r12.mo31107e(r5, r2)     // Catch: java.lang.Throwable -> L1d
            goto Lc4
        Lb9:
            io.sentry.ILogger r13 = r1.getLogger()
            io.sentry.t2 r14 = io.sentry.EnumC7361t2.ERROR
            java.lang.String r15 = "Error while capturing log event"
            r13.mo30504f(r14, r15, r12)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.C6814I.mo30501e(io.sentry.x2, io.sentry.d, java.lang.String, java.lang.Object[]):void");
    }

    @Override // io.sentry.InterfaceC6877Y
    /* renamed from: j */
    public C7307w mo30502j(C7292k c7292k, C6826L c6826l) {
        C6828L1 c6828l1 = this.f47447a;
        InterfaceC7168f0 interfaceC7168f0 = c6828l1.f47479f;
        C7307w c7307w = C7307w.f49159b;
        if (!c6828l1.isEnabled()) {
            c6828l1.mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "Instance is disabled and this 'captureFeedback' call is a no-op.", new Object[0]);
            return c7307w;
        }
        if (c7292k.f49065a.isEmpty()) {
            c6828l1.mo30560j().getLogger().mo30505i(EnumC7361t2.WARNING, "captureFeedback called with empty message.", new Object[0]);
            return c7307w;
        }
        try {
            return interfaceC7168f0.mo30467N().mo31112j(c7292k, c6826l, interfaceC7168f0);
        } catch (Throwable th) {
            c6828l1.mo30560j().getLogger().mo30504f(EnumC7361t2.ERROR, "Error while capturing feedback: " + c7292k.f49065a, th);
            return c7307w;
        }
    }
}
