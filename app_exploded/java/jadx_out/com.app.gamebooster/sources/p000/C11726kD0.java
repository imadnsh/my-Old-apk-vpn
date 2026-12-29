package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.apache.commons.p027io.FilenameUtils;

/* renamed from: kD0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11726kD0 implements InterfaceC12681q41 {

    /* renamed from: d */
    public static final List f50693d;

    /* renamed from: a */
    public final String[] f50694a;

    /* renamed from: b */
    public final Set f50695b;

    /* renamed from: c */
    public final ArrayList f50696c;

    static {
        String m34802X0 = AbstractC8207tz.m34802X0(Uv2.m7484S('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List m7484S = Uv2.m7484S(AbstractC0804Lz.m4593j(m34802X0, "/Any"), AbstractC0804Lz.m4593j(m34802X0, "/Nothing"), AbstractC0804Lz.m4593j(m34802X0, "/Unit"), AbstractC0804Lz.m4593j(m34802X0, "/Throwable"), AbstractC0804Lz.m4593j(m34802X0, "/Number"), AbstractC0804Lz.m4593j(m34802X0, "/Byte"), AbstractC0804Lz.m4593j(m34802X0, "/Double"), AbstractC0804Lz.m4593j(m34802X0, "/Float"), AbstractC0804Lz.m4593j(m34802X0, "/Int"), AbstractC0804Lz.m4593j(m34802X0, "/Long"), AbstractC0804Lz.m4593j(m34802X0, "/Short"), AbstractC0804Lz.m4593j(m34802X0, "/Boolean"), AbstractC0804Lz.m4593j(m34802X0, "/Char"), AbstractC0804Lz.m4593j(m34802X0, "/CharSequence"), AbstractC0804Lz.m4593j(m34802X0, "/String"), AbstractC0804Lz.m4593j(m34802X0, "/Comparable"), AbstractC0804Lz.m4593j(m34802X0, "/Enum"), AbstractC0804Lz.m4593j(m34802X0, "/Array"), AbstractC0804Lz.m4593j(m34802X0, "/ByteArray"), AbstractC0804Lz.m4593j(m34802X0, "/DoubleArray"), AbstractC0804Lz.m4593j(m34802X0, "/FloatArray"), AbstractC0804Lz.m4593j(m34802X0, "/IntArray"), AbstractC0804Lz.m4593j(m34802X0, "/LongArray"), AbstractC0804Lz.m4593j(m34802X0, "/ShortArray"), AbstractC0804Lz.m4593j(m34802X0, "/BooleanArray"), AbstractC0804Lz.m4593j(m34802X0, "/CharArray"), AbstractC0804Lz.m4593j(m34802X0, "/Cloneable"), AbstractC0804Lz.m4593j(m34802X0, "/Annotation"), AbstractC0804Lz.m4593j(m34802X0, "/collections/Iterable"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableIterable"), AbstractC0804Lz.m4593j(m34802X0, "/collections/Collection"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableCollection"), AbstractC0804Lz.m4593j(m34802X0, "/collections/List"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableList"), AbstractC0804Lz.m4593j(m34802X0, "/collections/Set"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableSet"), AbstractC0804Lz.m4593j(m34802X0, "/collections/Map"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableMap"), AbstractC0804Lz.m4593j(m34802X0, "/collections/Map.Entry"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableMap.MutableEntry"), AbstractC0804Lz.m4593j(m34802X0, "/collections/Iterator"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableIterator"), AbstractC0804Lz.m4593j(m34802X0, "/collections/ListIterator"), AbstractC0804Lz.m4593j(m34802X0, "/collections/MutableListIterator"));
        f50693d = m7484S;
        C7755ni m34830z1 = AbstractC8207tz.m34830z1(m7484S);
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(m34830z1, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator it = m34830z1.iterator();
        while (true) {
            C0363FX c0363fx = (C0363FX) it;
            if (!c0363fx.f4295b.hasNext()) {
                return;
            }
            C9018Gu0 c9018Gu0 = (C9018Gu0) c0363fx.next();
            linkedHashMap.put((String) c9018Gu0.f5344b, Integer.valueOf(c9018Gu0.f5343a));
        }
    }

    public C11726kD0(DD0 dd0, String[] strArr) {
        AbstractC10379bz0.m10865q(strArr, "strings");
        List list = dd0.f2529c;
        Set m34829y1 = list.isEmpty() ? C13972y00.f60869a : AbstractC8207tz.m34829y1(list);
        List<CD0> list2 = dd0.f2528b;
        AbstractC10379bz0.m10864p(list2, "getRecordList(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (CD0 cd0 : list2) {
            int i = cd0.f1738c;
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(cd0);
            }
        }
        arrayList.trimToSize();
        this.f50694a = strArr;
        this.f50695b = m34829y1;
        this.f50696c = arrayList;
    }

    @Override // p000.InterfaceC12681q41
    public final String getString(int i) {
        String str;
        CD0 cd0 = (CD0) this.f50696c.get(i);
        int i2 = cd0.f1737b;
        if ((i2 & 4) == 4) {
            Object obj = cd0.f1740e;
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                AbstractC8331vs abstractC8331vs = (AbstractC8331vs) obj;
                String m35230s = abstractC8331vs.m35230s();
                if (abstractC8331vs.mo3448l()) {
                    cd0.f1740e = m35230s;
                }
                str = m35230s;
            }
        } else {
            if ((i2 & 2) == 2) {
                List list = f50693d;
                int size = list.size();
                int i3 = cd0.f1739d;
                if (i3 >= 0 && i3 < size) {
                    str = (String) list.get(i3);
                }
            }
            str = this.f50694a[i];
        }
        if (cd0.f1742g.size() >= 2) {
            List list2 = cd0.f1742g;
            AbstractC10379bz0.m10862n(list2);
            Integer num = (Integer) list2.get(0);
            Integer num2 = (Integer) list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= str.length()) {
                str = str.substring(num.intValue(), num2.intValue());
                AbstractC10379bz0.m10864p(str, "substring(...)");
            }
        }
        if (cd0.f1744i.size() >= 2) {
            List list3 = cd0.f1744i;
            AbstractC10379bz0.m10862n(list3);
            Integer num3 = (Integer) list3.get(0);
            Integer num4 = (Integer) list3.get(1);
            AbstractC10379bz0.m10862n(str);
            str = E12.m1731r0(str, (char) num3.intValue(), (char) num4.intValue());
        }
        BD0 bd0 = cd0.f1741f;
        if (bd0 == null) {
            bd0 = BD0.NONE;
        }
        int ordinal = bd0.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                AbstractC10379bz0.m10862n(str);
                str = E12.m1731r0(str, '$', FilenameUtils.EXTENSION_SEPARATOR);
            } else {
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (str.length() >= 2) {
                    str = str.substring(1, str.length() - 1);
                    AbstractC10379bz0.m10864p(str, "substring(...)");
                }
                str = E12.m1731r0(str, '$', FilenameUtils.EXTENSION_SEPARATOR);
            }
        }
        AbstractC10379bz0.m10862n(str);
        return str;
    }

    @Override // p000.InterfaceC12681q41
    /* renamed from: o */
    public final boolean mo10613o(int i) {
        return this.f50695b.contains(Integer.valueOf(i));
    }

    @Override // p000.InterfaceC12681q41
    /* renamed from: r */
    public final String mo10614r(int i) {
        return getString(i);
    }
}
