.class public final LWb1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LQn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWb1$a;
    }
.end annotation


# instance fields
.field public final a:LWl0;

.field public final b:LDn0;

.field public final c:LPn0;

.field public final d:LZl0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LWb1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LWb1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LWl0;LDn0;LPn0;LZl0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_workManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_dataController"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_badgeCountUpdater"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWb1;->a:LWl0;

    iput-object p2, p0, LWb1;->b:LDn0;

    iput-object p3, p0, LWb1;->c:LPn0;

    iput-object p4, p0, LWb1;->d:LZl0;

    return-void
.end method


# virtual methods
.method public final a(LAF;)Ljava/lang/Object;
    .locals 8

    instance-of v0, p1, LXb1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LXb1;

    iget v1, v0, LXb1;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LXb1;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, LXb1;

    invoke-direct {v0, p0, p1}, LXb1;-><init>(LWb1;LyF;)V

    :goto_0
    iget-object p1, v0, LXb1;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LXb1;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v2, v0, LXb1;->g:Ljava/util/Iterator;

    iget-object v4, v0, LXb1;->f:LWb1;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v2, v0, LXb1;->f:LWb1;

    :try_start_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "Restoring notifications"

    const/4 v2, 0x0

    invoke-static {p1, v2}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :try_start_2
    sget-object p1, Lta1;->a:Lta1;

    iget-object v5, p0, LWb1;->a:LWl0;

    check-cast v5, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v5, v5, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, Lta1;->c(Landroid/content/Context;)[Landroid/service/notification/StatusBarNotification;

    move-result-object p1

    array-length v5, p1

    if-nez v5, :cond_4

    goto :goto_2

    :cond_4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    array-length v5, p1

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v5, :cond_5

    aget-object v7, p1, v6

    invoke-virtual {v7}, Landroid/service/notification/StatusBarNotification;->getId()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_5
    :goto_2
    iget-object p1, p0, LWb1;->c:LPn0;

    iput-object p0, v0, LXb1;->f:LWb1;

    iput v4, v0, LXb1;->j:I

    check-cast p1, Lrb1;

    invoke-virtual {p1, v2, v0}, Lrb1;->g(Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    goto :goto_5

    :cond_6
    move-object v2, p0

    :goto_3
    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    move-object v4, v2

    move-object v2, p1

    :cond_7
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOn0;

    sget-object v5, LYb1;->SHADE_RESTORE:LYb1;

    iput-object v4, v0, LXb1;->f:LWb1;

    iput-object v2, v0, LXb1;->g:Ljava/util/Iterator;

    iput v3, v0, LXb1;->j:I

    const/16 v6, 0xc8

    invoke-virtual {v4, p1, v5, v6, v0}, LWb1;->b(LOn0;LYb1;ILAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_7

    :goto_5
    return-object v1

    :cond_8
    iget-object p1, v4, LWb1;->d:LZl0;

    check-cast p1, LMl;

    invoke-virtual {p1}, LMl;->b()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_7

    :goto_6
    const-string v0, "Error restoring notification records! "

    invoke-static {v0, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_7
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final b(LOn0;LYb1;ILAF;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p0, LWb1;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v2, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, p1, LOn0;->b:Ljava/lang/String;

    iget v4, p1, LOn0;->a:I

    new-instance v5, Lorg/json/JSONObject;

    iget-object v0, p1, LOn0;->c:Ljava/lang/String;

    invoke-direct {v5, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    iget-wide v6, p1, LOn0;->d:J

    iget-object p1, p0, LWb1;->b:LDn0;

    move-object v1, p1

    check-cast v1, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;

    move-object v8, p2

    invoke-virtual/range {v1 .. v8}, Lcom/onesignal/notifications/internal/generation/impl/NotificationGenerationWorkManager;->a(Landroid/content/Context;Ljava/lang/String;ILorg/json/JSONObject;JLYb1;)Z

    if-lez p3, :cond_0

    int-to-long p1, p3

    invoke-static {p1, p2, p4}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
