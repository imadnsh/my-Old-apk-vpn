.class public final LCM0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LtL1;
.implements LqL1;


# instance fields
.field public final a:LuL1;

.field public final b:LrL1;

.field public final c:LP31;


# direct methods
.method public constructor <init>(LtL1;Ljava/util/Map;LrL1;)V
    .locals 2

    new-instance v0, Lk0;

    const/16 v1, 0x1b

    invoke-direct {v0, p1, v1}, Lk0;-><init>(Ljava/lang/Object;I)V

    sget-object p1, LvL1;->a:LD02;

    new-instance p1, LuL1;

    invoke-direct {p1, p2, v0}, LuL1;-><init>(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCM0;->a:LuL1;

    iput-object p3, p0, LCM0;->b:LrL1;

    sget-object p1, LYL1;->a:LP31;

    new-instance p1, LP31;

    invoke-direct {p1}, LP31;-><init>()V

    iput-object p1, p0, LCM0;->c:LP31;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Lte0;)LsL1;
    .locals 1

    iget-object v0, p0, LCM0;->a:LuL1;

    invoke-virtual {v0, p1, p2}, LuL1;->a(Ljava/lang/String;Lte0;)LsL1;

    move-result-object p1

    return-object p1
.end method

.method public final b(Ljava/lang/Object;LwB;LXB;I)V
    .locals 6

    check-cast p3, LfC;

    const v0, -0x33289084    # -1.1295024E8f

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    if-eq v1, v2, :cond_6

    const/4 v1, 0x1

    goto :goto_4

    :cond_6
    const/4 v1, 0x0

    :goto_4
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p3, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_9

    and-int/lit8 v0, v0, 0x7e

    iget-object v1, p0, LCM0;->b:LrL1;

    invoke-virtual {v1, p1, p2, p3, v0}, LrL1;->b(Ljava/lang/Object;LwB;LXB;I)V

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_7

    sget-object v0, LWB;->a:LZ81;

    if-ne v1, v0, :cond_8

    :cond_7
    new-instance v1, LS;

    const/16 v0, 0x11

    invoke-direct {v1, v0, p0, p1}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p3, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    check-cast v1, Lkotlin/jvm/functions/Function1;

    invoke-static {p1, v1, p3}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    goto :goto_5

    :cond_9
    invoke-virtual {p3}, LfC;->R()V

    :goto_5
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_a

    new-instance v0, LKa;

    const/4 v5, 0x7

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, LCM0;->a:LuL1;

    invoke-virtual {v0, p1}, LuL1;->c(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final d()Ljava/util/Map;
    .locals 14

    iget-object v0, p0, LCM0;->c:LP31;

    iget-object v1, v0, LP31;->b:[Ljava/lang/Object;

    iget-object v0, v0, LP31;->a:[J

    array-length v2, v0

    add-int/lit8 v2, v2, -0x2

    if-ltz v2, :cond_3

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    aget-wide v5, v0, v4

    not-long v7, v5

    const/4 v9, 0x7

    shl-long/2addr v7, v9

    and-long/2addr v7, v5

    const-wide v9, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    and-long/2addr v7, v9

    cmp-long v7, v7, v9

    if-eqz v7, :cond_2

    sub-int v7, v4, v2

    not-int v7, v7

    ushr-int/lit8 v7, v7, 0x1f

    const/16 v8, 0x8

    rsub-int/lit8 v7, v7, 0x8

    move v9, v3

    :goto_1
    if-ge v9, v7, :cond_1

    const-wide/16 v10, 0xff

    and-long/2addr v10, v5

    const-wide/16 v12, 0x80

    cmp-long v10, v10, v12

    if-gez v10, :cond_0

    shl-int/lit8 v10, v4, 0x3

    add-int/2addr v10, v9

    aget-object v10, v1, v10

    iget-object v11, p0, LCM0;->b:LrL1;

    iget-object v12, v11, LrL1;->b:LO31;

    invoke-virtual {v12, v10}, LO31;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    if-nez v12, :cond_0

    iget-object v11, v11, LrL1;->a:Ljava/util/Map;

    invoke-interface {v11, v10}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    shr-long/2addr v5, v8

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_1
    if-ne v7, v8, :cond_3

    :cond_2
    if-eq v4, v2, :cond_3

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    iget-object v0, p0, LCM0;->a:LuL1;

    invoke-virtual {v0}, LuL1;->d()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final e(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LCM0;->a:LuL1;

    invoke-virtual {v0, p1}, LuL1;->e(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
