.class public abstract LuC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# instance fields
.field private final tSerializer:LyF0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LyF0;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LBj0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LuC0;->tSerializer:LyF0;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LGM;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->n(LGM;)LJB0;

    move-result-object p1

    invoke-interface {p1}, LJB0;->g()LOB0;

    move-result-object v0

    invoke-interface {p1}, LJB0;->d()LtB0;

    move-result-object p1

    iget-object v1, p0, LuC0;->tSerializer:LyF0;

    invoke-virtual {p0, v0}, LuC0;->transformDeserialize(LOB0;)LOB0;

    move-result-object v0

    invoke-virtual {p1, v1, v0}, LtB0;->a(LyF0;LOB0;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getDescriptor()LAQ1;
    .locals 1

    iget-object v0, p0, LuC0;->tSerializer:LyF0;

    invoke-interface {v0}, LyF0;->getDescriptor()LAQ1;

    move-result-object v0

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI00;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->o(LI00;)LVB0;

    move-result-object p1

    invoke-interface {p1}, LVB0;->d()LtB0;

    move-result-object v0

    iget-object v1, p0, LuC0;->tSerializer:LyF0;

    const-string v2, "json"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "serializer"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LYE1;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v3, LnC0;

    new-instance v4, Lor1;

    const/4 v5, 0x4

    invoke-direct {v4, v2, v5}, Lor1;-><init>(LYE1;I)V

    const/4 v5, 0x1

    invoke-direct {v3, v0, v4, v5}, LnC0;-><init>(LtB0;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v3, v1, p2}, LnC0;->v(LyF0;Ljava/lang/Object;)V

    iget-object p2, v2, LYE1;->a:Ljava/lang/Object;

    if-eqz p2, :cond_0

    check-cast p2, LOB0;

    invoke-virtual {p0, p2}, LuC0;->transformSerialize(LOB0;)LOB0;

    move-result-object p2

    invoke-interface {p1, p2}, LVB0;->y(LOB0;)V

    return-void

    :cond_0
    const-string p1, "result"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public abstract transformDeserialize(LOB0;)LOB0;
.end method

.method public transformSerialize(LOB0;)LOB0;
    .locals 1

    const-string v0, "element"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
