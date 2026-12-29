package com.ironsource;

import com.ironsource.C5126m4;
import com.ironsource.InterfaceC4954d9;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.sdk.controller.FeaturesManager;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.safedk.android.utils.C5668j;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8207tz;
import p000.C13157t00;

/* renamed from: com.ironsource.vf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5390vf implements InterfaceC4954d9, InterfaceC4954d9.a {

    /* renamed from: a */
    private Map<String, C5412x> f38106a = new LinkedHashMap();

    /* renamed from: b */
    private final C3461Jc f38107b = new C3461Jc();

    /* renamed from: c */
    private final ReadWriteLock f38108c = new ReentrantReadWriteLock();

    /* renamed from: com.ironsource.vf$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f38109a;

        static {
            int[] iArr = new int[EnumC5371uf.values().length];
            try {
                iArr[EnumC5371uf.f38010e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5371uf.f38009d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5371uf.f38008c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38109a = iArr;
        }
    }

    /* renamed from: b */
    private final void m24535b() {
        C5352tf sessionHistoryConfig = FeaturesManager.getInstance().getSessionHistoryConfig();
        C3461Jc c3461Jc = this.f38107b;
        AbstractC10379bz0.m10862n(sessionHistoryConfig);
        c3461Jc.m18714a(mo21440a(sessionHistoryConfig));
        this.f38107b.m18713a(mo21439a());
    }

    @Override // com.ironsource.InterfaceC4954d9.a
    /* renamed from: a */
    public void mo21442a(AbstractC5409wf abstractC5409wf) {
        AbstractC10379bz0.m10865q(abstractC5409wf, "historyRecord");
        this.f38108c.writeLock().lock();
        try {
            C3538O m24617a = abstractC5409wf.m24617a();
            String valueOf = String.valueOf(m24617a != null ? m24617a.m19212b() : null);
            Map<String, C5412x> map = this.f38106a;
            C5412x c5412x = map.get(valueOf);
            if (c5412x == null) {
                c5412x = new C5412x();
                map.put(valueOf, c5412x);
            }
            c5412x.mo18243a(abstractC5409wf.m24618a(new C3338Cf()));
            this.f38108c.writeLock().unlock();
            m24535b();
        } catch (Throwable th) {
            this.f38108c.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.ironsource.InterfaceC4954d9
    /* renamed from: a */
    public JSONObject mo21441a(EnumC3392Ff enumC3392Ff) {
        AbstractC10379bz0.m10865q(enumC3392Ff, C5126m4.a.f35779t);
        this.f38108c.readLock().lock();
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            for (Map.Entry<String, C5412x> entry : this.f38106a.entrySet()) {
                String key = entry.getKey();
                JSONObject mo19251a = entry.getValue().mo19251a(enumC3392Ff);
                if (mo19251a.length() > 0) {
                    jsonObjectInit.put(key, mo19251a);
                }
            }
            return jsonObjectInit;
        } finally {
            this.f38108c.readLock().unlock();
        }
    }

    @Override // com.ironsource.InterfaceC4954d9
    /* renamed from: a */
    public int mo21438a(IronSource.EnumC5137a enumC5137a) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        this.f38108c.readLock().lock();
        try {
            C5412x c5412x = this.f38106a.get(enumC5137a.toString());
            return c5412x != null ? c5412x.m24621a() : 0;
        } finally {
            this.f38108c.readLock().unlock();
        }
    }

    @Override // com.ironsource.InterfaceC4954d9
    /* renamed from: a */
    public List<String> mo21439a() {
        this.f38108c.readLock().lock();
        try {
            Map<String, C5412x> map = this.f38106a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C5412x> entry : map.entrySet()) {
                if (entry.getValue().m24623b()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            List<String> m34825u1 = AbstractC8207tz.m34825u1(linkedHashMap.keySet());
            this.f38108c.readLock().unlock();
            return m34825u1;
        } catch (Throwable th) {
            this.f38108c.readLock().unlock();
            throw th;
        }
    }

    @Override // com.ironsource.InterfaceC4954d9
    /* renamed from: a */
    public Map<String, JSONObject> mo21440a(C5352tf c5352tf) {
        Map<String, JSONObject> m29439l0;
        AbstractC10379bz0.m10865q(c5352tf, C5668j.f41191c);
        this.f38108c.readLock().lock();
        try {
            int i = a.f38109a[c5352tf.m24291a().ordinal()];
            if (i == 1) {
                m29439l0 = AbstractC10949fW0.m29439l0(new Pair(C4933c7.f34642N1, mo21441a(EnumC3392Ff.f28445a)), new Pair(C4933c7.f34645O1, mo21441a(EnumC3392Ff.f28446b)));
            } else if (i == 2) {
                m29439l0 = AbstractC10949fW0.m29439l0(new Pair(C4933c7.f34645O1, mo21441a(EnumC3392Ff.f28446b)));
            } else if (i == 3) {
                m29439l0 = C13157t00.f57499a;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            this.f38108c.readLock().unlock();
            return m29439l0;
        } catch (Throwable th) {
            this.f38108c.readLock().unlock();
            throw th;
        }
    }
}
