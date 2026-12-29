package com.speedchecker.android.sdk.Public;

import java.util.Locale;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Server {
    public static final int CUSTOM_SERVER_ID = 0;

    @JQ1("CustomDownloadURL")
    public String CustomDownloadURL;

    @JQ1("CustomUploadURL")
    public String CustomUploadURL;

    @JQ1("Domain")
    public String Domain;

    @JQ1("DownloadFolderPath")
    public String DownloadFolderPath;

    /* renamed from: Id */
    @JQ1("Id")
    public Integer f41267Id;

    @JQ1("Location")
    public Location Location;

    @JQ1("Scheme")
    public String Scheme;

    @JQ1("Script")
    public String Script;

    @JQ1("ServerTime")
    public String ServerTime;

    @JQ1("UploadFolderPath")
    public String UploadFolderPath;

    @JQ1("UserIP")
    public String UserIP;

    @JQ1("UserISP")
    public String UserISP;

    @JQ1("Version")
    public Integer Version;

    @JQ1("closeServer")
    public Boolean closeServer;

    public class Location {

        @JQ1("Accuracy")
        private Double Accuracy;

        @JQ1("Latitude")
        private Double Latitude;

        @JQ1("Longitude")
        private Double Longitude;

        @JQ1("City")
        public String City = "";

        @JQ1("ContinentCode")
        public String ContinentCode = "";

        @JQ1("Country")
        public String Country = "";

        @JQ1("CountryCode")
        public String CountryCode = "";

        @JQ1("PostCode")
        private String PostCode = "";

        @JQ1("IPAddress")
        private String IPAddress = "";

        public Location() {
        }

        public String toString() {
            return "Location{City='" + this.City + "', ContinentCode='" + this.ContinentCode + "', Country='" + this.Country + "', CountryCode='" + this.CountryCode + "', PostCode='" + this.PostCode + "', IPAddress='" + this.IPAddress + "', Latitude=" + this.Latitude + ", Longitude=" + this.Longitude + ", Accuracy=" + this.Accuracy + '}';
        }
    }

    public Server() {
    }

    public void copy(Server server) {
        if (server == null) {
            return;
        }
        this.f41267Id = server.f41267Id;
        this.Domain = server.Domain;
        this.Version = server.Version;
        this.Scheme = server.Scheme;
        this.Script = server.Script;
        this.DownloadFolderPath = server.DownloadFolderPath;
        this.UploadFolderPath = server.UploadFolderPath;
        this.closeServer = server.closeServer;
        this.CustomDownloadURL = server.CustomDownloadURL;
        this.CustomUploadURL = server.CustomUploadURL;
        this.UserIP = server.UserIP;
        this.UserISP = server.UserISP;
        Location location = new Location();
        this.Location = location;
        this.ServerTime = server.ServerTime;
        Location location2 = server.Location;
        if (location2 != null) {
            location.City = location2.City;
            location.ContinentCode = location2.ContinentCode;
            location.Country = location2.Country;
            location.CountryCode = location2.CountryCode;
            location.PostCode = location2.PostCode;
            this.Location.IPAddress = server.Location.IPAddress;
            this.Location.Latitude = server.Location.Latitude;
            this.Location.Longitude = server.Location.Longitude;
            this.Location.Accuracy = server.Location.Accuracy;
        }
    }

    public boolean equals(Object obj) {
        return this.f41267Id.equals(((Server) obj).f41267Id);
    }

    public String printInfo() {
        Location location = this.Location;
        if (location == null) {
            return "";
        }
        Locale locale = Locale.US;
        return AbstractC8323vk.m35212w(location.City, ", ", location.Country);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Server{Id=");
        sb.append(this.f41267Id);
        sb.append(", Domain='");
        sb.append(this.Domain);
        sb.append("', Version=");
        sb.append(this.Version);
        sb.append(", Location=");
        sb.append(this.Location);
        sb.append(", Scheme='");
        sb.append(this.Scheme);
        sb.append("', Script='");
        sb.append(this.Script);
        sb.append("', DownloadFolderPath='");
        sb.append(this.DownloadFolderPath);
        sb.append("', UploadFolderPath='");
        sb.append(this.UploadFolderPath);
        sb.append("', closeServer=");
        sb.append(this.closeServer);
        sb.append(", UserIP='");
        sb.append(this.UserIP);
        sb.append("', UserISP='");
        sb.append(this.UserISP);
        sb.append("', CustomDownloadURL='");
        sb.append(this.CustomDownloadURL);
        sb.append("', CustomUploadURL='");
        return AbstractC0804Lz.m4595l(this.CustomUploadURL, "'}", sb);
    }

    public Server(Server server) {
        copy(server);
    }
}
