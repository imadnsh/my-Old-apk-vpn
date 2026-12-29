.class public abstract Lj10;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lnf2;

.field public static final b:LMY1;

.field public static final c:LMY1;

.field public static final d:LMY1;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    sget-object v0, LqL;->r:LqL;

    sget-object v1, LqL;->s:LqL;

    new-instance v2, Lnf2;

    invoke-direct {v2, v0, v1}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    sput-object v2, Lj10;->a:Lnf2;

    const/high16 v0, 0x43c80000    # 400.0f

    const/4 v1, 0x5

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v3

    sput-object v3, Lj10;->b:LMY1;

    invoke-static {v0, v1, v2}, LK8;->x0(FILjava/lang/Object;)LMY1;

    const/4 v1, 0x1

    int-to-long v2, v1

    const/16 v4, 0x20

    shl-long v4, v2, v4

    const-wide v6, 0xffffffffL

    and-long/2addr v2, v6

    or-long/2addr v2, v4

    new-instance v4, Lyx0;

    invoke-direct {v4, v2, v3}, Lyx0;-><init>(J)V

    invoke-static {v0, v1, v4}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v4

    sput-object v4, Lj10;->c:LMY1;

    new-instance v4, LGx0;

    invoke-direct {v4, v2, v3}, LGx0;-><init>(J)V

    invoke-static {v0, v1, v4}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v0

    sput-object v0, Lj10;->d:LMY1;

    return-void
.end method

.method public static a(Llf2;I)Lo10;
    .locals 10

    sget-object v0, LyV0;->p:LBn;

    sget-object v1, LyV0;->n:LBn;

    and-int/lit8 v2, p1, 0x1

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    int-to-long v4, v3

    const/16 p0, 0x20

    shl-long v6, v4, p0

    const-wide v8, 0xffffffffL

    and-long/2addr v4, v8

    or-long/2addr v4, v6

    new-instance p0, LGx0;

    invoke-direct {p0, v4, v5}, LGx0;-><init>(J)V

    const/high16 v2, 0x43c80000    # 400.0f

    invoke-static {v2, v3, p0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p0

    :cond_0
    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    move-object p1, v0

    goto :goto_0

    :cond_1
    move-object p1, v1

    :goto_0
    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object p1, LyV0;->e:LDn;

    goto :goto_1

    :cond_2
    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, LyV0;->g:LDn;

    goto :goto_1

    :cond_3
    sget-object p1, LyV0;->f:LDn;

    :goto_1
    new-instance v0, LLj1;

    const/16 v1, 0x1b

    invoke-direct {v0, v3, v1}, LLj1;-><init>(II)V

    invoke-static {p1, p0, v0}, Lj10;->b(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)Lo10;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)Lo10;
    .locals 8

    new-instance v0, Lo10;

    new-instance v1, Lee2;

    new-instance v4, Lrv;

    invoke-direct {v4, p0, p1, p2}, Lrv;-><init>(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)V

    const/4 v6, 0x0

    const/16 v7, 0x7b

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {v0, v1}, Lo10;-><init>(Lee2;)V

    return-object v0
.end method

.method public static c(Llf2;I)Lo10;
    .locals 10

    sget-object v0, LyV0;->m:LCn;

    sget-object v1, LyV0;->k:LCn;

    and-int/lit8 v2, p1, 0x1

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    int-to-long v4, v3

    const/16 p0, 0x20

    shl-long v6, v4, p0

    const-wide v8, 0xffffffffL

    and-long/2addr v4, v8

    or-long/2addr v4, v6

    new-instance p0, LGx0;

    invoke-direct {p0, v4, v5}, LGx0;-><init>(J)V

    const/high16 v2, 0x43c80000    # 400.0f

    invoke-static {v2, v3, p0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p0

    :cond_0
    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    move-object p1, v0

    goto :goto_0

    :cond_1
    move-object p1, v1

    :goto_0
    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object p1, LyV0;->c:LDn;

    goto :goto_1

    :cond_2
    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, LyV0;->i:LDn;

    goto :goto_1

    :cond_3
    sget-object p1, LyV0;->f:LDn;

    :goto_1
    new-instance v0, LLj1;

    const/16 v1, 0x1c

    invoke-direct {v0, v3, v1}, LLj1;-><init>(II)V

    invoke-static {p1, p0, v0}, Lj10;->b(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)Lo10;

    move-result-object p0

    return-object p0
.end method

.method public static d(Llf2;I)Lo10;
    .locals 8

    and-int/lit8 v0, p1, 0x1

    if-eqz v0, :cond_0

    const/high16 p0, 0x43c80000    # 400.0f

    const/4 v0, 0x5

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p0

    :cond_0
    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    const p1, 0x3f19999a    # 0.6f

    :goto_0
    new-instance v0, Lo10;

    new-instance v1, Lee2;

    new-instance v2, LJ50;

    invoke-direct {v2, p1, p0}, LJ50;-><init>(FLf80;)V

    const/4 v6, 0x0

    const/16 v7, 0x7e

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {v0, v1}, Lo10;-><init>(Lee2;)V

    return-object v0
.end method

.method public static e(Llf2;I)LP30;
    .locals 7

    and-int/lit8 p1, p1, 0x1

    if-eqz p1, :cond_0

    const/high16 p0, 0x43c80000    # 400.0f

    const/4 p1, 0x5

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p0

    :cond_0
    new-instance p1, LP30;

    new-instance v0, Lee2;

    new-instance v1, LJ50;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p0}, LJ50;-><init>(FLf80;)V

    const/4 v5, 0x0

    const/16 v6, 0x7e

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v6}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {p1, v0}, LP30;-><init>(Lee2;)V

    return-object p1
.end method

.method public static final f(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)LP30;
    .locals 8

    new-instance v0, LP30;

    new-instance v1, Lee2;

    new-instance v4, Lrv;

    invoke-direct {v4, p0, p1, p2}, Lrv;-><init>(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)V

    const/4 v6, 0x0

    const/16 v7, 0x7b

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {v0, v1}, LP30;-><init>(Lee2;)V

    return-object v0
.end method

.method public static g(Llf2;I)LP30;
    .locals 10

    sget-object v0, LyV0;->m:LCn;

    sget-object v1, LyV0;->k:LCn;

    and-int/lit8 v2, p1, 0x1

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    int-to-long v4, v3

    const/16 p0, 0x20

    shl-long v6, v4, p0

    const-wide v8, 0xffffffffL

    and-long/2addr v4, v8

    or-long/2addr v4, v6

    new-instance p0, LGx0;

    invoke-direct {p0, v4, v5}, LGx0;-><init>(J)V

    const/high16 v2, 0x43c80000    # 400.0f

    invoke-static {v2, v3, p0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object p0

    :cond_0
    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    move-object p1, v0

    goto :goto_0

    :cond_1
    move-object p1, v1

    :goto_0
    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object p1, LyV0;->c:LDn;

    goto :goto_1

    :cond_2
    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, LyV0;->i:LDn;

    goto :goto_1

    :cond_3
    sget-object p1, LyV0;->f:LDn;

    :goto_1
    new-instance v0, Li10;

    const/4 v1, 0x0

    invoke-direct {v0, v3, v1}, Li10;-><init>(II)V

    invoke-static {p1, p0, v0}, Lj10;->f(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)LP30;

    move-result-object p0

    return-object p0
.end method

.method public static final h(Lf80;Lkotlin/jvm/functions/Function1;)Lo10;
    .locals 8

    new-instance v0, Lt7;

    const/16 v1, 0x14

    invoke-direct {v0, p1, v1}, Lt7;-><init>(Ljava/lang/Object;I)V

    new-instance p1, Lo10;

    new-instance v1, Lee2;

    new-instance v3, LOV1;

    invoke-direct {v3, p0, v0}, LOV1;-><init>(Lf80;Lkotlin/jvm/functions/Function1;)V

    const/4 v6, 0x0

    const/16 v7, 0x7d

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v1 .. v7}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {p1, v1}, Lo10;-><init>(Lee2;)V

    return-object p1
.end method

.method public static i(Lkotlin/jvm/functions/Function1;)LP30;
    .locals 9

    const/4 v0, 0x1

    int-to-long v1, v0

    const/16 v3, 0x20

    shl-long v3, v1, v3

    const-wide v5, 0xffffffffL

    and-long/2addr v1, v5

    or-long/2addr v1, v3

    new-instance v3, Lyx0;

    invoke-direct {v3, v1, v2}, Lyx0;-><init>(J)V

    const/high16 v1, 0x43c80000    # 400.0f

    invoke-static {v1, v0, v3}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v0

    new-instance v1, Lt7;

    invoke-direct {v1, p0}, Lt7;-><init>(Lkotlin/jvm/functions/Function1;)V

    new-instance p0, LP30;

    new-instance v2, Lee2;

    new-instance v4, LOV1;

    invoke-direct {v4, v0, v1}, LOV1;-><init>(Lf80;Lkotlin/jvm/functions/Function1;)V

    const/4 v7, 0x0

    const/16 v8, 0x7d

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v2 .. v8}, Lee2;-><init>(LJ50;LOV1;Lrv;Lqh2;Ljava/util/LinkedHashMap;I)V

    invoke-direct {p0, v2}, LP30;-><init>(Lee2;)V

    return-object p0
.end method
