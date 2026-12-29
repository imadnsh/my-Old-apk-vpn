package p000;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.C5047i4;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Bz2 {

    /* renamed from: I */
    public static Integer f1465I = 0;

    /* renamed from: J */
    public static final ArrayList f1466J = new ArrayList();

    /* renamed from: K */
    public static Bz2 f1467K;

    /* renamed from: A */
    public final float[] f1468A;

    /* renamed from: B */
    public boolean f1469B;

    /* renamed from: C */
    public final Context f1470C;

    /* renamed from: D */
    public LocationManager f1471D;

    /* renamed from: E */
    public final C12175mz2 f1472E;

    /* renamed from: F */
    public final C12504oz2 f1473F;

    /* renamed from: G */
    public final C12830qz2 f1474G;

    /* renamed from: H */
    public final C13482uz2 f1475H;

    /* renamed from: a */
    public final float f1476a;

    /* renamed from: b */
    public final float f1477b;

    /* renamed from: c */
    public final float f1478c;

    /* renamed from: d */
    public final float f1479d;

    /* renamed from: e */
    public final float f1480e;

    /* renamed from: f */
    public final float f1481f;

    /* renamed from: g */
    public float f1482g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: h */
    public float f1483h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: i */
    public float f1484i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: j */
    public final TelephonyManager f1485j;

    /* renamed from: k */
    public final SensorManager f1486k;

    /* renamed from: l */
    public Boolean f1487l;

    /* renamed from: m */
    public float f1488m;

    /* renamed from: n */
    public final Calendar f1489n;

    /* renamed from: o */
    public Boolean f1490o;

    /* renamed from: p */
    public float f1491p;

    /* renamed from: q */
    public Boolean f1492q;

    /* renamed from: r */
    public float f1493r;

    /* renamed from: s */
    public int f1494s;

    /* renamed from: t */
    public final float[] f1495t;

    /* renamed from: u */
    public final float[] f1496u;

    /* renamed from: v */
    public float f1497v;

    /* renamed from: w */
    public final float[] f1498w;

    /* renamed from: x */
    public float f1499x;

    /* renamed from: y */
    public int f1500y;

    /* renamed from: z */
    public int f1501z;

    public Bz2(Context context) {
        this.f1476a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1477b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1478c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1479d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1480e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1481f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        Boolean bool = Boolean.FALSE;
        this.f1487l = bool;
        this.f1489n = Calendar.getInstance();
        this.f1490o = bool;
        this.f1492q = bool;
        this.f1494s = 0;
        this.f1495t = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f1496u = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f1497v = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1498w = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f1499x = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.f1500y = 0;
        this.f1501z = 0;
        this.f1468A = new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.f1469B = true;
        this.f1472E = new C12175mz2(this);
        this.f1473F = new C12504oz2(this);
        this.f1474G = new C12830qz2(this);
        this.f1475H = new C13482uz2();
        this.f1470C = context;
        this.f1476a = 23.0f;
        this.f1477b = 18.0f;
        this.f1478c = 15.0f;
        this.f1479d = 4.5f;
        this.f1480e = 3.5f;
        this.f1481f = 1.5f;
        this.f1486k = (SensorManager) context.getSystemService("sensor");
        this.f1485j = (TelephonyManager) context.getSystemService("phone");
    }

    /* renamed from: a */
    public static Bz2 m946a(Context context) {
        if (f1467K == null) {
            synchronized (Bz2.class) {
                try {
                    if (f1467K == null) {
                        f1467K = new Bz2(context);
                    }
                } finally {
                }
            }
        }
        return f1467K;
    }

    /* renamed from: b */
    public static void m947b(Context context, Location location, JSONObject jSONObject) {
        String str = "";
        if (m949d().intValue() >= 0) {
            jSONObject.put("autoPositionSource", "GPS");
            int intValue = f1465I.intValue();
            jSONObject.put("autoPosition", intValue != 1 ? intValue != 2 ? intValue != 3 ? "unknown" : "outdoor" : "semi" : "indoor");
            Iterator it = f1466J.iterator();
            while (it.hasNext()) {
                str = str + ((Integer) it.next()) + C5626m.f40461ad;
            }
            jSONObject.put("autoPositionSamples", str);
            return;
        }
        if (location != null && location.getSpeed() > 2.0f) {
            jSONObject.put("autoPosition", "outdoor");
            jSONObject.put("autoPositionSource", "Speed");
            return;
        }
        try {
            List<Address> fromLocation = new Geocoder(context, Locale.ENGLISH).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            if (!Pattern.compile("\\d").matcher(fromLocation.get(0).getAddressLine(0).replace(fromLocation.get(0).getPostalCode(), "")).find()) {
                jSONObject.put("autoPosition", "outdoor");
                jSONObject.put("autoPositionSource", "Address");
                return;
            }
            if (Sw2.m6824I(context)) {
                jSONObject.put("autoPosition", "indoor");
                jSONObject.put("autoPositionSource", "Wifi");
                return;
            }
            if (location.getAccuracy() < 20.0f) {
                jSONObject.put("autoPosition", "outdoor");
                jSONObject.put("autoPositionSource", "Location");
            } else if (Sw2.m6824I(context)) {
                jSONObject.put("autoPosition", "indoor");
                jSONObject.put("autoPositionSource", "Wifi");
            } else if (((WifiManager) context.getSystemService(C5047i4.f35225b)).getScanResults().size() >= 5) {
                jSONObject.put("autoPosition", "indoor");
                jSONObject.put("autoPositionSource", "Wifi");
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: c */
    public static void m948c(Bz2 bz2, GpsStatus gpsStatus) {
        double d;
        int i;
        float f;
        float f2;
        float[] fArr = bz2.f1496u;
        float[] fArr2 = bz2.f1495t;
        float[] fArr3 = bz2.f1498w;
        int maxSatellites = gpsStatus.getMaxSatellites();
        Iterator<GpsSatellite> it = gpsStatus.getSatellites().iterator();
        int i2 = 0;
        float f3 = 0.0f;
        while (true) {
            boolean hasNext = it.hasNext();
            d = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (!hasNext || i2 > maxSatellites) {
                break;
            }
            GpsSatellite next = it.next();
            int prn = next.getPrn();
            float snr = next.getSnr();
            if (snr > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                if (prn < 33) {
                    i2++;
                    f3 += snr;
                }
                if (prn <= 64 || prn >= 89) {
                }
            }
        }
        float f4 = i2;
        float f5 = f3 / f4;
        int i3 = 0;
        while (i3 < 29) {
            int i4 = i3 + 1;
            fArr2[i3] = fArr2[i4];
            i3 = i4;
        }
        fArr2[29] = f5;
        int i5 = bz2.f1494s + 1;
        bz2.f1494s = i5;
        if (i5 == 30) {
            bz2.f1469B = false;
        }
        if (!bz2.f1469B) {
            for (int i6 = 0; i6 < 20; i6++) {
                fArr[i6] = fArr2[i6] - fArr2[i6 + 9];
            }
            bz2.f1497v = fArr[0];
            for (int i7 = 1; i7 < fArr.length; i7++) {
                float f6 = fArr[i7];
                if (f6 > bz2.f1497v) {
                    bz2.f1497v = f6;
                }
            }
        }
        try {
            List<CellInfo> allCellInfo = bz2.f1485j.getAllCellInfo();
            if (!allCellInfo.isEmpty()) {
                for (int i8 = 0; i8 < allCellInfo.size(); i8++) {
                    if (allCellInfo.get(i8).isRegistered()) {
                        if (allCellInfo.get(i8) instanceof CellInfoWcdma) {
                            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) allCellInfo.get(i8);
                            CellSignalStrengthWcdma cellSignalStrength = cellInfoWcdma.getCellSignalStrength();
                            bz2.f1501z = cellInfoWcdma.getCellIdentity().getCid();
                            bz2.f1499x = cellSignalStrength.getDbm();
                        } else if (allCellInfo.get(i8) instanceof CellInfoGsm) {
                            CellInfoGsm cellInfoGsm = (CellInfoGsm) allCellInfo.get(i8);
                            CellSignalStrengthGsm cellSignalStrength2 = cellInfoGsm.getCellSignalStrength();
                            bz2.f1501z = cellInfoGsm.getCellIdentity().getCid();
                            bz2.f1499x = cellSignalStrength2.getDbm();
                        } else if (allCellInfo.get(i8) instanceof CellInfoLte) {
                            CellInfoLte cellInfoLte = (CellInfoLte) allCellInfo.get(i8);
                            CellSignalStrengthLte cellSignalStrength3 = cellInfoLte.getCellSignalStrength();
                            bz2.f1501z = cellInfoLte.getCellIdentity().getCi();
                            bz2.f1499x = cellSignalStrength3.getDbm();
                        } else if (allCellInfo.get(i8) instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) allCellInfo.get(i8);
                            CellSignalStrengthCdma cellSignalStrength4 = cellInfoCdma.getCellSignalStrength();
                            bz2.f1501z = cellInfoCdma.getCellIdentity().getBasestationId();
                            bz2.f1499x = cellSignalStrength4.getDbm();
                        }
                        if (bz2.f1501z == bz2.f1500y) {
                            int i9 = 0;
                            while (i9 < 9) {
                                int i10 = i9 + 1;
                                fArr3[i9] = fArr3[i10];
                                i9 = i10;
                            }
                            fArr3[9] = bz2.f1499x;
                            bz2.f1500y = bz2.f1501z;
                        } else {
                            for (int i11 = 0; i11 < 9; i11++) {
                                fArr3[i11] = 0.0f;
                            }
                            fArr3[9] = bz2.f1499x;
                            bz2.f1500y = bz2.f1501z;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        Calendar calendar = bz2.f1489n;
        if (bz2.f1488m > 3.0f) {
            if (bz2.f1491p > 3000.0f && f4 > bz2.f1480e) {
                bz2.f1484i += 10.0f;
            } else if (f5 > bz2.f1476a) {
                if (f4 > bz2.f1480e) {
                    bz2.f1484i += 9.0f;
                } else if (f4 > bz2.f1481f) {
                    bz2.f1483h += 8.0f;
                } else {
                    bz2.f1482g += 9.0f;
                }
            } else if (f5 > bz2.f1477b) {
                if (f4 <= bz2.f1480e) {
                    bz2.f1482g += 8.0f;
                } else if (bz2.f1497v > 6.5d) {
                    bz2.f1482g += 9.0f;
                } else {
                    bz2.f1483h += 8.0f;
                }
            } else if (f4 < bz2.f1479d || f5 < bz2.f1478c) {
                bz2.f1482g += 10.0f;
            } else if (calendar.get(11) <= 9 || calendar.get(11) >= 17) {
                if (bz2.f1497v > 6.5d) {
                    bz2.f1482g += 7.0f;
                }
            } else if (bz2.f1491p < 1500.0f) {
                bz2.f1482g += 9.0f;
            }
            i = 0;
        } else {
            double d2 = i2;
            i = 0;
            if (d2 > 4.5d && f5 > bz2.f1479d - 2.0f) {
                bz2.f1484i += 9.0f;
            }
            if (d2 > 4.5d) {
                f = 2.0f;
                f2 = f5;
                if (bz2.f1497v > 6.5d && f2 < bz2.f1480e - 2.0f) {
                    bz2.f1482g += 7.0f;
                }
            } else {
                f = 2.0f;
                f2 = f5;
            }
            if (d2 > 2.5d && f2 > bz2.f1477b - f && f2 < bz2.f1479d - f) {
                bz2.f1483h += 7.0f;
            }
            if (d2 < 2.5d && f2 < bz2.f1481f - f) {
                bz2.f1482g += 9.0f;
            }
            if (d2 < 0.5d) {
                bz2.f1482g += 10.0f;
            }
        }
        float f7 = fArr3[i];
        if (f7 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f8 = fArr3[9] - f7;
            if (f8 > 10.0f) {
                bz2.f1484i += 6.0f;
            } else if (f8 < -10.0f) {
                bz2.f1482g += 6.0f;
            }
        }
        float[] fArr4 = bz2.f1468A;
        int i12 = i;
        while (i12 < 9) {
            int i13 = i12 + 1;
            fArr4[i12] = fArr4[i13];
            i12 = i13;
        }
        fArr4[9] = bz2.f1493r;
        if (fArr4[i] != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            double d3 = 0.0d;
            for (int i14 = i; i14 < fArr4.length; i14++) {
                d3 += fArr4[i14];
            }
            double length = d3 / fArr4.length;
            for (int i15 = i; i15 < fArr4.length; i15++) {
                double d4 = fArr4[i15] - length;
                d += d4 * d4;
            }
            if (((float) d) / fArr4.length > 150.0f) {
                bz2.f1482g += 3.0f;
            }
        }
        float f9 = bz2.f1484i;
        float f10 = bz2.f1482g;
        if (f9 <= f10 || f9 <= bz2.f1483h) {
            float f11 = bz2.f1483h;
            if (f11 > f10 && f11 > f9) {
                f1465I = 2;
            } else if (f10 > f9 && f10 > f11) {
                f1465I = 1;
            } else if (f10 == f9 && f10 == f11) {
                f1465I = Integer.valueOf(i);
            }
        } else {
            f1465I = 3;
        }
        f1466J.add(m949d());
        bz2.f1482g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bz2.f1483h = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        bz2.f1484i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: d */
    public static Integer m949d() {
        int intValue = f1465I.intValue();
        return Integer.valueOf(intValue != 1 ? intValue != 2 ? intValue != 3 ? -1 : 0 : 50 : 100);
    }

    /* renamed from: e */
    public final void m950e() {
        f1466J.clear();
        SensorManager sensorManager = this.f1486k;
        for (Sensor sensor : sensorManager.getSensorList(-1)) {
            if (sensor.getType() == 5) {
                this.f1490o = Boolean.TRUE;
            }
            if (sensor.getType() == 8) {
                this.f1487l = Boolean.TRUE;
            }
            if (sensor.getType() == 2) {
                this.f1492q = Boolean.TRUE;
            }
        }
        boolean booleanValue = this.f1490o.booleanValue();
        C12175mz2 c12175mz2 = this.f1472E;
        if (booleanValue) {
            sensorManager.registerListener(c12175mz2, sensorManager.getDefaultSensor(5), 3);
        }
        if (this.f1487l.booleanValue()) {
            sensorManager.registerListener(c12175mz2, sensorManager.getDefaultSensor(8), 3);
        }
        if (this.f1492q.booleanValue()) {
            sensorManager.registerListener(c12175mz2, sensorManager.getDefaultSensor(2), 3);
        }
        Context context = this.f1470C;
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        this.f1471D = locationManager;
        if (locationManager.isProviderEnabled("gps") && context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            AbstractC6490eM.m29045N(context).execute(new Zn2(this, 19));
        }
    }

    /* renamed from: f */
    public final void m951f() {
        try {
            this.f1486k.unregisterListener(this.f1472E);
            if (Build.VERSION.SDK_INT >= 30) {
                this.f1471D.unregisterGnssStatusCallback(this.f1474G);
            } else {
                this.f1471D.removeGpsStatusListener(this.f1473F);
            }
            this.f1471D.removeUpdates(this.f1475H);
        } catch (Exception unused) {
        }
    }
}
