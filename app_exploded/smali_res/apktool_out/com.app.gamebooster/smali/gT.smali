.class public final LgT;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lnm0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LgT$a;
    }
.end annotation


# instance fields
.field public final a:LWl0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LgT$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LgT$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LgT;->a:LWl0;

    return-void
.end method


# virtual methods
.method public final a()Llm0;
    .locals 8

    const-string v0, "com.google.android.gms"

    iget-object v1, p0, LgT;->a:LWl0;

    :try_start_0
    const-string v2, "com.amazon.device.messaging.ADM"

    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    sget-object v0, Llm0;->Fire:Llm0;

    return-object v0

    :catch_0
    const-string v2, "com.huawei.hms.api.HuaweiApiAvailability"

    const/4 v3, 0x0

    :try_start_1
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    const-string v4, "com.huawei.agconnect.config.AGConnectServicesConfig"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    const-string v4, "com.huawei.hms.aaid.HmsInstanceId"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-string v4, "getInstance"

    const/4 v5, 0x0

    invoke-virtual {v2, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v4

    const-string v6, "isHuaweiMobileServicesAvailable"

    const-class v7, Landroid/content/Context;

    filled-new-array {v7}, [Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v2, v6, v7}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    invoke-virtual {v4, v5, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v5, v1

    check-cast v5, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v5, v5, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v4, "null cannot be cast to non-null type kotlin.Int"

    invoke-static {v2, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    if-nez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :catch_1
    :cond_0
    move v2, v3

    :goto_0
    :try_start_2
    sget-object v3, Lcom/google/firebase/messaging/FirebaseMessaging;->INSTANCE_ID_SCOPE:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_2

    invoke-virtual {p0, v0}, LgT;->b(Ljava/lang/String;)Z

    move-result v3

    :catch_2
    if-eqz v3, :cond_2

    if-eqz v2, :cond_2

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    sget-object v1, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.onesignal.preferHMS"

    invoke-static {v0, v1}, Lcom/onesignal/common/AndroidUtils;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Llm0;->Huawei:Llm0;

    goto :goto_1

    :cond_1
    sget-object v0, Llm0;->Android:Llm0;

    :goto_1
    return-object v0

    :cond_2
    if-eqz v3, :cond_3

    sget-object v0, Llm0;->Android:Llm0;

    return-object v0

    :cond_3
    if-eqz v2, :cond_4

    sget-object v0, Llm0;->Huawei:Llm0;

    return-object v0

    :cond_4
    invoke-virtual {p0, v0}, LgT;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Llm0;->Android:Llm0;

    return-object v0

    :cond_5
    const-string v0, "com.huawei.hwid"

    invoke-virtual {p0, v0}, LgT;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, Llm0;->Huawei:Llm0;

    goto :goto_2

    :cond_6
    sget-object v0, Llm0;->Android:Llm0;

    :goto_2
    return-object v0
.end method

.method public final b(Ljava/lang/String;)Z
    .locals 2

    :try_start_0
    iget-object v0, p0, LgT;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const/16 v1, 0x80

    invoke-virtual {v0, p1, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p1

    iget-object p1, p1, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget-boolean p1, p1, Landroid/content/pm/ApplicationInfo;->enabled:Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    const/4 p1, 0x0

    return p1
.end method
