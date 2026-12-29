.class public abstract Ld11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lnn0;
.implements Lam0;
.implements Ljava/io/Closeable;


# instance fields
.field public final a:Lmn0;

.field public final b:LYn0;


# direct methods
.method public constructor <init>(Lmn0;LYn0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lmn0;",
            "LYn0;",
            ")V"
        }
    .end annotation

    const-string v0, "store"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "opRepo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld11;->a:Lmn0;

    iput-object p2, p0, Ld11;->b:LYn0;

    return-void
.end method


# virtual methods
.method public abstract A(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)LSf1;
.end method

.method public final c(LT01;Ljava/lang/String;)V
    .locals 2

    const-string v0, "args"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "NORMAL"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    iget-object p2, p1, LT01;->a:LQ01;

    iget-object v0, p1, LT01;->b:Ljava/lang/String;

    iget-object v1, p1, LT01;->c:Ljava/lang/String;

    iget-object p1, p1, LT01;->e:Ljava/lang/Object;

    invoke-virtual {p0, p2, v0, v1, p1}, Ld11;->A(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)LSf1;

    move-result-object p1

    iget-object p2, p0, Ld11;->b:LYn0;

    invoke-static {p2, p1}, LH02;->u(LYn0;LSf1;)V

    return-void
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, Ld11;->a:Lmn0;

    check-cast v0, Lc11;

    iget-object v0, v0, Lc11;->c:LF20;

    invoke-virtual {v0, p0}, LF20;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public final e()V
    .locals 1

    iget-object v0, p0, Ld11;->a:Lmn0;

    check-cast v0, Lc11;

    iget-object v0, v0, Lc11;->c:LF20;

    invoke-virtual {v0, p0}, LF20;->i(Ljava/lang/Object;)V

    return-void
.end method

.method public final g(LQ01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "NORMAL"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Ld11;->i(LQ01;)LnH;

    move-result-object p1

    iget-object p2, p0, Ld11;->b:LYn0;

    invoke-static {p2, p1}, LH02;->u(LYn0;LSf1;)V

    return-void
.end method

.method public final h(LQ01;Ljava/lang/String;)V
    .locals 1

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "NORMAL"

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Ld11;->p(LQ01;)LTQ;

    move-result-object p1

    iget-object p2, p0, Ld11;->b:LYn0;

    invoke-static {p2, p1}, LH02;->u(LYn0;LSf1;)V

    return-void
.end method

.method public abstract i(LQ01;)LnH;
.end method

.method public abstract p(LQ01;)LTQ;
.end method
