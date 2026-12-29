.class public abstract LPr1;
.super Lqz;
.source "SourceFile"


# instance fields
.field public final b:LOr1;


# direct methods
.method public constructor <init>(LyF0;)V
    .locals 1

    const-string v0, "primitiveSerializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lqz;-><init>(LyF0;)V

    new-instance v0, LOr1;

    invoke-interface {p1}, LyF0;->getDescriptor()LAQ1;

    move-result-object p1

    invoke-direct {v0, p1}, LOr1;-><init>(LAQ1;)V

    iput-object v0, p0, LPr1;->b:LOr1;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LPr1;->j()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Lm0;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LNr1;

    return-object v0
.end method

.method public final b(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, LNr1;

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LNr1;->d()I

    move-result p1

    return p1
.end method

.method public final c(Ljava/lang/Object;)Ljava/util/Iterator;
    .locals 1

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This method lead to boxing and must not be used, use writeContents instead"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 1

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lm0;->e(LGM;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    iget-object v0, p0, LPr1;->b:LOr1;

    return-object v0
.end method

.method public final h(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LNr1;

    const-string v0, "<this>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LNr1;->a()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final i(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, LNr1;

    const-string p1, "<this>"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "This method lead to boxing and must not be used, use Builder.append instead"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public abstract j()Ljava/lang/Object;
.end method

.method public abstract k(LlC;Ljava/lang/Object;I)V
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 2

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2}, Lm0;->d(Ljava/lang/Object;)I

    move-result v0

    iget-object v1, p0, LPr1;->b:LOr1;

    invoke-interface {p1, v1, v0}, LI00;->t(LAQ1;I)LlC;

    move-result-object p1

    invoke-virtual {p0, p1, p2, v0}, LPr1;->k(LlC;Ljava/lang/Object;I)V

    invoke-interface {p1, v1}, LlC;->b(LAQ1;)V

    return-void
.end method
