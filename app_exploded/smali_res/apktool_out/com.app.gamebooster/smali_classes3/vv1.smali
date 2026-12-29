.class public final Lvv1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LEo0;
.implements LFo0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvv1$a;
    }
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:LWl0;

.field public b:LUq2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvv1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvv1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lnm0;LWl0;)V
    .locals 1

    const-string v0, "_deviceService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "_applicationService"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lvv1;->a:LWl0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lvv1;->b:LUq2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LUq2;->a(Ljava/lang/Object;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(LyF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, Lyv1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lyv1;

    iget v1, v0, Lyv1;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lyv1;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lyv1;

    invoke-direct {v0, p0, p1}, Lyv1;-><init>(Lvv1;LyF;)V

    :goto_0
    iget-object p1, v0, Lyv1;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lyv1;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/huawei/hms/common/ApiException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_1
    iget-object p1, p0, Lvv1;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p1, p1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iput v3, v0, Lyv1;->h:I

    invoke-virtual {p0, p1, v0}, Lvv1;->c(Landroid/content/Context;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p1, LDo0;
    :try_end_1
    .catch Lcom/huawei/hms/common/ApiException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :goto_2
    const-string v0, "HMS ApiException getting Huawei push token!"

    move-object v1, p1

    check-cast v1, Ljava/lang/Throwable;

    invoke-static {v0, v1}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p1}, Lcom/huawei/hms/common/ApiException;->getStatusCode()I

    move-result p1

    const v0, 0x3611c818

    if-ne p1, v0, :cond_4

    sget-object p1, LK22;->HMS_ARGUMENTS_INVALID:LK22;

    goto :goto_3

    :cond_4
    sget-object p1, LK22;->HMS_API_EXCEPTION_OTHER:LK22;

    :goto_3
    new-instance v0, LDo0;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    move-object p1, v0

    :goto_4
    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p1
.end method

.method public final c(Landroid/content/Context;LAF;)Ljava/lang/Object;
    .locals 7

    instance-of v0, p2, Lwv1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lwv1;

    iget v1, v0, Lwv1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lwv1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lwv1;

    invoke-direct {v0, p0, p2}, Lwv1;-><init>(Lvv1;LyF;)V

    :goto_0
    iget-object p2, v0, Lwv1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lwv1;->i:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lwv1;->f:LYE1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    const-string p2, "com.huawei.agconnect.config.AGConnectServicesConfig"

    invoke-static {p2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    const-string p2, "com.huawei.hms.aaid.HmsInstanceId"

    invoke-static {p2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance p2, LUq2;

    invoke-direct {p2}, LUq2;-><init>()V

    iput-object p2, p0, Lvv1;->b:LUq2;

    invoke-static {p1}, Lcom/huawei/agconnect/config/AGConnectServicesConfig;->fromContext(Landroid/content/Context;)Lcom/huawei/agconnect/config/AGConnectServicesConfig;

    move-result-object p2

    const-string v2, "client/app_id"

    invoke-virtual {p2, v2}, Lcom/huawei/agconnect/config/AGConnectServicesConfig;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1}, Lcom/huawei/hms/aaid/HmsInstanceId;->getInstance(Landroid/content/Context;)Lcom/huawei/hms/aaid/HmsInstanceId;

    move-result-object p1

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const-string v5, "HCM"

    invoke-virtual {p1, p2, v5}, Lcom/huawei/hms/aaid/HmsInstanceId;->getToken(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v2, LYE1;->a:Ljava/lang/Object;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_3

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Device registered for HMS, push token = "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, v2, LYE1;->a:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v4}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    iget-object p2, v2, LYE1;->a:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    sget-object v0, LK22;->SUBSCRIBED:LK22;

    invoke-direct {p1, p2, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1

    :cond_3
    new-instance p1, Lxv1;

    invoke-direct {p1, v2, p0, v4}, Lxv1;-><init>(LYE1;Lvv1;LyF;)V

    iput-object v2, v0, Lwv1;->f:LYE1;

    iput v3, v0, Lwv1;->i:I

    const-wide/16 v5, 0x7530

    invoke-static {v5, v6, p1, v0}, LC90;->l0(JLkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object p1, v2

    :goto_1
    iget-object p2, p1, LYE1;->a:Ljava/lang/Object;

    if-eqz p2, :cond_5

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "HMS registered with ID:"

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p1, LYE1;->a:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p2, LDo0;

    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    sget-object v0, LK22;->SUBSCRIBED:LK22;

    invoke-direct {p2, p1, v0}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p2

    :cond_5
    const-string p1, "HmsMessageServiceOneSignal.onNewToken timed out."

    invoke-static {p1, v4}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p1, LDo0;

    sget-object p2, LK22;->HMS_TOKEN_TIMEOUT:LK22;

    invoke-direct {p1, v4, p2}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1

    :catch_0
    new-instance p1, LDo0;

    sget-object p2, LK22;->MISSING_HMS_PUSHKIT_LIBRARY:LK22;

    invoke-direct {p1, v4, p2}, LDo0;-><init>(Ljava/lang/String;LK22;)V

    return-object p1
.end method
