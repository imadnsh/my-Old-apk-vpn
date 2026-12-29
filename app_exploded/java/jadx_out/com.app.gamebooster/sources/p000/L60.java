package p000;

import androidx.datastore.preferences.protobuf.AbstractC1790a;
import androidx.datastore.preferences.protobuf.AbstractC1794e;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L60 {

    /* renamed from: c */
    public static final /* synthetic */ int f8432c = 0;

    /* renamed from: a */
    public final C12583pW1 f8433a = C12583pW1.m33248f();

    /* renamed from: b */
    public boolean f8434b;

    static {
        new L60(0);
    }

    public L60() {
    }

    /* renamed from: b */
    public static void m4273b(C7440iz c7440iz, Cu2 cu2, int i, Object obj) {
        if (cu2 == Cu2.f2290d) {
            c7440iz.m31379S0(i, 3);
            ((AbstractC1790a) obj).mo9614b(c7440iz);
            c7440iz.m31379S0(i, 4);
        }
        c7440iz.m31379S0(i, cu2.f2294b);
        switch (cu2.ordinal()) {
            case 0:
                c7440iz.m31373M0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                c7440iz.m31371K0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                c7440iz.m31383W0(((Long) obj).longValue());
                break;
            case 3:
                c7440iz.m31383W0(((Long) obj).longValue());
                break;
            case 4:
                c7440iz.m31375O0(((Integer) obj).intValue());
                break;
            case 5:
                c7440iz.m31373M0(((Long) obj).longValue());
                break;
            case 6:
                c7440iz.m31371K0(((Integer) obj).intValue());
                break;
            case 7:
                c7440iz.m31365E0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof C8129ss)) {
                    c7440iz.m31378R0((String) obj);
                    break;
                } else {
                    c7440iz.m31369I0((C8129ss) obj);
                    break;
                }
            case 9:
                ((AbstractC1790a) obj).mo9614b(c7440iz);
                break;
            case 10:
                AbstractC1790a abstractC1790a = (AbstractC1790a) obj;
                c7440iz.getClass();
                c7440iz.m31381U0(((AbstractC1794e) abstractC1790a).mo9613a(null));
                abstractC1790a.mo9614b(c7440iz);
                break;
            case 11:
                if (!(obj instanceof C8129ss)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    c7440iz.m31381U0(length);
                    c7440iz.m31366F0(bArr, 0, length);
                    break;
                } else {
                    c7440iz.m31369I0((C8129ss) obj);
                    break;
                }
            case 12:
                c7440iz.m31381U0(((Integer) obj).intValue());
                break;
            case 13:
                c7440iz.m31375O0(((Integer) obj).intValue());
                break;
            case 14:
                c7440iz.m31371K0(((Integer) obj).intValue());
                break;
            case 15:
                c7440iz.m31373M0(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c7440iz.m31381U0((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                c7440iz.m31383W0((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    /* renamed from: a */
    public final void m4274a() {
        if (this.f8434b) {
            return;
        }
        C12583pW1 c12583pW1 = this.f8433a;
        int size = c12583pW1.f54860a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry m33251c = c12583pW1.m33251c(i);
            if (m33251c.getValue() instanceof AbstractC1794e) {
                AbstractC1794e abstractC1794e = (AbstractC1794e) m33251c.getValue();
                abstractC1794e.getClass();
                C10045Zu1 c10045Zu1 = C10045Zu1.f19683c;
                c10045Zu1.getClass();
                c10045Zu1.m9091a(abstractC1794e.getClass()).mo9716c(abstractC1794e);
                abstractC1794e.m9690h();
            }
        }
        if (!c12583pW1.f54862c) {
            if (c12583pW1.f54860a.size() > 0) {
                c12583pW1.m33251c(0).getKey().getClass();
                throw new ClassCastException();
            }
            Iterator it = c12583pW1.m33252d().iterator();
            if (it.hasNext()) {
                ((Map.Entry) it.next()).getKey().getClass();
                throw new ClassCastException();
            }
        }
        if (!c12583pW1.f54862c) {
            c12583pW1.f54861b = c12583pW1.f54861b.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c12583pW1.f54861b);
            c12583pW1.f54864e = c12583pW1.f54864e.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(c12583pW1.f54864e);
            c12583pW1.f54862c = true;
        }
        this.f8434b = true;
    }

    public final Object clone() {
        L60 l60 = new L60();
        C12583pW1 c12583pW1 = this.f8433a;
        if (c12583pW1.f54860a.size() > 0) {
            Map.Entry m33251c = c12583pW1.m33251c(0);
            if (m33251c.getKey() != null) {
                throw new ClassCastException();
            }
            m33251c.getValue();
            throw null;
        }
        Iterator it = c12583pW1.m33252d().iterator();
        if (!it.hasNext()) {
            return l60;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            throw new ClassCastException();
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L60) {
            return this.f8433a.equals(((L60) obj).f8433a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8433a.hashCode();
    }

    public L60(int i) {
        m4274a();
        m4274a();
    }
}
