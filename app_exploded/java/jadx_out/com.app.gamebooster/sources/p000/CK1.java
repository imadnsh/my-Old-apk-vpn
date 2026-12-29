package p000;

import com.adjust.sdk.Constants;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.horcrux.svg.SVGLength$UnitType;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CK1 {

    /* renamed from: a */
    public final double f1794a;

    /* renamed from: b */
    public final SVGLength$UnitType f1795b;

    public CK1() {
        this.f1794a = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.f1795b = SVGLength$UnitType.UNKNOWN;
    }

    /* renamed from: a */
    public static ArrayList m1159a(Dynamic dynamic) {
        int i = BK1.f977a[dynamic.getType().ordinal()];
        if (i == 1) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(new CK1(dynamic.asDouble()));
            return arrayList;
        }
        int i2 = 0;
        if (i == 2) {
            String[] split = dynamic.asString().trim().replaceAll(",", " ").split(" ");
            ArrayList arrayList2 = new ArrayList(split.length);
            int length = split.length;
            while (i2 < length) {
                arrayList2.add(new CK1(split[i2]));
                i2++;
            }
            return arrayList2;
        }
        if (i != 3) {
            return null;
        }
        ReadableArray asArray = dynamic.asArray();
        int size = asArray.size();
        ArrayList arrayList3 = new ArrayList(size);
        while (i2 < size) {
            arrayList3.add(m1160b(asArray.getDynamic(i2)));
            i2++;
        }
        return arrayList3;
    }

    /* renamed from: b */
    public static CK1 m1160b(Dynamic dynamic) {
        int i = BK1.f977a[dynamic.getType().ordinal()];
        return i != 1 ? i != 2 ? new CK1() : new CK1(dynamic.asString()) : new CK1(dynamic.asDouble());
    }

    /* renamed from: c */
    public static String m1161c(Dynamic dynamic) {
        int i = BK1.f977a[dynamic.getType().ordinal()];
        if (i == 1) {
            return String.valueOf(dynamic.asDouble());
        }
        if (i != 2) {
            return null;
        }
        return dynamic.asString();
    }

    public CK1(double d) {
        this.f1794a = d;
        this.f1795b = SVGLength$UnitType.NUMBER;
    }

    public CK1(String str) {
        String trim = str.trim();
        int length = trim.length();
        int i = length - 1;
        if (length != 0 && !trim.equals(Constants.NORMAL)) {
            if (trim.codePointAt(i) == 37) {
                this.f1795b = SVGLength$UnitType.PERCENTAGE;
                this.f1794a = Double.valueOf(trim.substring(0, i)).doubleValue();
                return;
            }
            int i2 = length - 2;
            if (i2 > 0) {
                String substring = trim.substring(i2);
                substring.getClass();
                switch (substring) {
                    case "cm":
                        this.f1795b = SVGLength$UnitType.CM;
                        length = i2;
                        break;
                    case "em":
                        this.f1795b = SVGLength$UnitType.EMS;
                        length = i2;
                        break;
                    case "ex":
                        this.f1795b = SVGLength$UnitType.EXS;
                        length = i2;
                        break;
                    case "in":
                        this.f1795b = SVGLength$UnitType.IN;
                        length = i2;
                        break;
                    case "mm":
                        this.f1795b = SVGLength$UnitType.MM;
                        length = i2;
                        break;
                    case "pc":
                        this.f1795b = SVGLength$UnitType.PC;
                        length = i2;
                        break;
                    case "pt":
                        this.f1795b = SVGLength$UnitType.PT;
                        length = i2;
                        break;
                    case "px":
                        this.f1795b = SVGLength$UnitType.NUMBER;
                        length = i2;
                        break;
                    default:
                        this.f1795b = SVGLength$UnitType.NUMBER;
                        break;
                }
                this.f1794a = Double.valueOf(trim.substring(0, length)).doubleValue();
                return;
            }
            this.f1795b = SVGLength$UnitType.NUMBER;
            this.f1794a = Double.valueOf(trim).doubleValue();
            return;
        }
        this.f1795b = SVGLength$UnitType.UNKNOWN;
        this.f1794a = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }
}
