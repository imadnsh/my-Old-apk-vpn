package com.speedchecker.android.sdk.Models.Config;

import java.util.List;
import p000.JQ1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Job {

    @JQ1("actionBufferExpireTime")
    @Deprecated
    private long actionBufferExpireTime;

    @JQ1("appIds")
    private List<String> appIds;

    @JQ1("commands")
    private List<Command> commands;

    @JQ1("countries")
    private List<String> countries;

    @JQ1("gridSize")
    private long gridSize;

    @JQ1("hourlyFrequency")
    public Double hourlyFrequency;

    /* renamed from: id */
    @JQ1("id")
    private String f41258id;

    @JQ1("ignoreAreas")
    private List<IgnoreArea> ignoreAreas;

    @JQ1("sdkVersions")
    private List<String> sdkVersions;

    @JQ1("testAreas")
    private List<TestArea> testAreas;

    public Job() {
        this.appIds = null;
        this.countries = null;
        this.sdkVersions = null;
        this.testAreas = null;
        this.ignoreAreas = null;
        this.actionBufferExpireTime = 0L;
        this.commands = null;
    }

    public List<String> getAppIds() {
        return this.appIds;
    }

    public List<Command> getCommands() {
        return this.commands;
    }

    public List<String> getCountries() {
        return this.countries;
    }

    public long getGridSize() {
        return this.gridSize;
    }

    public String getId() {
        return this.f41258id;
    }

    public List<IgnoreArea> getIgnoreAreas() {
        return this.ignoreAreas;
    }

    public List<String> getSdkVersions() {
        return this.sdkVersions;
    }

    public List<TestArea> getTestAreas() {
        return this.testAreas;
    }

    public void setAppIds(List<String> list) {
        this.appIds = list;
    }

    public void setCommands(List<Command> list) {
        this.commands = list;
    }

    public void setGridSize(long j) {
        this.gridSize = j;
    }

    public void setId(String str) {
        this.f41258id = str;
    }

    public void setIgnoreAreas(List<IgnoreArea> list) {
        this.ignoreAreas = list;
    }

    public void setSdkVersions(List<String> list) {
        this.sdkVersions = list;
    }

    public void setTestAreas(List<TestArea> list) {
        this.testAreas = list;
    }

    public Job(String str, List<String> list, List<TestArea> list2, List<IgnoreArea> list3, long j, List<Command> list4) {
        this.countries = null;
        this.sdkVersions = null;
        this.actionBufferExpireTime = 0L;
        this.f41258id = str;
        this.appIds = list;
        this.testAreas = list2;
        this.ignoreAreas = list3;
        this.gridSize = j;
        this.commands = list4;
    }
}
