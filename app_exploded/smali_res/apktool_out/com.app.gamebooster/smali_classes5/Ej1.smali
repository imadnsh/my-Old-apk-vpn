.class public abstract LEj1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LSB0;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, LSB0;-><init>(I)V

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lkotlin/jvm/functions/Function1;)V

    sput-object v1, LEj1;->a:LYC;

    return-void
.end method

.method public static final a(LXB;)Ls9;
    .locals 10

    check-cast p0, LfC;

    const v0, 0x10dd5ab0

    invoke-virtual {p0, v0}, LfC;->Y(I)V

    sget-object v0, LEj1;->a:LYC;

    invoke-virtual {p0, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt9;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p0, v1}, LfC;->p(Z)V

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_1

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_2

    :cond_1
    new-instance v4, Ls9;

    iget-object v5, v0, Lt9;->a:Landroid/content/Context;

    iget-object v6, v0, Lt9;->b:LcR;

    iget-wide v7, v0, Lt9;->c:J

    iget-object v9, v0, Lt9;->d:Lrk1;

    invoke-direct/range {v4 .. v9}, Ls9;-><init>(Landroid/content/Context;LcR;JLrk1;)V

    invoke-virtual {p0, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v4

    :cond_2
    check-cast v3, Ls9;

    invoke-virtual {p0, v1}, LfC;->p(Z)V

    return-object v3
.end method
