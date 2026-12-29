package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.InterfaceC6831M0;
import io.sentry.InterfaceC7263p1;
import java.io.IOException;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class DebugImage implements InterfaceC6831M0 {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    private String arch;
    private String codeFile;
    private String codeId;
    private String debugFile;
    private String debugId;
    private String imageAddr;
    private Long imageSize;
    private String type;
    private Map<String, Object> unknown;
    private String uuid;

    public String getArch() {
        return this.arch;
    }

    public String getCodeFile() {
        return this.codeFile;
    }

    public String getCodeId() {
        return this.codeId;
    }

    public String getDebugFile() {
        return this.debugFile;
    }

    public String getDebugId() {
        return this.debugId;
    }

    public String getImageAddr() {
        return this.imageAddr;
    }

    public Long getImageSize() {
        return this.imageSize;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUuid() {
        return this.uuid;
    }

    @Override // io.sentry.InterfaceC6831M0
    public void serialize(InterfaceC7263p1 interfaceC7263p1, ILogger iLogger) throws IOException {
        interfaceC7263p1.beginObject();
        if (this.uuid != null) {
            interfaceC7263p1.mo30639l("uuid").mo30640n(this.uuid);
        }
        if (this.type != null) {
            interfaceC7263p1.mo30639l("type").mo30640n(this.type);
        }
        if (this.debugId != null) {
            interfaceC7263p1.mo30639l("debug_id").mo30640n(this.debugId);
        }
        if (this.debugFile != null) {
            interfaceC7263p1.mo30639l("debug_file").mo30640n(this.debugFile);
        }
        if (this.codeId != null) {
            interfaceC7263p1.mo30639l("code_id").mo30640n(this.codeId);
        }
        if (this.codeFile != null) {
            interfaceC7263p1.mo30639l("code_file").mo30640n(this.codeFile);
        }
        if (this.imageAddr != null) {
            interfaceC7263p1.mo30639l("image_addr").mo30640n(this.imageAddr);
        }
        if (this.imageSize != null) {
            interfaceC7263p1.mo30639l("image_size").mo30645s(this.imageSize);
        }
        if (this.arch != null) {
            interfaceC7263p1.mo30639l("arch").mo30640n(this.arch);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String str : map.keySet()) {
                interfaceC7263p1.mo30639l(str).mo30647u(iLogger, this.unknown.get(str));
            }
        }
        interfaceC7263p1.endObject();
    }

    public void setArch(String str) {
        this.arch = str;
    }

    public void setCodeFile(String str) {
        this.codeFile = str;
    }

    public void setCodeId(String str) {
        this.codeId = str;
    }

    public void setDebugFile(String str) {
        this.debugFile = str;
    }

    public void setDebugId(String str) {
        this.debugId = str;
    }

    public void setImageAddr(String str) {
        this.imageAddr = str;
    }

    public void setImageSize(Long l) {
        this.imageSize = l;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setImageSize(long j) {
        this.imageSize = Long.valueOf(j);
    }
}
