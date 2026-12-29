package com.ironsource;

import com.ironsource.AbstractC5452z3;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.qh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC5262qh<Smash extends AbstractC5452z3<?>> {

    /* renamed from: g */
    public static final a f37117g = new a(null);

    /* renamed from: a */
    private final int f37118a;

    /* renamed from: b */
    private final boolean f37119b;

    /* renamed from: c */
    private final List<Smash> f37120c;

    /* renamed from: d */
    private final List<Smash> f37121d;

    /* renamed from: e */
    private final List<Smash> f37122e;

    /* renamed from: f */
    private final List<Smash> f37123f;

    /* renamed from: com.ironsource.qh$a */
    public static final class a {

        /* renamed from: com.ironsource.qh$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C8639a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f37124a;

            static {
                int[] iArr = new int[EnumC5041hh.values().length];
                try {
                    iArr[EnumC5041hh.f35193a.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC5041hh.f35194b.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f37124a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final <Smash extends AbstractC5452z3<?>> AbstractC5262qh<Smash> m23496a(EnumC5041hh enumC5041hh, int i, boolean z, List<? extends Smash> list) {
            AbstractC10379bz0.m10865q(enumC5041hh, "loadingStrategy");
            AbstractC10379bz0.m10865q(list, C5142d.f36190h);
            int i2 = C8639a.f37124a[enumC5041hh.ordinal()];
            if (i2 == 1) {
                return new C3704X4(i, z, list);
            }
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            return new C3380F3(i, z, list, false, 8, null);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC5262qh(int i, boolean z, List<? extends Smash> list) {
        AbstractC10379bz0.m10865q(list, C5142d.f36190h);
        this.f37118a = i;
        this.f37119b = z;
        this.f37120c = list;
        this.f37121d = new ArrayList();
        this.f37122e = new ArrayList();
        this.f37123f = new ArrayList();
    }

    /* renamed from: b */
    private final boolean m23491b(Smash smash) {
        return m23490b() < m23489a(smash);
    }

    /* renamed from: a */
    public final List<Smash> m23492a() {
        return this.f37123f;
    }

    /* renamed from: c */
    public final List<Smash> m23493c() {
        return this.f37121d;
    }

    /* renamed from: c */
    public abstract void mo18290c(Smash smash);

    /* renamed from: d */
    public final int m23494d() {
        return this.f37123f.size() + this.f37122e.size() + this.f37121d.size();
    }

    /* renamed from: e */
    public boolean mo18291e() {
        return m23494d() >= this.f37118a;
    }

    /* renamed from: a */
    private final int m23489a(Smash smash) {
        return smash.m24909i().m18517l();
    }

    /* renamed from: d */
    public final void m23495d(Smash smash) {
        AbstractC10379bz0.m10865q(smash, "smash");
        if (smash.m24921x()) {
            IronLog.INTERNAL.verbose(smash.m24907g().name() + " - smash " + smash.m24911k() + " is failed to load");
            return;
        }
        if (smash.m24922y()) {
            IronLog.INTERNAL.verbose(smash.m24907g().name() + " - Smash " + smash.m24911k() + " is already loaded");
            this.f37122e.add(smash);
            return;
        }
        if (smash.m24923z()) {
            IronLog.INTERNAL.verbose(smash.m24907g().name() + " - Smash " + smash.m24911k() + " still loading");
            this.f37123f.add(smash);
            return;
        }
        if (smash.m24894A().get()) {
            IronLog.INTERNAL.verbose(smash.m24907g().name() + " - Smash " + smash.m24911k() + " marked as loading candidate");
            this.f37123f.add(smash);
            return;
        }
        if (!this.f37119b || !m23491b(smash)) {
            mo18290c(smash);
            return;
        }
        IronLog.INTERNAL.verbose(smash.m24907g().name() + " - Smash " + smash.m24911k() + " is not better than already loaded smashes");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private final int m23490b() {
        Integer num;
        List<Smash> list = this.f37120c;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AbstractC5452z3) obj).m24922y()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(m23489a((AbstractC5452z3) it.next()));
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(m23489a((AbstractC5452z3) it.next()));
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }
}
