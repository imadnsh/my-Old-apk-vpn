.class public final LVe2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# instance fields
.field public final a:LyF0;

.field public final b:LyF0;

.field public final c:LyF0;

.field public final d:LCQ1;


# direct methods
.method public constructor <init>(LyF0;LyF0;LyF0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVe2;->a:LyF0;

    iput-object p2, p0, LVe2;->b:LyF0;

    iput-object p3, p0, LVe2;->c:LyF0;

    const/4 p1, 0x0

    new-array p1, p1, [LAQ1;

    new-instance p2, LiX1;

    const/16 p3, 0x9

    invoke-direct {p2, p0, p3}, LiX1;-><init>(Ljava/lang/Object;I)V

    const-string p3, "kotlin.Triple"

    invoke-static {p3, p1, p2}, LGz0;->C(Ljava/lang/String;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;

    move-result-object p1

    iput-object p1, p0, LVe2;->d:LCQ1;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 8

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LVe2;->d:LCQ1;

    invoke-interface {p1, v0}, LGM;->c(LAQ1;)LkC;

    move-result-object p1

    sget-object v1, Lrh0;->m:Ljava/lang/Object;

    move-object v2, v1

    move-object v3, v2

    move-object v4, v3

    :goto_0
    invoke-interface {p1, v0}, LkC;->x(LAQ1;)I

    move-result v5

    const/4 v6, -0x1

    if-eq v5, v6, :cond_3

    const/4 v6, 0x0

    if-eqz v5, :cond_2

    const/4 v7, 0x1

    if-eq v5, v7, :cond_1

    const/4 v4, 0x2

    if-ne v5, v4, :cond_0

    iget-object v5, p0, LVe2;->c:LyF0;

    invoke-interface {p1, v0, v4, v5, v6}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Unexpected index "

    invoke-static {v5, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v3, p0, LVe2;->b:LyF0;

    invoke-interface {p1, v0, v7, v3, v6}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    iget-object v5, p0, LVe2;->a:LyF0;

    invoke-interface {p1, v0, v2, v5, v6}, LkC;->z(LAQ1;ILyF0;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_0

    :cond_3
    invoke-interface {p1, v0}, LkC;->b(LAQ1;)V

    if-eq v2, v1, :cond_6

    if-eq v3, v1, :cond_5

    if-eq v4, v1, :cond_4

    new-instance p1, LUe2;

    invoke-direct {p1, v2, v3, v4}, LUe2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_4
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Element \'third\' is missing"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Element \'second\' is missing"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    new-instance p1, Lkotlinx/serialization/SerializationException;

    const-string v0, "Element \'first\' is missing"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    iget-object v0, p0, LVe2;->d:LCQ1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 4

    check-cast p2, LUe2;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LVe2;->d:LCQ1;

    invoke-interface {p1, v0}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    iget-object v1, p0, LVe2;->a:LyF0;

    iget-object v2, p2, LUe2;->a:Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-interface {p1, v0, v3, v1, v2}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    iget-object v1, p0, LVe2;->b:LyF0;

    iget-object v2, p2, LUe2;->b:Ljava/lang/Object;

    const/4 v3, 0x1

    invoke-interface {p1, v0, v3, v1, v2}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    iget-object v1, p0, LVe2;->c:LyF0;

    iget-object p2, p2, LUe2;->c:Ljava/lang/Object;

    const/4 v2, 0x2

    invoke-interface {p1, v0, v2, v1, p2}, LlC;->k(LAQ1;ILyF0;Ljava/lang/Object;)V

    invoke-interface {p1, v0}, LlC;->b(LAQ1;)V

    return-void
.end method
