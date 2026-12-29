.class public abstract Lmn;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;

.field public static b:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ly2;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Ly2;-><init>(I)V

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, Lmn;->a:LD02;

    return-void
.end method

.method public static final a(Lwd;LF92;LHb0;Ljava/util/List;LXB;I)V
    .locals 12

    move-object/from16 v0, p4

    check-cast v0, LfC;

    sget-object v1, Lmn;->a:LD02;

    invoke-virtual {v0, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/Executor;

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    iget-object v3, p0, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    invoke-static {v3}, Lmn;->b(I)Z

    move-result v3

    if-eqz v3, :cond_8

    const v3, -0x1eebad12

    invoke-virtual {v0, v3}, LfC;->Y(I)V

    sget-object v3, LTC;->n:LD02;

    invoke-virtual {v0, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, LbJ0;

    sget-object v3, LTC;->h:LD02;

    invoke-virtual {v0, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    move-object v9, v3

    check-cast v9, LcR;

    and-int/lit8 v3, p5, 0x70

    xor-int/lit8 v3, v3, 0x30

    const/4 v4, 0x1

    const/16 v5, 0x20

    if-le v3, v5, :cond_0

    :try_start_0
    invoke-virtual {v0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    :cond_0
    and-int/lit8 v3, p5, 0x30

    if-ne v3, v5, :cond_2

    :cond_1
    move v3, v4

    goto :goto_0

    :cond_2
    move v3, v2

    :goto_0
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    invoke-virtual {v0, v5}, LfC;->d(I)Z

    move-result v5

    or-int/2addr v3, v5

    invoke-virtual {v0, p3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    or-int/2addr v3, v5

    and-int/lit8 v5, p5, 0xe

    xor-int/lit8 v5, v5, 0x6

    const/4 v7, 0x4

    if-le v5, v7, :cond_3

    invoke-virtual {v0, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    :cond_3
    and-int/lit8 v5, p5, 0x6

    if-ne v5, v7, :cond_4

    goto :goto_1

    :cond_4
    move v4, v2

    :cond_5
    :goto_1
    or-int/2addr v3, v4

    invoke-virtual {v0, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v0, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_6

    sget-object v3, LWB;->a:LZ81;

    if-ne v4, v3, :cond_7

    :cond_6
    new-instance v4, Lln;

    const/4 v11, 0x0

    move-object v8, p0

    move-object v5, p1

    move-object v10, p2

    move-object v7, p3

    invoke-direct/range {v4 .. v11}, Lln;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v4, Ljava/lang/Runnable;

    invoke-interface {v1, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    invoke-virtual {v0, v2}, LfC;->p(Z)V

    return-void

    :cond_8
    const p0, -0x1f311509    # -1.1928001E20f

    invoke-virtual {v0, p0}, LfC;->Y(I)V

    invoke-virtual {v0, v2}, LfC;->p(Z)V

    return-void
.end method

.method public static final b(I)Z
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    const/4 v2, 0x0

    if-lt v0, v1, :cond_2

    const/16 v0, 0x8

    if-lt p0, v0, :cond_2

    const/16 v0, 0x3e8

    if-ge p0, v0, :cond_2

    sget-object p0, Lmn;->b:Ljava/lang/Boolean;

    const/4 v0, 0x1

    if-nez p0, :cond_1

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Runtime;->availableProcessors()I

    move-result p0

    const/4 v1, 0x4

    if-lt p0, v1, :cond_0

    move p0, v0

    goto :goto_0

    :cond_0
    move p0, v2

    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    sput-object p0, Lmn;->b:Ljava/lang/Boolean;

    :cond_1
    sget-object p0, Lmn;->b:Ljava/lang/Boolean;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_2

    return v0

    :cond_2
    return v2
.end method
