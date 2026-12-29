package p000;

import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.BillingResult;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: vk */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract /* synthetic */ class AbstractC8323vk {
    /* renamed from: a */
    public static int m35190a(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    /* renamed from: b */
    public static int m35191b(int i, int i2, long j) {
        return i2 - (Long.numberOfLeadingZeros(j) * i);
    }

    /* renamed from: c */
    public static int m35192c(MH1 mh1, int i, int i2) {
        return (Integer.hashCode(mh1.f9269a) + i) * i2;
    }

    /* renamed from: d */
    public static C13167t31 m35193d(C6548fC c6548fC) {
        C13167t31 c13167t31 = new C13167t31();
        c6548fC.m29358j0(c13167t31);
        return c13167t31;
    }

    /* renamed from: e */
    public static BillingResult m35194e(int i, String str) {
        BillingResult.Builder newBuilder = BillingResult.newBuilder();
        newBuilder.setResponseCode(i);
        newBuilder.setDebugMessage(str);
        return newBuilder.build();
    }

    /* renamed from: f */
    public static FieldDescriptor m35195f(int i, FieldDescriptor.Builder builder) {
        return builder.withProperty(AtProtobuf.builder().tag(i).build()).build();
    }

    /* renamed from: g */
    public static Object m35196g(int i, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i);
    }

    /* renamed from: h */
    public static Object m35197h(int i, List list) {
        return list.get(list.size() - i);
    }

    /* renamed from: i */
    public static String m35198i(int i, String str) {
        return i + str;
    }

    /* renamed from: j */
    public static String m35199j(JF1 jf1, Class cls, StringBuilder sb) {
        sb.append(jf1.mo3768b(cls));
        return sb.toString();
    }

    /* renamed from: k */
    public static String m35200k(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    /* renamed from: l */
    public static String m35201l(Object obj, String str) {
        return str + obj;
    }

    /* renamed from: m */
    public static String m35202m(String str, String str2) {
        return str + str2;
    }

    /* renamed from: n */
    public static String m35203n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: o */
    public static String m35204o(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: p */
    public static StringBuilder m35205p(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    /* renamed from: q */
    public static StringBuilder m35206q(String str, String str2, String str3, int i, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    /* renamed from: r */
    public static void m35207r(int i, C6548fC c6548fC, C0039Ab c0039Ab, C6548fC c6548fC2, C6734i3 c6734i3) {
        C90.m1064P(c6548fC, Integer.valueOf(i), c0039Ab);
        C90.m1070V(c6548fC2, c6734i3);
    }

    /* renamed from: s */
    public static void m35208s(int i, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i);
        sb.append(str3);
    }

    /* renamed from: t */
    public static void m35209t(int i, HashMap hashMap, String str, int i2, String str2) {
        hashMap.put(str, Integer.valueOf(i));
        hashMap.put(str2, Integer.valueOf(i2));
    }

    /* renamed from: u */
    public static void m35210u(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    /* renamed from: v */
    public static void m35211v(HashMap hashMap, String str, Integer num, int i, String str2) {
        hashMap.put(str, num);
        hashMap.put(str2, Integer.valueOf(i));
    }

    /* renamed from: w */
    public static String m35212w(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: x */
    public static /* synthetic */ String m35213x(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    /* renamed from: y */
    public static /* synthetic */ String m35214y(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "SYNTHESIZED" : "DELEGATION" : "FAKE_OVERRIDE" : "DECLARATION";
    }

    /* renamed from: z */
    public static /* synthetic */ String m35215z(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "MEMORY_CACHE" : "RESOURCE_DISK_CACHE" : "DATA_DISK_CACHE" : "REMOTE" : "LOCAL";
    }
}
