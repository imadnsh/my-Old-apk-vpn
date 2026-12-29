package androidx.work.impl;

import android.content.Context;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000.AbstractC10379bz0;
import p000.AbstractC12506p01;
import p000.C0614JK;
import p000.C10021Zi1;
import p000.C11197gz2;
import p000.C11250hJ1;
import p000.C12336nz0;
import p000.C12832r01;
import p000.C13144sv2;
import p000.C6759iR;
import p000.C7550kg;
import p000.C9568Qz0;
import p000.CK0;
import p000.InterfaceC11185gv2;
import p000.InterfaceC11511iv2;
import p000.InterfaceC12663py1;
import p000.InterfaceC12818qv2;
import p000.InterfaceC13470uv2;
import p000.InterfaceC13494v32;
import p000.InterfaceC13820x32;
import p000.InterfaceC6694hR;
import p000.InterfaceC9767Uq1;
import p000.J42;
import p000.PH1;
import p000.RQ1;
import p000.ZT1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile InterfaceC6694hR _dependencyDao;
    private volatile InterfaceC9767Uq1 _preferenceDao;
    private volatile InterfaceC12663py1 _rawWorkInfoDao;
    private volatile J42 _systemIdInfoDao;
    private volatile InterfaceC11185gv2 _workNameDao;
    private volatile InterfaceC11511iv2 _workProgressDao;
    private volatile InterfaceC12818qv2 _workSpecDao;
    private volatile InterfaceC13470uv2 _workTagDao;

    public void clearAllTables() {
        super.assertNotMainThread();
        InterfaceC13494v32 mo29804U = super.getOpenHelper().mo29804U();
        try {
            super.beginTransaction();
            mo29804U.mo11082m("PRAGMA defer_foreign_keys = TRUE");
            mo29804U.mo11082m("DELETE FROM `Dependency`");
            mo29804U.mo11082m("DELETE FROM `WorkSpec`");
            mo29804U.mo11082m("DELETE FROM `WorkTag`");
            mo29804U.mo11082m("DELETE FROM `SystemIdInfo`");
            mo29804U.mo11082m("DELETE FROM `WorkName`");
            mo29804U.mo11082m("DELETE FROM `WorkProgress`");
            mo29804U.mo11082m("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            mo29804U.mo11076V("PRAGMA wal_checkpoint(FULL)").close();
            if (!mo29804U.mo11077b0()) {
                mo29804U.mo11082m("VACUUM");
            }
        }
    }

    @Override // p000.AbstractC13372uJ1
    public C12336nz0 createInvalidationTracker() {
        return new C12336nz0(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // p000.AbstractC13372uJ1
    public InterfaceC13820x32 createOpenHelper(C0614JK c0614jk) {
        CK0 ck0 = new CK0(c0614jk, new C7550kg(this), "7d73d21f1bd82c9e5268b6dcf9fde2cb", "3071c8717539de5d5353f4c8cd59a032");
        Context context = c0614jk.f7034a;
        AbstractC10379bz0.m10865q(context, "context");
        return c0614jk.f7036c.mo495f(new ZT1(context, c0614jk.f7035b, ck0, false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC6694hR dependencyDao() {
        InterfaceC6694hR interfaceC6694hR;
        if (this._dependencyDao != null) {
            return this._dependencyDao;
        }
        synchronized (this) {
            try {
                if (this._dependencyDao == null) {
                    this._dependencyDao = new C11197gz2(this);
                }
                interfaceC6694hR = this._dependencyDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC6694hR;
    }

    @Override // p000.AbstractC13372uJ1
    public List<AbstractC12506p01> getAutoMigrations(Map<Class<Object>, Object> map) {
        int i = 13;
        int i2 = 14;
        int i3 = 17;
        int i4 = 18;
        return Arrays.asList(new C12832r01(i, i2, 10), new C12832r01(11), new C12832r01(16, i3, 12), new C12832r01(i3, i4, i), new C12832r01(i4, 19, i2), new C12832r01(15));
    }

    @Override // p000.AbstractC13372uJ1
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // p000.AbstractC13372uJ1
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap hashMap = new HashMap();
        List list = Collections.EMPTY_LIST;
        hashMap.put(InterfaceC12818qv2.class, list);
        hashMap.put(InterfaceC6694hR.class, list);
        hashMap.put(InterfaceC13470uv2.class, list);
        hashMap.put(J42.class, list);
        hashMap.put(InterfaceC11185gv2.class, list);
        hashMap.put(InterfaceC11511iv2.class, list);
        hashMap.put(InterfaceC9767Uq1.class, list);
        hashMap.put(InterfaceC12663py1.class, list);
        return hashMap;
    }

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC9767Uq1 preferenceDao() {
        InterfaceC9767Uq1 interfaceC9767Uq1;
        if (this._preferenceDao != null) {
            return this._preferenceDao;
        }
        synchronized (this) {
            try {
                if (this._preferenceDao == null) {
                    C9568Qz0 c9568Qz0 = new C9568Qz0();
                    c9568Qz0.f12837a = this;
                    c9568Qz0.f12838b = new C6759iR(this, false, 1);
                    this._preferenceDao = c9568Qz0;
                }
                interfaceC9767Uq1 = this._preferenceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC9767Uq1;
    }

    public InterfaceC12663py1 rawWorkInfoDao() {
        InterfaceC12663py1 interfaceC12663py1;
        if (this._rawWorkInfoDao != null) {
            return this._rawWorkInfoDao;
        }
        synchronized (this) {
            try {
                if (this._rawWorkInfoDao == null) {
                    this._rawWorkInfoDao = new C10021Zi1(2);
                }
                interfaceC12663py1 = this._rawWorkInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC12663py1;
    }

    @Override // androidx.work.impl.WorkDatabase
    public J42 systemIdInfoDao() {
        J42 j42;
        if (this._systemIdInfoDao != null) {
            return this._systemIdInfoDao;
        }
        synchronized (this) {
            try {
                if (this._systemIdInfoDao == null) {
                    this._systemIdInfoDao = new RQ1(this, 3);
                }
                j42 = this._systemIdInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j42;
    }

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC11185gv2 workNameDao() {
        InterfaceC11185gv2 interfaceC11185gv2;
        if (this._workNameDao != null) {
            return this._workNameDao;
        }
        synchronized (this) {
            try {
                if (this._workNameDao == null) {
                    PH1 ph1 = new PH1();
                    ph1.f11464a = this;
                    ph1.f11465b = new C6759iR(this, false, 3);
                    this._workNameDao = ph1;
                }
                interfaceC11185gv2 = this._workNameDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC11185gv2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC11511iv2 workProgressDao() {
        InterfaceC11511iv2 interfaceC11511iv2;
        if (this._workProgressDao != null) {
            return this._workProgressDao;
        }
        synchronized (this) {
            try {
                if (this._workProgressDao == null) {
                    this._workProgressDao = new RQ1(this, 12);
                }
                interfaceC11511iv2 = this._workProgressDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC11511iv2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC12818qv2 workSpecDao() {
        InterfaceC12818qv2 interfaceC12818qv2;
        if (this._workSpecDao != null) {
            return this._workSpecDao;
        }
        synchronized (this) {
            try {
                if (this._workSpecDao == null) {
                    this._workSpecDao = new C13144sv2(this);
                }
                interfaceC12818qv2 = this._workSpecDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC12818qv2;
    }

    @Override // androidx.work.impl.WorkDatabase
    public InterfaceC13470uv2 workTagDao() {
        InterfaceC13470uv2 interfaceC13470uv2;
        if (this._workTagDao != null) {
            return this._workTagDao;
        }
        synchronized (this) {
            try {
                if (this._workTagDao == null) {
                    this._workTagDao = new C11250hJ1(this);
                }
                interfaceC13470uv2 = this._workTagDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC13470uv2;
    }
}
