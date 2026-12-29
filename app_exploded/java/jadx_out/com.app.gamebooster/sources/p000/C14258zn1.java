package p000;

import java.util.Iterator;
import java.util.Map;

/* renamed from: zn1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14258zn1 extends AbstractC1725a2 {

    /* renamed from: a */
    public final /* synthetic */ int f62029a;

    /* renamed from: b */
    public final C13282tn1 f62030b;

    public /* synthetic */ C14258zn1(C13282tn1 c13282tn1, int i) {
        this.f62029a = i;
        this.f62030b = c13282tn1;
    }

    @Override // p000.AbstractC7580l0, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map.Entry entry;
        switch (this.f62029a) {
            case 0:
                if (!(obj instanceof Map.Entry) || (entry = (Map.Entry) obj) == null) {
                    return false;
                }
                Object key = entry.getKey();
                C13282tn1 c13282tn1 = this.f62030b;
                Object obj2 = c13282tn1.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c13282tn1.containsKey(entry.getKey());
            default:
                return this.f62030b.containsKey(obj);
        }
    }

    @Override // p000.AbstractC7580l0
    public final int getSize() {
        switch (this.f62029a) {
            case 0:
                C13282tn1 c13282tn1 = this.f62030b;
                c13282tn1.getClass();
                return c13282tn1.f58002b;
            default:
                C13282tn1 c13282tn12 = this.f62030b;
                c13282tn12.getClass();
                return c13282tn12.f58002b;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f62029a) {
            case 0:
                He2 he2 = this.f62030b.f58001a;
                Ie2[] ie2Arr = new Ie2[8];
                for (int i = 0; i < 8; i++) {
                    ie2Arr[i] = new Je2(0);
                }
                return new C8681An1(he2, ie2Arr);
            default:
                He2 he22 = this.f62030b.f58001a;
                Ie2[] ie2Arr2 = new Ie2[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    ie2Arr2[i2] = new Je2(1);
                }
                return new C8681An1(he22, ie2Arr2);
        }
    }
}
