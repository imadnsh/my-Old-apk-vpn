package p000;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: Cy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8810Cy0 extends C13766wl2 {

    /* renamed from: p */
    public static final Pattern f2328p;

    /* renamed from: h */
    public final double[] f2329h;

    /* renamed from: i */
    public final Object f2330i;

    /* renamed from: j */
    public final EnumC8702Ay0 f2331j;

    /* renamed from: k */
    public final String f2332k;

    /* renamed from: l */
    public final String f2333l;

    /* renamed from: m */
    public final String f2334m;

    /* renamed from: n */
    public C13766wl2 f2335n;

    /* renamed from: o */
    public Object f2336o;

    static {
        Pattern compile = Pattern.compile("[+-]?(\\d+\\.?\\d*|\\.\\d+)([eE][+-]?\\d+)?");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        f2328p = compile;
    }

    public C8810Cy0(ReadableMap readableMap) {
        super(null);
        double[] dArr;
        double[] dArr2;
        int[] iArr;
        ReadableArray array = readableMap.getArray("inputRange");
        int i = 0;
        if (array != null) {
            int size = array.size();
            dArr = new double[size];
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = array.getDouble(i2);
            }
        } else {
            dArr = new double[0];
        }
        this.f2329h = dArr;
        this.f2333l = readableMap.getString("extrapolateLeft");
        this.f2334m = readableMap.getString("extrapolateRight");
        ReadableArray array2 = readableMap.getArray("outputRange");
        if (C5126m4.i.f35949V.equals(readableMap.getString("outputType"))) {
            this.f2331j = EnumC8702Ay0.f715b;
            if (array2 != null) {
                int size2 = array2.size();
                iArr = new int[size2];
                while (i < size2) {
                    iArr[i] = array2.getInt(i);
                    i++;
                }
            } else {
                iArr = new int[0];
            }
            this.f2330i = iArr;
            return;
        }
        if ((array2 != null ? array2.getType(0) : null) != ReadableType.String) {
            this.f2331j = EnumC8702Ay0.f714a;
            if (array2 != null) {
                int size3 = array2.size();
                dArr2 = new double[size3];
                while (i < size3) {
                    dArr2[i] = array2.getDouble(i);
                    i++;
                }
            } else {
                dArr2 = new double[0];
            }
            this.f2330i = dArr2;
            return;
        }
        this.f2331j = EnumC8702Ay0.f716c;
        int size4 = array2.size();
        double[][] dArr3 = new double[size4][];
        String string = array2.getString(0);
        string = string == null ? "" : string;
        Pattern pattern = f2328p;
        Matcher matcher = pattern.matcher(string);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            String group = matcher.group();
            AbstractC10379bz0.m10864p(group, "group(...)");
            arrayList.add(Double.valueOf(Double.parseDouble(group)));
        }
        int size5 = arrayList.size();
        double[] dArr4 = new double[size5];
        int size6 = arrayList.size();
        for (int i3 = 0; i3 < size6; i3++) {
            dArr4[i3] = ((Number) arrayList.get(i3)).doubleValue();
        }
        dArr3[0] = dArr4;
        for (int i4 = 1; i4 < size4; i4++) {
            double[] dArr5 = new double[size5];
            String string2 = array2.getString(i4);
            Matcher matcher2 = pattern.matcher(string2 == null ? "" : string2);
            for (int i5 = 0; matcher2.find() && i5 < size5; i5++) {
                String group2 = matcher2.group();
                AbstractC10379bz0.m10864p(group2, "group(...)");
                dArr5[i5] = Double.parseDouble(group2);
            }
            dArr3[i4] = dArr5;
        }
        this.f2330i = dArr3;
        this.f2332k = array2.getString(0);
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: a */
    public final void mo1426a(AbstractC0239Dc abstractC0239Dc) {
        if (this.f2335n != null) {
            throw new IllegalStateException("Parent already attached");
        }
        if (!(abstractC0239Dc instanceof C13766wl2)) {
            throw new IllegalArgumentException("Parent is of an invalid type");
        }
        this.f2335n = (C13766wl2) abstractC0239Dc;
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: b */
    public final void mo1427b(AbstractC0239Dc abstractC0239Dc) {
        if (abstractC0239Dc != this.f2335n) {
            throw new IllegalArgumentException("Invalid parent node provided");
        }
        this.f2335n = null;
    }

    @Override // p000.C13766wl2, p000.AbstractC0239Dc
    /* renamed from: c */
    public final String mo256c() {
        return AbstractC8432xM.m35717c(this.f2785d, "InterpolationAnimatedNode[", "] super: ", super.mo256c());
    }

    @Override // p000.AbstractC0239Dc
    /* renamed from: d */
    public final void mo1428d() {
        String str;
        C13766wl2 c13766wl2 = this.f2335n;
        if (c13766wl2 != null) {
            double m35503f = c13766wl2.m35503f();
            EnumC8702Ay0 enumC8702Ay0 = this.f2331j;
            int i = enumC8702Ay0 == null ? -1 : AbstractC8756By0.f1446a[enumC8702Ay0.ordinal()];
            Object obj = this.f2330i;
            double[] dArr = this.f2329h;
            if (i == 1) {
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.DoubleArray");
                double[] dArr2 = (double[]) obj;
                AbstractC10379bz0.m10865q(dArr, "inputRange");
                int m36104j = C14046yV0.m36104j(m35503f, dArr);
                int i2 = m36104j + 1;
                this.f59943e = C14046yV0.m36105l(m35503f, dArr[m36104j], dArr[i2], dArr2[m36104j], dArr2[i2], this.f2333l, this.f2334m);
                return;
            }
            if (i == 2) {
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.IntArray");
                int[] iArr = (int[]) obj;
                AbstractC10379bz0.m10865q(dArr, "inputRange");
                int m36104j2 = C14046yV0.m36104j(m35503f, dArr);
                int i3 = iArr[m36104j2];
                int i4 = m36104j2 + 1;
                int i5 = iArr[i4];
                if (i3 != i5) {
                    double d = dArr[m36104j2];
                    double d2 = dArr[i4];
                    if (d != d2) {
                        i3 = AbstractC1459Vz.m7801b((float) ((m35503f - d) / (d2 - d)), i3, i5);
                    } else if (m35503f > d) {
                        i3 = i5;
                    }
                }
                this.f2336o = Integer.valueOf(i3);
                return;
            }
            if (i == 3 && (str = this.f2332k) != null) {
                AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.DoubleArray>");
                double[][] dArr3 = (double[][]) obj;
                AbstractC10379bz0.m10865q(dArr, "inputRange");
                int m36104j3 = C14046yV0.m36104j(m35503f, dArr);
                StringBuffer stringBuffer = new StringBuffer(str.length());
                Matcher matcher = f2328p.matcher(str);
                int i6 = 0;
                while (matcher.find()) {
                    double[] dArr4 = dArr3[m36104j3];
                    if (i6 >= dArr4.length) {
                        break;
                    }
                    int i7 = m36104j3 + 1;
                    StringBuffer stringBuffer2 = stringBuffer;
                    int i8 = i6;
                    double[][] dArr5 = dArr3;
                    double m36105l = C14046yV0.m36105l(m35503f, dArr[m36104j3], dArr[i7], dArr4[i6], dArr3[i7][i6], this.f2333l, this.f2334m);
                    int i9 = (int) m36105l;
                    matcher.appendReplacement(stringBuffer2, ((double) i9) == m36105l ? String.valueOf(i9) : String.valueOf(m36105l));
                    i6 = i8 + 1;
                    stringBuffer = stringBuffer2;
                    dArr3 = dArr5;
                }
                StringBuffer stringBuffer3 = stringBuffer;
                matcher.appendTail(stringBuffer3);
                String stringBuffer4 = stringBuffer3.toString();
                AbstractC10379bz0.m10864p(stringBuffer4, "toString(...)");
                this.f2336o = stringBuffer4;
            }
        }
    }

    @Override // p000.C13766wl2
    /* renamed from: e */
    public final Object mo1429e() {
        return this.f2336o;
    }
}
