package com.ironsource;

import android.text.TextUtils;
import com.ironsource.AbstractC5452z3;
import com.ironsource.C3646U0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.eh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C4981eh<Smash extends AbstractC5452z3<?>> {

    /* renamed from: d */
    AbstractC5452z3<?> f34990d;

    /* renamed from: e */
    private final List<String> f34991e;

    /* renamed from: f */
    private final int f34992f;

    /* renamed from: h */
    InterfaceC5003fh f34994h;

    /* renamed from: a */
    ConcurrentHashMap<String, CopyOnWriteArrayList<Smash>> f34987a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private String f34988b = "";

    /* renamed from: c */
    private String f34989c = "";

    /* renamed from: g */
    private final Timer f34993g = new Timer();

    /* renamed from: i */
    private final int f34995i = 5;

    /* renamed from: com.ironsource.eh$a */
    public class a extends TimerTask {

        /* renamed from: a */
        final /* synthetic */ String f34996a;

        public a(String str) {
            this.f34996a = str;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("removing waterfall with id " + this.f34996a + " from memory");
                C4981eh.this.f34987a.remove(this.f34996a);
                ironLog.verbose("waterfall size is currently " + C4981eh.this.f34987a.size());
            } finally {
                cancel();
            }
        }
    }

    public C4981eh(List<String> list, int i, InterfaceC5003fh interfaceC5003fh) {
        this.f34991e = list;
        this.f34992f = i;
        this.f34994h = interfaceC5003fh;
    }

    /* renamed from: e */
    private synchronized boolean m21657e() {
        boolean z;
        AbstractC5452z3<?> abstractC5452z3 = this.f34990d;
        if (abstractC5452z3 != null && abstractC5452z3.m24896C()) {
            z = this.f34990d.m24908h().equals(this.f34989c);
        }
        return z;
    }

    /* renamed from: a */
    public synchronized void m21659a(AbstractC5452z3<?> abstractC5452z3) {
        IronLog.INTERNAL.verbose();
        AbstractC5452z3<?> abstractC5452z32 = this.f34990d;
        if (abstractC5452z32 != null && !abstractC5452z32.equals(abstractC5452z3)) {
            this.f34990d.m24898M();
        }
    }

    /* renamed from: b */
    public synchronized void m21663b(AbstractC5452z3<?> abstractC5452z3) {
        IronLog.INTERNAL.verbose();
        this.f34990d = abstractC5452z3;
    }

    /* renamed from: c */
    public String m21664c() {
        return this.f34988b;
    }

    /* renamed from: d */
    public AbstractC5452z3<?> m21665d() {
        return this.f34990d;
    }

    /* renamed from: b */
    public List<Smash> m21662b() {
        CopyOnWriteArrayList<Smash> copyOnWriteArrayList = this.f34987a.get(this.f34988b);
        return copyOnWriteArrayList == null ? new CopyOnWriteArrayList() : copyOnWriteArrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x003a, code lost:
    
        if (r0.f34991e.contains(r3) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
    
        if (r0.f34990d.m24914n().equals(r3) == false) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004b A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {all -> 0x0012, blocks: (B:3:0x0001, B:8:0x004b, B:13:0x0008, B:15:0x000d, B:18:0x0014, B:20:0x0018, B:23:0x001f, B:25:0x0023, B:28:0x0030, B:30:0x0034, B:32:0x003c), top: B:2:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean m21660a(com.ironsource.C3646U0.a r1, java.lang.String r2, java.lang.String r3, com.ironsource.mediationsdk.LoadWhileShowSupportState r4, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface r5, com.ironsource.mediationsdk.IronSource.EnumC5137a r6) {
        /*
            r0 = this;
            monitor-enter(r0)
            boolean r5 = r0.m21661a(r5, r6, r2)     // Catch: java.lang.Throwable -> L12
            if (r5 == 0) goto L8
            goto L48
        L8:
            com.ironsource.U0$a r5 = com.ironsource.C3646U0.a.AUTOMATIC_LOAD_WHILE_SHOW     // Catch: java.lang.Throwable -> L12
            r6 = 1
            if (r1 == r5) goto L14
            com.ironsource.U0$a r5 = com.ironsource.C3646U0.a.MANUAL_WITH_LOAD_ON_SHOW     // Catch: java.lang.Throwable -> L12
            if (r1 == r5) goto L14
            goto L49
        L12:
            r1 = move-exception
            goto L63
        L14:
            com.ironsource.z3<?> r1 = r0.f34990d     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L49
            boolean r1 = r1.m24896C()     // Catch: java.lang.Throwable -> L12
            if (r1 != 0) goto L1f
            goto L49
        L1f:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.LOAD_WHILE_SHOW_BY_NETWORK     // Catch: java.lang.Throwable -> L12
            if (r4 != r1) goto L30
            com.ironsource.z3<?> r1 = r0.f34990d     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.mo21203c()     // Catch: java.lang.Throwable -> L12
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L30
            goto L48
        L30:
            com.ironsource.mediationsdk.LoadWhileShowSupportState r1 = com.ironsource.mediationsdk.LoadWhileShowSupportState.NONE     // Catch: java.lang.Throwable -> L12
            if (r4 == r1) goto L3c
            java.util.List<java.lang.String> r1 = r0.f34991e     // Catch: java.lang.Throwable -> L12
            boolean r1 = r1.contains(r3)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L49
        L3c:
            com.ironsource.z3<?> r1 = r0.f34990d     // Catch: java.lang.Throwable -> L12
            java.lang.String r1 = r1.m24914n()     // Catch: java.lang.Throwable -> L12
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L49
        L48:
            r6 = 0
        L49:
            if (r6 != 0) goto L61
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch: java.lang.Throwable -> L12
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r3.<init>()     // Catch: java.lang.Throwable -> L12
            r3.append(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = " will not be added to the auction request"
            r3.append(r2)     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Throwable -> L12
            r1.verbose(r2)     // Catch: java.lang.Throwable -> L12
        L61:
            monitor-exit(r0)
            return r6
        L63:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L12
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C4981eh.m21660a(com.ironsource.U0$a, java.lang.String, java.lang.String, com.ironsource.mediationsdk.LoadWhileShowSupportState, com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface, com.ironsource.mediationsdk.IronSource$a):boolean");
    }

    /* renamed from: a */
    public boolean m21661a(AdapterBaseInterface adapterBaseInterface, IronSource.EnumC5137a enumC5137a, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        if (ContextProvider.getInstance().getCurrentActiveActivity() != null || !(adapterBaseInterface instanceof AdapterSettingsInterface) || !((AdapterSettingsInterface) adapterBaseInterface).isUsingActivityBeforeImpression(C3751Zf.m20366a(enumC5137a))) {
            return false;
        }
        ironLog.verbose(str + " - is using activity before impression and activity is null");
        return true;
    }

    /* renamed from: a */
    public void m21658a(C3646U0.a aVar, CopyOnWriteArrayList<Smash> copyOnWriteArrayList, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("updating new waterfall with id " + str);
        m21656a();
        if (aVar != C3646U0.a.AUTOMATIC_LOAD_WHILE_SHOW && aVar != C3646U0.a.MANUAL_WITH_LOAD_ON_SHOW) {
            this.f34987a.clear();
            this.f34987a.put(str, copyOnWriteArrayList);
        } else {
            this.f34987a.put(str, copyOnWriteArrayList);
            if (!TextUtils.isEmpty(this.f34989c)) {
                if (m21657e()) {
                    StringBuilder sb = new StringBuilder("ad from previous waterfall ");
                    sb.append(this.f34989c);
                    sb.append(" is still showing - the current waterfall ");
                    AbstractC8432xM.m35735u(sb, this.f34988b, " will be deleted instead", ironLog);
                    String str2 = this.f34988b;
                    this.f34988b = this.f34989c;
                    this.f34989c = str2;
                }
                this.f34993g.schedule(new a(this.f34989c), this.f34992f);
            }
        }
        this.f34989c = this.f34988b;
        this.f34988b = str;
        if (this.f34987a.size() > 5) {
            this.f34994h.mo21754a(this.f34987a.size());
        }
    }

    /* renamed from: a */
    private void m21656a() {
        for (Smash smash : m21662b()) {
            if (!smash.equals(this.f34990d)) {
                smash.m24898M();
            }
        }
    }
}
