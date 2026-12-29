.class public final LmC0;
.super Ld1;
.source "SourceFile"


# instance fields
.field public final f:LOB0;


# direct methods
.method public constructor <init>(LtB0;LOB0;Ljava/lang/String;)V
    .locals 1

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p3}, Ld1;-><init>(LtB0;Ljava/lang/String;)V

    iput-object p2, p0, LmC0;->f:LOB0;

    const-string p1, "primitive"

    iget-object p2, p0, Ld1;->a:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final T()LOB0;
    .locals 1

    iget-object v0, p0, LmC0;->f:LOB0;

    return-object v0
.end method

.method public final n(Ljava/lang/String;)LOB0;
    .locals 1

    const-string v0, "tag"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "primitive"

    if-ne p1, v0, :cond_0

    iget-object p1, p0, LmC0;->f:LOB0;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "This input can only handle primitives with \'primitive\' tag"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final x(LAQ1;)I
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method
