.class public final LXq1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LhD1;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LT41;

.field public final c:Lkotlin/jvm/functions/Function1;

.field public final d:LSG;

.field public final e:Ljava/lang/Object;

.field public volatile f:LWq1;


# direct methods
.method public constructor <init>(Ljava/lang/String;LT41;Lkotlin/jvm/functions/Function1;LSG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXq1;->a:Ljava/lang/String;

    iput-object p2, p0, LXq1;->b:LT41;

    iput-object p3, p0, LXq1;->c:Lkotlin/jvm/functions/Function1;

    iput-object p4, p0, LXq1;->d:LSG;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXq1;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Landroid/content/Context;

    const-string v0, "thisRef"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "property"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LXq1;->f:LWq1;

    if-nez p2, :cond_2

    iget-object p2, p0, LXq1;->e:Ljava/lang/Object;

    monitor-enter p2

    :try_start_0
    iget-object v0, p0, LXq1;->f:LWq1;

    if-nez v0, :cond_1

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, LXq1;->b:LT41;

    iget-object v1, p0, LXq1;->c:Lkotlin/jvm/functions/Function1;

    const-string v2, "applicationContext"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    iget-object v2, p0, LXq1;->d:LSG;

    new-instance v3, Lf3;

    const/16 v4, 0xd

    invoke-direct {v3, v4, p1, p0}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string p1, "migrations"

    invoke-static {v1, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lq70;

    sget-object v4, LTA1;->g:LTA1;

    new-instance v5, Lma;

    const/16 v6, 0x16

    invoke-direct {v5, v3, v6}, Lma;-><init>(Lte0;I)V

    invoke-direct {p1, v4, v5}, Lq70;-><init>(LKQ1;Lte0;)V

    new-instance v3, LWq1;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lbz2;

    const/16 v4, 0x1d

    invoke-direct {v0, v4}, Lbz2;-><init>(I)V

    :goto_0
    new-instance v4, LCJ;

    const/4 v5, 0x0

    invoke-direct {v4, v1, v5}, LCJ;-><init>(Ljava/util/List;LyF;)V

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    new-instance v4, LAK;

    invoke-direct {v4, p1, v1, v0, v2}, LAK;-><init>(Lq70;Ljava/util/List;LZG;LSG;)V

    invoke-direct {v3, v4}, LWq1;-><init>(LTJ;)V

    new-instance p1, LWq1;

    invoke-direct {p1, v3}, LWq1;-><init>(LTJ;)V

    iput-object p1, p0, LXq1;->f:LWq1;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    iget-object p1, p0, LXq1;->f:LWq1;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    return-object p1

    :goto_2
    monitor-exit p2

    throw p1

    :cond_2
    return-object p2
.end method
