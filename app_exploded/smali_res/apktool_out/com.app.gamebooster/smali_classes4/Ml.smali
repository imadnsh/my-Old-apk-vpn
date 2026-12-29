.class public final LMl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZl0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LMl$a;
    }
.end annotation


# instance fields
.field public final a:LWl0;

.field public final b:LMn0;

.field public final c:Lkm0;

.field public final d:I

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LMl$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LMl$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;LMn0;Lkm0;)V
    .locals 1

    const-string v0, "applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "queryHelper"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "databaseProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-direct {p0, p1, p2, p3, v0}, LMl;-><init>(LWl0;LMn0;Lkm0;I)V

    return-void
.end method

.method private constructor <init>(LWl0;LMn0;Lkm0;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LMl;->a:LWl0;

    .line 4
    iput-object p2, p0, LMl;->b:LMn0;

    .line 5
    iput-object p3, p0, LMl;->c:Lkm0;

    .line 6
    iput p4, p0, LMl;->d:I

    const/4 p1, -0x1

    .line 7
    iput p1, p0, LMl;->e:I

    return-void
.end method

.method public synthetic constructor <init>(LWl0;LMn0;Lkm0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LMl;-><init>(LWl0;LMn0;Lkm0;I)V

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 5

    iget-object v0, p0, LMl;->a:LWl0;

    iget v1, p0, LMl;->e:I

    const/4 v2, -0x1

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_1

    if-ne v1, v4, :cond_0

    return v4

    :cond_0
    return v3

    :cond_1
    :try_start_0
    move-object v1, v0

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v1, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x80

    invoke-virtual {v1, v0, v2}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    const-string v1, "getApplicationInfo(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    if-eqz v0, :cond_2

    const-string v1, "com.onesignal.BadgeCount"

    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DISABLE"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    xor-int/2addr v0, v4

    iput v0, p0, LMl;->e:I

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_2
    iput v4, p0, LMl;->e:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    iput v3, p0, LMl;->e:I

    const-string v1, "Error reading meta-data tag \'com.onesignal.BadgeCount\'. Disabling badge setting."

    invoke-static {v1, v0}, LPS0;->b(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    iget v0, p0, LMl;->e:I

    if-ne v0, v4, :cond_3

    move v3, v4

    :cond_3
    return v3
.end method

.method public final b()V
    .locals 11

    invoke-virtual {p0}, LMl;->a()Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, Lta1;->a:Lta1;

    iget-object v1, p0, LMl;->a:LWl0;

    check-cast v1, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-static {v2, v0}, Lta1;->a(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v0, 0x1a

    iget v2, p0, LMl;->d:I

    if-lt v2, v0, :cond_0

    goto :goto_1

    :cond_0
    const/16 v0, 0x17

    if-lt v2, v0, :cond_3

    iget-object v0, v1, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v0}, Lta1;->c(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v4, v0, v2

    sget-object v5, Lta1;->a:Lta1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lta1;->g(Landroid/service/notification/StatusBarNotification;)Z

    move-result v4

    if-nez v4, :cond_1

    add-int/lit8 v3, v3, 0x1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p0, v3}, LMl;->c(I)V

    return-void

    :cond_3
    new-instance v0, LWE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, LMl;->c:Lkm0;

    check-cast v1, LLK;

    invoke-virtual {v1}, LLK;->a()LEc1;

    move-result-object v2

    iget-object v1, p0, LMl;->b:LMn0;

    check-cast v1, Lpb1;

    invoke-virtual {v1}, Lpb1;->a()Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    sget-object v1, LGn0;->a:LGn0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v1, LGn0;->b:I

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v8

    new-instance v9, LNl;

    invoke-direct {v9, v0}, LNl;-><init>(LWE1;)V

    const/16 v10, 0x7a

    const-string v3, "notification"

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v2 .. v10}, LR81;->O(LEc1;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)V

    iget v0, v0, LWE1;->a:I

    invoke-virtual {p0, v0}, LMl;->c(I)V

    :cond_4
    :goto_1
    return-void
.end method

.method public final c(I)V
    .locals 2

    invoke-virtual {p0}, LMl;->a()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, LMl;->d:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_1

    goto :goto_0

    :cond_1
    :try_start_0
    iget-object v0, p0, LMl;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p1, v0}, LTT1;->a(ILandroid/content/Context;)V
    :try_end_0
    .catch Lcom/onesignal/notifications/internal/badges/impl/shortcutbadger/ShortcutBadgeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    return-void
.end method
