.class public final LB00;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LA00;

.field public static final d:Ljava/util/List;

.field public static final e:Ljava/util/List;

.field public static final f:Ljava/util/ArrayList;

.field public static final g:Ljava/util/ArrayList;

.field public static final h:Ljava/util/ArrayList;

.field public static final i:Ljava/util/List;

.field public static final j:Ljava/util/List;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lkotlin/jvm/functions/Function1;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, LA00;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LB00;->c:LA00;

    const-string v0, "nox"

    const-string v1, "ldplayer"

    const-string v2, "tencent"

    const-string v3, "bluestacks"

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LB00;->d:Ljava/util/List;

    const-string v1, "unknown"

    const-string v4, "generic"

    filled-new-array {v4, v1}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, LB00;->e:Ljava/util/List;

    const-string v1, "Emulator"

    const-string v5, "Android SDK built for x86"

    const-string v6, "google_sdk"

    filled-new-array {v6, v1, v5}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    sput-object v1, LB00;->f:Ljava/util/ArrayList;

    const-string v1, "Genymotion"

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-static {v0, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    sput-object v1, LB00;->g:Ljava/util/ArrayList;

    const-string v1, "ranchu"

    const-string v5, "vbox86"

    const-string v6, "goldfish"

    filled-new-array {v6, v1, v5}, [Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-static {v0, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0

    sput-object v0, LB00;->h:Ljava/util/ArrayList;

    filled-new-array {v4, v2}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LB00;->i:Ljava/util/List;

    const-string v0, "sdk"

    const-string v1, "vbox86p"

    filled-new-array {v0, v1, v3}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LB00;->j:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 8

    new-instance v0, LV;

    const/4 v6, 0x0

    const/4 v7, 0x5

    const/4 v1, 0x1

    sget-object v2, LB00;->c:LA00;

    const-class v3, LA00;

    const-string v4, "readSystemProperty"

    const-string v5, "readSystemProperty(Ljava/lang/String;)Ljava/lang/String;"

    invoke-direct/range {v0 .. v7}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB00;->a:Landroid/content/Context;

    iput-object v0, p0, LB00;->b:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public static a()Z
    .locals 2

    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    sget-object v1, LB00;->e:Ljava/util/List;

    invoke-static {v0, v1}, LA00;->a(Ljava/lang/String;Ljava/util/List;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    sget-object v1, LB00;->f:Ljava/util/ArrayList;

    invoke-static {v0, v1}, LA00;->a(Ljava/lang/String;Ljava/util/List;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    sget-object v1, LB00;->g:Ljava/util/ArrayList;

    invoke-static {v0, v1}, LA00;->a(Ljava/lang/String;Ljava/util/List;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    sget-object v1, LB00;->h:Ljava/util/ArrayList;

    invoke-static {v0, v1}, LA00;->a(Ljava/lang/String;Ljava/util/List;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    sget-object v1, LB00;->i:Ljava/util/List;

    invoke-static {v0, v1}, LA00;->a(Ljava/lang/String;Ljava/util/List;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    sget-object v1, LB00;->j:Ljava/util/List;

    invoke-static {v0, v1}, LA00;->a(Ljava/lang/String;Ljava/util/List;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method
