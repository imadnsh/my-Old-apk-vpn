package com.facebook.hermes.intl;

import android.icu.text.MeasureFormat;
import android.icu.text.NumberFormat;
import android.icu.text.UFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.icu.util.ULocale;
import com.adapty.internal.utils.UtilsKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC9028Gz0;
import p000.C10987fk0;
import p000.C8500yQ;
import p000.EnumC13610vo0;
import p000.EnumC13773wo0;
import p000.EnumC13936xo0;
import p000.EnumC14098yo0;
import p000.EnumC14260zo0;
import p000.EnumC8682Ao0;
import p000.EnumC8736Bo0;
import p000.InterfaceC7539kV;
import p000.LV1;
import p000.NQ0;

@InterfaceC7539kV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NumberFormat {

    /* renamed from: v */
    public static final String[] f26708v = {"acre", "bit", "byte", "celsius", "centimeter", "day", "degree", "fahrenheit", "fluid-ounce", "foot", "gallon", "gigabit", "gigabyte", "gram", "hectare", "hour", "inch", "kilobit", "kilobyte", "kilogram", "kilometer", "liter", "megabit", "megabyte", "meter", "mile", "mile-scandinavian", "milliliter", "millimeter", "millisecond", "minute", "month", "ounce", "percent", "petabyte", "pound", "second", "stone", "terabit", "terabyte", "week", "yard", "year"};

    /* renamed from: a */
    public final EnumC8682Ao0 f26709a;

    /* renamed from: b */
    public final String f26710b;

    /* renamed from: c */
    public final EnumC13773wo0 f26711c;

    /* renamed from: d */
    public final EnumC13936xo0 f26712d;

    /* renamed from: e */
    public final String f26713e;

    /* renamed from: f */
    public final EnumC8736Bo0 f26714f;

    /* renamed from: g */
    public final boolean f26715g;

    /* renamed from: h */
    public final int f26716h;

    /* renamed from: i */
    public final int f26717i;

    /* renamed from: j */
    public final int f26718j;

    /* renamed from: k */
    public final int f26719k;

    /* renamed from: l */
    public final int f26720l;

    /* renamed from: m */
    public final int f26721m;

    /* renamed from: n */
    public final EnumC14260zo0 f26722n;

    /* renamed from: o */
    public final C8500yQ f26723o;

    /* renamed from: p */
    public final boolean f26724p;

    /* renamed from: q */
    public final String f26725q;

    /* renamed from: r */
    public final EnumC14098yo0 f26726r;

    /* renamed from: s */
    public final EnumC13610vo0 f26727s;

    /* renamed from: t */
    public final NQ0 f26728t;

    /* renamed from: u */
    public final NQ0 f26729u;

    /* JADX WARN: Code restructure failed: missing block: B:112:0x053d, code lost:
    
        if (r1 != 3) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0553, code lost:
    
        if (r1 != 3) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x017a, code lost:
    
        if (java.util.Arrays.binarySearch(r4, r15.substring(r7 + 5)) >= 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x03f2, code lost:
    
        if (r6 == r2) goto L110;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x061c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x04fc  */
    @p000.InterfaceC7539kV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NumberFormat(java.util.List<java.lang.String> r31, java.util.Map<java.lang.String, java.lang.Object> r32) throws com.facebook.hermes.intl.JSRangeErrorException {
        /*
            Method dump skipped, instructions count: 1581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.hermes.intl.NumberFormat.<init>(java.util.List, java.util.Map):void");
    }

    /* renamed from: a */
    public static String m16109a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < 'a' || charAt > 'z') {
                sb.append(charAt);
            } else {
                sb.append((char) (charAt - ' '));
            }
        }
        return sb.toString();
    }

    @InterfaceC7539kV
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        String str = (String) C10987fk0.m29555b(map, "localeMatcher", 2, LV1.f8718d, "best fit");
        String[] strArr = new String[list.size()];
        return str.equals("best fit") ? Arrays.asList(AbstractC9028Gz0.m2844B((String[]) list.toArray(strArr))) : Arrays.asList(AbstractC9028Gz0.m2862T((String[]) list.toArray(strArr)));
    }

    @InterfaceC7539kV
    public String format(double d) throws JSRangeErrorException {
        C8500yQ c8500yQ = this.f26723o;
        try {
            try {
                UFormat uFormat = (UFormat) c8500yQ.f61103b;
                return (!(uFormat instanceof MeasureFormat) || ((MeasureUnit) c8500yQ.f61107f) == null) ? uFormat.format(Double.valueOf(d)) : uFormat.format(new Measure(Double.valueOf(d), (MeasureUnit) c8500yQ.f61107f));
            } catch (RuntimeException unused) {
                return android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag(UtilsKt.DEFAULT_PLACEMENT_LOCALE)).format(d);
            }
        } catch (NumberFormatException unused2) {
            return android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).format(d);
        }
    }

    @InterfaceC7539kV
    public List<Map<String, String>> formatToParts(double d) throws JSRangeErrorException {
        AttributedCharacterIterator formatToCharacterIterator;
        ArrayList arrayList = new ArrayList();
        C8500yQ c8500yQ = this.f26723o;
        try {
            try {
                UFormat uFormat = (UFormat) c8500yQ.f61103b;
                formatToCharacterIterator = (!(uFormat instanceof MeasureFormat) || ((MeasureUnit) c8500yQ.f61107f) == null) ? uFormat.formatToCharacterIterator(Double.valueOf(d)) : uFormat.formatToCharacterIterator(new Measure(Double.valueOf(d), (MeasureUnit) c8500yQ.f61107f));
            } catch (RuntimeException unused) {
                formatToCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag(UtilsKt.DEFAULT_PLACEMENT_LOCALE)).formatToCharacterIterator(Double.valueOf(d));
            }
        } catch (NumberFormatException unused2) {
            formatToCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.getDefault()).formatToCharacterIterator(Double.valueOf(d));
        } catch (Exception unused3) {
            formatToCharacterIterator = android.icu.text.NumberFormat.getInstance(ULocale.forLanguageTag(UtilsKt.DEFAULT_PLACEMENT_LOCALE)).formatToCharacterIterator(Double.valueOf(d));
        }
        StringBuilder sb = new StringBuilder();
        for (char first = formatToCharacterIterator.first(); first != 65535; first = formatToCharacterIterator.next()) {
            sb.append(first);
            if (formatToCharacterIterator.getIndex() + 1 == formatToCharacterIterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = formatToCharacterIterator.getAttributes().keySet().iterator();
                String str = "literal";
                if (it.hasNext()) {
                    AttributedCharacterIterator.Attribute next = it.next();
                    if (next == NumberFormat.Field.SIGN) {
                        str = Double.compare(d, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) >= 0 ? "plusSign" : "minusSign";
                    } else if (next == NumberFormat.Field.INTEGER) {
                        str = Double.isNaN(d) ? "nan" : Double.isInfinite(d) ? "infinity" : "integer";
                    } else if (next == NumberFormat.Field.FRACTION) {
                        str = "fraction";
                    } else if (next == NumberFormat.Field.EXPONENT) {
                        str = "exponentInteger";
                    } else if (next == NumberFormat.Field.EXPONENT_SIGN) {
                        str = "exponentMinusSign";
                    } else if (next == NumberFormat.Field.EXPONENT_SYMBOL) {
                        str = "exponentSeparator";
                    } else if (next == NumberFormat.Field.DECIMAL_SEPARATOR) {
                        str = "decimal";
                    } else if (next == NumberFormat.Field.GROUPING_SEPARATOR) {
                        str = "group";
                    } else if (next == NumberFormat.Field.PERCENT) {
                        str = "percentSign";
                    } else if (next == NumberFormat.Field.PERMILLE) {
                        str = "permilleSign";
                    } else if (next == NumberFormat.Field.CURRENCY) {
                        str = "currency";
                    } else if (next.toString().equals("android.icu.text.NumberFormat$Field(compact)")) {
                        str = "compact";
                    }
                }
                String sb2 = sb.toString();
                sb.setLength(0);
                HashMap hashMap = new HashMap();
                hashMap.put("type", str);
                hashMap.put("value", sb2);
                arrayList.add(hashMap);
            }
        }
        return arrayList;
    }

    @InterfaceC7539kV
    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f26729u.m4980f());
        linkedHashMap.put("numberingSystem", this.f26725q);
        linkedHashMap.put("style", this.f26709a.toString());
        EnumC8682Ao0 enumC8682Ao0 = EnumC8682Ao0.f519c;
        EnumC8682Ao0 enumC8682Ao02 = this.f26709a;
        if (enumC8682Ao02 == enumC8682Ao0) {
            linkedHashMap.put("currency", this.f26710b);
            linkedHashMap.put("currencyDisplay", this.f26711c.toString());
            linkedHashMap.put("currencySign", this.f26712d.toString());
        } else if (enumC8682Ao02 == EnumC8682Ao0.f520d) {
            linkedHashMap.put("unit", this.f26713e);
            linkedHashMap.put("unitDisplay", this.f26714f.toString());
        }
        int i = this.f26716h;
        if (i != -1) {
            linkedHashMap.put("minimumIntegerDigits", Integer.valueOf(i));
        }
        int i2 = this.f26721m;
        if (i2 == 1) {
            int i3 = this.f26720l;
            if (i3 != -1) {
                linkedHashMap.put("maximumSignificantDigits", Integer.valueOf(i3));
            }
            int i4 = this.f26719k;
            if (i4 != -1) {
                linkedHashMap.put("minimumSignificantDigits", Integer.valueOf(i4));
            }
        } else if (i2 == 2) {
            int i5 = this.f26717i;
            if (i5 != -1) {
                linkedHashMap.put("minimumFractionDigits", Integer.valueOf(i5));
            }
            int i6 = this.f26718j;
            if (i6 != -1) {
                linkedHashMap.put("maximumFractionDigits", Integer.valueOf(i6));
            }
        }
        linkedHashMap.put("useGrouping", Boolean.valueOf(this.f26715g));
        linkedHashMap.put("notation", this.f26726r.toString());
        if (this.f26726r == EnumC14098yo0.f61425c) {
            linkedHashMap.put("compactDisplay", this.f26727s.toString());
        }
        linkedHashMap.put("signDisplay", this.f26722n.toString());
        return linkedHashMap;
    }
}
