.class public final LXc1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LOM0;->b:LOM0;

    new-instance v1, LfG;

    const/16 v2, 0x15

    invoke-direct {v1, p0, v2}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v1}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, p0, LXc1;->a:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 3

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LXc1;->getDescriptor()LAQ1;

    move-result-object v0

    invoke-interface {p1, v0}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    invoke-virtual {p0}, LXc1;->getDescriptor()LAQ1;

    move-result-object v1

    invoke-interface {p1, v1}, LkC;->x(LAQ1;)I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    invoke-interface {p1, v0}, LkC;->b(LAQ1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Unexpected index "

    invoke-static {v1, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    iget-object v0, p0, LXc1;->a:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAQ1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LXc1;->getDescriptor()LAQ1;

    move-result-object p2

    invoke-interface {p1, p2}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    invoke-virtual {p0}, LXc1;->getDescriptor()LAQ1;

    move-result-object p2

    invoke-interface {p1, p2}, LlC;->b(LAQ1;)V

    return-void
.end method
