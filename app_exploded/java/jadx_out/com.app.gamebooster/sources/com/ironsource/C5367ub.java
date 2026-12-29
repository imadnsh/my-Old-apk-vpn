package com.ironsource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.C12994s00;
import p000.Uv2;

/* renamed from: com.ironsource.ub */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5367ub {

    /* renamed from: a */
    private final String f38001a;

    /* renamed from: b */
    private final int f38002b;

    public C5367ub(String str, int i) {
        this.f38001a = str;
        this.f38002b = i;
    }

    /* renamed from: b */
    private final String m24394b() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        AbstractC10379bz0.m10862n(stackTrace);
        return String.format("%s %s", Arrays.copyOf(new Object[]{m24393a(stackTrace, 4), m24395b(stackTrace, 4)}, 2));
    }

    /* renamed from: a */
    public final int m24396a() {
        return this.f38002b;
    }

    /* renamed from: c */
    public final String m24397c() {
        String str = this.f38001a;
        return (str == null || str.length() == 0) ? m24394b() : AbstractC8323vk.m35212w(m24394b(), " - ", this.f38001a);
    }

    /* renamed from: a */
    private final String m24393a(StackTraceElement[] stackTraceElementArr, int i) {
        List list;
        List list2;
        List list3;
        if (stackTraceElementArr.length <= i) {
            return "";
        }
        String className = stackTraceElementArr[i].getClassName();
        AbstractC10379bz0.m10864p(className, "getClassName(...)");
        Pattern compile = Pattern.compile("\\.");
        AbstractC10379bz0.m10864p(compile, "compile(...)");
        AbstractC13814x12.m35610V0(0);
        Matcher matcher = compile.matcher(className);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int i2 = 0;
            do {
                arrayList.add(className.subSequence(i2, matcher.start()).toString());
                i2 = matcher.end();
            } while (matcher.find());
            arrayList.add(className.subSequence(i2, className.length()).toString());
            list = arrayList;
        } else {
            list = Uv2.m7483R(className.toString());
        }
        boolean isEmpty = list.isEmpty();
        List list4 = C12994s00.f56619a;
        if (!isEmpty) {
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    list2 = AbstractC8207tz.m34820p1(list, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        list2 = list4;
        String str = ((String[]) list2.toArray(new String[0]))[r7.length - 1];
        if (!AbstractC13814x12.m35631y0(str, "$", false)) {
            return str;
        }
        Pattern compile2 = Pattern.compile("\\$");
        AbstractC10379bz0.m10864p(compile2, "compile(...)");
        AbstractC13814x12.m35610V0(0);
        Matcher matcher2 = compile2.matcher(str);
        if (matcher2.find()) {
            ArrayList arrayList2 = new ArrayList(10);
            int i3 = 0;
            do {
                arrayList2.add(str.subSequence(i3, matcher2.start()).toString());
                i3 = matcher2.end();
            } while (matcher2.find());
            arrayList2.add(str.subSequence(i3, str.length()).toString());
            list3 = arrayList2;
        } else {
            list3 = Uv2.m7483R(str.toString());
        }
        if (!list3.isEmpty()) {
            ListIterator listIterator2 = list3.listIterator(list3.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                if (((String) listIterator2.previous()).length() != 0) {
                    list4 = AbstractC8207tz.m34820p1(list3, listIterator2.nextIndex() + 1);
                    break;
                }
            }
        }
        return ((String[]) list4.toArray(new String[0]))[0];
    }

    /* renamed from: b */
    private final String m24395b(StackTraceElement[] stackTraceElementArr, int i) {
        List list;
        List list2;
        int i2;
        List list3;
        List list4;
        if (stackTraceElementArr.length > i) {
            String className = stackTraceElementArr[i].getClassName();
            AbstractC10379bz0.m10864p(className, "getClassName(...)");
            Pattern compile = Pattern.compile("\\.");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            AbstractC13814x12.m35610V0(0);
            Matcher matcher = compile.matcher(className);
            if (matcher.find()) {
                ArrayList arrayList = new ArrayList(10);
                int i3 = 0;
                do {
                    arrayList.add(className.subSequence(i3, matcher.start()).toString());
                    i3 = matcher.end();
                } while (matcher.find());
                arrayList.add(className.subSequence(i3, className.length()).toString());
                list = arrayList;
            } else {
                list = Uv2.m7483R(className.toString());
            }
            boolean isEmpty = list.isEmpty();
            List list5 = C12994s00.f56619a;
            if (!isEmpty) {
                ListIterator listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        list2 = AbstractC8207tz.m34820p1(list, listIterator.nextIndex() + 1);
                        break;
                    }
                }
            }
            list2 = list5;
            String[] strArr = (String[]) list2.toArray(new String[0]);
            String str = strArr[strArr.length - 1];
            if (AbstractC13814x12.m35631y0(str, "$", false)) {
                Pattern compile2 = Pattern.compile("\\$");
                AbstractC10379bz0.m10864p(compile2, "compile(...)");
                AbstractC13814x12.m35610V0(0);
                Matcher matcher2 = compile2.matcher(str);
                if (matcher2.find()) {
                    ArrayList arrayList2 = new ArrayList(10);
                    int i4 = 0;
                    do {
                        arrayList2.add(str.subSequence(i4, matcher2.start()).toString());
                        i4 = matcher2.end();
                    } while (matcher2.find());
                    arrayList2.add(str.subSequence(i4, str.length()).toString());
                    list4 = arrayList2;
                } else {
                    list4 = Uv2.m7483R(str.toString());
                }
                if (!list4.isEmpty()) {
                    ListIterator listIterator2 = list4.listIterator(list4.size());
                    while (true) {
                        if (!listIterator2.hasPrevious()) {
                            break;
                        }
                        if (((String) listIterator2.previous()).length() != 0) {
                            list5 = AbstractC8207tz.m34820p1(list4, listIterator2.nextIndex() + 1);
                            break;
                        }
                    }
                }
                return AbstractC8323vk.m35212w(((String[]) list5.toArray(new String[0]))[1], ".", stackTraceElementArr[i].getMethodName());
            }
            String methodName = stackTraceElementArr[i].getMethodName();
            AbstractC10379bz0.m10864p(methodName, "getMethodName(...)");
            if (AbstractC13814x12.m35631y0(methodName, "$", false) && stackTraceElementArr.length > (i2 = i + 1)) {
                String className2 = stackTraceElementArr[i2].getClassName();
                AbstractC10379bz0.m10864p(className2, "getClassName(...)");
                Pattern compile3 = Pattern.compile("\\$");
                AbstractC10379bz0.m10864p(compile3, "compile(...)");
                AbstractC13814x12.m35610V0(0);
                Matcher matcher3 = compile3.matcher(className2);
                if (matcher3.find()) {
                    ArrayList arrayList3 = new ArrayList(10);
                    int i5 = 0;
                    do {
                        arrayList3.add(className2.subSequence(i5, matcher3.start()).toString());
                        i5 = matcher3.end();
                    } while (matcher3.find());
                    arrayList3.add(className2.subSequence(i5, className2.length()).toString());
                    list3 = arrayList3;
                } else {
                    list3 = Uv2.m7483R(className2.toString());
                }
                if (!list3.isEmpty()) {
                    ListIterator listIterator3 = list3.listIterator(list3.size());
                    while (true) {
                        if (!listIterator3.hasPrevious()) {
                            break;
                        }
                        if (((String) listIterator3.previous()).length() != 0) {
                            list5 = AbstractC8207tz.m34820p1(list3, listIterator3.nextIndex() + 1);
                            break;
                        }
                    }
                }
                String[] strArr2 = (String[]) list5.toArray(new String[0]);
                if (strArr2.length > 1) {
                    return AbstractC8323vk.m35212w(strArr2[1], ".", stackTraceElementArr[i2].getMethodName());
                }
                String methodName2 = stackTraceElementArr[i2].getMethodName();
                AbstractC10379bz0.m10862n(methodName2);
                return methodName2;
            }
            String methodName3 = stackTraceElementArr[i].getMethodName();
            AbstractC10379bz0.m10864p(methodName3, "getMethodName(...)");
            return methodName3;
        }
        return "";
    }
}
