package p000;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.UIManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Jt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9179Jt1 extends AbstractC0239Dc {

    /* renamed from: e */
    public final L41 f7493e;

    /* renamed from: g */
    public final LinkedHashMap f7495g;

    /* renamed from: i */
    public UIManager f7497i;

    /* renamed from: f */
    public int f7494f = -1;

    /* renamed from: h */
    public final JavaOnlyMap f7496h = new JavaOnlyMap();

    public C9179Jt1(ReadableMap readableMap, L41 l41) {
        this.f7493e = l41;
        ReadableMap map = readableMap.getMap("props");
        ReadableMapKeySetIterator keySetIterator = map != null ? map.keySetIterator() : null;
        this.f7495g = new LinkedHashMap();
        while (keySetIterator != null && keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            this.f7495g.put(nextKey, Integer.valueOf(map.getInt(nextKey)));
        }
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        StringBuilder m2533o = GD0.m2533o(this.f2785d, "PropsAnimatedNode[", this.f7494f, "] connectedViewTag: ", " propNodeMapping: ");
        m2533o.append(this.f7495g);
        m2533o.append(" propMap: ");
        m2533o.append(this.f7496h);
        return m2533o.toString();
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, java.util.List] */
    /* renamed from: e */
    public final void m3921e() {
        double d;
        if (this.f7494f == -1) {
            return;
        }
        Iterator it = this.f7495g.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            JavaOnlyMap javaOnlyMap = this.f7496h;
            if (!hasNext) {
                UIManager uIManager = this.f7497i;
                if (uIManager != null) {
                    uIManager.synchronouslyUpdateViewOnUIThread(this.f7494f, javaOnlyMap);
                    return;
                }
                return;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            AbstractC0239Dc m4250i = this.f7493e.m4250i(((Number) entry.getValue()).intValue());
            if (m4250i == null) {
                throw new IllegalArgumentException("Mapped property node does not exist");
            }
            if (m4250i instanceof J12) {
                J12 j12 = (J12) m4250i;
                AbstractC10379bz0.m10865q(javaOnlyMap, "propsMap");
                Object it2 = ((HV0) j12.f6809f.entrySet()).iterator();
                while (((FV0) it2).hasNext()) {
                    Map.Entry entry2 = (Map.Entry) ((DV0) it2).next();
                    String str2 = (String) entry2.getKey();
                    AbstractC0239Dc m4250i2 = j12.f6808e.m4250i(((Number) entry2.getValue()).intValue());
                    if (m4250i2 == null) {
                        throw new IllegalArgumentException("Mapped style node does not exist");
                    }
                    if (m4250i2 instanceof Ad2) {
                        Ad2 ad2 = (Ad2) m4250i2;
                        ?? r6 = ad2.f377f;
                        int size = r6.size();
                        ArrayList arrayList = new ArrayList(size);
                        for (int i = 0; i < size; i++) {
                            AbstractC14229zd2 abstractC14229zd2 = (AbstractC14229zd2) r6.get(i);
                            if (abstractC14229zd2 instanceof C13905xd2) {
                                AbstractC0239Dc m4250i3 = ad2.f376e.m4250i(((C13905xd2) abstractC14229zd2).f60494b);
                                if (m4250i3 == null) {
                                    throw new IllegalArgumentException("Mapped style node does not exist");
                                }
                                if (!(m4250i3 instanceof C13766wl2)) {
                                    throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(m4250i3.getClass(), "Unsupported type of node used as a transform child node "));
                                }
                                d = ((C13766wl2) m4250i3).m35503f();
                            } else {
                                AbstractC10379bz0.m10863o(abstractC14229zd2, "null cannot be cast to non-null type com.facebook.react.animated.TransformAnimatedNode.StaticTransformConfig");
                                d = ((C14067yd2) abstractC14229zd2).f61308b;
                            }
                            arrayList.add(JavaOnlyMap.INSTANCE.m16152of(abstractC14229zd2.f61918a, Double.valueOf(d)));
                        }
                        javaOnlyMap.putArray("transform", JavaOnlyArray.INSTANCE.from(arrayList));
                    } else if (m4250i2 instanceof C13766wl2) {
                        C13766wl2 c13766wl2 = (C13766wl2) m4250i2;
                        Object mo1429e = c13766wl2.mo1429e();
                        if (mo1429e instanceof Integer) {
                            javaOnlyMap.putInt(str2, ((Number) mo1429e).intValue());
                        } else if (mo1429e instanceof String) {
                            javaOnlyMap.putString(str2, (String) mo1429e);
                        } else {
                            javaOnlyMap.putDouble(str2, c13766wl2.m35503f());
                        }
                    } else if (m4250i2 instanceof C0065Az) {
                        javaOnlyMap.putInt(str2, ((C0065Az) m4250i2).m402e());
                    } else {
                        if (!(m4250i2 instanceof C9415Oc1)) {
                            throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(m4250i2.getClass(), "Unsupported type of node used in property node "));
                        }
                        ((C9415Oc1) m4250i2).m5283e(str2, javaOnlyMap);
                    }
                }
            } else if (m4250i instanceof C13766wl2) {
                C13766wl2 c13766wl22 = (C13766wl2) m4250i;
                Object mo1429e2 = c13766wl22.mo1429e();
                if (mo1429e2 instanceof Integer) {
                    javaOnlyMap.putInt(str, ((Number) mo1429e2).intValue());
                } else if (mo1429e2 instanceof String) {
                    javaOnlyMap.putString(str, (String) mo1429e2);
                } else {
                    javaOnlyMap.putDouble(str, c13766wl22.m35503f());
                }
            } else if (m4250i instanceof C0065Az) {
                javaOnlyMap.putInt(str, ((C0065Az) m4250i).m402e());
            } else {
                if (!(m4250i instanceof C9415Oc1)) {
                    throw new IllegalArgumentException(AbstractC9327Mm1.m4809p(m4250i.getClass(), "Unsupported type of node used in property node "));
                }
                ((C9415Oc1) m4250i).m5283e(str, javaOnlyMap);
            }
        }
    }
}
