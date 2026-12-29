package p000;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HM0 extends AbstractList implements RandomAccess, LM0 {

    /* renamed from: b */
    public static final C14085yj2 f5668b = new C14085yj2(new HM0());

    /* renamed from: a */
    public final ArrayList f5669a;

    public HM0() {
        this.f5669a = new ArrayList();
    }

    @Override // p000.LM0
    /* renamed from: C */
    public final AbstractC8331vs mo3065C(int i) {
        AbstractC8331vs op0;
        ArrayList arrayList = this.f5669a;
        Object obj = arrayList.get(i);
        if (obj instanceof AbstractC8331vs) {
            op0 = (AbstractC8331vs) obj;
        } else if (obj instanceof String) {
            try {
                op0 = new OP0(((String) obj).getBytes(Constants.ENCODING));
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("UTF-8 not supported?", e);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            op0 = new OP0(bArr2);
        }
        if (op0 != obj) {
            arrayList.set(i, op0);
        }
        return op0;
    }

    @Override // p000.LM0
    /* renamed from: D */
    public final void mo3066D(OP0 op0) {
        this.f5669a.add(op0);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        this.f5669a.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.f5669a.size(), collection);
    }

    @Override // p000.LM0
    /* renamed from: c */
    public final List mo3067c() {
        return Collections.unmodifiableList(this.f5669a);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f5669a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // p000.LM0
    /* renamed from: e */
    public final C14085yj2 mo3068e() {
        return new C14085yj2(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        ArrayList arrayList = this.f5669a;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC8331vs) {
            AbstractC8331vs abstractC8331vs = (AbstractC8331vs) obj;
            String m35230s = abstractC8331vs.m35230s();
            if (abstractC8331vs.mo3448l()) {
                arrayList.set(i, m35230s);
            }
            return m35230s;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = AbstractC12499oy0.f54446a;
        try {
            String str = new String(bArr, Constants.ENCODING);
            if (AbstractC10216az0.m10495C(0, bArr, bArr.length) == 0) {
                arrayList.set(i, str);
            }
            return str;
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        Object remove = this.f5669a.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof AbstractC8331vs) {
            return ((AbstractC8331vs) remove).m35230s();
        }
        byte[] bArr = (byte[]) remove;
        byte[] bArr2 = AbstractC12499oy0.f54446a;
        try {
            return new String(bArr, Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        Object obj2 = this.f5669a.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC8331vs) {
            return ((AbstractC8331vs) obj2).m35230s();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = AbstractC12499oy0.f54446a;
        try {
            return new String(bArr, Constants.ENCODING);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5669a.size();
    }

    public HM0(LM0 lm0) {
        this.f5669a = new ArrayList(lm0.size());
        addAll(lm0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection instanceof LM0) {
            collection = ((LM0) collection).mo3067c();
        }
        boolean addAll = this.f5669a.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }
}
