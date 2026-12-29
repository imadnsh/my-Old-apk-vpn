package p000;

import android.database.Cursor;
import java.util.concurrent.Executor;

/* renamed from: W3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1464W3 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ int f16681a;

    /* renamed from: b */
    public final Object f16682b;

    public /* synthetic */ RunnableC1464W3(Object obj, int i) {
        this.f16681a = i;
        this.f16682b = obj;
    }

    /* renamed from: b */
    private final void m7822b() {
        Object obj;
        synchronized (((SP0) this.f16682b).f13859a) {
            obj = ((SP0) this.f16682b).f13864f;
            ((SP0) this.f16682b).f13864f = SP0.f13858k;
        }
        ((SP0) this.f16682b).mo6708i(obj);
    }

    /* renamed from: c */
    private final void m7823c() {
        C0025AN c0025an;
        int i;
        boolean m2018q;
        synchronized (((C8903Eq1) this.f16682b)) {
            C8903Eq1 c8903Eq1 = (C8903Eq1) this.f16682b;
            c0025an = c8903Eq1.f3757g;
            i = c8903Eq1.f3758h;
            c8903Eq1.f3757g = null;
            c8903Eq1.f3759i = false;
        }
        if (C0025AN.m160C(c0025an)) {
            try {
                C8903Eq1.m2014m((C8903Eq1) this.f16682b, c0025an, i);
                c0025an.close();
            } catch (Throwable th) {
                C0025AN.m164h(c0025an);
                throw th;
            }
        }
        C8903Eq1 c8903Eq12 = (C8903Eq1) this.f16682b;
        synchronized (c8903Eq12) {
            c8903Eq12.f3760j = false;
            m2018q = c8903Eq12.m2018q();
        }
        if (m2018q) {
            ((Executor) c8903Eq12.f3761k.f52486d).execute(new RunnableC1464W3(c8903Eq12, 24));
        }
    }

    /* renamed from: a */
    public C10126aS1 m7824a() {
        C12336nz0 c12336nz0 = (C12336nz0) this.f16682b;
        C10126aS1 c10126aS1 = new C10126aS1();
        Cursor query$default = AbstractC13372uJ1.query$default(c12336nz0.f53671a, new HU1("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
        while (query$default.moveToNext()) {
            try {
                c10126aS1.add(Integer.valueOf(query$default.getInt(0)));
            } finally {
            }
        }
        query$default.close();
        C10126aS1 m34104k = AbstractC13019s81.m34104k(c10126aS1);
        if (m34104k.f20063a.isEmpty()) {
            return m34104k;
        }
        if (((C12336nz0) this.f16682b).f53678h == null) {
            throw new IllegalStateException("Required value was null.");
        }
        A32 a32 = ((C12336nz0) this.f16682b).f53678h;
        if (a32 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        a32.mo76n();
        return m34104k;
    }

    /*  JADX ERROR: NullPointerException in pass: RegionMakerVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getId()" because "imPostDom" is null
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:169)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Failed to build post-dominance tree
    java.lang.ArrayIndexOutOfBoundsException: Index 301 out of bounds for length 301
    	at jadx.core.dex.visitors.blocks.DominatorTree.build(DominatorTree.java:68)
    	at jadx.core.dex.visitors.blocks.PostDominatorTree.compute(PostDominatorTree.java:32)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:92)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:49)
     */
    @Override // java.lang.Runnable
    public final void run() {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RunnableC1464W3.run():void");
    }
}
