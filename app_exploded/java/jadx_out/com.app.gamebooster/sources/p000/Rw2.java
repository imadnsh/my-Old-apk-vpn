package p000;

import android.content.Context;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import com.speedchecker.android.sdk.Models.Config.Config;
import com.speedchecker.android.sdk.Models.Passive.PCellInfo;
import com.speedchecker.android.sdk.Models.Passive.PState;
import com.speedchecker.android.sdk.Public.EDebug;
import io.sentry.android.core.RunnableC6909J0;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Rw2 implements Pw2 {

    /* renamed from: a */
    public final /* synthetic */ int f13535a;

    /* renamed from: b */
    public Object f13536b;

    /* renamed from: c */
    public volatile long f13537c;

    /* renamed from: d */
    public HandlerThread f13538d;

    /* renamed from: e */
    public HashMap f13539e;

    public /* synthetic */ Rw2(int i) {
        this.f13535a = i;
    }

    /* renamed from: c */
    public static void m6504c(Rw2 rw2, My2 my2, PState pState) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        my2.f9802w = pState.tNetworkType;
        int i20 = pState.tCallState;
        my2.f9801v = i20;
        if (i20 == Integer.MAX_VALUE) {
            my2.f9801v = pState.lCallState;
        }
        int i21 = pState.tDataState;
        my2.f9800u = i21;
        if (i21 == Integer.MAX_VALUE) {
            my2.f9800u = pState.lDataConnection;
        }
        C10381bz2.m10882t().getClass();
        if (C10381bz2.m10887y().intValue() != pState.subscriptionId && my2.f9801v == 2) {
            my2.f9801v = 0;
        }
        int i22 = my2.f9800u;
        if (i22 == Integer.MAX_VALUE || (i = my2.f9802w) == Integer.MAX_VALUE || (i2 = my2.f9801v) == Integer.MAX_VALUE) {
            return;
        }
        int i23 = pState.tCellID;
        my2.f9803x = i23;
        my2.f9804y = pState.tChNumber;
        int i24 = my2.f9778A;
        if (i24 != -1 && i23 != -1 && i23 != i24 && i2 != 0 && i22 != 2 && my2.f9779B == i && Sw2.m6855t(i)) {
            my2.f9780a++;
        }
        int i25 = my2.f9805z;
        if (i25 != Integer.MAX_VALUE && (i17 = my2.f9804y) != Integer.MAX_VALUE && i25 == i17 && (i18 = my2.f9778A) != -1 && (i19 = my2.f9803x) != -1 && i19 != i18 && my2.f9801v != 0 && my2.f9800u != 2) {
            int i26 = my2.f9779B;
            int i27 = my2.f9802w;
            if (i26 == i27 && Sw2.m6816A(i27)) {
                my2.f9781b++;
            }
        }
        int i28 = my2.f9805z;
        if (i28 != Integer.MAX_VALUE && (i14 = my2.f9804y) != Integer.MAX_VALUE && i28 == i14 && (i15 = my2.f9778A) != -1 && (i16 = my2.f9803x) != -1 && i16 != i15 && my2.f9801v != 0 && my2.f9800u != 2) {
            int i29 = my2.f9779B;
            int i30 = my2.f9802w;
            if (i29 == i30 && Sw2.m6823H(i30)) {
                my2.f9782c++;
            }
        }
        int i31 = my2.f9778A;
        if (i31 != -1 && (i13 = my2.f9803x) != -1 && i13 != i31) {
            int i32 = my2.f9779B;
            int i33 = my2.f9802w;
            if (i32 == i33 && Sw2.m6855t(i33) && my2.f9801v == 0 && my2.f9800u == 2) {
                my2.f9783d++;
            }
        }
        int i34 = my2.f9805z;
        if (i34 != Integer.MAX_VALUE && (i10 = my2.f9804y) != Integer.MAX_VALUE && i34 == i10 && (i11 = my2.f9778A) != -1 && (i12 = my2.f9803x) != -1 && i12 != i11 && my2.f9801v == 0 && my2.f9800u == 2) {
            int i35 = my2.f9779B;
            int i36 = my2.f9802w;
            if (i35 == i36 && Sw2.m6816A(i36)) {
                my2.f9784e++;
            }
        }
        int i37 = my2.f9805z;
        if (i37 != Integer.MAX_VALUE && (i7 = my2.f9804y) != Integer.MAX_VALUE && i37 == i7 && (i8 = my2.f9778A) != -1 && (i9 = my2.f9803x) != -1 && i9 != i8 && my2.f9801v == 0 && my2.f9800u == 2) {
            int i38 = my2.f9779B;
            int i39 = my2.f9802w;
            if (i38 == i39 && Sw2.m6823H(i39)) {
                my2.f9785f++;
            }
        }
        int i40 = my2.f9805z;
        if (i40 != Integer.MAX_VALUE && (i6 = my2.f9804y) != Integer.MAX_VALUE && i40 != i6 && my2.f9801v != 0 && my2.f9800u != 2) {
            int i41 = my2.f9779B;
            int i42 = my2.f9802w;
            if (i41 == i42 && Sw2.m6816A(i42)) {
                my2.f9786g++;
            }
        }
        int i43 = my2.f9805z;
        if (i43 != Integer.MAX_VALUE && (i5 = my2.f9804y) != Integer.MAX_VALUE && i43 != i5 && my2.f9801v != 0 && my2.f9800u != 2) {
            int i44 = my2.f9779B;
            int i45 = my2.f9802w;
            if (i44 == i45 && Sw2.m6823H(i45)) {
                my2.f9787h++;
            }
        }
        int i46 = my2.f9805z;
        if (i46 != Integer.MAX_VALUE && (i4 = my2.f9804y) != Integer.MAX_VALUE && i46 != i4 && my2.f9801v == 0 && my2.f9800u == 2) {
            int i47 = my2.f9779B;
            int i48 = my2.f9802w;
            if (i47 == i48 && Sw2.m6816A(i48)) {
                my2.f9788i++;
            }
        }
        int i49 = my2.f9805z;
        if (i49 != Integer.MAX_VALUE && (i3 = my2.f9804y) != Integer.MAX_VALUE && i49 != i3 && my2.f9801v == 0 && my2.f9800u == 2) {
            int i50 = my2.f9779B;
            int i51 = my2.f9802w;
            if (i50 == i51 && Sw2.m6823H(i51)) {
                my2.f9789j++;
            }
        }
        if (Sw2.m6855t(my2.f9779B) && Sw2.m6816A(my2.f9802w) && my2.f9801v != 0 && my2.f9800u != 2) {
            my2.f9790k++;
        }
        if (Sw2.m6855t(my2.f9802w) && Sw2.m6816A(my2.f9779B) && my2.f9801v != 0 && my2.f9800u != 2) {
            my2.f9791l++;
        }
        if (Sw2.m6823H(my2.f9779B) && Sw2.m6855t(my2.f9802w) && my2.f9801v != 0 && my2.f9800u != 2) {
            my2.f9792m++;
        }
        if (Sw2.m6823H(my2.f9779B) && Sw2.m6816A(my2.f9802w) && my2.f9801v != 0 && my2.f9800u != 2) {
            my2.f9793n++;
        }
        if (Sw2.m6855t(my2.f9779B) && Sw2.m6816A(my2.f9802w) && my2.f9801v == 0 && my2.f9800u == 2) {
            my2.f9794o++;
        }
        if (Sw2.m6855t(my2.f9779B) && Sw2.m6823H(my2.f9802w) && my2.f9801v == 0 && my2.f9800u == 2) {
            my2.f9795p++;
        }
        if (Sw2.m6816A(my2.f9779B) && Sw2.m6855t(my2.f9802w) && my2.f9801v == 0 && my2.f9800u == 2) {
            my2.f9796q++;
        }
        if (Sw2.m6823H(my2.f9802w) && Sw2.m6816A(my2.f9779B) && my2.f9801v == 0 && my2.f9800u == 2) {
            my2.f9797r++;
        }
        if (Sw2.m6823H(my2.f9779B) && Sw2.m6855t(my2.f9802w) && my2.f9801v == 0 && my2.f9800u == 2) {
            my2.f9798s++;
        }
        if (Sw2.m6823H(my2.f9779B) && Sw2.m6816A(my2.f9802w) && my2.f9801v == 0 && my2.f9800u == 2) {
            my2.f9799t++;
        }
        my2.f9779B = my2.f9802w;
        int i52 = my2.f9804y;
        if (i52 != Integer.MAX_VALUE) {
            my2.f9805z = i52;
        }
        int i53 = my2.f9803x;
        if (i53 != -1) {
            my2.f9778A = i53;
        }
    }

    /* renamed from: d */
    public static void m6505d(List list, SparseIntArray sparseIntArray) {
        int intValue;
        PCellInfo servingCellInfo = PCellInfo.getServingCellInfo(list);
        List<PCellInfo> neighborCellInfoList = PCellInfo.getNeighborCellInfoList(list);
        if (neighborCellInfoList == null || servingCellInfo == null) {
            return;
        }
        int intValue2 = servingCellInfo.getGsmRssi() != null ? servingCellInfo.getGsmRssi().intValue() : servingCellInfo.getWcdmaRscp() != null ? servingCellInfo.getWcdmaRscp().intValue() : servingCellInfo.getLteRsrp() != null ? servingCellInfo.getLteRsrp().intValue() : servingCellInfo.getNrSsRsrp() != null ? servingCellInfo.getNrSsRsrp().intValue() : Integer.MAX_VALUE;
        String type = servingCellInfo.getType();
        int channelNumber = servingCellInfo.getChannelNumber();
        if (intValue2 == Integer.MAX_VALUE || channelNumber == Integer.MAX_VALUE) {
            return;
        }
        int i = intValue2 - 5;
        int i2 = 0;
        for (PCellInfo pCellInfo : neighborCellInfoList) {
            if (pCellInfo.getGsmRssi() != null) {
                intValue = pCellInfo.getGsmRssi().intValue();
            } else if (pCellInfo.getWcdmaRscp() != null) {
                intValue = pCellInfo.getWcdmaRscp().intValue();
            } else if (pCellInfo.getLteRsrp() != null) {
                intValue = pCellInfo.getLteRsrp().intValue();
            } else if (pCellInfo.getNrSsRsrp() != null) {
                intValue = pCellInfo.getNrSsRsrp().intValue();
            }
            if (intValue <= -51 && intValue > -110) {
                String type2 = pCellInfo.getType();
                int channelNumber2 = pCellInfo.getChannelNumber();
                if (intValue > i && channelNumber2 == channelNumber && type.contentEquals(type2)) {
                    i2++;
                }
            }
        }
        if (i2 == 0) {
            return;
        }
        if (sparseIntArray.get(i2, -1) == -1) {
            sparseIntArray.put(i2, 1);
        } else {
            sparseIntArray.put(i2, sparseIntArray.get(i2) + 1);
        }
    }

    /* renamed from: f */
    public static boolean m6506f(Rw2 rw2, String str, C14124yw2 c14124yw2) {
        return str.contentEquals("Gsm") ? c14124yw2.f61516e.size() >= 2 : str.contentEquals("Wcdma") ? c14124yw2.f61517f.size() >= 2 : str.contentEquals("Lte") ? c14124yw2.f61518g.size() >= 2 : str.contentEquals("Nr") && c14124yw2.f61519h.size() >= 2;
    }

    /* renamed from: g */
    private final void m6507g(JSONObject jSONObject) {
        JSONObject jSONObject2;
        Rw2 rw2 = this;
        JSONObject jSONObject3 = jSONObject;
        String str = PState.SUB_PREFIX_STR;
        if (!rw2.mo5776a()) {
            EDebug.m27038l("SignalStrengthModule::getJsonResult: INVALID result");
            return;
        }
        System.currentTimeMillis();
        try {
            Iterator it = rw2.f13539e.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                C10904fA2 c10904fA2 = (C10904fA2) rw2.f13539e.get(num);
                if (c10904fA2 != null) {
                    if (!jSONObject3.has(str + num)) {
                        jSONObject3.put(str + num, new JSONObject());
                    }
                    JSONObject jSONObject4 = (JSONObject) jSONObject3.get(str + num);
                    JSONObject jSONObject5 = new JSONObject();
                    JSONObject jSONObject6 = new JSONObject();
                    JSONObject jSONObject7 = new JSONObject();
                    JSONObject jSONObject8 = new JSONObject();
                    JSONObject jSONObject9 = new JSONObject();
                    JSONObject jSONObject10 = new JSONObject();
                    JSONObject jSONObject11 = new JSONObject();
                    JSONObject jSONObject12 = new JSONObject();
                    JSONObject jSONObject13 = new JSONObject();
                    JSONObject jSONObject14 = new JSONObject();
                    JSONObject jSONObject15 = new JSONObject();
                    String str2 = str;
                    JSONObject jSONObject16 = new JSONObject();
                    Iterator it2 = it;
                    JSONObject jSONObject17 = new JSONObject();
                    JSONObject jSONObject18 = new JSONObject();
                    try {
                        JSONObject jSONObject19 = new JSONObject();
                        JSONObject jSONObject20 = new JSONObject();
                        JSONObject jSONObject21 = new JSONObject();
                        JSONObject jSONObject22 = new JSONObject();
                        JSONObject jSONObject23 = new JSONObject();
                        JSONObject jSONObject24 = new JSONObject();
                        JSONObject jSONObject25 = new JSONObject();
                        JSONObject jSONObject26 = new JSONObject();
                        JSONObject jSONObject27 = new JSONObject();
                        JSONObject jSONObject28 = new JSONObject();
                        JSONObject jSONObject29 = new JSONObject();
                        JSONObject jSONObject30 = new JSONObject();
                        JSONObject jSONObject31 = new JSONObject();
                        JSONObject jSONObject32 = new JSONObject();
                        Iterator it3 = c10904fA2.f44714a.keySet().iterator();
                        while (it3.hasNext()) {
                            Iterator it4 = it3;
                            Long l = (Long) it3.next();
                            jSONObject5.put(String.valueOf(l), c10904fA2.f44714a.get(l));
                            jSONObject18 = jSONObject18;
                            it3 = it4;
                            jSONObject17 = jSONObject17;
                        }
                        JSONObject jSONObject33 = jSONObject17;
                        JSONObject jSONObject34 = jSONObject18;
                        for (Iterator it5 = c10904fA2.f44716b.keySet().iterator(); it5.hasNext(); it5 = it5) {
                            Long l2 = (Long) it5.next();
                            jSONObject6.put(String.valueOf(l2), c10904fA2.f44716b.get(l2));
                        }
                        for (Iterator it6 = c10904fA2.f44717c.keySet().iterator(); it6.hasNext(); it6 = it6) {
                            String str3 = (String) it6.next();
                            jSONObject7.put(String.valueOf(str3), c10904fA2.f44717c.get(str3));
                        }
                        for (Integer num2 : c10904fA2.f44718d.keySet()) {
                            jSONObject8.put(String.valueOf(num2), c10904fA2.f44718d.get(num2));
                        }
                        for (Integer num3 : c10904fA2.f44719e.keySet()) {
                            jSONObject9.put(String.valueOf(num3), c10904fA2.f44719e.get(num3));
                        }
                        for (Integer num4 : c10904fA2.f44720f.keySet()) {
                            jSONObject10.put(String.valueOf(num4), c10904fA2.f44720f.get(num4));
                        }
                        for (Integer num5 : c10904fA2.f44721g.keySet()) {
                            jSONObject11.put(String.valueOf(num5), c10904fA2.f44721g.get(num5));
                        }
                        for (Integer num6 : c10904fA2.f44722h.keySet()) {
                            jSONObject12.put(String.valueOf(num6), c10904fA2.f44722h.get(num6));
                        }
                        for (Integer num7 : c10904fA2.f44723i.keySet()) {
                            jSONObject13.put(String.valueOf(num7), c10904fA2.f44723i.get(num7));
                        }
                        for (Integer num8 : c10904fA2.f44724j.keySet()) {
                            jSONObject14.put(String.valueOf(num8), c10904fA2.f44724j.get(num8));
                        }
                        for (Integer num9 : c10904fA2.f44725k.keySet()) {
                            jSONObject15.put(String.valueOf(num9), c10904fA2.f44725k.get(num9));
                        }
                        for (Integer num10 : c10904fA2.f44726l.keySet()) {
                            jSONObject16.put(String.valueOf(num10), c10904fA2.f44726l.get(num10));
                        }
                        for (Integer num11 : c10904fA2.f44727m.keySet()) {
                            JSONObject jSONObject35 = jSONObject33;
                            jSONObject35.put(String.valueOf(num11), c10904fA2.f44727m.get(num11));
                            jSONObject33 = jSONObject35;
                        }
                        JSONObject jSONObject36 = jSONObject33;
                        Iterator it7 = c10904fA2.f44728n.keySet().iterator();
                        while (it7.hasNext()) {
                            Integer num12 = (Integer) it7.next();
                            String valueOf = String.valueOf(num12);
                            Iterator it8 = it7;
                            Object obj = c10904fA2.f44728n.get(num12);
                            JSONObject jSONObject37 = jSONObject34;
                            jSONObject37.put(valueOf, obj);
                            jSONObject34 = jSONObject37;
                            it7 = it8;
                        }
                        JSONObject jSONObject38 = jSONObject34;
                        Iterator it9 = c10904fA2.f44729o.keySet().iterator();
                        while (it9.hasNext()) {
                            Integer num13 = (Integer) it9.next();
                            Iterator it10 = it9;
                            String valueOf2 = String.valueOf(num13);
                            JSONObject jSONObject39 = jSONObject38;
                            Object obj2 = c10904fA2.f44729o.get(num13);
                            JSONObject jSONObject40 = jSONObject19;
                            jSONObject40.put(valueOf2, obj2);
                            jSONObject19 = jSONObject40;
                            it9 = it10;
                            jSONObject38 = jSONObject39;
                        }
                        JSONObject jSONObject41 = jSONObject38;
                        JSONObject jSONObject42 = jSONObject19;
                        Iterator it11 = c10904fA2.f44730p.keySet().iterator();
                        while (it11.hasNext()) {
                            Integer num14 = (Integer) it11.next();
                            JSONObject jSONObject43 = jSONObject42;
                            JSONObject jSONObject44 = jSONObject20;
                            jSONObject44.put(String.valueOf(num14), c10904fA2.f44730p.get(num14));
                            jSONObject20 = jSONObject44;
                            it11 = it11;
                            jSONObject42 = jSONObject43;
                        }
                        JSONObject jSONObject45 = jSONObject42;
                        JSONObject jSONObject46 = jSONObject20;
                        Iterator it12 = c10904fA2.f44731q.keySet().iterator();
                        while (it12.hasNext()) {
                            Integer num15 = (Integer) it12.next();
                            JSONObject jSONObject47 = jSONObject46;
                            JSONObject jSONObject48 = jSONObject21;
                            jSONObject48.put(String.valueOf(num15), c10904fA2.f44731q.get(num15));
                            jSONObject21 = jSONObject48;
                            it12 = it12;
                            jSONObject46 = jSONObject47;
                        }
                        JSONObject jSONObject49 = jSONObject46;
                        JSONObject jSONObject50 = jSONObject21;
                        Iterator it13 = c10904fA2.f44732r.keySet().iterator();
                        while (it13.hasNext()) {
                            Integer num16 = (Integer) it13.next();
                            JSONObject jSONObject51 = jSONObject50;
                            JSONObject jSONObject52 = jSONObject22;
                            jSONObject52.put(String.valueOf(num16), c10904fA2.f44732r.get(num16));
                            jSONObject22 = jSONObject52;
                            it13 = it13;
                            jSONObject50 = jSONObject51;
                        }
                        JSONObject jSONObject53 = jSONObject50;
                        JSONObject jSONObject54 = jSONObject22;
                        Iterator it14 = c10904fA2.f44733s.keySet().iterator();
                        while (it14.hasNext()) {
                            Integer num17 = (Integer) it14.next();
                            JSONObject jSONObject55 = jSONObject54;
                            JSONObject jSONObject56 = jSONObject23;
                            jSONObject56.put(String.valueOf(num17), c10904fA2.f44733s.get(num17));
                            jSONObject23 = jSONObject56;
                            it14 = it14;
                            jSONObject54 = jSONObject55;
                        }
                        JSONObject jSONObject57 = jSONObject54;
                        JSONObject jSONObject58 = jSONObject23;
                        Iterator it15 = c10904fA2.f44734t.keySet().iterator();
                        while (it15.hasNext()) {
                            Integer num18 = (Integer) it15.next();
                            JSONObject jSONObject59 = jSONObject58;
                            JSONObject jSONObject60 = jSONObject24;
                            jSONObject60.put(String.valueOf(num18), c10904fA2.f44734t.get(num18));
                            jSONObject24 = jSONObject60;
                            it15 = it15;
                            jSONObject58 = jSONObject59;
                        }
                        JSONObject jSONObject61 = jSONObject58;
                        JSONObject jSONObject62 = jSONObject24;
                        Iterator it16 = c10904fA2.f44735u.keySet().iterator();
                        while (it16.hasNext()) {
                            Integer num19 = (Integer) it16.next();
                            JSONObject jSONObject63 = jSONObject62;
                            JSONObject jSONObject64 = jSONObject25;
                            jSONObject64.put(String.valueOf(num19), c10904fA2.f44735u.get(num19));
                            jSONObject25 = jSONObject64;
                            it16 = it16;
                            jSONObject62 = jSONObject63;
                        }
                        JSONObject jSONObject65 = jSONObject62;
                        JSONObject jSONObject66 = jSONObject25;
                        Iterator it17 = c10904fA2.f44736v.keySet().iterator();
                        while (it17.hasNext()) {
                            Integer num20 = (Integer) it17.next();
                            JSONObject jSONObject67 = jSONObject66;
                            JSONObject jSONObject68 = jSONObject26;
                            jSONObject68.put(String.valueOf(num20), c10904fA2.f44736v.get(num20));
                            jSONObject26 = jSONObject68;
                            it17 = it17;
                            jSONObject66 = jSONObject67;
                        }
                        JSONObject jSONObject69 = jSONObject66;
                        JSONObject jSONObject70 = jSONObject26;
                        Iterator it18 = c10904fA2.f44737w.keySet().iterator();
                        while (it18.hasNext()) {
                            Integer num21 = (Integer) it18.next();
                            JSONObject jSONObject71 = jSONObject70;
                            JSONObject jSONObject72 = jSONObject27;
                            jSONObject72.put(String.valueOf(num21), c10904fA2.f44737w.get(num21));
                            jSONObject27 = jSONObject72;
                            it18 = it18;
                            jSONObject70 = jSONObject71;
                        }
                        JSONObject jSONObject73 = jSONObject70;
                        JSONObject jSONObject74 = jSONObject27;
                        Iterator it19 = c10904fA2.f44738x.keySet().iterator();
                        while (it19.hasNext()) {
                            Integer num22 = (Integer) it19.next();
                            JSONObject jSONObject75 = jSONObject74;
                            JSONObject jSONObject76 = jSONObject28;
                            jSONObject76.put(String.valueOf(num22), c10904fA2.f44738x.get(num22));
                            jSONObject28 = jSONObject76;
                            it19 = it19;
                            jSONObject74 = jSONObject75;
                        }
                        JSONObject jSONObject77 = jSONObject74;
                        JSONObject jSONObject78 = jSONObject28;
                        Iterator it20 = c10904fA2.f44739y.keySet().iterator();
                        while (it20.hasNext()) {
                            Integer num23 = (Integer) it20.next();
                            JSONObject jSONObject79 = jSONObject78;
                            JSONObject jSONObject80 = jSONObject29;
                            jSONObject80.put(String.valueOf(num23), c10904fA2.f44739y.get(num23));
                            jSONObject29 = jSONObject80;
                            it20 = it20;
                            jSONObject78 = jSONObject79;
                        }
                        JSONObject jSONObject81 = jSONObject78;
                        JSONObject jSONObject82 = jSONObject29;
                        Iterator it21 = c10904fA2.f44740z.keySet().iterator();
                        while (it21.hasNext()) {
                            Integer num24 = (Integer) it21.next();
                            JSONObject jSONObject83 = jSONObject82;
                            JSONObject jSONObject84 = jSONObject30;
                            jSONObject84.put(String.valueOf(num24), c10904fA2.f44740z.get(num24));
                            jSONObject30 = jSONObject84;
                            it21 = it21;
                            jSONObject82 = jSONObject83;
                        }
                        JSONObject jSONObject85 = jSONObject82;
                        JSONObject jSONObject86 = jSONObject30;
                        Iterator it22 = c10904fA2.f44688A.keySet().iterator();
                        while (it22.hasNext()) {
                            Integer num25 = (Integer) it22.next();
                            JSONObject jSONObject87 = jSONObject86;
                            JSONObject jSONObject88 = jSONObject31;
                            jSONObject88.put(String.valueOf(num25), c10904fA2.f44688A.get(num25));
                            jSONObject31 = jSONObject88;
                            it22 = it22;
                            jSONObject86 = jSONObject87;
                        }
                        JSONObject jSONObject89 = jSONObject86;
                        JSONObject jSONObject90 = jSONObject31;
                        Iterator it23 = c10904fA2.f44689B.keySet().iterator();
                        while (it23.hasNext()) {
                            Integer num26 = (Integer) it23.next();
                            Iterator it24 = it23;
                            JSONObject jSONObject91 = jSONObject90;
                            JSONObject jSONObject92 = jSONObject32;
                            jSONObject92.put(String.valueOf(num26), c10904fA2.f44689B.get(num26));
                            jSONObject32 = jSONObject92;
                            it23 = it24;
                            jSONObject90 = jSONObject91;
                        }
                        rw2 = this;
                        JSONObject jSONObject93 = jSONObject90;
                        JSONObject jSONObject94 = jSONObject32;
                        Config m1696B = Dz2.m1692h((Context) rw2.f13536b).m1696B();
                        if (jSONObject5.length() <= 0 || m1696B == null || !m1696B.sendSignalStrengthDetails) {
                            jSONObject2 = jSONObject4;
                        } else {
                            jSONObject2 = jSONObject4;
                            jSONObject2.put("SignalStrengthList", jSONObject5);
                        }
                        if (jSONObject6.length() > 0) {
                            jSONObject2.put("ServiceStateList", jSONObject6);
                        }
                        if (jSONObject8.length() > 0) {
                            jSONObject2.put("GSM_RSSIList", jSONObject8);
                        }
                        if (jSONObject9.length() > 0) {
                            jSONObject2.put("GSM_BERList", jSONObject9);
                        }
                        if (jSONObject10.length() > 0) {
                            jSONObject2.put("CDMA_dBmList", jSONObject10);
                        }
                        if (jSONObject11.length() > 0) {
                            jSONObject2.put("CDMA_ECIOList", jSONObject11);
                        }
                        if (jSONObject12.length() > 0) {
                            jSONObject2.put("LTE_RSRPList", jSONObject12);
                        }
                        if (jSONObject13.length() > 0) {
                            jSONObject2.put("LTE_RSRQList", jSONObject13);
                        }
                        if (jSONObject14.length() > 0) {
                            jSONObject2.put("LTE_RSSNRList", jSONObject14);
                        }
                        if (jSONObject15.length() > 0) {
                            jSONObject2.put("LTE_CQIList", jSONObject15);
                        }
                        if (jSONObject16.length() > 0) {
                            jSONObject2.put("NR_SS_SINR", jSONObject16);
                        }
                        if (jSONObject36.length() > 0) {
                            jSONObject2.put("NR_SS_RSRQ", jSONObject36);
                        }
                        if (jSONObject41.length() > 0) {
                            jSONObject2.put("NR_SS_RSRP", jSONObject41);
                        }
                        if (jSONObject45.length() > 0) {
                            jSONObject2.put("NR_CSI_SINR", jSONObject45);
                        }
                        if (jSONObject49.length() > 0) {
                            jSONObject2.put("NR_CSI_RSRQ", jSONObject49);
                        }
                        if (jSONObject53.length() > 0) {
                            jSONObject2.put("NR_CSI_RSRP", jSONObject53);
                        }
                        if (jSONObject57.length() > 0) {
                            jSONObject2.put("TDSCDMA_RSRP", jSONObject57);
                        }
                        if (jSONObject61.length() > 0) {
                            jSONObject2.put("TDSCDMA_LEVEL", jSONObject61);
                        }
                        if (jSONObject65.length() > 0) {
                            jSONObject2.put("GSM_LEVEL", jSONObject65);
                        }
                        if (jSONObject69.length() > 0) {
                            jSONObject2.put("GSM_TIMING_ADVANCE", jSONObject69);
                        }
                        if (jSONObject73.length() > 0) {
                            jSONObject2.put("EVDO_SNR", jSONObject73);
                        }
                        if (jSONObject77.length() > 0) {
                            jSONObject2.put("CDMA_LEVEL", jSONObject77);
                        }
                        if (jSONObject81.length() > 0) {
                            jSONObject2.put("LTE_RSSI", jSONObject81);
                        }
                        if (jSONObject85.length() > 0) {
                            jSONObject2.put("LTE_LEVEL", jSONObject85);
                        }
                        if (jSONObject89.length() > 0) {
                            jSONObject2.put("LTE_TIMING_ADVANCE", jSONObject89);
                        }
                        if (jSONObject93.length() > 0) {
                            jSONObject2.put("WCDMA_RSCP", jSONObject93);
                        }
                        if (jSONObject94.length() > 0) {
                            jSONObject2.put("NR_LEVEL", jSONObject94);
                        }
                        jSONObject3 = jSONObject;
                        str = str2;
                        it = it2;
                    } catch (Exception e) {
                        e = e;
                        rw2 = this;
                        EDebug.m27040l(e);
                        rw2.f13537c = -1L;
                    }
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        rw2.f13537c = -1L;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5775a(JSONObject jSONObject) {
        switch (this.f13535a) {
            case 0:
                EDebug.m27038l("CallBlock::getJsonResult()");
                if (mo5776a()) {
                    System.currentTimeMillis();
                    try {
                        for (Integer num : this.f13539e.keySet()) {
                            C14124yw2 c14124yw2 = (C14124yw2) this.f13539e.get(num);
                            if (c14124yw2 != null) {
                                if (!jSONObject.has(PState.SUB_PREFIX_STR + num)) {
                                    jSONObject.put(PState.SUB_PREFIX_STR + num, new JSONObject());
                                }
                                JSONObject jSONObject2 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num);
                                int i = c14124yw2.f61512a;
                                if (i != 0) {
                                    jSONObject2.put("CallBlockGSM", i);
                                }
                                int i2 = c14124yw2.f61513b;
                                if (i2 != 0) {
                                    jSONObject2.put("CallBlock3G", i2);
                                }
                                int i3 = c14124yw2.f61514c;
                                if (i3 != 0) {
                                    jSONObject2.put("CallBlockLTE", i3);
                                }
                                int i4 = c14124yw2.f61515d;
                                if (i4 != 0) {
                                    jSONObject2.put("CallBlockNR", i4);
                                }
                            }
                        }
                    } catch (Exception e) {
                        EDebug.m27040l(e);
                    }
                    this.f13537c = -1L;
                    break;
                } else {
                    EDebug.m27038l("CallBlock::getJsonResult: INVALID result");
                    break;
                }
            case 1:
                if (mo5776a()) {
                    System.currentTimeMillis();
                    try {
                        for (Integer num2 : this.f13539e.keySet()) {
                            C11191gx2 c11191gx2 = (C11191gx2) this.f13539e.get(num2);
                            if (c11191gx2 != null) {
                                if (!jSONObject.has(PState.SUB_PREFIX_STR + num2)) {
                                    jSONObject.put(PState.SUB_PREFIX_STR + num2, new JSONObject());
                                }
                                JSONObject jSONObject3 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num2);
                                int i5 = c11191gx2.f45947a;
                                if (i5 != 0) {
                                    jSONObject3.put("out_of_serv_state_num", i5);
                                }
                                int i6 = c11191gx2.f45948b;
                                if (i6 != 0) {
                                    jSONObject3.put("out_of_serv_state_tim", i6);
                                }
                                int i7 = c11191gx2.f45949c;
                                if (i7 != 0) {
                                    jSONObject3.put("in_serv_state_tim", i7);
                                }
                                int i8 = c11191gx2.f45950d;
                                if (i8 != 0) {
                                    jSONObject3.put("emerg_only_state_tim", i8);
                                }
                                int i9 = c11191gx2.f45951e;
                                if (i9 != 0) {
                                    jSONObject3.put("power_off_state_tim", i9);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        EDebug.m27040l(e2);
                    }
                    this.f13537c = -1L;
                    break;
                } else {
                    EDebug.m27038l("CoverageModule::getJsonResult: INVALID result");
                    break;
                }
            case 2:
                EDebug.m27038l("MobilityAndHOsModule::getJsonResult()");
                if (mo5776a()) {
                    System.currentTimeMillis();
                    try {
                        for (Integer num3 : this.f13539e.keySet()) {
                            My2 my2 = (My2) this.f13539e.get(num3);
                            if (my2 != null) {
                                if (!jSONObject.has(PState.SUB_PREFIX_STR + num3)) {
                                    jSONObject.put(PState.SUB_PREFIX_STR + num3, new JSONObject());
                                }
                                JSONObject jSONObject4 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num3);
                                int i10 = my2.f9780a;
                                if (i10 != 0) {
                                    jSONObject4.put("voiceIntraFreqHO_gsm", i10);
                                }
                                int i11 = my2.f9781b;
                                if (i11 != 0) {
                                    jSONObject4.put("voiceIntraFreqHO_3g", i11);
                                }
                                int i12 = my2.f9782c;
                                if (i12 != 0) {
                                    jSONObject4.put("voiceIntraFreqHO_lte", i12);
                                }
                                int i13 = my2.f9783d;
                                if (i13 != 0) {
                                    jSONObject4.put("dataIntraFreqHO_gsm", i13);
                                }
                                int i14 = my2.f9784e;
                                if (i14 != 0) {
                                    jSONObject4.put("dataIntraFreqHO_3g", i14);
                                }
                                int i15 = my2.f9785f;
                                if (i15 != 0) {
                                    jSONObject4.put("dataIntraFreqHO_lte", i15);
                                }
                                int i16 = my2.f9786g;
                                if (i16 != 0) {
                                    jSONObject4.put("voiceInterFreqHO_3g", i16);
                                }
                                int i17 = my2.f9787h;
                                if (i17 != 0) {
                                    jSONObject4.put("voiceInterFreqHO_lte", i17);
                                }
                                int i18 = my2.f9788i;
                                if (i18 != 0) {
                                    jSONObject4.put("dataInterFreqHO_3g", i18);
                                }
                                int i19 = my2.f9789j;
                                if (i19 != 0) {
                                    jSONObject4.put("dataInterFreqHO_lte", i19);
                                }
                                int i20 = my2.f9790k;
                                if (i20 != 0) {
                                    jSONObject4.put("voiceInterRATHO_2g3g", i20);
                                }
                                int i21 = my2.f9791l;
                                if (i21 != 0) {
                                    jSONObject4.put("voiceInterRATHO_3g2g", i21);
                                }
                                int i22 = my2.f9792m;
                                if (i22 != 0) {
                                    jSONObject4.put("SRVCC_4g2g", i22);
                                }
                                int i23 = my2.f9793n;
                                if (i23 != 0) {
                                    jSONObject4.put("SRVCC_4g3g", i23);
                                }
                                int i24 = my2.f9794o;
                                if (i24 != 0) {
                                    jSONObject4.put("dataInterRATHO_2g3g", i24);
                                }
                                int i25 = my2.f9795p;
                                if (i25 != 0) {
                                    jSONObject4.put("dataInterRATHO_2g4g", i25);
                                }
                                int i26 = my2.f9796q;
                                if (i26 != 0) {
                                    jSONObject4.put("dataInterRATHO_3g2g", i26);
                                }
                                int i27 = my2.f9797r;
                                if (i27 != 0) {
                                    jSONObject4.put("dataInterRATHO_3g4g", i27);
                                }
                                int i28 = my2.f9798s;
                                if (i28 != 0) {
                                    jSONObject4.put("dataInterRATHO_4g2g", i28);
                                }
                                int i29 = my2.f9799t;
                                if (i29 != 0) {
                                    jSONObject4.put("dataInterRATHO_4g3g", i29);
                                }
                            }
                        }
                    } catch (Exception e3) {
                        EDebug.m27040l(e3);
                    }
                    this.f13537c = -1L;
                    break;
                } else {
                    EDebug.m27038l("MobilityAndHOsModule::getJsonResult: INVALID result");
                    break;
                }
            case 3:
                EDebug.m27038l("PoorDominanceModule::getJsonResult()");
                if (mo5776a()) {
                    System.currentTimeMillis();
                    try {
                        for (Integer num4 : this.f13539e.keySet()) {
                            Zz2 zz2 = (Zz2) this.f13539e.get(num4);
                            if (zz2 != null) {
                                if (!jSONObject.has(PState.SUB_PREFIX_STR + num4)) {
                                    jSONObject.put(PState.SUB_PREFIX_STR + num4, new JSONObject());
                                }
                                JSONObject jSONObject5 = (JSONObject) jSONObject.get(PState.SUB_PREFIX_STR + num4);
                                if (zz2.f19744a.size() > 0) {
                                    jSONObject5.put("PoorDominance", Sw2.m6845j(zz2.f19744a));
                                }
                            }
                        }
                    } catch (Exception e4) {
                        EDebug.m27040l(e4);
                    }
                    this.f13537c = -1L;
                    break;
                } else {
                    EDebug.m27038l("PoorDominanceModule::getJsonResult: INVALID result");
                    break;
                }
            default:
                m6507g(jSONObject);
                break;
        }
    }

    @Override // p000.Pw2
    /* renamed from: b */
    public final String mo5777b() {
        switch (this.f13535a) {
            case 0:
                return "CallBlock";
            case 1:
                return "Coverage";
            case 2:
                return "MobilityAndHOs";
            case 3:
                return "PoorDominance";
            default:
                return "SignalStrength";
        }
    }

    /* renamed from: e */
    public /* synthetic */ void m6508e(PState[] pStateArr) {
        try {
            if (this.f13537c == -1) {
                this.f13537c = System.currentTimeMillis();
            }
            for (PState pState : pStateArr) {
                if (!this.f13539e.containsKey(Integer.valueOf(pState.subscriptionId)) || this.f13539e.get(Integer.valueOf(pState.subscriptionId)) == null) {
                    this.f13539e.put(Integer.valueOf(pState.subscriptionId), new C10904fA2());
                }
                C10904fA2 c10904fA2 = (C10904fA2) this.f13539e.get(Integer.valueOf(pState.subscriptionId));
                try {
                    if (pState.lSignalStrengthStr != null) {
                        c10904fA2.f44714a.put(Long.valueOf(System.currentTimeMillis()), pState.lSignalStrengthStr);
                    }
                    if (pState.lServiceStateStr != null) {
                        c10904fA2.f44716b.put(Long.valueOf(System.currentTimeMillis()), pState.lServiceStateStr);
                    }
                    c10904fA2.f44690C = pState.lGSM_RSSI;
                    c10904fA2.f44691D = pState.lGSM_BER;
                    c10904fA2.f44692E = pState.lGSM_LEVEL;
                    c10904fA2.f44693F = pState.lGSM_TIMING_ADVANCE;
                    c10904fA2.f44694G = pState.lCDMA_dBm;
                    c10904fA2.f44695H = pState.lCDMA_ECIO;
                    c10904fA2.f44696I = pState.lCDMA_LEVEL;
                    c10904fA2.f44697J = pState.lEVDO_SNR;
                    c10904fA2.f44713Z = pState.lTDSCDMA_RSRP;
                    c10904fA2.f44715a0 = pState.lTDSCDMA_LEVEL;
                    c10904fA2.f44698K = pState.lWCDMA_RSCP;
                    c10904fA2.f44699L = pState.lLTE_RSRP;
                    c10904fA2.f44700M = pState.lLTE_RSRQ;
                    c10904fA2.f44701N = pState.lLTE_RSSNR;
                    c10904fA2.f44702O = pState.lLTE_CQI;
                    c10904fA2.f44703P = pState.lLTE_RSSI;
                    c10904fA2.f44704Q = pState.lLTE_LEVEL;
                    c10904fA2.f44705R = pState.lLTE_TIMING_ADVANCE;
                    c10904fA2.f44706S = pState.lNR_SS_SINR;
                    c10904fA2.f44707T = pState.lNR_SS_RSRQ;
                    c10904fA2.f44708U = pState.lNR_SS_RSRP;
                    c10904fA2.f44709V = pState.lNR_CSI_SINR;
                    c10904fA2.f44710W = pState.lNR_CSI_RSRQ;
                    c10904fA2.f44711X = pState.lNR_CSI_RSRP;
                    c10904fA2.f44712Y = pState.lNR_LEVEL;
                } catch (Exception e) {
                    EDebug.m27040l(e);
                }
                String m6830O = Sw2.m6830O(pState.tNetworkType);
                if (c10904fA2.f44717c.containsKey(m6830O)) {
                    HashMap hashMap = c10904fA2.f44717c;
                    hashMap.put(m6830O, Integer.valueOf(((Integer) hashMap.get(m6830O)).intValue() + 1));
                } else {
                    c10904fA2.f44717c.put(m6830O, 1);
                }
                if (Sw2.m6824I((Context) this.f13536b)) {
                    if (c10904fA2.f44717c.containsKey("WIFI")) {
                        HashMap hashMap2 = c10904fA2.f44717c;
                        hashMap2.put("WIFI", Integer.valueOf(((Integer) hashMap2.get("WIFI")).intValue() + 1));
                    } else {
                        c10904fA2.f44717c.put("WIFI", 1);
                    }
                }
                if (c10904fA2.f44690C != Integer.MAX_VALUE) {
                    if (c10904fA2.f44718d.containsKey(Integer.valueOf(c10904fA2.f44690C))) {
                        c10904fA2.f44718d.put(Integer.valueOf(c10904fA2.f44690C), Integer.valueOf(((Integer) c10904fA2.f44718d.get(Integer.valueOf(c10904fA2.f44690C))).intValue() + 1));
                    } else {
                        c10904fA2.f44718d.put(Integer.valueOf(c10904fA2.f44690C), 1);
                    }
                }
                if (c10904fA2.f44691D != Integer.MAX_VALUE) {
                    if (c10904fA2.f44719e.containsKey(Integer.valueOf(c10904fA2.f44691D))) {
                        c10904fA2.f44719e.put(Integer.valueOf(c10904fA2.f44691D), Integer.valueOf(((Integer) c10904fA2.f44719e.get(Integer.valueOf(c10904fA2.f44691D))).intValue() + 1));
                    } else {
                        c10904fA2.f44719e.put(Integer.valueOf(c10904fA2.f44691D), 1);
                    }
                }
                if (c10904fA2.f44694G != Integer.MAX_VALUE) {
                    if (c10904fA2.f44720f.containsKey(Integer.valueOf(c10904fA2.f44694G))) {
                        c10904fA2.f44720f.put(Integer.valueOf(c10904fA2.f44694G), Integer.valueOf(((Integer) c10904fA2.f44720f.get(Integer.valueOf(c10904fA2.f44694G))).intValue() + 1));
                    } else {
                        c10904fA2.f44720f.put(Integer.valueOf(c10904fA2.f44694G), 1);
                    }
                }
                if (c10904fA2.f44695H != Integer.MAX_VALUE) {
                    if (c10904fA2.f44721g.containsKey(Integer.valueOf(c10904fA2.f44695H))) {
                        c10904fA2.f44721g.put(Integer.valueOf(c10904fA2.f44695H), Integer.valueOf(((Integer) c10904fA2.f44721g.get(Integer.valueOf(c10904fA2.f44695H))).intValue() + 1));
                    } else {
                        c10904fA2.f44721g.put(Integer.valueOf(c10904fA2.f44695H), 1);
                    }
                }
                if (c10904fA2.f44699L != Integer.MAX_VALUE) {
                    if (c10904fA2.f44722h.containsKey(Integer.valueOf(c10904fA2.f44699L))) {
                        c10904fA2.f44722h.put(Integer.valueOf(c10904fA2.f44699L), Integer.valueOf(((Integer) c10904fA2.f44722h.get(Integer.valueOf(c10904fA2.f44699L))).intValue() + 1));
                    } else {
                        c10904fA2.f44722h.put(Integer.valueOf(c10904fA2.f44699L), 1);
                    }
                }
                if (c10904fA2.f44700M != Integer.MAX_VALUE) {
                    if (c10904fA2.f44723i.containsKey(Integer.valueOf(c10904fA2.f44700M))) {
                        c10904fA2.f44723i.put(Integer.valueOf(c10904fA2.f44700M), Integer.valueOf(((Integer) c10904fA2.f44723i.get(Integer.valueOf(c10904fA2.f44700M))).intValue() + 1));
                    } else {
                        c10904fA2.f44723i.put(Integer.valueOf(c10904fA2.f44700M), 1);
                    }
                }
                if (c10904fA2.f44701N != Integer.MAX_VALUE) {
                    if (c10904fA2.f44724j.containsKey(Integer.valueOf(c10904fA2.f44701N))) {
                        c10904fA2.f44724j.put(Integer.valueOf(c10904fA2.f44701N), Integer.valueOf(((Integer) c10904fA2.f44724j.get(Integer.valueOf(c10904fA2.f44701N))).intValue() + 1));
                    } else {
                        c10904fA2.f44724j.put(Integer.valueOf(c10904fA2.f44701N), 1);
                    }
                }
                if (c10904fA2.f44702O != Integer.MAX_VALUE) {
                    if (c10904fA2.f44725k.containsKey(Integer.valueOf(c10904fA2.f44702O))) {
                        c10904fA2.f44725k.put(Integer.valueOf(c10904fA2.f44702O), Integer.valueOf(((Integer) c10904fA2.f44725k.get(Integer.valueOf(c10904fA2.f44702O))).intValue() + 1));
                    } else {
                        c10904fA2.f44725k.put(Integer.valueOf(c10904fA2.f44702O), 1);
                    }
                }
                if (c10904fA2.f44706S != Integer.MAX_VALUE) {
                    if (c10904fA2.f44726l.containsKey(Integer.valueOf(c10904fA2.f44706S))) {
                        c10904fA2.f44726l.put(Integer.valueOf(c10904fA2.f44706S), Integer.valueOf(((Integer) c10904fA2.f44726l.get(Integer.valueOf(c10904fA2.f44706S))).intValue() + 1));
                    } else {
                        c10904fA2.f44726l.put(Integer.valueOf(c10904fA2.f44706S), 1);
                    }
                }
                if (c10904fA2.f44707T != Integer.MAX_VALUE) {
                    if (c10904fA2.f44727m.containsKey(Integer.valueOf(c10904fA2.f44707T))) {
                        c10904fA2.f44727m.put(Integer.valueOf(c10904fA2.f44707T), Integer.valueOf(((Integer) c10904fA2.f44727m.get(Integer.valueOf(c10904fA2.f44707T))).intValue() + 1));
                    } else {
                        c10904fA2.f44727m.put(Integer.valueOf(c10904fA2.f44707T), 1);
                    }
                }
                if (c10904fA2.f44708U != Integer.MAX_VALUE) {
                    if (c10904fA2.f44728n.containsKey(Integer.valueOf(c10904fA2.f44708U))) {
                        c10904fA2.f44728n.put(Integer.valueOf(c10904fA2.f44708U), Integer.valueOf(((Integer) c10904fA2.f44728n.get(Integer.valueOf(c10904fA2.f44708U))).intValue() + 1));
                    } else {
                        c10904fA2.f44728n.put(Integer.valueOf(c10904fA2.f44708U), 1);
                    }
                }
                if (c10904fA2.f44709V != Integer.MAX_VALUE) {
                    if (c10904fA2.f44729o.containsKey(Integer.valueOf(c10904fA2.f44709V))) {
                        c10904fA2.f44729o.put(Integer.valueOf(c10904fA2.f44709V), Integer.valueOf(((Integer) c10904fA2.f44729o.get(Integer.valueOf(c10904fA2.f44709V))).intValue() + 1));
                    } else {
                        c10904fA2.f44729o.put(Integer.valueOf(c10904fA2.f44709V), 1);
                    }
                }
                if (c10904fA2.f44710W != Integer.MAX_VALUE) {
                    if (c10904fA2.f44730p.containsKey(Integer.valueOf(c10904fA2.f44710W))) {
                        c10904fA2.f44730p.put(Integer.valueOf(c10904fA2.f44710W), Integer.valueOf(((Integer) c10904fA2.f44730p.get(Integer.valueOf(c10904fA2.f44710W))).intValue() + 1));
                    } else {
                        c10904fA2.f44730p.put(Integer.valueOf(c10904fA2.f44710W), 1);
                    }
                }
                if (c10904fA2.f44711X != Integer.MAX_VALUE) {
                    if (c10904fA2.f44731q.containsKey(Integer.valueOf(c10904fA2.f44711X))) {
                        c10904fA2.f44731q.put(Integer.valueOf(c10904fA2.f44711X), Integer.valueOf(((Integer) c10904fA2.f44731q.get(Integer.valueOf(c10904fA2.f44711X))).intValue() + 1));
                    } else {
                        c10904fA2.f44731q.put(Integer.valueOf(c10904fA2.f44711X), 1);
                    }
                }
                if (c10904fA2.f44692E != Integer.MAX_VALUE) {
                    if (c10904fA2.f44734t.containsKey(Integer.valueOf(c10904fA2.f44692E))) {
                        c10904fA2.f44734t.put(Integer.valueOf(c10904fA2.f44692E), Integer.valueOf(((Integer) c10904fA2.f44734t.get(Integer.valueOf(c10904fA2.f44692E))).intValue() + 1));
                    } else {
                        c10904fA2.f44734t.put(Integer.valueOf(c10904fA2.f44692E), 1);
                    }
                }
                if (c10904fA2.f44693F != Integer.MAX_VALUE) {
                    if (c10904fA2.f44735u.containsKey(Integer.valueOf(c10904fA2.f44693F))) {
                        c10904fA2.f44735u.put(Integer.valueOf(c10904fA2.f44693F), Integer.valueOf(((Integer) c10904fA2.f44735u.get(Integer.valueOf(c10904fA2.f44693F))).intValue() + 1));
                    } else {
                        c10904fA2.f44735u.put(Integer.valueOf(c10904fA2.f44693F), 1);
                    }
                }
                if (c10904fA2.f44696I != Integer.MAX_VALUE) {
                    if (c10904fA2.f44737w.containsKey(Integer.valueOf(c10904fA2.f44696I))) {
                        c10904fA2.f44737w.put(Integer.valueOf(c10904fA2.f44696I), Integer.valueOf(((Integer) c10904fA2.f44737w.get(Integer.valueOf(c10904fA2.f44696I))).intValue() + 1));
                    } else {
                        c10904fA2.f44737w.put(Integer.valueOf(c10904fA2.f44696I), 1);
                    }
                }
                if (c10904fA2.f44697J != Integer.MAX_VALUE) {
                    if (c10904fA2.f44736v.containsKey(Integer.valueOf(c10904fA2.f44697J))) {
                        c10904fA2.f44736v.put(Integer.valueOf(c10904fA2.f44697J), Integer.valueOf(((Integer) c10904fA2.f44736v.get(Integer.valueOf(c10904fA2.f44697J))).intValue() + 1));
                    } else {
                        c10904fA2.f44736v.put(Integer.valueOf(c10904fA2.f44697J), 1);
                    }
                }
                if (c10904fA2.f44713Z != Integer.MAX_VALUE) {
                    if (c10904fA2.f44732r.containsKey(Integer.valueOf(c10904fA2.f44713Z))) {
                        c10904fA2.f44732r.put(Integer.valueOf(c10904fA2.f44713Z), Integer.valueOf(((Integer) c10904fA2.f44732r.get(Integer.valueOf(c10904fA2.f44713Z))).intValue() + 1));
                    } else {
                        c10904fA2.f44732r.put(Integer.valueOf(c10904fA2.f44713Z), 1);
                    }
                }
                if (c10904fA2.f44715a0 != Integer.MAX_VALUE) {
                    if (c10904fA2.f44733s.containsKey(Integer.valueOf(c10904fA2.f44715a0))) {
                        c10904fA2.f44733s.put(Integer.valueOf(c10904fA2.f44715a0), Integer.valueOf(((Integer) c10904fA2.f44733s.get(Integer.valueOf(c10904fA2.f44715a0))).intValue() + 1));
                    } else {
                        c10904fA2.f44733s.put(Integer.valueOf(c10904fA2.f44715a0), 1);
                    }
                }
                if (c10904fA2.f44698K != Integer.MAX_VALUE) {
                    if (c10904fA2.f44688A.containsKey(Integer.valueOf(c10904fA2.f44698K))) {
                        c10904fA2.f44688A.put(Integer.valueOf(c10904fA2.f44698K), Integer.valueOf(((Integer) c10904fA2.f44688A.get(Integer.valueOf(c10904fA2.f44698K))).intValue() + 1));
                    } else {
                        c10904fA2.f44688A.put(Integer.valueOf(c10904fA2.f44698K), 1);
                    }
                }
                if (c10904fA2.f44703P != Integer.MAX_VALUE) {
                    if (c10904fA2.f44738x.containsKey(Integer.valueOf(c10904fA2.f44703P))) {
                        c10904fA2.f44738x.put(Integer.valueOf(c10904fA2.f44703P), Integer.valueOf(((Integer) c10904fA2.f44738x.get(Integer.valueOf(c10904fA2.f44703P))).intValue() + 1));
                    } else {
                        c10904fA2.f44738x.put(Integer.valueOf(c10904fA2.f44703P), 1);
                    }
                }
                if (c10904fA2.f44704Q != Integer.MAX_VALUE) {
                    if (c10904fA2.f44739y.containsKey(Integer.valueOf(c10904fA2.f44704Q))) {
                        c10904fA2.f44739y.put(Integer.valueOf(c10904fA2.f44704Q), Integer.valueOf(((Integer) c10904fA2.f44739y.get(Integer.valueOf(c10904fA2.f44704Q))).intValue() + 1));
                    } else {
                        c10904fA2.f44739y.put(Integer.valueOf(c10904fA2.f44704Q), 1);
                    }
                }
                if (c10904fA2.f44705R != Integer.MAX_VALUE) {
                    if (c10904fA2.f44740z.containsKey(Integer.valueOf(c10904fA2.f44705R))) {
                        c10904fA2.f44740z.put(Integer.valueOf(c10904fA2.f44705R), Integer.valueOf(((Integer) c10904fA2.f44740z.get(Integer.valueOf(c10904fA2.f44705R))).intValue() + 1));
                    } else {
                        c10904fA2.f44740z.put(Integer.valueOf(c10904fA2.f44705R), 1);
                    }
                }
                if (c10904fA2.f44712Y != Integer.MAX_VALUE) {
                    if (c10904fA2.f44689B.containsKey(Integer.valueOf(c10904fA2.f44712Y))) {
                        c10904fA2.f44689B.put(Integer.valueOf(c10904fA2.f44712Y), Integer.valueOf(((Integer) c10904fA2.f44689B.get(Integer.valueOf(c10904fA2.f44712Y))).intValue() + 1));
                    } else {
                        c10904fA2.f44689B.put(Integer.valueOf(c10904fA2.f44712Y), 1);
                    }
                }
            }
        } catch (Exception e2) {
            EDebug.m27040l(e2);
        }
    }

    public Rw2(Context context, int i) {
        this.f13535a = i;
        switch (i) {
            case 1:
                this.f13536b = null;
                this.f13537c = -1L;
                this.f13539e = new HashMap();
                context.getApplicationContext();
                mo5779d();
                break;
            default:
                this.f13536b = null;
                this.f13537c = -1L;
                this.f13539e = new HashMap();
                context.getApplicationContext();
                mo5779d();
                break;
        }
    }

    /* renamed from: b */
    public static void m6503b(Rw2 rw2, C14124yw2 c14124yw2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = c14124yw2.f61516e.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (System.currentTimeMillis() - l.longValue() <= 6000) {
                arrayList.add(l);
            }
        }
        c14124yw2.f61516e = new ArrayList(arrayList);
        arrayList.clear();
        Iterator it2 = c14124yw2.f61517f.iterator();
        while (it2.hasNext()) {
            Long l2 = (Long) it2.next();
            if (System.currentTimeMillis() - l2.longValue() <= 6000) {
                arrayList.add(l2);
            }
        }
        c14124yw2.f61517f = new ArrayList(arrayList);
        arrayList.clear();
        Iterator it3 = c14124yw2.f61518g.iterator();
        while (it3.hasNext()) {
            Long l3 = (Long) it3.next();
            if (System.currentTimeMillis() - l3.longValue() <= 6000) {
                arrayList.add(l3);
            }
        }
        c14124yw2.f61518g = new ArrayList(arrayList);
        arrayList.clear();
        Iterator it4 = c14124yw2.f61519h.iterator();
        while (it4.hasNext()) {
            Long l4 = (Long) it4.next();
            if (System.currentTimeMillis() - l4.longValue() <= 6000) {
                arrayList.add(l4);
            }
        }
        c14124yw2.f61519h = new ArrayList(arrayList);
    }

    @Override // p000.Pw2
    /* renamed from: d */
    public final void mo5779d() {
        switch (this.f13535a) {
            case 0:
                this.f13539e.clear();
                this.f13537c = -1L;
                break;
            case 1:
                this.f13537c = -1L;
                this.f13539e.clear();
                break;
            case 2:
                this.f13537c = -1L;
                this.f13539e.clear();
                break;
            case 3:
                this.f13537c = -1L;
                this.f13539e.clear();
                break;
            default:
                this.f13537c = -1L;
                this.f13539e.clear();
                break;
        }
    }

    @Override // p000.Pw2
    /* renamed from: c */
    public final void mo5778c() {
        switch (this.f13535a) {
            case 0:
                HandlerThread handlerThread = this.f13538d;
                if (handlerThread != null) {
                    handlerThread.quit();
                    break;
                }
                break;
            case 1:
                HandlerThread handlerThread2 = this.f13538d;
                if (handlerThread2 != null) {
                    handlerThread2.quit();
                    break;
                }
                break;
            case 2:
                HandlerThread handlerThread3 = this.f13538d;
                if (handlerThread3 != null) {
                    handlerThread3.quit();
                    break;
                }
                break;
            case 3:
                HandlerThread handlerThread4 = this.f13538d;
                if (handlerThread4 != null) {
                    handlerThread4.quit();
                    break;
                }
                break;
            default:
                HandlerThread handlerThread5 = this.f13538d;
                if (handlerThread5 != null) {
                    handlerThread5.quit();
                    break;
                }
                break;
        }
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final boolean mo5776a() {
        switch (this.f13535a) {
            case 0:
                HashMap hashMap = this.f13539e;
                Iterator it = hashMap.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else {
                        InterfaceC10545cz2 interfaceC10545cz2 = (InterfaceC10545cz2) hashMap.get((Integer) it.next());
                        if (interfaceC10545cz2 != null && interfaceC10545cz2.mo3713a()) {
                            if (((Location) this.f13536b) != null) {
                            }
                        }
                    }
                }
                break;
            case 1:
                HashMap hashMap2 = this.f13539e;
                Iterator it2 = hashMap2.keySet().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else {
                        InterfaceC10545cz2 interfaceC10545cz22 = (InterfaceC10545cz2) hashMap2.get((Integer) it2.next());
                        if (interfaceC10545cz22 != null && interfaceC10545cz22.mo3713a()) {
                            if (((Location) this.f13536b) != null) {
                            }
                        }
                    }
                }
                break;
            case 2:
                HashMap hashMap3 = this.f13539e;
                Iterator it3 = hashMap3.keySet().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    } else {
                        InterfaceC10545cz2 interfaceC10545cz23 = (InterfaceC10545cz2) hashMap3.get((Integer) it3.next());
                        if (interfaceC10545cz23 != null && interfaceC10545cz23.mo3713a()) {
                            if (((Location) this.f13536b) != null) {
                            }
                        }
                    }
                }
                break;
            case 3:
                HashMap hashMap4 = this.f13539e;
                Iterator it4 = hashMap4.keySet().iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    } else {
                        InterfaceC10545cz2 interfaceC10545cz24 = (InterfaceC10545cz2) hashMap4.get((Integer) it4.next());
                        if (interfaceC10545cz24 != null && interfaceC10545cz24.mo3713a()) {
                            if (((Location) this.f13536b) != null) {
                            }
                        }
                    }
                }
                break;
            default:
                HashMap hashMap5 = this.f13539e;
                Iterator it5 = hashMap5.keySet().iterator();
                while (it5.hasNext()) {
                    InterfaceC10545cz2 interfaceC10545cz25 = (InterfaceC10545cz2) hashMap5.get((Integer) it5.next());
                    if (interfaceC10545cz25 != null && interfaceC10545cz25.mo3713a()) {
                        break;
                    }
                }
                break;
        }
        return false;
    }

    @Override // p000.Pw2
    /* renamed from: a */
    public final void mo5774a(Location location, PState... pStateArr) {
        switch (this.f13535a) {
            case 0:
                if (pStateArr == null) {
                    EDebug.m27038l("@ CallBlock::start(): pState == null");
                    break;
                } else {
                    HandlerThread handlerThread = this.f13538d;
                    if (handlerThread == null || handlerThread.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread2 = new HandlerThread("CallBlock");
                        this.f13538d = handlerThread2;
                        handlerThread2.start();
                    }
                    if (location != null) {
                        this.f13536b = new Location(location);
                    }
                    new Handler(this.f13538d.getLooper()).post(new RunnableC12529p80(23, this, pStateArr));
                    break;
                }
                break;
            case 1:
                if (pStateArr == null) {
                    EDebug.m27038l("@ CoverageModule::start(): pState == null");
                    break;
                } else {
                    if (location != null) {
                        this.f13536b = new Location(location);
                    }
                    HandlerThread handlerThread3 = this.f13538d;
                    if (handlerThread3 == null || handlerThread3.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread4 = new HandlerThread("Coverage");
                        this.f13538d = handlerThread4;
                        handlerThread4.start();
                    }
                    new Handler(this.f13538d.getLooper()).post(new RunnableC12529p80(27, this, pStateArr));
                    break;
                }
            case 2:
                if (pStateArr == null) {
                    EDebug.m27038l("@ MobilityAndHOsModule::start(): pState == null");
                    break;
                } else {
                    HandlerThread handlerThread5 = this.f13538d;
                    if (handlerThread5 == null || handlerThread5.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread6 = new HandlerThread("MobilityAndHOs");
                        this.f13538d = handlerThread6;
                        handlerThread6.start();
                    }
                    if (location != null) {
                        this.f13536b = new Location(location);
                    }
                    new Handler(this.f13538d.getLooper()).post(new RunnableC11357hy2(this, false, pStateArr, 2));
                    break;
                }
                break;
            case 3:
                if (pStateArr == null) {
                    EDebug.m27038l("@ PoorDominanceModule::start(): pState == null");
                    break;
                } else {
                    HandlerThread handlerThread7 = this.f13538d;
                    if (handlerThread7 == null || handlerThread7.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread8 = new HandlerThread("PoorDominance");
                        this.f13538d = handlerThread8;
                        handlerThread8.start();
                    }
                    if (location != null) {
                        this.f13536b = new Location(location);
                    }
                    new Handler(this.f13538d.getLooper()).post(new RunnableC11357hy2(this, false, pStateArr, 8));
                    break;
                }
                break;
            default:
                if (pStateArr != null) {
                    HandlerThread handlerThread9 = this.f13538d;
                    if (handlerThread9 == null || handlerThread9.getState() == Thread.State.TERMINATED) {
                        HandlerThread handlerThread10 = new HandlerThread("SignalStrength");
                        this.f13538d = handlerThread10;
                        handlerThread10.start();
                    }
                    if (location != null) {
                        new Location(location);
                    }
                    new Handler(this.f13538d.getLooper()).post(new RunnableC6909J0(14, this, pStateArr));
                    break;
                }
                break;
        }
    }
}
