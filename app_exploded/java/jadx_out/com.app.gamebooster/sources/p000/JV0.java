package p000;

import com.ironsource.C3597R5;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class JV0 implements Map.Entry, InterfaceC13687wE0 {

    /* renamed from: a */
    public final /* synthetic */ int f7194a;

    /* renamed from: b */
    public final Object f7195b;

    /* renamed from: c */
    public final Object f7196c;

    public /* synthetic */ JV0(int i, Object obj, Object obj2) {
        this.f7194a = i;
        this.f7195b = obj;
        this.f7196c = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f7194a) {
            case 0:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && AbstractC10379bz0.m10859k(entry.getKey(), this.f7195b) && AbstractC10379bz0.m10859k(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f7194a) {
        }
        return this.f7195b;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.f7194a) {
        }
        return this.f7196c;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.f7194a) {
            case 0:
                Object obj = this.f7195b;
                int hashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return (value != null ? value.hashCode() : 0) ^ hashCode;
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f7194a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.f7194a) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append(this.f7195b);
                sb.append(C3597R5.f29677U);
                sb.append(getValue());
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
