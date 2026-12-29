package p000;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: sJ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13046sJ1 {

    /* renamed from: a */
    public final Context f56881a;

    /* renamed from: b */
    public final Class f56882b;

    /* renamed from: c */
    public final String f56883c;

    /* renamed from: d */
    public final ArrayList f56884d;

    /* renamed from: e */
    public final ArrayList f56885e;

    /* renamed from: f */
    public final ArrayList f56886f;

    /* renamed from: g */
    public Executor f56887g;

    /* renamed from: h */
    public Executor f56888h;

    /* renamed from: i */
    public BI0 f56889i;

    /* renamed from: j */
    public boolean f56890j;

    /* renamed from: k */
    public final int f56891k;

    /* renamed from: l */
    public Intent f56892l;

    /* renamed from: m */
    public boolean f56893m;

    /* renamed from: n */
    public boolean f56894n;

    /* renamed from: o */
    public final long f56895o;

    /* renamed from: p */
    public final K71 f56896p;

    /* renamed from: q */
    public final LinkedHashSet f56897q;

    /* renamed from: r */
    public HashSet f56898r;

    public C13046sJ1(Context context, Class cls, String str) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f56881a = context;
        this.f56882b = cls;
        this.f56883c = str;
        this.f56884d = new ArrayList();
        this.f56885e = new ArrayList();
        this.f56886f = new ArrayList();
        this.f56891k = 1;
        this.f56893m = true;
        this.f56895o = -1L;
        this.f56896p = new K71(28);
        this.f56897q = new LinkedHashSet();
    }

    /* renamed from: a */
    public final void m34216a(AbstractC12506p01... abstractC12506p01Arr) {
        if (this.f56898r == null) {
            this.f56898r = new HashSet();
        }
        for (AbstractC12506p01 abstractC12506p01 : abstractC12506p01Arr) {
            HashSet hashSet = this.f56898r;
            AbstractC10379bz0.m10862n(hashSet);
            hashSet.add(Integer.valueOf(abstractC12506p01.f54524a));
            HashSet hashSet2 = this.f56898r;
            AbstractC10379bz0.m10862n(hashSet2);
            hashSet2.add(Integer.valueOf(abstractC12506p01.f54525b));
        }
        this.f56896p.m3988o((AbstractC12506p01[]) Arrays.copyOf(abstractC12506p01Arr, abstractC12506p01Arr.length));
    }

    /* renamed from: b */
    public final AbstractC13372uJ1 m34217b() {
        String str;
        Executor executor = this.f56887g;
        if (executor == null && this.f56888h == null) {
            ExecutorC0308Eh executorC0308Eh = C0373Fh.f4460r;
            this.f56888h = executorC0308Eh;
            this.f56887g = executorC0308Eh;
        } else if (executor != null && this.f56888h == null) {
            this.f56888h = executor;
        } else if (executor == null) {
            this.f56887g = this.f56888h;
        }
        HashSet hashSet = this.f56898r;
        LinkedHashSet linkedHashSet = this.f56897q;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(intValue))) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4805l(intValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
                }
            }
        }
        InterfaceC13657w32 interfaceC13657w32 = this.f56889i;
        if (interfaceC13657w32 == null) {
            interfaceC13657w32 = new Z81(24);
        }
        InterfaceC13657w32 interfaceC13657w322 = interfaceC13657w32;
        if (this.f56895o > 0) {
            if (this.f56883c != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        boolean z = this.f56890j;
        int i = this.f56891k;
        if (i == 0) {
            throw null;
        }
        Context context = this.f56881a;
        AbstractC10379bz0.m10865q(context, "context");
        if (i == 1) {
            Object systemService = context.getSystemService("activity");
            AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            i = !((ActivityManager) systemService).isLowRamDevice() ? 3 : 2;
        }
        int i2 = i;
        Executor executor2 = this.f56887g;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = this.f56888h;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C0614JK c0614jk = new C0614JK(context, this.f56883c, interfaceC13657w322, this.f56896p, this.f56884d, z, i2, executor2, executor3, this.f56892l, this.f56893m, this.f56894n, linkedHashSet, this.f56885e, this.f56886f);
        Class cls = this.f56882b;
        Package r5 = cls.getPackage();
        AbstractC10379bz0.m10862n(r5);
        String name = r5.getName();
        String canonicalName = cls.getCanonicalName();
        AbstractC10379bz0.m10862n(canonicalName);
        AbstractC10379bz0.m10864p(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            AbstractC10379bz0.m10864p(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String concat = E12.m1731r0(canonicalName, FilenameUtils.EXTENSION_SEPARATOR, '_').concat("_Impl");
        try {
            if (name.length() == 0) {
                str = concat;
            } else {
                str = name + FilenameUtils.EXTENSION_SEPARATOR + concat;
            }
            Class<?> cls2 = Class.forName(str, true, cls.getClassLoader());
            AbstractC10379bz0.m10863o(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            AbstractC13372uJ1 abstractC13372uJ1 = (AbstractC13372uJ1) cls2.newInstance();
            abstractC13372uJ1.init(c0614jk);
            return abstractC13372uJ1;
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + concat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException(AbstractC9327Mm1.m4811r("Cannot access the constructor ", ".canonicalName", cls));
        } catch (InstantiationException unused3) {
            throw new RuntimeException(AbstractC9327Mm1.m4811r("Failed to create an instance of ", ".canonicalName", cls));
        }
    }
}
