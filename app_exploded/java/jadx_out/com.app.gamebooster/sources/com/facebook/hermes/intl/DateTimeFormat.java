package com.facebook.hermes.intl;

import android.icu.text.DateFormat;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.text.AttributedCharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC9028Gz0;
import p000.C10987fk0;
import p000.EnumC11488io0;
import p000.EnumC11651jo0;
import p000.EnumC11814ko0;
import p000.EnumC12140mo0;
import p000.EnumC12303no0;
import p000.EnumC12469oo0;
import p000.EnumC12632po0;
import p000.EnumC12795qo0;
import p000.EnumC12958ro0;
import p000.EnumC13121so0;
import p000.EnumC13284to0;
import p000.EnumC13447uo0;
import p000.InterfaceC7539kV;
import p000.LV1;
import p000.NQ0;
import p000.Q71;

@InterfaceC7539kV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class DateTimeFormat {

    /* renamed from: a */
    public final Q71 f26687a;

    /* renamed from: b */
    public final NQ0 f26688b;

    /* renamed from: c */
    public final NQ0 f26689c;

    /* renamed from: d */
    public final boolean f26690d;

    /* renamed from: e */
    public final String f26691e;

    /* renamed from: f */
    public final boolean f26692f;

    /* renamed from: g */
    public final String f26693g;

    /* renamed from: h */
    public final Object f26694h;

    /* renamed from: i */
    public final EnumC12303no0 f26695i;

    /* renamed from: j */
    public final EnumC13284to0 f26696j;

    /* renamed from: k */
    public final EnumC11814ko0 f26697k;

    /* renamed from: l */
    public final EnumC13447uo0 f26698l;

    /* renamed from: m */
    public final EnumC12632po0 f26699m;

    /* renamed from: n */
    public final EnumC11651jo0 f26700n;

    /* renamed from: o */
    public final EnumC12140mo0 f26701o;

    /* renamed from: p */
    public final EnumC12469oo0 f26702p;

    /* renamed from: q */
    public final EnumC12795qo0 f26703q;

    /* renamed from: r */
    public final EnumC13121so0 f26704r;

    /* renamed from: s */
    public final EnumC11488io0 f26705s;

    /* renamed from: t */
    public final EnumC12958ro0 f26706t;

    /* renamed from: u */
    public final String f26707u;

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0082, code lost:
    
        if ((p000.AbstractC13032sC2.m34175b(r43, "timeStyle") instanceof p000.C9514Pz0) == false) goto L24;
     */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.hermes.intl.DateTimeFormat, java.lang.Object] */
    @p000.InterfaceC7539kV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DateTimeFormat(java.util.List<java.lang.String> r42, java.util.Map<java.lang.String, java.lang.Object> r43) throws com.facebook.hermes.intl.JSRangeErrorException {
        /*
            Method dump skipped, instructions count: 1873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.hermes.intl.DateTimeFormat.<init>(java.util.List, java.util.Map):void");
    }

    /* renamed from: a */
    public static String m16108a(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt < 'A' || charAt > 'Z') {
                sb.append(charAt);
            } else {
                sb.append((char) (charAt + ' '));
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
        return ((DateFormat) this.f26687a.f12243a).format(new Date((long) d));
    }

    @InterfaceC7539kV
    public List<Map<String, String>> formatToParts(double d) throws JSRangeErrorException {
        ArrayList arrayList = new ArrayList();
        AttributedCharacterIterator formatToCharacterIterator = ((DateFormat) this.f26687a.f12243a).formatToCharacterIterator(Double.valueOf(d));
        StringBuilder sb = new StringBuilder();
        for (char first = formatToCharacterIterator.first(); first != 65535; first = formatToCharacterIterator.next()) {
            sb.append(first);
            if (formatToCharacterIterator.getIndex() + 1 == formatToCharacterIterator.getRunLimit()) {
                Iterator<AttributedCharacterIterator.Attribute> it = formatToCharacterIterator.getAttributes().keySet().iterator();
                String str = "literal";
                if (it.hasNext()) {
                    AttributedCharacterIterator.Attribute next = it.next();
                    String sb2 = sb.toString();
                    if (next == DateFormat.Field.DAY_OF_WEEK) {
                        str = "weekday";
                    } else if (next == DateFormat.Field.ERA) {
                        str = "era";
                    } else if (next == DateFormat.Field.YEAR) {
                        try {
                            Double.parseDouble(sb2);
                            str = "year";
                        } catch (NumberFormatException unused) {
                            str = "yearName";
                        }
                    } else if (next == DateFormat.Field.MONTH) {
                        str = "month";
                    } else if (next == DateFormat.Field.DAY_OF_MONTH) {
                        str = "day";
                    } else if (next == DateFormat.Field.HOUR0 || next == DateFormat.Field.HOUR1 || next == DateFormat.Field.HOUR_OF_DAY0 || next == DateFormat.Field.HOUR_OF_DAY1) {
                        str = "hour";
                    } else if (next == DateFormat.Field.MINUTE) {
                        str = "minute";
                    } else if (next == DateFormat.Field.SECOND) {
                        str = "second";
                    } else if (next == DateFormat.Field.TIME_ZONE) {
                        str = "timeZoneName";
                    } else if (next == DateFormat.Field.AM_PM) {
                        str = "dayPeriod";
                    } else if (next.toString().equals("android.icu.text.DateFormat$Field(related year)")) {
                        str = "relatedYear";
                    }
                }
                String sb3 = sb.toString();
                sb.setLength(0);
                HashMap hashMap = new HashMap();
                hashMap.put("type", str);
                hashMap.put("value", sb3);
                arrayList.add(hashMap);
            }
        }
        return arrayList;
    }

    @InterfaceC7539kV
    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f26689c.m4980f());
        linkedHashMap.put("numberingSystem", this.f26693g);
        linkedHashMap.put("calendar", this.f26691e);
        linkedHashMap.put(RemoteConfigConstants.RequestFieldKey.TIME_ZONE, this.f26707u);
        EnumC12303no0 enumC12303no0 = EnumC12303no0.f53460e;
        EnumC12303no0 enumC12303no02 = this.f26695i;
        if (enumC12303no02 != enumC12303no0) {
            linkedHashMap.put("hourCycle", enumC12303no02.toString());
            EnumC12303no0 enumC12303no03 = EnumC12303no0.f53456a;
            EnumC12303no0 enumC12303no04 = this.f26695i;
            if (enumC12303no04 == enumC12303no03 || enumC12303no04 == EnumC12303no0.f53457b) {
                linkedHashMap.put("hour12", Boolean.TRUE);
            } else {
                linkedHashMap.put("hour12", Boolean.FALSE);
            }
        }
        EnumC13284to0 enumC13284to0 = EnumC13284to0.f58006a;
        EnumC13284to0 enumC13284to02 = this.f26696j;
        if (enumC13284to02 != enumC13284to0) {
            linkedHashMap.put("weekday", enumC13284to02.toString());
        }
        EnumC11814ko0 enumC11814ko0 = EnumC11814ko0.f51149a;
        EnumC11814ko0 enumC11814ko02 = this.f26697k;
        if (enumC11814ko02 != enumC11814ko0) {
            linkedHashMap.put("era", enumC11814ko02.toString());
        }
        EnumC13447uo0 enumC13447uo0 = EnumC13447uo0.f58658a;
        EnumC13447uo0 enumC13447uo02 = this.f26698l;
        if (enumC13447uo02 != enumC13447uo0) {
            linkedHashMap.put("year", enumC13447uo02.toString());
        }
        EnumC12632po0 enumC12632po0 = EnumC12632po0.f55106a;
        EnumC12632po0 enumC12632po02 = this.f26699m;
        if (enumC12632po02 != enumC12632po0) {
            linkedHashMap.put("month", enumC12632po02.toString());
        }
        EnumC11651jo0 enumC11651jo0 = EnumC11651jo0.f50367a;
        EnumC11651jo0 enumC11651jo02 = this.f26700n;
        if (enumC11651jo02 != enumC11651jo0) {
            linkedHashMap.put("day", enumC11651jo02.toString());
        }
        EnumC12140mo0 enumC12140mo0 = EnumC12140mo0.f52753a;
        EnumC12140mo0 enumC12140mo02 = this.f26701o;
        if (enumC12140mo02 != enumC12140mo0) {
            linkedHashMap.put("hour", enumC12140mo02.toString());
        }
        EnumC12469oo0 enumC12469oo0 = EnumC12469oo0.f54279a;
        EnumC12469oo0 enumC12469oo02 = this.f26702p;
        if (enumC12469oo02 != enumC12469oo0) {
            linkedHashMap.put("minute", enumC12469oo02.toString());
        }
        EnumC12795qo0 enumC12795qo0 = EnumC12795qo0.f55777a;
        EnumC12795qo0 enumC12795qo02 = this.f26703q;
        if (enumC12795qo02 != enumC12795qo0) {
            linkedHashMap.put("second", enumC12795qo02.toString());
        }
        EnumC13121so0 enumC13121so0 = EnumC13121so0.f57229a;
        EnumC13121so0 enumC13121so02 = this.f26704r;
        if (enumC13121so02 != enumC13121so0) {
            linkedHashMap.put("timeZoneName", enumC13121so02.toString());
        }
        EnumC11488io0 enumC11488io0 = EnumC11488io0.f49538a;
        EnumC11488io0 enumC11488io02 = this.f26705s;
        if (enumC11488io02 != enumC11488io0) {
            linkedHashMap.put("dateStyle", enumC11488io02.toString());
        }
        EnumC12958ro0 enumC12958ro0 = EnumC12958ro0.f56470a;
        EnumC12958ro0 enumC12958ro02 = this.f26706t;
        if (enumC12958ro02 != enumC12958ro0) {
            linkedHashMap.put("timeStyle", enumC12958ro02.toString());
        }
        return linkedHashMap;
    }
}
