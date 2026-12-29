.class public final LRQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ42;
.implements Lpm2;
.implements LC50;
.implements Liv2;
.implements Lql0;


# static fields
.field public static e:I = -0x1


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    new-instance v0, Lbi;

    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, v1}, LcU1;-><init>(I)V

    .line 19
    iput-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    .line 20
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    .line 21
    new-instance v0, LST0;

    const/4 v2, 0x0

    .line 22
    invoke-direct {v0, v2}, LST0;-><init>(Ljava/lang/Object;)V

    .line 23
    iput-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    .line 24
    new-instance v0, Lbi;

    .line 25
    invoke-direct {v0, v1}, LcU1;-><init>(I)V

    .line 26
    iput-object v0, p0, LRQ1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LGo2;)V
    .locals 0

    .line 73
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 74
    iput-object p1, p0, LRQ1;->d:Ljava/lang/Object;

    .line 75
    new-instance p1, Lu62;

    invoke-direct {p1, p0}, Lu62;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 76
    new-instance p1, LzX1;

    invoke-direct {p1, p0}, LzX1;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LRQ1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LS92;)V
    .locals 2

    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 15
    new-instance p1, LPT;

    const-wide/16 v0, 0x0

    invoke-direct {p1, v0, v1, v0, v1}, LPT;-><init>(DD)V

    iput-object p1, p0, LRQ1;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LSG;Lt7;LxK;)V
    .locals 2

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 29
    iput-object p3, p0, LRQ1;->b:Ljava/lang/Object;

    const/4 p3, 0x0

    const/4 v0, 0x6

    const v1, 0x7fffffff

    .line 30
    invoke-static {v1, v0, p3}, Luh0;->a(IILcr;)Ljr;

    move-result-object p3

    iput-object p3, p0, LRQ1;->c:Ljava/lang/Object;

    .line 31
    new-instance p3, LQ71;

    const/4 v0, 0x5

    invoke-direct {p3, v0}, LQ71;-><init>(I)V

    iput-object p3, p0, LRQ1;->d:Ljava/lang/Object;

    .line 32
    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    sget-object p3, LV81;->h:LV81;

    invoke-interface {p1, p3}, LHG;->get(LGG;)LFG;

    move-result-object p1

    check-cast p1, LZA0;

    if-eqz p1, :cond_0

    new-instance p3, Le3;

    const/16 v0, 0x11

    invoke-direct {p3, v0, p2, p0}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, p3}, LZA0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/view/ActionMode$Callback;)V
    .locals 0

    .line 62
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 63
    iput-object p1, p0, LRQ1;->b:Ljava/lang/Object;

    .line 64
    iput-object p2, p0, LRQ1;->a:Ljava/lang/Object;

    .line 65
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LRQ1;->c:Ljava/lang/Object;

    .line 66
    new-instance p1, LcU1;

    const/4 p2, 0x0

    .line 67
    invoke-direct {p1, p2}, LcU1;-><init>(I)V

    .line 68
    iput-object p1, p0, LRQ1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroidx/work/impl/WorkDatabase_Impl;I)V
    .locals 2

    packed-switch p2, :pswitch_data_0

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 35
    new-instance p2, LiR;

    const/4 v0, 0x0

    const/4 v1, 0x2

    .line 36
    invoke-direct {p2, p1, v0, v1}, LiR;-><init>(LuJ1;ZI)V

    .line 37
    iput-object p2, p0, LRQ1;->b:Ljava/lang/Object;

    .line 38
    new-instance p2, LK42;

    .line 39
    invoke-direct {p2, p1, v0}, LK42;-><init>(LuJ1;I)V

    .line 40
    iput-object p2, p0, LRQ1;->c:Ljava/lang/Object;

    .line 41
    new-instance p2, LK42;

    const/4 v0, 0x1

    .line 42
    invoke-direct {p2, p1, v0}, LK42;-><init>(LuJ1;I)V

    .line 43
    iput-object p2, p0, LRQ1;->d:Ljava/lang/Object;

    return-void

    .line 44
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 45
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 46
    new-instance p2, LiR;

    const/4 v0, 0x0

    const/4 v1, 0x4

    .line 47
    invoke-direct {p2, p1, v0, v1}, LiR;-><init>(LuJ1;ZI)V

    .line 48
    iput-object p2, p0, LRQ1;->b:Ljava/lang/Object;

    .line 49
    new-instance p2, LK42;

    const/4 v0, 0x2

    .line 50
    invoke-direct {p2, p1, v0}, LK42;-><init>(LuJ1;I)V

    .line 51
    iput-object p2, p0, LRQ1;->c:Ljava/lang/Object;

    .line 52
    new-instance p2, LK42;

    const/4 v0, 0x3

    .line 53
    invoke-direct {p2, p1, v0}, LK42;-><init>(LuJ1;I)V

    .line 54
    iput-object p2, p0, LRQ1;->d:Ljava/lang/Object;

    return-void

    :pswitch_data_0
    .packed-switch 0xc
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LRQ1;->a:Ljava/lang/Object;

    iput-object p3, p0, LRQ1;->b:Ljava/lang/Object;

    iput-object p4, p0, LRQ1;->c:Ljava/lang/Object;

    iput-object p1, p0, LRQ1;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    iput-object p2, p0, LRQ1;->b:Ljava/lang/Object;

    iput-object p3, p0, LRQ1;->c:Ljava/lang/Object;

    iput-object p4, p0, LRQ1;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    invoke-static {p1}, LRQ1;->o(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 10
    invoke-static {p2}, LRQ1;->o(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, LRQ1;->b:Ljava/lang/Object;

    .line 11
    invoke-static {p3}, LRQ1;->o(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, LRQ1;->c:Ljava/lang/Object;

    .line 12
    invoke-static {p4}, LRQ1;->o(Ljava/util/List;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, LRQ1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ll90;)V
    .locals 1

    .line 71
    new-instance v0, LGU1;

    invoke-direct {v0, p1}, LGU1;-><init>(Ljava/lang/Object;)V

    .line 72
    invoke-direct {p0, v0}, LRQ1;-><init>(Lqd;)V

    return-void
.end method

.method public constructor <init>(Lqd;)V
    .locals 0

    .line 69
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 70
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lto2;Lro2;LtH;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "factory"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "defaultExtras"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 56
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 57
    iput-object p2, p0, LRQ1;->b:Ljava/lang/Object;

    .line 58
    iput-object p3, p0, LRQ1;->c:Ljava/lang/Object;

    .line 59
    new-instance p1, La91;

    .line 60
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 61
    iput-object p1, p0, LRQ1;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LuF;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    .line 5
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object p1

    iput-object p1, p0, LRQ1;->b:Ljava/lang/Object;

    .line 6
    new-instance v0, LuD1;

    invoke-direct {v0, p1}, LuD1;-><init>(Lg02;)V

    .line 7
    iput-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    return-void
.end method

.method public static n(Ljava/lang/String;Ljava/util/ArrayList;)Z
    .locals 2

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "toLowerCase(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {p0, v0, v1}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 p0, 0x1

    return p0

    :cond_3
    :goto_0
    return v1
.end method

.method public static o(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 3

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {p0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "toLowerCase(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    return-object p0
.end method

.method public static safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V
    .locals 1
    .param p0, "p0"    # Landroid/app/Activity;
    .param p1, "p1"    # Landroid/content/Intent;
    .param p2, "p2"    # I

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1, p2}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    return-void
.end method


# virtual methods
.method public b(Lpd;Lpd;Lpd;)J
    .locals 8

    invoke-virtual {p1}, Lpd;->b()I

    move-result v0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_0

    iget-object v4, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v4, Lqd;

    invoke-interface {v4, v3}, Lqd;->get(I)Ll90;

    move-result-object v4

    invoke-virtual {p1, v3}, Lpd;->a(I)F

    move-result v5

    invoke-virtual {p2, v3}, Lpd;->a(I)F

    move-result v6

    invoke-virtual {p3, v3}, Lpd;->a(I)F

    move-result v7

    invoke-interface {v4, v5, v6, v7}, Ll90;->e(FFF)J

    move-result-wide v4

    invoke-static {v1, v2, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-wide v1
.end method

.method public c(Ljava/lang/String;)V
    .locals 5

    iget-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, LK42;

    iget-object v1, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v1, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v3, "db.sql.room"

    const-string v4, "androidx.work.impl.model.WorkProgressDao"

    invoke-interface {v2, v3, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v0}, LG;->a()LA32;

    move-result-object v3

    const/4 v4, 0x1

    if-nez p1, :cond_1

    invoke-interface {v3, v4}, Ly32;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-interface {v3, v4, p1}, Ly32;->J(ILjava/lang/String;)V

    :goto_1
    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v2, :cond_2

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v2, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_3

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v0, v3}, LG;->l(LA32;)V

    return-void

    :goto_3
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_4

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v0, v3}, LG;->l(LA32;)V

    throw p1
.end method

.method public d()V
    .locals 5

    iget-object v0, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, LK42;

    iget-object v1, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v1, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v3, "db.sql.room"

    const-string v4, "androidx.work.impl.model.WorkProgressDao"

    invoke-interface {v2, v3, v4}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v2

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v0}, LG;->a()LA32;

    move-result-object v3

    invoke-virtual {v1}, LuJ1;->beginTransaction()V

    :try_start_0
    invoke-interface {v3}, LA32;->n()I

    invoke-virtual {v1}, LuJ1;->setTransactionSuccessful()V

    if-eqz v2, :cond_1

    sget-object v4, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v2, v4}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v4

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_2

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_2
    invoke-virtual {v0, v3}, LG;->l(LA32;)V

    return-void

    :goto_2
    invoke-virtual {v1}, LuJ1;->endTransaction()V

    if-eqz v2, :cond_3

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_3
    invoke-virtual {v0, v3}, LG;->l(LA32;)V

    throw v4
.end method

.method public e(LO3;)Lq32;
    .locals 5

    iget-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq32;

    if-eqz v3, :cond_0

    iget-object v4, v3, Lq32;->b:LO3;

    if-ne v4, p1, :cond_0

    return-object v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance v1, Lq32;

    iget-object v2, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    invoke-direct {v1, v2, p1}, Lq32;-><init>(Landroid/content/Context;LO3;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v1
.end method

.method public f(LTu2;)LI42;
    .locals 8

    iget-object v0, p1, LTu2;->a:Ljava/lang/String;

    iget p1, p1, LTu2;->b:I

    iget-object v1, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v1, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    const-string v4, "db.sql.room"

    const-string v5, "androidx.work.impl.model.SystemIdInfoDao"

    invoke-interface {v2, v4, v5}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    const-string v4, "SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?"

    const/4 v5, 0x2

    invoke-static {v5, v4}, LwJ1;->e(ILjava/lang/String;)LwJ1;

    move-result-object v4

    const/4 v6, 0x1

    if-nez v0, :cond_1

    invoke-virtual {v4, v6}, LwJ1;->a0(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {v4, v6, v0}, LwJ1;->J(ILjava/lang/String;)V

    :goto_1
    int-to-long v6, p1

    invoke-virtual {v4, v5, v6, v7}, LwJ1;->R(IJ)V

    invoke-virtual {v1}, LuJ1;->assertNotSuspendingTransaction()V

    const/4 p1, 0x0

    invoke-static {v1, v4, p1}, Lth0;->Q(LuJ1;LwJ1;Z)Landroid/database/Cursor;

    move-result-object p1

    :try_start_0
    const-string v0, "work_spec_id"

    invoke-static {p1, v0}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v0

    const-string v1, "generation"

    invoke-static {p1, v1}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v1

    const-string v5, "system_id"

    invoke-static {p1, v5}, Lsh0;->E(Landroid/database/Cursor;Ljava/lang/String;)I

    move-result v5

    invoke-interface {p1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {p1, v0}, Landroid/database/Cursor;->isNull(I)Z

    move-result v6

    if-eqz v6, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {p1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    :goto_2
    invoke-interface {p1, v1}, Landroid/database/Cursor;->getInt(I)I

    move-result v0

    invoke-interface {p1, v5}, Landroid/database/Cursor;->getInt(I)I

    move-result v1

    new-instance v5, LI42;

    invoke-direct {v5, v3, v0, v1}, LI42;-><init>(Ljava/lang/String;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v3, v5

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_3
    :goto_3
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v2, :cond_4

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_4
    invoke-virtual {v4}, LwJ1;->release()V

    return-object v3

    :goto_4
    invoke-interface {p1}, Landroid/database/Cursor;->close()V

    if-eqz v2, :cond_5

    invoke-interface {v2}, Lio/sentry/p0;->e()V

    :cond_5
    invoke-virtual {v4}, LwJ1;->release()V

    throw v0
.end method

.method public g(Ljava/lang/String;LXD0;)Lno2;
    .locals 4

    const-string v0, "modelClass"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, La91;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v1, Lto2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, v1, Lto2;->a:Ljava/util/LinkedHashMap;

    invoke-virtual {v1, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lno2;

    invoke-interface {p2, v1}, LXD0;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object p1, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast p1, Lro2;

    instance-of p2, p1, LIL1;

    if-eqz p2, :cond_0

    check-cast p1, LIL1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p1, LIL1;->d:LHN0;

    if-eqz p2, :cond_0

    iget-object p1, p1, LIL1;->e:LEL1;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1, p1, p2}, LLV1;->i(Lno2;LEL1;LHN0;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_0
    :goto_0
    const-string p1, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel"

    invoke-static {v1, p1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_3

    :cond_1
    new-instance v1, Lk31;

    iget-object v2, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v2, LtH;

    invoke-direct {v1, v2}, Lk31;-><init>(LtH;)V

    sget-object v2, Laz0;->e:Lwg1;

    iget-object v3, v1, LtH;->a:Ljava/util/LinkedHashMap;

    invoke-interface {v3, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, Lro2;

    const-string v3, "factory"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v2, p2, v1}, Lro2;->create(LXD0;LtH;)Lno2;

    move-result-object p2
    :try_end_1
    .catch Ljava/lang/AbstractMethodError; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    move-object v1, p2

    goto :goto_2

    :catch_0
    :try_start_2
    invoke-static {p2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object v3

    invoke-interface {v2, v3, v1}, Lro2;->create(Ljava/lang/Class;LtH;)Lno2;

    move-result-object p2
    :try_end_2
    .catch Ljava/lang/AbstractMethodError; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catch_1
    :try_start_3
    invoke-static {p2}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object p2

    invoke-interface {v2, p2}, Lro2;->create(Ljava/lang/Class;)Lno2;

    move-result-object p2

    goto :goto_1

    :goto_2
    iget-object p2, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast p2, Lto2;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "viewModel"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p2, Lto2;->a:Ljava/util/LinkedHashMap;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lno2;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lno2;->clear$lifecycle_viewmodel_release()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_2
    :goto_3
    monitor-exit v0

    return-object v1

    :goto_4
    monitor-exit v0

    throw p1
.end method

.method public get()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/Executor;

    iget-object v1, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v1, Ljavax/inject/Provider;

    invoke-interface {v1}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LH20;

    iget-object v2, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v2, LpI1;

    invoke-virtual {v2}, LpI1;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LbB0;

    iget-object v3, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v3, Ljavax/inject/Provider;

    invoke-interface {v3}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lu42;

    new-instance v4, LXu2;

    invoke-direct {v4, v0, v1, v2, v3}, LXu2;-><init>(Ljava/util/concurrent/Executor;LH20;LbB0;Lu42;)V

    return-object v4
.end method

.method public h(Lhv2;)V
    .locals 4

    iget-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.WorkProgressDao"

    invoke-interface {v1, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    iget-object v2, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, LiR;

    invoke-virtual {v2, p1}, Lp10;->q(Ljava/lang/Object;)V

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V

    if-eqz v1, :cond_1

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v1, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {v0}, LuJ1;->endTransaction()V

    if-eqz v1, :cond_2

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_2
    return-void

    :goto_2
    invoke-virtual {v0}, LuJ1;->endTransaction()V

    if-eqz v1, :cond_3

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_3
    throw p1
.end method

.method public j(LI42;)V
    .locals 4

    iget-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Landroidx/work/impl/WorkDatabase_Impl;

    invoke-static {}, Lio/sentry/S1;->e()Lio/sentry/p0;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, "db.sql.room"

    const-string v3, "androidx.work.impl.model.SystemIdInfoDao"

    invoke-interface {v1, v2, v3}, Lio/sentry/p0;->w(Ljava/lang/String;Ljava/lang/String;)Lio/sentry/p0;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {v0}, LuJ1;->assertNotSuspendingTransaction()V

    invoke-virtual {v0}, LuJ1;->beginTransaction()V

    :try_start_0
    iget-object v2, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, LiR;

    invoke-virtual {v2, p1}, Lp10;->q(Ljava/lang/Object;)V

    invoke-virtual {v0}, LuJ1;->setTransactionSuccessful()V

    if-eqz v1, :cond_1

    sget-object p1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v1, p1}, Lio/sentry/p0;->a(Lio/sentry/l3;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    invoke-virtual {v0}, LuJ1;->endTransaction()V

    if-eqz v1, :cond_2

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_2
    return-void

    :goto_2
    invoke-virtual {v0}, LuJ1;->endTransaction()V

    if-eqz v1, :cond_3

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_3
    throw p1
.end method

.method public l(Lpd;Lpd;Lpd;)Lpd;
    .locals 9

    iget-object v0, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, Lpd;

    if-nez v0, :cond_0

    invoke-virtual {p3}, Lpd;->c()Lpd;

    move-result-object v0

    iput-object v0, p0, LRQ1;->d:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, Lpd;

    const/4 v1, 0x0

    const-string v2, "endVelocityVector"

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lpd;->b()I

    move-result v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_2

    iget-object v4, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v4, Lpd;

    if-eqz v4, :cond_1

    iget-object v5, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v5, Lqd;

    invoke-interface {v5, v3}, Lqd;->get(I)Ll90;

    move-result-object v5

    invoke-virtual {p1, v3}, Lpd;->a(I)F

    move-result v6

    invoke-virtual {p2, v3}, Lpd;->a(I)F

    move-result v7

    invoke-virtual {p3, v3}, Lpd;->a(I)F

    move-result v8

    invoke-interface {v5, v6, v7, v8}, Ll90;->b(FFF)F

    move-result v5

    invoke-virtual {v4, v5, v3}, Lpd;->e(FI)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-object p1, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast p1, Lpd;

    if-eqz p1, :cond_3

    return-object p1

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public m(Lag2;)Z
    .locals 2

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Lag2;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, LRQ1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LRQ1;->m(Lag2;)Z

    move-result p1

    goto :goto_0

    :cond_0
    move p1, v1

    :goto_0
    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    return v1

    :cond_2
    :goto_1
    const/4 p1, 0x1

    return p1
.end method

.method public onAffordanceEnded()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "not supported when to call HSDP service from shim activity"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public onAffordanceStarted()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "not supported when to call HSDP service from shim activity"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public onDeepLinkStarted()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "not supported when to call HSDP service from shim activity"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public onDismissed(Landroid/os/Bundle;)V
    .locals 5

    iget-object v0, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;

    const/4 v1, 0x4

    const-string v2, "HsdpShimActivity"

    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-boolean v1, v0, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;->b:Z

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "HSDP service based UI dismissed. hasBeenShown="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    const-string v1, "dldpRedirect"

    const/4 v3, 0x0

    invoke-virtual {p1, v1, v3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    iget-boolean v1, v0, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;->b:Z

    if-nez v1, :cond_1

    if-nez p1, :cond_1

    const-string p1, "Ignore dismiss before shown (likely temporary reuse cleanup)"

    invoke-static {v2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    const-string p1, "Finish the shim activity."

    invoke-static {v2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x0

    iput-object p1, v0, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;->a:Ljava/lang/String;

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public onError(Landroid/os/Bundle;)V
    .locals 3

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "HSDP service based UI error: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ". Finish the shim activity."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "HsdpShimActivity"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Map;

    iget-object v2, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;

    invoke-static {p1, v0, v1}, LXo2;->c(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/content/Intent;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {v2, p1, v0}, LRQ1;->safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Landroid/app/Activity;Landroid/content/Intent;I)V

    const/4 p1, 0x0

    iput-object p1, v2, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;->a:Ljava/lang/String;

    iput-boolean v0, v2, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;->b:Z

    invoke-virtual {v2}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public onShown(Landroid/os/Bundle;)V
    .locals 1

    const-string p1, "HsdpShimActivity"

    const-string v0, "HSDP service based UI shown"

    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast p1, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lcom/google/android/play/core/hsdp/service/HsdpShimActivity;->b:Z

    return-void
.end method

.method public p(LO3;Landroid/view/MenuItem;)Z
    .locals 3

    iget-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/ActionMode$Callback;

    invoke-virtual {p0, p1}, LRQ1;->e(LO3;)Lq32;

    move-result-object p1

    new-instance v1, LzZ0;

    iget-object v2, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    check-cast p2, Lu32;

    invoke-direct {v1, v2, p2}, LzZ0;-><init>(Landroid/content/Context;Lu32;)V

    invoke-interface {v0, p1, v1}, Landroid/view/ActionMode$Callback;->onActionItemClicked(Landroid/view/ActionMode;Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method

.method public q(JLpd;Lpd;Lpd;)Lpd;
    .locals 14

    iget-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Lpd;

    if-nez v0, :cond_0

    invoke-virtual/range {p5 .. p5}, Lpd;->c()Lpd;

    move-result-object v0

    iput-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Lpd;

    const/4 v1, 0x0

    const-string v2, "velocityVector"

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lpd;->b()I

    move-result v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_2

    iget-object v4, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v4, Lpd;

    if-eqz v4, :cond_1

    iget-object v5, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v5, Lqd;

    invoke-interface {v5, v3}, Lqd;->get(I)Ll90;

    move-result-object v6

    move-object/from16 v5, p3

    invoke-virtual {v5, v3}, Lpd;->a(I)F

    move-result v9

    move-object/from16 v12, p4

    invoke-virtual {v12, v3}, Lpd;->a(I)F

    move-result v10

    move-object/from16 v13, p5

    invoke-virtual {v13, v3}, Lpd;->a(I)F

    move-result v11

    move-wide v7, p1

    invoke-interface/range {v6 .. v11}, Ll90;->d(JFFF)F

    move-result v6

    invoke-virtual {v4, v6, v3}, Lpd;->e(FI)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-object v0, p0, LRQ1;->c:Ljava/lang/Object;

    check-cast v0, Lpd;

    if-eqz v0, :cond_3

    return-object v0

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public r(LO3;Landroid/view/Menu;)Z
    .locals 5

    iget-object v0, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/ActionMode$Callback;

    invoke-virtual {p0, p1}, LRQ1;->e(LO3;)Lq32;

    move-result-object p1

    iget-object v1, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v1, LcU1;

    invoke-virtual {v1, p2}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/Menu;

    if-nez v2, :cond_0

    new-instance v2, LMZ0;

    iget-object v3, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    move-object v4, p2

    check-cast v4, LpZ0;

    invoke-direct {v2, v3, v4}, LMZ0;-><init>(Landroid/content/Context;LpZ0;)V

    invoke-virtual {v1, p2, v2}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-interface {v0, p1, v2}, Landroid/view/ActionMode$Callback;->onCreateActionMode(Landroid/view/ActionMode;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public s()V
    .locals 12

    iget-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, LzX1;

    iget-object v1, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v1, Lu62;

    iget-object v2, p0, LRQ1;->d:Ljava/lang/Object;

    check-cast v2, LGo2;

    const v3, 0x1020048

    invoke-static {v3, v2}, Lxn2;->n(ILandroid/view/View;)V

    const/4 v4, 0x0

    invoke-static {v4, v2}, Lxn2;->j(ILandroid/view/View;)V

    const v5, 0x1020049

    invoke-static {v5, v2}, Lxn2;->n(ILandroid/view/View;)V

    invoke-static {v4, v2}, Lxn2;->j(ILandroid/view/View;)V

    const v6, 0x1020046

    invoke-static {v6, v2}, Lxn2;->n(ILandroid/view/View;)V

    invoke-static {v4, v2}, Lxn2;->j(ILandroid/view/View;)V

    const v7, 0x1020047

    invoke-static {v7, v2}, Lxn2;->n(ILandroid/view/View;)V

    invoke-static {v4, v2}, Lxn2;->j(ILandroid/view/View;)V

    invoke-virtual {v2}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v8

    if-nez v8, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {v2}, LGo2;->getAdapter()Landroidx/recyclerview/widget/j;

    move-result-object v8

    invoke-virtual {v8}, Landroidx/recyclerview/widget/j;->getItemCount()I

    move-result v8

    if-nez v8, :cond_1

    goto :goto_1

    :cond_1
    iget-boolean v9, v2, LGo2;->r:Z

    if-nez v9, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, LGo2;->getOrientation()I

    move-result v9

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-nez v9, :cond_7

    iget-object v6, v2, LGo2;->g:LAo2;

    invoke-virtual {v6}, Landroidx/recyclerview/widget/l;->C()I

    move-result v6

    if-ne v6, v10, :cond_3

    move v4, v10

    :cond_3
    if-eqz v4, :cond_4

    move v6, v3

    goto :goto_0

    :cond_4
    move v6, v5

    :goto_0
    if-eqz v4, :cond_5

    move v3, v5

    :cond_5
    iget v4, v2, LGo2;->d:I

    sub-int/2addr v8, v10

    if-ge v4, v8, :cond_6

    new-instance v4, LT2;

    invoke-direct {v4, v6, v11}, LT2;-><init>(ILjava/lang/String;)V

    invoke-static {v2, v4, v1}, Lxn2;->o(Landroid/view/View;LT2;Lr3;)V

    :cond_6
    iget v1, v2, LGo2;->d:I

    if-lez v1, :cond_9

    new-instance v1, LT2;

    invoke-direct {v1, v3, v11}, LT2;-><init>(ILjava/lang/String;)V

    invoke-static {v2, v1, v0}, Lxn2;->o(Landroid/view/View;LT2;Lr3;)V

    return-void

    :cond_7
    iget v3, v2, LGo2;->d:I

    sub-int/2addr v8, v10

    if-ge v3, v8, :cond_8

    new-instance v3, LT2;

    invoke-direct {v3, v7, v11}, LT2;-><init>(ILjava/lang/String;)V

    invoke-static {v2, v3, v1}, Lxn2;->o(Landroid/view/View;LT2;Lr3;)V

    :cond_8
    iget v1, v2, LGo2;->d:I

    if-lez v1, :cond_9

    new-instance v1, LT2;

    invoke-direct {v1, v6, v11}, LT2;-><init>(ILjava/lang/String;)V

    invoke-static {v2, v1, v0}, Lxn2;->o(Landroid/view/View;LT2;Lr3;)V

    :cond_9
    :goto_1
    return-void
.end method

.method public t(JLpd;Lpd;Lpd;)Lpd;
    .locals 14

    iget-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Lpd;

    if-nez v0, :cond_0

    invoke-virtual/range {p3 .. p3}, Lpd;->c()Lpd;

    move-result-object v0

    iput-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    :cond_0
    iget-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Lpd;

    const/4 v1, 0x0

    const-string v2, "valueVector"

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lpd;->b()I

    move-result v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_2

    iget-object v4, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v4, Lpd;

    if-eqz v4, :cond_1

    iget-object v5, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast v5, Lqd;

    invoke-interface {v5, v3}, Lqd;->get(I)Ll90;

    move-result-object v6

    move-object/from16 v5, p3

    invoke-virtual {v5, v3}, Lpd;->a(I)F

    move-result v9

    move-object/from16 v12, p4

    invoke-virtual {v12, v3}, Lpd;->a(I)F

    move-result v10

    move-object/from16 v13, p5

    invoke-virtual {v13, v3}, Lpd;->a(I)F

    move-result v11

    move-wide v7, p1

    invoke-interface/range {v6 .. v11}, Ll90;->c(JFFF)F

    move-result v6

    invoke-virtual {v4, v6, v3}, Lpd;->e(FI)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast v0, Lpd;

    if-eqz v0, :cond_3

    return-object v0

    :cond_3
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public u(Landroid/view/ViewGroup;)V
    .locals 6

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, LPT;

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    invoke-static {v1}, LsC2;->B(F)D

    move-result-wide v1

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    invoke-static {p1}, LsC2;->B(F)D

    move-result-wide v3

    invoke-direct {v0, v1, v2, v3, v4}, LPT;-><init>(DD)V

    iget-object p1, p0, LRQ1;->b:Ljava/lang/Object;

    check-cast p1, LPT;

    invoke-virtual {v0, p1}, LPT;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    iput-object v0, p0, LRQ1;->b:Ljava/lang/Object;

    iget-object p1, p0, LRQ1;->a:Ljava/lang/Object;

    check-cast p1, LS92;

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v5, "height"

    invoke-interface {v0, v5, v3, v4}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v3, "width"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    const-string v1, "KeyboardController::windowDidResize"

    invoke-static {p1, v1, v0}, LT92;->b(LS92;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    :cond_1
    :goto_0
    return-void
.end method
