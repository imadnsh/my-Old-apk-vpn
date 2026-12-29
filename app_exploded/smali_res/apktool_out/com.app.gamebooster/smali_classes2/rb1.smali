.class public final Lrb1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lrb1$a;
    }
.end annotation


# static fields
.field public static final f:Lrb1$a;

.field public static final g:[Ljava/lang/String;


# instance fields
.field public final a:LWl0;

.field public final b:LMn0;

.field public final c:Lkm0;

.field public final d:Lkp0;

.field public final e:LZl0;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    new-instance v0, Lrb1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lrb1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lrb1;->f:Lrb1$a;

    const-string v6, "full_data"

    const-string v7, "created_time"

    const-string v2, "title"

    const-string v3, "message"

    const-string v4, "notification_id"

    const-string v5, "android_notification_id"

    filled-new-array/range {v2 .. v7}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lrb1;->g:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(LWl0;LMn0;Lkm0;Lkp0;LZl0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_queryHelper"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_databaseProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_badgeCountUpdater"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lrb1;->a:LWl0;

    iput-object p2, p0, Lrb1;->b:LMn0;

    iput-object p3, p0, Lrb1;->c:Lkm0;

    iput-object p4, p0, Lrb1;->d:Lkp0;

    iput-object p5, p0, Lrb1;->e:LZl0;

    return-void
.end method

.method public static final a(Lrb1;IZ)Z
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "android_notification_id = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " AND opened = 0 AND dismissed = 0"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Landroid/content/ContentValues;

    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const-string v4, "dismissed"

    invoke-virtual {v1, v4, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    iget-object v3, p0, Lrb1;->c:Lkm0;

    check-cast v3, LLK;

    invoke-virtual {v3}, LLK;->a()LEc1;

    move-result-object v3

    const-string v4, "notification"

    const/4 v5, 0x0

    invoke-virtual {v3, v4, v1, v0, v5}, LEc1;->C(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I

    move-result v0

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    iget-object v0, p0, Lrb1;->e:LZl0;

    check-cast v0, LMl;

    invoke-virtual {v0}, LMl;->b()V

    if-eqz p2, :cond_1

    sget-object p2, Lta1;->a:Lta1;

    iget-object p0, p0, Lrb1;->a:LWl0;

    check-cast p0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object p0, p0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lta1;->e(Landroid/content/Context;)Landroid/app/NotificationManager;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/app/NotificationManager;->cancel(I)V

    :cond_1
    return v2
.end method


# virtual methods
.method public final b(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, Lxb1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lxb1;

    iget v1, v0, Lxb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lxb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lxb1;

    invoke-direct {v0, p0, p2}, Lxb1;-><init>(Lrb1;LyF;)V

    :goto_0
    iget-object p2, v0, Lxb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lxb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lxb1;->f:LTE1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    if-eqz p1, :cond_5

    const-string p2, ""

    invoke-virtual {p2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    goto :goto_2

    :cond_3
    new-instance p2, LTE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, Lzb1;

    const/4 v5, 0x0

    invoke-direct {v4, p1, p0, p2, v5}, Lzb1;-><init>(Ljava/lang/String;Lrb1;LTE1;LyF;)V

    iput-object p2, v0, Lxb1;->f:LTE1;

    iput v3, v0, Lxb1;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object p1, p2

    :goto_1
    iget-boolean p1, p1, LTE1;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_5
    :goto_2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object p1
.end method

.method public final c(Ljava/lang/String;ZLAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p3, LAb1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LAb1;

    iget v1, v0, LAb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LAb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LAb1;

    invoke-direct {v0, p0, p3}, LAb1;-><init>(Lrb1;LyF;)V

    :goto_0
    iget-object p3, v0, LAb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LAb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LAb1;->f:LYE1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v8, LYE1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    const-string p3, "os_group_undefined"

    invoke-static {p1, p3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    new-instance v6, LYE1;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    if-eqz p3, :cond_3

    const-string v2, "group_id IS NULL"

    goto :goto_1

    :cond_3
    const-string v2, "group_id = ?"

    :goto_1
    iput-object v2, v6, LYE1;->a:Ljava/lang/Object;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v6, LYE1;->a:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    const-string v5, " AND dismissed = 0 AND opened = 0 AND "

    invoke-static {v4, v5, v2}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v6, LYE1;->a:Ljava/lang/Object;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v6, LYE1;->a:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz p2, :cond_4

    const-string p2, "is_summary = 1"

    goto :goto_2

    :cond_4
    const-string p2, "is_summary = 0"

    :goto_2
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v6, LYE1;->a:Ljava/lang/Object;

    if-eqz p3, :cond_5

    const/4 p1, 0x0

    move-object v7, p1

    goto :goto_3

    :cond_5
    new-array p2, v3, [Ljava/lang/String;

    const/4 p3, 0x0

    aput-object p1, p2, p3

    move-object v7, p2

    :goto_3
    sget-object p1, LJU;->a:LAP;

    sget-object p1, LIO;->b:LIO;

    new-instance v4, LCb1;

    const/4 v9, 0x0

    move-object v5, p0

    invoke-direct/range {v4 .. v9}, LCb1;-><init>(Lrb1;LYE1;[Ljava/lang/String;LYE1;LyF;)V

    iput-object v8, v0, LAb1;->f:LYE1;

    iput v3, v0, LAb1;->i:I

    invoke-static {p1, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_6

    return-object v1

    :cond_6
    move-object p1, v8

    :goto_4
    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    return-object p1
.end method

.method public final d(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LDb1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LDb1;

    iget v1, v0, LDb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LDb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LDb1;

    invoke-direct {v0, p0, p2}, LDb1;-><init>(Lrb1;LyF;)V

    :goto_0
    iget-object p2, v0, LDb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LDb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LDb1;->f:LYE1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LYE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, LFb1;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p1, p2, v5}, LFb1;-><init>(Lrb1;Ljava/lang/String;LYE1;LyF;)V

    iput-object p2, v0, LDb1;->f:LYE1;

    iput v3, v0, LDb1;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p2

    :goto_1
    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    return-object p1
.end method

.method public final e(ILAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LGb1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LGb1;

    iget v1, v0, LGb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LGb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LGb1;

    invoke-direct {v0, p0, p2}, LGb1;-><init>(Lrb1;LyF;)V

    :goto_0
    iget-object p2, v0, LGb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LGb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LGb1;->f:LYE1;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, LYE1;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, LIb1;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p1, p2, v5}, LIb1;-><init>(Lrb1;ILYE1;LyF;)V

    iput-object p2, v0, LGb1;->f:LYE1;

    iput v3, v0, LGb1;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p2

    :goto_1
    iget-object p1, p1, LYE1;->a:Ljava/lang/Object;

    return-object p1
.end method

.method public final f(Ljava/lang/String;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LJb1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LJb1;

    iget v1, v0, LJb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LJb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LJb1;

    invoke-direct {v0, p0, p2}, LJb1;-><init>(Lrb1;LyF;)V

    :goto_0
    iget-object p2, v0, LJb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LJb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LJb1;->f:Ljava/util/ArrayList;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, LLb1;

    const/4 v5, 0x0

    invoke-direct {v4, p1, p0, p2, v5}, LLb1;-><init>(Ljava/lang/String;Lrb1;Ljava/util/List;LyF;)V

    iput-object p2, v0, LJb1;->f:Ljava/util/ArrayList;

    iput v3, v0, LJb1;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    return-object p2
.end method

.method public final g(Ljava/util/ArrayList;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LMb1;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LMb1;

    iget v1, v0, LMb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LMb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LMb1;

    invoke-direct {v0, p0, p2}, LMb1;-><init>(Lrb1;LyF;)V

    :goto_0
    iget-object p2, v0, LMb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LMb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LMb1;->f:Ljava/util/ArrayList;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    new-instance v4, LOb1;

    const/4 v5, 0x0

    invoke-direct {v4, p0, p1, p2, v5}, LOb1;-><init>(Lrb1;Ljava/util/List;Ljava/util/List;LyF;)V

    iput-object p2, v0, LMb1;->f:Ljava/util/ArrayList;

    iput v3, v0, LMb1;->i:I

    invoke-static {v2, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    return-object p2
.end method

.method public final h(IZLAF;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p3, LQb1;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, LQb1;

    iget v1, v0, LQb1;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LQb1;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LQb1;

    invoke-direct {v0, p0, p3}, LQb1;-><init>(Lrb1;LyF;)V

    :goto_0
    iget-object p3, v0, LQb1;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LQb1;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LQb1;->f:LTE1;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v5, LTE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    sget-object p3, LJU;->a:LAP;

    sget-object p3, LIO;->b:LIO;

    new-instance v4, LRb1;

    const/4 v9, 0x0

    move-object v6, p0

    move v7, p1

    move v8, p2

    invoke-direct/range {v4 .. v9}, LRb1;-><init>(LTE1;Lrb1;IZLyF;)V

    iput-object v5, v0, LQb1;->f:LTE1;

    iput v3, v0, LQb1;->i:I

    invoke-static {p3, v4, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, v5

    :goto_1
    iget-boolean p1, p1, LTE1;->a:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
