.class public final LrL1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LqL1;


# static fields
.field public static final e:LPH1;


# instance fields
.field public final a:Ljava/util/Map;

.field public final b:LO31;

.field public c:LtL1;

.field public final d:LjV0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LIG;

    const/16 v1, 0x14

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LIG;-><init>(IB)V

    new-instance v1, LxG1;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, LxG1;-><init>(I)V

    new-instance v2, LPH1;

    invoke-direct {v2, v0, v1}, LPH1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sput-object v2, LrL1;->e:LPH1;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LrL1;->a:Ljava/util/Map;

    sget-object p1, LXL1;->a:[J

    new-instance p1, LO31;

    invoke-direct {p1}, LO31;-><init>()V

    iput-object p1, p0, LrL1;->b:LO31;

    new-instance p1, LjV0;

    const/16 v0, 0x17

    invoke-direct {p1, p0, v0}, LjV0;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LrL1;->d:LjV0;

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;LwB;LXB;I)V
    .locals 7

    check-cast p3, LfC;

    const v0, 0x1fcd8740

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

    const/4 v3, 0x0

    if-eq v1, v2, :cond_6

    const/4 v1, 0x1

    goto :goto_4

    :cond_6
    move v1, v3

    :goto_4
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p3, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-virtual {p3, p1}, LfC;->b0(Ljava/lang/Object;)V

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LWB;->a:LZ81;

    if-ne v1, v2, :cond_8

    iget-object v1, p0, LrL1;->d:LjV0;

    invoke-virtual {v1, p1}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_7

    new-instance v4, LwL1;

    iget-object v5, p0, LrL1;->a:Ljava/util/Map;

    invoke-interface {v5, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map;

    sget-object v6, LvL1;->a:LD02;

    new-instance v6, LuL1;

    invoke-direct {v6, v5, v1}, LuL1;-><init>(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V

    invoke-direct {v4, v6}, LwL1;-><init>(LuL1;)V

    invoke-virtual {p3, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v1, v4

    goto :goto_5

    :cond_7
    const-string p2, "Type of the key "

    const-string p3, " is not supported. On Android you can only use types which can be stored inside the Bundle."

    invoke-static {p1, p2, p3}, LMm1;->q(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_8
    :goto_5
    check-cast v1, LwL1;

    sget-object v4, LvL1;->a:LD02;

    invoke-virtual {v4, v1}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v4

    sget-object v5, LDQ0;->a:Ldv1;

    invoke-virtual {v5, v1}, Ldv1;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v5

    filled-new-array {v4, v5}, [Lfv1;

    move-result-object v4

    and-int/lit8 v0, v0, 0x70

    const/16 v5, 0x8

    or-int/2addr v0, v5

    invoke-static {v4, p2, p3, v0}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {p3, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_9

    if-ne v4, v2, :cond_a

    :cond_9
    new-instance v4, LIb;

    const/16 v0, 0x9

    invoke-direct {v4, p0, p1, v1, v0}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p3, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v4, Lkotlin/jvm/functions/Function1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-static {v0, v4, p3}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    iget-boolean v0, p3, LfC;->y:Z

    if-eqz v0, :cond_b

    iget-object v0, p3, LfC;->G:LfW1;

    iget v0, v0, LfW1;->i:I

    iget v1, p3, LfC;->z:I

    if-ne v0, v1, :cond_b

    const/4 v0, -0x1

    iput v0, p3, LfC;->z:I

    iput-boolean v3, p3, LfC;->y:Z

    :cond_b
    invoke-virtual {p3, v3}, LfC;->p(Z)V

    goto :goto_6

    :cond_c
    invoke-virtual {p3}, LfC;->R()V

    :goto_6
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_d

    new-instance v0, LKa;

    const/16 v5, 0xa

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LKa;-><init>(Ljava/lang/Object;Ljava/lang/Object;LGe0;II)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_d
    return-void
.end method
