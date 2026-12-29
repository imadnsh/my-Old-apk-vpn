.class public abstract LhI1;
.super LgI1;
.source "SourceFile"

# interfaces
.implements LQe0;


# instance fields
.field private final arity:I


# direct methods
.method public constructor <init>(ILyF;)V
    .locals 0

    invoke-direct {p0, p2}, LgI1;-><init>(LyF;)V

    iput p1, p0, LhI1;->arity:I

    return-void
.end method


# virtual methods
.method public getArity()I
    .locals 1

    iget v0, p0, LhI1;->arity:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Lkm;->getCompletion()LyF;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->j(LQe0;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "renderLambdaToString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_0
    invoke-super {p0}, Lkm;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
