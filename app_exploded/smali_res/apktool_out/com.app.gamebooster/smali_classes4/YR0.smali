.class public abstract LYR0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    const-string v8, "kotlin_version"

    const-string v9, "swift_version"

    const-string v0, "install_id"

    const-string v1, "sdk_base"

    const-string v2, "sdk_base_version"

    const-string v3, "kmp_version"

    const-string v4, "app_package_id"

    const-string v5, "app_version"

    const-string v6, "sdk_wrapper"

    const-string v7, "sdk_wrapper_version"

    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LYR0;->a:Ljava/util/Set;

    return-void
.end method

.method public static final a(Ljava/util/LinkedHashMap;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    if-eqz p2, :cond_0

    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
