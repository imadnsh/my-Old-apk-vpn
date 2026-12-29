.class public final Lcb1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LTo0;
.implements LLn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcb1$b;
    }
.end annotation


# static fields
.field public static final synthetic l:I


# instance fields
.field public final a:LWl0;

.field public final b:LUo0;

.field public final c:LWl0;

.field public final d:LCo0;

.field public final e:LpD;

.field public final f:LUq2;

.field public final g:LSq2;

.field public h:J

.field public final i:LF20;

.field public j:Z

.field public final k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcb1$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcb1$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;LUo0;LWl0;LCo0;LpD;)V
    .locals 1

    const-string v0, "_application"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_requestPermission"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_applicationService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_preferenceService"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_configModelStore"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb1;->a:LWl0;

    iput-object p2, p0, Lcb1;->b:LUo0;

    iput-object p3, p0, Lcb1;->c:LWl0;

    iput-object p4, p0, Lcb1;->d:LCo0;

    iput-object p5, p0, Lcb1;->e:LpD;

    new-instance p4, LUq2;

    invoke-direct {p4}, LUq2;-><init>()V

    iput-object p4, p0, Lcb1;->f:LUq2;

    new-instance p4, LSq2;

    invoke-direct {p4}, LSq2;-><init>()V

    iput-object p4, p0, Lcb1;->g:LSq2;

    new-instance p4, LF20;

    invoke-direct {p4}, LF20;-><init>()V

    iput-object p4, p0, Lcb1;->i:LF20;

    invoke-virtual {p0}, Lcb1;->e()Z

    move-result p4

    iput-boolean p4, p0, Lcb1;->j:Z

    check-cast p2, LzH1;

    iget-object p2, p2, LzH1;->d:Ljava/util/HashMap;

    const-string p4, "NOTIFICATION"

    invoke-virtual {p2, p4, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p5}, LmV1;->a()LQ01;

    move-result-object p2

    check-cast p2, LoD;

    invoke-virtual {p2}, LoD;->getBackgroundFetchNotificationPermissionInterval()J

    move-result-wide p4

    iput-wide p4, p0, Lcb1;->h:J

    new-instance p2, Lkb1;

    invoke-direct {p2, p0}, Lkb1;-><init>(Lcb1;)V

    check-cast p3, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p3, p2}, Lcom/onesignal/core/internal/application/impl/a;->b(LVl0;)V

    new-instance p2, Lcb1$a;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, Lcb1$a;-><init>(Lcb1;LyF;)V

    invoke-static {p2}, LLV1;->L(Lkotlin/jvm/functions/Function1;)LzZ1;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 p3, 0x0

    const/16 p4, 0x20

    if-le p2, p4, :cond_0

    sget-object p2, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p1, p1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    :try_start_0
    invoke-virtual {p1, p2, p3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    const-string p2, "getApplicationInfo(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget p1, p1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    const/16 p1, 0x15

    :goto_0
    if-le p1, p4, :cond_0

    const/4 p3, 0x1

    :cond_0
    iput-boolean p3, p0, Lcb1;->k:Z

    return-void
.end method

.method public static final c(Lcb1;LAF;)V
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, Leb1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Leb1;

    iget v1, v0, Leb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Leb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Leb1;

    invoke-direct {v0, p0, p1}, Leb1;-><init>(Lcb1;LyF;)V

    :goto_0
    iget-object p1, v0, Leb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Leb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Leb1;->f:Lcb1;

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    :goto_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_3
    invoke-virtual {p0}, Lcb1;->e()Z

    move-result p1

    iget-boolean v2, p0, Lcb1;->j:Z

    if-eq v2, p1, :cond_4

    iput-boolean p1, p0, Lcb1;->j:Z

    iget-object v2, p0, Lcb1;->i:LF20;

    new-instance v4, Lfb1;

    invoke-direct {v4, p1}, Lfb1;-><init>(Z)V

    invoke-virtual {v2, v4}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    :cond_4
    iget-wide v4, p0, Lcb1;->h:J

    new-instance p1, Lgb1;

    const/4 v2, 0x0

    invoke-direct {p1, p0, v2}, Lgb1;-><init>(Lcb1;LyF;)V

    iput-object p0, v0, Leb1;->f:Lcb1;

    iput v3, v0, Leb1;->i:I

    invoke-static {v4, v5, p1, v0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    sget-object p0, LTG;->a:LTG;

    return-void
.end method

.method public static final h(Lcb1;Landroid/app/Activity;)V
    .locals 4

    sget-object v0, Li7;->a:Li7;

    const v1, 0x7f1301fd

    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "getString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const v3, 0x7f1301fe

    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, Lnb1;

    invoke-direct {v2, p0, p1}, Lnb1;-><init>(Lcb1;Landroid/app/Activity;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v1, v3, v2}, Li7;->a(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lh7;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Lcb1;->f(Z)V

    return-void
.end method

.method public final b(Z)V
    .locals 2

    if-eqz p1, :cond_1

    iget-object p1, p0, Lcb1;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, p1, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lcom/onesignal/core/activities/PermissionsActivity;

    if-nez v1, :cond_0

    invoke-static {p0, v0}, Lcb1;->h(Lcb1;Landroid/app/Activity;)V

    return-void

    :cond_0
    new-instance v0, Llb1;

    invoke-direct {v0, p0}, Llb1;-><init>(Lcb1;)V

    invoke-virtual {p1, v0}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    return-void

    :cond_1
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Lcb1;->f(Z)V

    return-void
.end method

.method public final e()Z
    .locals 2

    sget-object v0, Lta1;->a:Lta1;

    iget-object v1, p0, Lcb1;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v1, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-static {v1, v0}, Lta1;->a(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    return v0
.end method

.method public final f(Z)V
    .locals 2

    iput-boolean p1, p0, Lcb1;->j:Z

    iget-object v0, p0, Lcb1;->f:LUq2;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, LUq2;->a(Ljava/lang/Object;)V

    new-instance v0, Ldb1;

    invoke-direct {v0, p1}, Ldb1;-><init>(Z)V

    iget-object p1, p0, Lcb1;->i:LF20;

    invoke-virtual {p1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final g(ZLAF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p2, Lhb1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lhb1;

    iget v1, v0, Lhb1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lhb1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Lhb1;

    invoke-direct {v0, p0, p2}, Lhb1;-><init>(Lcb1;LyF;)V

    :goto_0
    iget-object p2, v0, Lhb1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lhb1;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object p2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-boolean p1, v0, Lhb1;->g:Z

    iget-object v2, v0, Lhb1;->f:Lcb1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p0, v0, Lhb1;->f:Lcb1;

    iput-boolean p1, v0, Lhb1;->g:Z

    iput v4, v0, Lhb1;->j:I

    invoke-static {v0}, Lap2;->c(LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    goto :goto_3

    :cond_4
    move-object v2, p0

    :goto_1
    invoke-virtual {v2}, Lcb1;->e()Z

    move-result p2

    if-eqz p2, :cond_5

    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p1

    :cond_5
    iget-boolean p2, v2, Lcb1;->k:Z

    if-eqz p2, :cond_6

    iget-object p2, v2, Lcb1;->b:LUo0;

    check-cast p2, LzH1;

    iput-boolean p1, p2, LzH1;->b:Z

    iget-object p1, p2, LzH1;->a:LWl0;

    new-instance v4, LyH1;

    const-string v5, "NOTIFICATION"

    const-string v6, "android.permission.POST_NOTIFICATIONS"

    const-class v7, Lcb1;

    invoke-direct {v4, p2, v5, v6, v7}, LyH1;-><init>(LzH1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1, v4}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    goto :goto_2

    :cond_6
    if-eqz p1, :cond_9

    iget-object p1, v2, Lcb1;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p2, p1, Lcom/onesignal/core/internal/application/impl/a;->f:Landroid/app/Activity;

    if-eqz p2, :cond_7

    instance-of v4, p2, Lcom/onesignal/core/activities/PermissionsActivity;

    if-nez v4, :cond_7

    invoke-static {v2, p2}, Lcb1;->h(Lcb1;Landroid/app/Activity;)V

    goto :goto_2

    :cond_7
    new-instance p2, Llb1;

    invoke-direct {p2, v2}, Llb1;-><init>(Lcb1;)V

    invoke-virtual {p1, p2}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    :goto_2
    iget-object p1, v2, Lcb1;->f:LUq2;

    const/4 p2, 0x0

    iput-object p2, v0, Lhb1;->f:Lcb1;

    iput v3, v0, Lhb1;->j:I

    iget-object p1, p1, LUq2;->a:Ljr;

    invoke-virtual {p1, v0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_8

    :goto_3
    return-object v1

    :cond_8
    return-object p1

    :cond_9
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public final i(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, LKn0;

    iget-object v0, p0, Lcb1;->i:LF20;

    invoke-virtual {v0, p1}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method
