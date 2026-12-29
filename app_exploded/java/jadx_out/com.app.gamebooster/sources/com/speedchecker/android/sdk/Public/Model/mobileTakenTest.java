package com.speedchecker.android.sdk.Public.Model;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.speedchecker.android.sdk.Public.Server;
import com.speedchecker.android.sdk.Public.SpeedTestResult;
import p000.AbstractC10684dr2;
import p000.C10381bz2;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class mobileTakenTest {

    @JQ1("BuildId")
    public String BuildId;

    @JQ1("CDNPoP")
    public String CDNPoP;

    @JQ1("CarrierName")
    public String CarrierName;

    @JQ1("Device")
    public String Device;

    @JQ1("DeviceBrand")
    public String DeviceBrand;

    @JQ1("DeviceCdmaCellId")
    public int DeviceCdmaCellId;

    @JQ1("DeviceGsmCellId")
    public int DeviceGsmCellId;

    @JQ1("DeviceHardware")
    public String DeviceHardware;

    @JQ1("DeviceModel")
    public String DeviceModel;

    @JQ1("DeviceProduct")
    public String DeviceProduct;

    @JQ1("Download")
    public Speed Download;

    @JQ1("IsoCountryCode")
    public String IsoCountryCode;

    @JQ1("Manufacturer")
    public String Manufacturer;

    @JQ1("MobileCountryCode")
    public String MobileCountryCode;

    @JQ1("MobileNetworkCode")
    public String MobileNetworkCode;

    @JQ1("NetworkOperatorCode")
    public String NetworkOperatorCode;

    @JQ1("NetworkOperatorName")
    public String NetworkOperatorName;

    @JQ1("Ping")
    public PingResult Ping;

    @JQ1("Server")
    public Server Server;

    @JQ1("Upload")
    public Speed Upload;

    @JQ1("User")
    public User User;

    @JQ1("VpnActive")
    public int VpnActive;

    public static class PingResult {
        public Integer time;

        public PingResult() {
        }

        public String toString() {
            return "time - " + this.time;
        }

        public PingResult(int i) {
            this.time = Integer.valueOf(i);
        }
    }

    public static class Speed {
        public Integer speedInKbps;

        public Speed() {
        }

        public String toString() {
            return "speedInKbps - " + this.speedInKbps;
        }

        public Speed(int i) {
            this.speedInKbps = Integer.valueOf(i);
        }
    }

    public class User {
        public Client Client;

        /* renamed from: Id */
        public Integer f41266Id;
        public Location Location;

        public User(Integer num, Client client, Location location) {
            this.f41266Id = num;
            this.Client = client;
            this.Location = location;
        }
    }

    public mobileTakenTest(Context context) {
        init(context);
    }

    private void init(Context context) {
        C10381bz2.m10882t().getClass();
        TelephonyManager m10876A = C10381bz2.m10876A(context);
        if (m10876A != null) {
            this.NetworkOperatorName = m10876A.getNetworkOperatorName();
            this.NetworkOperatorCode = m10876A.getNetworkOperator();
            this.IsoCountryCode = m10876A.getNetworkCountryIso();
        }
        this.DeviceBrand = Build.BRAND;
        this.Device = Build.DEVICE;
        this.DeviceHardware = Build.HARDWARE;
        this.BuildId = Build.ID;
        this.Manufacturer = Build.MANUFACTURER;
        this.DeviceModel = Build.MODEL;
        this.DeviceProduct = Build.PRODUCT;
        this.DeviceCdmaCellId = new CdmaCellLocation().getBaseStationId();
        this.DeviceGsmCellId = new GsmCellLocation().getCid();
        this.CarrierName = this.NetworkOperatorName;
        if (TextUtils.isEmpty(this.NetworkOperatorCode) || this.NetworkOperatorCode.length() < 3) {
            return;
        }
        this.MobileCountryCode = this.NetworkOperatorCode.substring(0, 3);
        if (this.NetworkOperatorCode.length() >= 4) {
            this.MobileNetworkCode = this.NetworkOperatorCode.substring(3);
        }
    }

    public String toString() {
        return "downloadSpeed - " + this.Download + ", uploadSpeed - " + this.Upload + ", pingResult - " + this.Ping + ", user - " + this.User + ", server - " + this.Server + ", networkOperatorCode - " + this.NetworkOperatorCode + ", networkOperatorName - " + this.NetworkOperatorName + ", device - " + this.Device + ", deviceBrand - " + this.DeviceBrand + ", deviceHardware - " + this.DeviceHardware + ", deviceModel - " + this.DeviceModel + ", deviceProduct - " + this.DeviceProduct + ", deviceCdmaCellId - " + this.DeviceCdmaCellId + ", deviceGsmCellId - " + this.DeviceGsmCellId + ", build_id - " + this.BuildId + ", manufacturer - " + this.Manufacturer + ", carrierName - " + this.CarrierName + ", isoCountryCode - " + this.IsoCountryCode + ", mobileCountryCode - " + this.MobileCountryCode + ", mobileNetworkCode - " + this.MobileNetworkCode + ", CDNPoP - " + this.CDNPoP + ", vpnActive - " + this.VpnActive;
    }

    public mobileTakenTest(User user, Context context) {
        init(context);
        this.User = user;
    }

    public mobileTakenTest(Context context, int i, Location location, Server server, SpeedTestResult speedTestResult, int i2) {
        this.User = new User(Integer.valueOf(i), new Client(AbstractC10684dr2.f43665a), location);
        this.Server = server;
        this.Ping = new PingResult(speedTestResult.getPing().intValue());
        this.Download = new Speed((int) (speedTestResult.getDownloadSpeed().floatValue() * 1000.0f));
        this.Upload = new Speed((int) (speedTestResult.getUploadSpeed().floatValue() * 1000.0f));
        this.VpnActive = i2;
        if (server.Domain.contains("loadingtest.com")) {
            this.CDNPoP = server.Location.City;
        }
        init(context);
    }
}
