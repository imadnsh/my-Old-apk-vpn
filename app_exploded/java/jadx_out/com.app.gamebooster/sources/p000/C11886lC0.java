package p000;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* renamed from: lC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11886lC0 extends PB0 {

    /* renamed from: a */
    public final Serializable f51401a;

    public C11886lC0(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f51401a = bool;
    }

    /* renamed from: r */
    public static boolean m32156r(C11886lC0 c11886lC0) {
        Serializable serializable = c11886lC0.f51401a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // p000.PB0
    /* renamed from: a */
    public final BigDecimal mo5553a() {
        Serializable serializable = this.f51401a;
        return serializable instanceof BigDecimal ? (BigDecimal) serializable : AbstractC1676ZI.m8911K(mo5561n());
    }

    @Override // p000.PB0
    /* renamed from: b */
    public final boolean mo5554b() {
        Serializable serializable = this.f51401a;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(mo5561n());
    }

    @Override // p000.PB0
    /* renamed from: d */
    public final int mo5555d() {
        return this.f51401a instanceof Number ? mo5560m().intValue() : Integer.parseInt(mo5561n());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11886lC0.class != obj.getClass()) {
            return false;
        }
        C11886lC0 c11886lC0 = (C11886lC0) obj;
        Serializable serializable = c11886lC0.f51401a;
        Serializable serializable2 = this.f51401a;
        if (serializable2 == null) {
            return serializable == null;
        }
        if (m32156r(this) && m32156r(c11886lC0)) {
            return ((serializable2 instanceof BigInteger) || (serializable instanceof BigInteger)) ? m32157o().equals(c11886lC0.m32157o()) : mo5560m().longValue() == c11886lC0.mo5560m().longValue();
        }
        if (!(serializable2 instanceof Number) || !(serializable instanceof Number)) {
            return serializable2.equals(serializable);
        }
        if ((serializable2 instanceof BigDecimal) && (serializable instanceof BigDecimal)) {
            return mo5553a().compareTo(c11886lC0.mo5553a()) == 0;
        }
        double m32158q = m32158q();
        double m32158q2 = c11886lC0.m32158q();
        if (m32158q != m32158q2) {
            return Double.isNaN(m32158q) && Double.isNaN(m32158q2);
        }
        return true;
    }

    public final int hashCode() {
        long doubleToLongBits;
        Serializable serializable = this.f51401a;
        if (serializable == null) {
            return 31;
        }
        if (m32156r(this)) {
            doubleToLongBits = mo5560m().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(mo5560m().doubleValue());
        }
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    @Override // p000.PB0
    /* renamed from: l */
    public final long mo5559l() {
        return this.f51401a instanceof Number ? mo5560m().longValue() : Long.parseLong(mo5561n());
    }

    @Override // p000.PB0
    /* renamed from: m */
    public final Number mo5560m() {
        Serializable serializable = this.f51401a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new C11088gK0((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    @Override // p000.PB0
    /* renamed from: n */
    public final String mo5561n() {
        Serializable serializable = this.f51401a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return mo5560m().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    /* renamed from: o */
    public final BigInteger m32157o() {
        Serializable serializable = this.f51401a;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (m32156r(this)) {
            return BigInteger.valueOf(mo5560m().longValue());
        }
        String mo5561n = mo5561n();
        AbstractC1676ZI.m8933l(mo5561n);
        return new BigInteger(mo5561n);
    }

    /* renamed from: q */
    public final double m32158q() {
        return this.f51401a instanceof Number ? mo5560m().doubleValue() : Double.parseDouble(mo5561n());
    }

    public C11886lC0(Number number) {
        Objects.requireNonNull(number);
        this.f51401a = number;
    }

    public C11886lC0(String str) {
        Objects.requireNonNull(str);
        this.f51401a = str;
    }
}
