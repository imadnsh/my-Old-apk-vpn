package com.applovin.impl;

import com.applovin.impl.sdk.C2803p;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* renamed from: com.applovin.impl.a3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2500a3 {

    /* renamed from: a */
    private final C2741r4 f23167a = new C2741r4();

    /* renamed from: b */
    private final TreeSet f23168b = new TreeSet();

    /* renamed from: c */
    private final Map f23169c = new HashMap();

    /* renamed from: d */
    private int f23170d;

    /* renamed from: e */
    private int f23171e;

    public C2500a3(MaxAdPlacerSettings maxAdPlacerSettings) {
        m11515a(maxAdPlacerSettings);
    }

    /* renamed from: a */
    private void m11515a(MaxAdPlacerSettings maxAdPlacerSettings) {
        if (!maxAdPlacerSettings.hasValidPositioning()) {
            C2803p.m15046h("MaxAdPlacerData", "No positioning info was provided with ad placer settings. You must set at least (1) one or more fixed positions or (2) a repeating interval greater than or equal to 2 for the ad placer to determine where to position ads.");
            return;
        }
        this.f23167a.addAll(maxAdPlacerSettings.getFixedPositions());
        if (!maxAdPlacerSettings.isRepeatingEnabled()) {
            return;
        }
        int repeatingInterval = maxAdPlacerSettings.getRepeatingInterval();
        if (this.f23167a.isEmpty()) {
            this.f23167a.add(Integer.valueOf(repeatingInterval - 1));
        }
        int intValue = ((Integer) this.f23167a.m13976a()).intValue();
        while (true) {
            intValue += repeatingInterval;
            if (this.f23167a.size() >= maxAdPlacerSettings.getMaxAdCount()) {
                return;
            } else {
                this.f23167a.add(Integer.valueOf(intValue));
            }
        }
    }

    /* renamed from: b */
    public Collection m11521b() {
        return new TreeSet((SortedSet) this.f23168b);
    }

    /* renamed from: c */
    public int m11523c() {
        int i = this.f23170d;
        if (i != -1 && this.f23171e != -1) {
            while (i <= this.f23171e) {
                if (m11529g(i) && !m11530h(i)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    /* renamed from: d */
    public int m11526d(int i) {
        if (m11529g(i)) {
            return -1;
        }
        return i - m11513a(i, true);
    }

    /* renamed from: e */
    public Collection m11527e(int i) {
        return new TreeSet((SortedSet) this.f23168b.tailSet(Integer.valueOf(i), false));
    }

    /* renamed from: f */
    public void m11528f(int i) {
        int m13980b = this.f23167a.m13980b(Integer.valueOf(i));
        for (int size = this.f23167a.size() - 1; size >= m13980b; size--) {
            Integer num = (Integer) this.f23167a.m13977a(size);
            int intValue = num.intValue() + 1;
            m11514a(num.intValue(), intValue);
            this.f23167a.m13978a(size, Integer.valueOf(intValue));
        }
    }

    /* renamed from: g */
    public boolean m11529g(int i) {
        return this.f23167a.contains(Integer.valueOf(i));
    }

    /* renamed from: h */
    public boolean m11530h(int i) {
        return this.f23168b.contains(Integer.valueOf(i));
    }

    /* renamed from: i */
    public void m11531i(int i) {
        int m13980b = this.f23167a.m13980b(Integer.valueOf(i));
        if (m11529g(i)) {
            this.f23169c.remove(Integer.valueOf(i));
            this.f23168b.remove(Integer.valueOf(i));
            this.f23167a.m13981b(m13980b);
        }
        while (m13980b < this.f23167a.size()) {
            Integer num = (Integer) this.f23167a.m13977a(m13980b);
            int intValue = num.intValue() - 1;
            m11514a(num.intValue(), intValue);
            this.f23167a.m13978a(m13980b, Integer.valueOf(intValue));
            m13980b++;
        }
    }

    /* renamed from: b */
    public int m11520b(int i) {
        if (i == 0) {
            return 0;
        }
        return i + m11513a(i - 1, false);
    }

    /* renamed from: b */
    public void m11522b(int i, int i2) {
        m11531i(i);
        m11528f(i2);
    }

    /* renamed from: c */
    public void m11525c(int i, int i2) {
        this.f23170d = i;
        this.f23171e = i2;
    }

    /* renamed from: c */
    public int m11524c(int i) {
        return i + m11513a(i, false);
    }

    /* renamed from: a */
    public MaxAd m11516a(int i) {
        return (MaxAd) this.f23169c.get(Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m11518a(MaxAd maxAd, int i) {
        this.f23169c.put(Integer.valueOf(i), maxAd);
        this.f23168b.add(Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m11517a() {
        this.f23169c.clear();
        this.f23168b.clear();
    }

    /* renamed from: a */
    public void m11519a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            this.f23169c.remove(num);
            this.f23168b.remove(num);
        }
    }

    /* renamed from: a */
    private void m11514a(int i, int i2) {
        if (this.f23169c.containsKey(Integer.valueOf(i))) {
            this.f23169c.put(Integer.valueOf(i2), (MaxAd) this.f23169c.get(Integer.valueOf(i)));
            this.f23168b.add(Integer.valueOf(i2));
            this.f23169c.remove(Integer.valueOf(i));
            this.f23168b.remove(Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    private int m11513a(int i, boolean z) {
        int m13982c = this.f23167a.m13982c(Integer.valueOf(i));
        if (!z) {
            int i2 = i + m13982c;
            while (m13982c < this.f23167a.size() && i2 >= ((Integer) this.f23167a.m13977a(m13982c)).intValue()) {
                i2++;
                m13982c++;
            }
        }
        return m13982c;
    }
}
