package com.adapty.p007ui.internal.script;

import com.ironsource.C5126m4;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC13814x12;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.C10428cG1;
import p000.C12994s00;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001b\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u001fJ\u001b\u0010\"\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\"\u0010\u001cJ\u001b\u0010#\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b#\u0010\u001cJ\u001b\u0010$\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b$\u0010\u001cR\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m32050d2 = {"Lcom/adapty/ui/internal/script/JSPathUtils;", "", "<init>", "()V", "Lcom/adapty/ui/internal/script/PathComponent;", "firstComponent", "", "prologueStatements", "(Lcom/adapty/ui/internal/script/PathComponent;)Ljava/lang/String;", "baseVar", "", "components", "bracketChain", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "path", "parsePath", "(Ljava/lang/String;)Ljava/util/List;", "basePath", "variableName", "buildPath", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "s", "escapeJsString", "(Ljava/lang/String;)Ljava/lang/String;", "", "isValidJsIdentifier", "(Ljava/lang/String;)Z", "generateHasFunctionScript", "(Ljava/util/List;)Ljava/lang/String;", "paramsJson", "generateCallScript", "(Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;", "valueJson", "generateSetValueScript", "generateGetValueScript", "generateHasScript", "generateGetJsonScript", "LcG1;", "JS_IDENTIFIER_REGEX", "LcG1;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class JSPathUtils {
    public static final JSPathUtils INSTANCE = new JSPathUtils();
    private static final C10428cG1 JS_IDENTIFIER_REGEX = new C10428cG1("^[a-zA-Z_$][a-zA-Z0-9_$]*$");

    private JSPathUtils() {
    }

    private final String bracketChain(String baseVar, List<PathComponent> components) {
        return components.isEmpty() ? baseVar : AbstractC0804Lz.m4593j(baseVar, AbstractC8207tz.m34802X0(components, "", null, null, JSPathUtils$bracketChain$1.INSTANCE, 30));
    }

    private final String prologueStatements(PathComponent firstComponent) {
        String escapeJsString = escapeJsString(firstComponent.getValue());
        StringBuilder sb = new StringBuilder("var g=typeof globalThis!==\"undefined\"?globalThis:this;");
        sb.append("var r=g[\"" + escapeJsString + "\"];");
        if (isValidJsIdentifier(firstComponent.getValue())) {
            sb.append("if(r===undefined)try{r=" + firstComponent.getValue() + "}catch(x){}");
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    public final List<PathComponent> buildPath(String basePath, String variableName) {
        AbstractC10379bz0.m10865q(variableName, "variableName");
        return AbstractC8207tz.m34810f1(parsePath(variableName), basePath != null ? parsePath(basePath) : C12994s00.f56619a);
    }

    public final String escapeJsString(String s) {
        AbstractC10379bz0.m10865q(s, "s");
        StringBuilder sb = new StringBuilder(s.length() + 8);
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char charAt = s.charAt(i);
            if (charAt == '\\') {
                sb.append("\\\\");
            } else if (charAt == '\"') {
                sb.append("\\\"");
            } else if (charAt == '\n') {
                sb.append("\\n");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt == '\t') {
                sb.append("\\t");
            } else if (charAt == 0) {
                sb.append("\\0");
            } else if (charAt == 8232) {
                sb.append("\\u2028");
            } else if (charAt == 8233) {
                sb.append("\\u2029");
            } else {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    public final String generateCallScript(List<PathComponent> path, String paramsJson) {
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(paramsJson, "paramsJson");
        if (path.isEmpty()) {
            throw new IllegalArgumentException("Path must not be empty for function call");
        }
        StringBuilder sb = new StringBuilder("(function(){");
        sb.append(prologueStatements(path.get(0)));
        if (path.size() == 1) {
            sb.append("if(typeof r===\"function\")r(" + paramsJson + ");");
        } else {
            String bracketChain = bracketChain(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, path.subList(1, path.size() - 1));
            String m35203n = AbstractC8323vk.m35203n("\"", escapeJsString(((PathComponent) AbstractC8207tz.m34804Z0(path)).getValue()), "\"");
            sb.append(AbstractC8432xM.m35722h(AbstractC13186t92.m34593k("var p=", bracketChain, ";if(p!=null&&typeof p[", m35203n, "]===\"function\")p["), m35203n, "](", paramsJson, ");"));
        }
        sb.append("})()");
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    public final String generateGetJsonScript(List<PathComponent> path) {
        AbstractC10379bz0.m10865q(path, "path");
        if (path.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return AbstractC0804Lz.m4594k("(function(){try{", prologueStatements(path.get(0)), "return JSON.stringify(", bracketChain(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, AbstractC8207tz.m34792N0(path)), ")}catch(e){return \"null\"}})()");
    }

    public final String generateGetValueScript(List<PathComponent> path) {
        AbstractC10379bz0.m10865q(path, "path");
        if (path.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return AbstractC0804Lz.m4594k("(function(){try{", prologueStatements(path.get(0)), "return ", bracketChain(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, AbstractC8207tz.m34792N0(path)), "}catch(e){return undefined}})()");
    }

    public final String generateHasFunctionScript(List<PathComponent> path) {
        AbstractC10379bz0.m10865q(path, "path");
        if (path.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return AbstractC0804Lz.m4594k("(function(){try{", prologueStatements(path.get(0)), "return typeof ", bracketChain(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, AbstractC8207tz.m34792N0(path)), "===\"function\"}catch(e){return false}})()");
    }

    public final String generateHasScript(List<PathComponent> path) {
        AbstractC10379bz0.m10865q(path, "path");
        if (path.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return AbstractC0804Lz.m4594k("(function(){try{", prologueStatements(path.get(0)), "return typeof ", bracketChain(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, AbstractC8207tz.m34792N0(path)), "!==\"undefined\"}catch(e){return false}})()");
    }

    public final String generateSetValueScript(List<PathComponent> path, String valueJson) {
        AbstractC10379bz0.m10865q(path, "path");
        AbstractC10379bz0.m10865q(valueJson, "valueJson");
        if (path.isEmpty()) {
            throw new IllegalArgumentException("Path must not be empty for set value");
        }
        int i = 1;
        if (path.size() == 1) {
            return AbstractC0804Lz.m4594k("(function(){var g=typeof globalThis!==\"undefined\"?globalThis:this;g[", AbstractC8323vk.m35203n("\"", escapeJsString(path.get(0).getValue()), "\""), "]=", valueJson, ";})()");
        }
        StringBuilder sb = new StringBuilder("(function(){");
        sb.append(prologueStatements(path.get(0)));
        sb.append("if(r===undefined||r===null)r=g[" + AbstractC8323vk.m35203n("\"", escapeJsString(path.get(0).getValue()), "\"") + "]={};");
        int size = path.size() - 1;
        String str = AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ;
        while (i < size) {
            String m35203n = AbstractC8323vk.m35203n("\"", escapeJsString(path.get(i).getValue()), "\"");
            String m34592j = AbstractC13186t92.m34592j(str, C5126m4.j.f36037d, m35203n, C5126m4.j.f36039e);
            sb.append(AbstractC8432xM.m35722h(AbstractC13186t92.m34593k("if(", m34592j, "===undefined||", m34592j, "===null)"), str, C5126m4.j.f36037d, m35203n, "]={};"));
            i++;
            str = m34592j;
        }
        StringBuilder m35725k = AbstractC8432xM.m35725k(str, C5126m4.j.f36037d, AbstractC8323vk.m35203n("\"", escapeJsString(((PathComponent) AbstractC8207tz.m34804Z0(path)).getValue()), "\""), "]=", valueJson);
        m35725k.append(";");
        sb.append(m35725k.toString());
        sb.append("})()");
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "sb.toString()");
        return sb2;
    }

    public final boolean isValidJsIdentifier(String s) {
        AbstractC10379bz0.m10865q(s, "s");
        return JS_IDENTIFIER_REGEX.m11017c(s);
    }

    public final List<PathComponent> parsePath(String path) {
        int i;
        AbstractC10379bz0.m10865q(path, "path");
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < path.length()) {
            if (!AbstractC10379bz0.m10830M(path.charAt(i2))) {
                if (path.charAt(i2) == '[') {
                    do {
                        i2++;
                        if (i2 >= path.length()) {
                            break;
                        }
                    } while (AbstractC10379bz0.m10830M(path.charAt(i2)));
                    if (i2 >= path.length() || !(path.charAt(i2) == '\"' || path.charAt(i2) == '\'' || path.charAt(i2) == '`')) {
                        i = i2;
                        while (i < path.length() && path.charAt(i) != ']') {
                            i++;
                        }
                        String substring = path.substring(i2, i);
                        AbstractC10379bz0.m10864p(substring, "substring(...)");
                        String obj = AbstractC13814x12.m35628n1(substring).toString();
                        if (i < path.length()) {
                            i++;
                        }
                        if (obj.length() > 0) {
                            arrayList.add(new PathComponent(obj));
                        }
                    } else {
                        char charAt = path.charAt(i2);
                        int i3 = i2 + 1;
                        int i4 = i3;
                        while (i4 < path.length() && path.charAt(i4) != charAt) {
                            i4 = (path.charAt(i4) != '\\' || i4 + 1 >= path.length()) ? i4 + 1 : i4 + 2;
                        }
                        String substring2 = path.substring(i3, i4);
                        AbstractC10379bz0.m10864p(substring2, "substring(...)");
                        do {
                            i4++;
                            if (i4 >= path.length()) {
                                break;
                            }
                        } while (AbstractC10379bz0.m10830M(path.charAt(i4)));
                        if (i4 < path.length() && path.charAt(i4) == ']') {
                            i4++;
                        }
                        if (substring2.length() > 0) {
                            arrayList.add(new PathComponent(substring2));
                        }
                        i2 = i4;
                    }
                } else if (path.charAt(i2) != '.') {
                    i = i2;
                    while (i < path.length() && path.charAt(i) != '.' && path.charAt(i) != '[' && !AbstractC10379bz0.m10830M(path.charAt(i))) {
                        i++;
                    }
                    String substring3 = path.substring(i2, i);
                    AbstractC10379bz0.m10864p(substring3, "substring(...)");
                    if (substring3.length() > 0) {
                        arrayList.add(new PathComponent(substring3));
                    }
                }
                i2 = i;
            }
            i2++;
        }
        return arrayList;
    }
}
