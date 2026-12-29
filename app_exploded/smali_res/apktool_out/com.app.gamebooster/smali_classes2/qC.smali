.class public final LqC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LtQ1;


# instance fields
.field public final a:LtQ1;

.field public final b:Lns0;


# direct methods
.method public constructor <init>(LtQ1;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LqC;->a:LtQ1;

    invoke-static {p2}, Lns0;->q(Ljava/util/Collection;)Lns0;

    move-result-object p1

    iput-object p1, p0, LqC;->b:Lns0;

    return-void
.end method


# virtual methods
.method public final c()J
    .locals 2

    iget-object v0, p0, LqC;->a:LtQ1;

    invoke-interface {v0}, LtQ1;->c()J

    move-result-wide v0

    return-wide v0
.end method

.method public final isLoading()Z
    .locals 1

    iget-object v0, p0, LqC;->a:LtQ1;

    invoke-interface {v0}, LtQ1;->isLoading()Z

    move-result v0

    return v0
.end method

.method public final o(LqQ0;)Z
    .locals 1

    iget-object v0, p0, LqC;->a:LtQ1;

    invoke-interface {v0, p1}, LtQ1;->o(LqQ0;)Z

    move-result p1

    return p1
.end method

.method public final p()J
    .locals 2

    iget-object v0, p0, LqC;->a:LtQ1;

    invoke-interface {v0}, LtQ1;->p()J

    move-result-wide v0

    return-wide v0
.end method

.method public final t(J)V
    .locals 1

    iget-object v0, p0, LqC;->a:LtQ1;

    invoke-interface {v0, p1, p2}, LtQ1;->t(J)V

    return-void
.end method
