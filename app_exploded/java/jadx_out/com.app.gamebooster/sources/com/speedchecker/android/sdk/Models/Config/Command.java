package com.speedchecker.android.sdk.Models.Config;

import com.google.firebase.messaging.Constants;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.speedchecker.android.sdk.Public.EDebug;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import p000.GD0;
import p000.JQ1;
import p000.Sw2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class Command {

    @JQ1("areaInterval")
    private long areaInterval;

    @JQ1(InterfaceC5312f.b.f37475g)
    private String command;

    @JQ1("connectionType")
    private String connectionType;

    @JQ1("count")
    private long count;

    @JQ1("excludeDateRanges")
    private ArrayList<DateRange> excludeDateRanges;

    @JQ1("excludedHourRanges")
    private ArrayList<DateRange> excludedHourRanges;

    @JQ1("excludedHourRangesHHmm")
    public ArrayList<DateRangeString> excludedHourRangesHHmm;

    @JQ1("gridInterval")
    private long gridInterval;

    /* renamed from: id */
    @JQ1("id")
    private String f41254id;

    @JQ1("minTrafficMb")
    public Double minTrafficMb;

    @JQ1("runInRoaming")
    private boolean runInRoaming;

    public static class DateRange {

        @JQ1(Constants.MessagePayloadKeys.FROM)
        public Long from;

        /* renamed from: to */
        @JQ1("to")
        public Long f41255to;
    }

    public static class DateRangeString {

        @JQ1(Constants.MessagePayloadKeys.FROM)
        public String from;

        /* renamed from: to */
        @JQ1("to")
        public String f41256to;
    }

    public long getAreaInterval() {
        return this.areaInterval;
    }

    public String getCommand() {
        return this.command;
    }

    public String getConnectionType() {
        return this.connectionType;
    }

    public long getCount() {
        return this.count;
    }

    public long getGridInterval() {
        return this.gridInterval;
    }

    public String getId() {
        return this.f41254id;
    }

    public Boolean isAllowedByDateRange() {
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList<DateRange> arrayList = this.excludeDateRanges;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<DateRange> it = this.excludeDateRanges.iterator();
            while (it.hasNext()) {
                DateRange next = it.next();
                if (currentTimeMillis > next.from.longValue() && currentTimeMillis < next.f41255to.longValue()) {
                    EDebug.m27038l("@ ConfigJobHelper::prepareGridTest()::Command skipped by date range");
                    return Boolean.FALSE;
                }
            }
        }
        return Boolean.valueOf(Sw2.m6858w(this.excludedHourRangesHHmm, Integer.valueOf(Calendar.getInstance().get(11)), Integer.valueOf(Calendar.getInstance().get(12))));
    }

    public boolean isRunInRoaming() {
        return this.runInRoaming;
    }

    public void setAreaInterval(long j) {
        this.areaInterval = j;
    }

    public void setCommand(String str) {
        this.command = str;
    }

    public void setConnectionType(String str) {
        this.connectionType = str;
    }

    public void setCount(long j) {
        this.count = j;
    }

    public void setGridInterval(long j) {
        this.gridInterval = j;
    }

    public void setId(String str) {
        this.f41254id = str;
    }

    public void setRunInRoaming(boolean z) {
        this.runInRoaming = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Command{id='");
        sb.append(this.f41254id);
        sb.append("', command='");
        sb.append(this.command);
        sb.append("', connectionType='");
        sb.append(this.connectionType);
        sb.append("', count=");
        sb.append(this.count);
        sb.append(", areaInterval=");
        sb.append(this.areaInterval);
        sb.append(", gridInterval=");
        sb.append(this.gridInterval);
        sb.append(", runInRoaming=");
        return GD0.m2532n(sb, this.runInRoaming, '}');
    }
}
