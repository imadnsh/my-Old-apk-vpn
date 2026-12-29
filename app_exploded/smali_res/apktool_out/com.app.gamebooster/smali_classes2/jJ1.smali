.class public abstract LjJ1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LD02;

.field public static final b:LYC;

.field public static final c:Landroidx/compose/material3/c;

.field public static final d:Landroidx/compose/material3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    sget-object v0, Llm1;->n:Llm1;

    new-instance v1, LD02;

    invoke-direct {v1, v0}, Ldv1;-><init>(Lte0;)V

    sput-object v1, LjJ1;->a:LD02;

    sget-object v0, Llm1;->m:Llm1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LjJ1;->b:LYC;

    new-instance v0, Landroidx/compose/material3/c;

    sget-wide v1, Lzz;->g:J

    const/4 v3, 0x1

    const/high16 v4, 0x7fc00000    # Float.NaN

    invoke-direct {v0, v3, v4, v1, v2}, Landroidx/compose/material3/c;-><init>(ZFJ)V

    sput-object v0, LjJ1;->c:Landroidx/compose/material3/c;

    new-instance v0, Landroidx/compose/material3/c;

    const/4 v3, 0x0

    invoke-direct {v0, v3, v4, v1, v2}, Landroidx/compose/material3/c;-><init>(ZFJ)V

    sput-object v0, LjJ1;->d:Landroidx/compose/material3/c;

    return-void
.end method

.method public static final a(FLXB;II)LHu0;
    .locals 6

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    and-int/lit8 p3, p3, 0x2

    const/high16 v3, 0x7fc00000    # Float.NaN

    if-eqz p3, :cond_1

    move p0, v3

    :cond_1
    sget-wide v4, Lzz;->g:J

    check-cast p1, LfC;

    const p3, -0x4c54e819

    invoke-virtual {p1, p3}, LfC;->Y(I)V

    sget-object p3, LjJ1;->a:LD02;

    invoke-virtual {p1, p3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    if-eqz p3, :cond_a

    sget-object p3, LkJ1;->a:Llf2;

    new-instance p3, Lzz;

    invoke-direct {p3, v4, v5}, Lzz;-><init>(J)V

    invoke-static {p3, p1}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object p3

    and-int/lit8 v3, p2, 0xe

    xor-int/lit8 v3, v3, 0x6

    const/4 v4, 0x4

    if-le v3, v4, :cond_2

    invoke-virtual {p1, v0}, LfC;->g(Z)Z

    move-result v3

    if-nez v3, :cond_3

    :cond_2
    and-int/lit8 v3, p2, 0x6

    if-ne v3, v4, :cond_4

    :cond_3
    move v3, v2

    goto :goto_1

    :cond_4
    move v3, v1

    :goto_1
    and-int/lit8 v4, p2, 0x70

    xor-int/lit8 v4, v4, 0x30

    const/16 v5, 0x20

    if-le v4, v5, :cond_5

    invoke-virtual {p1, p0}, LfC;->c(F)Z

    move-result v4

    if-nez v4, :cond_7

    :cond_5
    and-int/lit8 p2, p2, 0x30

    if-ne p2, v5, :cond_6

    goto :goto_2

    :cond_6
    move v2, v1

    :cond_7
    :goto_2
    or-int p2, v3, v2

    invoke-virtual {p1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez p2, :cond_8

    sget-object p2, LWB;->a:LZ81;

    if-ne v2, p2, :cond_9

    :cond_8
    new-instance v2, LEo1;

    invoke-direct {v2, v0, p0, p3}, LEo1;-><init>(ZFLV31;)V

    invoke-virtual {p1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v2, LEo1;

    goto :goto_4

    :cond_a
    invoke-static {p0, v3}, LGV;->b(FF)Z

    move-result p2

    if-eqz p2, :cond_c

    invoke-static {v4, v5, v4, v5}, Lzz;->c(JJ)Z

    move-result p2

    if-eqz p2, :cond_c

    if-eqz v0, :cond_b

    sget-object p0, LjJ1;->c:Landroidx/compose/material3/c;

    :goto_3
    move-object v2, p0

    goto :goto_4

    :cond_b
    sget-object p0, LjJ1;->d:Landroidx/compose/material3/c;

    goto :goto_3

    :cond_c
    new-instance p2, Landroidx/compose/material3/c;

    invoke-direct {p2, v0, p0, v4, v5}, Landroidx/compose/material3/c;-><init>(ZFJ)V

    move-object v2, p2

    :goto_4
    invoke-virtual {p1, v1}, LfC;->p(Z)V

    return-object v2
.end method
