package p000;

import com.ironsource.C4933c7;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: c11, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10386c11 implements InterfaceC12463om0, InterfaceC12137mn0 {

    /* renamed from: a */
    public final String f22223a;

    /* renamed from: b */
    public final InterfaceC8790Co0 f22224b;

    /* renamed from: c */
    public final F20 f22225c;

    /* renamed from: d */
    public final ArrayList f22226d;

    /* renamed from: e */
    public boolean f22227e;

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC10386c11() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a */
    public final void m10927a(Q01 q01, String str) {
        Object obj;
        AbstractC10379bz0.m10865q(q01, C4933c7.f34604B);
        synchronized (this.f22226d) {
            try {
                Iterator it = this.f22226d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (AbstractC10379bz0.m10859k(((Q01) obj).getId(), q01.getId())) {
                            break;
                        }
                    }
                }
                Q01 q012 = (Q01) obj;
                if (q012 != null) {
                    m10935l(q012, str);
                }
                m10928b(q01, str, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m10928b(Q01 q01, String str, Integer num) {
        synchronized (this.f22226d) {
            try {
                if (num != null) {
                    this.f22226d.add(num.intValue(), q01);
                } else {
                    this.f22226d.add(q01);
                }
                q01.getClass();
                q01.f12147d.mo2069i(this);
                m10933h();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f22225c.m2065a(new Y01(q01, str));
    }

    /* renamed from: c */
    public final void m10929c(String str) {
        List<Q01> m34825u1 = AbstractC8207tz.m34825u1(this.f22226d);
        synchronized (this.f22226d) {
            this.f22226d.clear();
            m10933h();
        }
        for (Q01 q01 : m34825u1) {
            q01.f12147d.m2068e(this);
            this.f22225c.m2065a(new Z01(q01, str));
        }
    }

    /* renamed from: e */
    public final Q01 m10930e(String str) {
        Object obj;
        AbstractC10379bz0.m10865q(str, "id");
        Iterator it = this.f22226d.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC10379bz0.m10859k(((Q01) obj).getId(), str)) {
                break;
            }
        }
        return (Q01) obj;
    }

    /* renamed from: f */
    public final Collection m10931f() {
        List m34825u1;
        synchronized (this.f22226d) {
            m34825u1 = AbstractC8207tz.m34825u1(this.f22226d);
        }
        return m34825u1;
    }

    /* renamed from: g */
    public final void m10932g() {
        InterfaceC8790Co0 interfaceC8790Co0;
        if (this.f22223a == null || (interfaceC8790Co0 = this.f22224b) == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray(((C11987lr1) interfaceC8790Co0).m32327c("OneSignal", "MODEL_STORE_" + this.f22223a, "[]"));
        synchronized (this.f22226d) {
            try {
                boolean isEmpty = this.f22226d.isEmpty();
                for (int length = jSONArray.length() - 1; -1 < length; length--) {
                    Q01 mo2292j = mo2292j(jSONArray.getJSONObject(length));
                    if (mo2292j != null) {
                        ArrayList arrayList = this.f22226d;
                        if (arrayList == null || !arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                if (AbstractC10379bz0.m10859k(((Q01) it.next()).getId(), mo2292j.getId())) {
                                    PS0.m5634a("ModelStore<" + this.f22223a + ">: load - operation.id: " + mo2292j.getId() + " already exists in the store.", null);
                                    break;
                                }
                            }
                        }
                        this.f22226d.add(0, mo2292j);
                        mo2292j.f12147d.mo2069i(this);
                    }
                }
                this.f22227e = true;
                if (!isEmpty) {
                    m10933h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: h */
    public final void m10933h() {
        if (this.f22223a == null || this.f22224b == null || !this.f22227e) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f22226d) {
            Iterator it = this.f22226d.iterator();
            while (it.hasNext()) {
                Q01 q01 = (Q01) it.next();
                jSONArray.put(mo10937n(q01, q01.m5829K()));
            }
        }
        InterfaceC8790Co0 interfaceC8790Co0 = this.f22224b;
        String str = "MODEL_STORE_" + this.f22223a;
        String jSONArray2 = jSONArray.toString();
        C11987lr1 c11987lr1 = (C11987lr1) interfaceC8790Co0;
        c11987lr1.getClass();
        AbstractC10379bz0.m10865q(str, "key");
        c11987lr1.m32329e(jSONArray2, "OneSignal", str);
    }

    /* renamed from: k */
    public final void m10934k(String str, String str2) {
        Object obj;
        AbstractC10379bz0.m10865q(str, "id");
        synchronized (this.f22226d) {
            try {
                Iterator it = this.f22226d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    } else {
                        obj = it.next();
                        if (AbstractC10379bz0.m10859k(((Q01) obj).getId(), str)) {
                            break;
                        }
                    }
                }
                Q01 q01 = (Q01) obj;
                if (q01 == null) {
                    return;
                }
                m10935l(q01, str2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: l */
    public final void m10935l(Q01 q01, String str) {
        synchronized (this.f22226d) {
            this.f22226d.remove(q01);
            q01.f12147d.m2068e(this);
            m10933h();
        }
        this.f22225c.m2065a(new C10223b11(q01, str));
    }

    /* renamed from: m */
    public void mo10936m(String str, ArrayList arrayList) {
        synchronized (arrayList) {
            m10929c(str);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m10927a((Q01) it.next(), str);
            }
        }
    }

    /* renamed from: n */
    public JSONObject mo10937n(Q01 q01, JSONObject jSONObject) {
        return jSONObject;
    }

    public AbstractC10386c11(String str, InterfaceC8790Co0 interfaceC8790Co0) {
        this.f22223a = str;
        this.f22224b = interfaceC8790Co0;
        this.f22225c = new F20();
        this.f22226d = new ArrayList();
    }

    public /* synthetic */ AbstractC10386c11(String str, InterfaceC8790Co0 interfaceC8790Co0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : interfaceC8790Co0);
    }
}
