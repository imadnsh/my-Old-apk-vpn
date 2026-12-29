.class public abstract LgV1;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x7

    const/4 v2, 0x0

    invoke-static {v2, v1, v0}, LK8;->x0(FILjava/lang/Object;)LMY1;

    return-void
.end method

.method public static final a(JLlf2;LXB;I)Ld02;
    .locals 9

    invoke-static {p0, p1}, Lzz;->f(J)LNz;

    move-result-object v0

    move-object v6, p3

    check-cast v6, LfC;

    invoke-virtual {v6, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p3

    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p3, :cond_0

    sget-object p3, LWB;->a:LZ81;

    if-ne v0, p3, :cond_1

    :cond_0
    invoke-static {p0, p1}, Lzz;->f(J)LNz;

    move-result-object p3

    sget-object v0, Li3;->E:Li3;

    new-instance v1, Lt7;

    const/16 v2, 0xc

    invoke-direct {v1, p3, v2}, Lt7;-><init>(Ljava/lang/Object;I)V

    new-instance p3, Lnf2;

    invoke-direct {p3, v0, v1}, Lnf2;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v6, p3}, LfC;->j0(Ljava/lang/Object;)V

    move-object v0, p3

    :cond_1
    move-object v2, v0

    check-cast v2, Lmf2;

    new-instance v1, Lzz;

    invoke-direct {v1, p0, p1}, Lzz;-><init>(J)V

    shl-int/lit8 p0, p4, 0x3

    and-int/lit16 v7, p0, 0x380

    const/16 v8, 0x8

    const/4 v4, 0x0

    const-string v5, "ColorAnimation"

    move-object v3, p2

    invoke-static/range {v1 .. v8}, LYb;->b(Ljava/lang/Object;Lmf2;Lid;Ljava/lang/Float;Ljava/lang/String;LXB;II)Ld02;

    move-result-object p0

    return-object p0
.end method
