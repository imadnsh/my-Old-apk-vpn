package p000;

import android.os.Handler;
import android.os.Looper;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: Am */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0052Am implements InterfaceC13238tY0 {

    /* renamed from: a */
    public final ArrayList f495a = new ArrayList(1);

    /* renamed from: b */
    public final HashSet f496b = new HashSet(1);

    /* renamed from: c */
    public final C13727wY0 f497c = new C13727wY0(new CopyOnWriteArrayList(), 0, null);

    /* renamed from: d */
    public final C8030rX f498d = new C8030rX(new CopyOnWriteArrayList(), 0, null);

    /* renamed from: e */
    public Looper f499e;

    /* renamed from: f */
    public Timeline f500f;

    /* renamed from: g */
    public C13451up1 f501g;

    /* renamed from: i */
    public final void m299i(Handler handler, InterfaceC8107sX interfaceC8107sX) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(interfaceC8107sX);
        C8030rX c8030rX = this.f498d;
        c8030rX.getClass();
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(interfaceC8107sX);
        CopyOnWriteArrayList copyOnWriteArrayList = c8030rX.f56193c;
        C7964qX c7964qX = new C7964qX();
        c7964qX.f55632a = handler;
        c7964qX.f55633b = interfaceC8107sX;
        copyOnWriteArrayList.add(c7964qX);
    }

    /* renamed from: j */
    public final void m300j(Handler handler, InterfaceC13890xY0 interfaceC13890xY0) {
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(interfaceC13890xY0);
        C13727wY0 c13727wY0 = this.f497c;
        c13727wY0.getClass();
        Assertions.checkNotNull(handler);
        Assertions.checkNotNull(interfaceC13890xY0);
        CopyOnWriteArrayList copyOnWriteArrayList = c13727wY0.f59770c;
        C13564vY0 c13564vY0 = new C13564vY0();
        c13564vY0.f59107a = handler;
        c13564vY0.f59108b = interfaceC13890xY0;
        copyOnWriteArrayList.add(c13564vY0);
    }

    /* renamed from: k */
    public final void m301k(InterfaceC13075sY0 interfaceC13075sY0) {
        HashSet hashSet = this.f496b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.remove(interfaceC13075sY0);
        if (isEmpty || !hashSet.isEmpty()) {
            return;
        }
        mo302l();
    }

    /* renamed from: l */
    public void mo302l() {
    }

    /* renamed from: m */
    public final void m303m(InterfaceC13075sY0 interfaceC13075sY0) {
        Assertions.checkNotNull(this.f499e);
        HashSet hashSet = this.f496b;
        boolean isEmpty = hashSet.isEmpty();
        hashSet.add(interfaceC13075sY0);
        if (isEmpty) {
            mo304n();
        }
    }

    /* renamed from: n */
    public void mo304n() {
    }

    /* renamed from: o */
    public final void m305o(InterfaceC13075sY0 interfaceC13075sY0, InterfaceC13416ud2 interfaceC13416ud2, C13451up1 c13451up1) {
        Looper myLooper = Looper.myLooper();
        Looper looper = this.f499e;
        Assertions.checkArgument(looper == null || looper == myLooper);
        this.f501g = c13451up1;
        Timeline timeline = this.f500f;
        this.f495a.add(interfaceC13075sY0);
        if (this.f499e == null) {
            this.f499e = myLooper;
            this.f496b.add(interfaceC13075sY0);
            mo306p(interfaceC13416ud2);
        } else if (timeline != null) {
            m303m(interfaceC13075sY0);
            interfaceC13075sY0.mo32401a(this, timeline);
        }
    }

    /* renamed from: p */
    public abstract void mo306p(InterfaceC13416ud2 interfaceC13416ud2);

    /* renamed from: q */
    public final void m307q(Timeline timeline) {
        this.f500f = timeline;
        Iterator it = this.f495a.iterator();
        while (it.hasNext()) {
            ((InterfaceC13075sY0) it.next()).mo32401a(this, timeline);
        }
    }

    /* renamed from: r */
    public final void m308r(InterfaceC13075sY0 interfaceC13075sY0) {
        ArrayList arrayList = this.f495a;
        arrayList.remove(interfaceC13075sY0);
        if (!arrayList.isEmpty()) {
            m301k(interfaceC13075sY0);
            return;
        }
        this.f499e = null;
        this.f500f = null;
        this.f501g = null;
        this.f496b.clear();
        mo309s();
    }

    /* renamed from: s */
    public abstract void mo309s();

    /* renamed from: t */
    public final void m310t(InterfaceC8107sX interfaceC8107sX) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f498d.f56193c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C7964qX c7964qX = (C7964qX) it.next();
            if (c7964qX.f55633b == interfaceC8107sX) {
                copyOnWriteArrayList.remove(c7964qX);
            }
        }
    }

    /* renamed from: u */
    public final void m311u(InterfaceC13890xY0 interfaceC13890xY0) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f497c.f59770c;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C13564vY0 c13564vY0 = (C13564vY0) it.next();
            if (c13564vY0.f59108b == interfaceC13890xY0) {
                copyOnWriteArrayList.remove(c13564vY0);
            }
        }
    }
}
