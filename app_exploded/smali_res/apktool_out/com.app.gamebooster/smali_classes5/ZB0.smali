.class public final LZB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:LZB0;

.field public static final b:LVr1;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LZB0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LZB0;->a:LZB0;

    sget-object v0, LQr1;->n:LQr1;

    const-string v1, "kotlinx.serialization.json.JsonLiteral"

    invoke-static {v1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2

    sget-object v2, LYr1;->a:LGV0;

    invoke-virtual {v2}, LGV0;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, LIV0;

    invoke-virtual {v2}, LIV0;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    move-object v3, v2

    check-cast v3, LFV0;

    invoke-virtual {v3}, LFV0;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    move-object v3, v2

    check-cast v3, LDV0;

    invoke-virtual {v3}, LDV0;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LyF0;

    invoke-interface {v3}, LyF0;->getDescriptor()LAQ1;

    move-result-object v4

    invoke-interface {v4}, LAQ1;->i()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name kotlinx.serialization.json.JsonLiteral there already exists "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    sget-object v3, LIF1;->a:LJF1;

    invoke-virtual {v3, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-interface {v2}, LXD0;->i()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v2, LVr1;

    invoke-direct {v2, v1, v0}, LVr1;-><init>(Ljava/lang/String;LRr1;)V

    sput-object v2, LZB0;->b:LVr1;

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Blank serial names are prohibited"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 3

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->n(LGM;)LJB0;

    move-result-object p1

    invoke-interface {p1}, LJB0;->g()LOB0;

    move-result-object p1

    instance-of v0, p1, LYB0;

    if-eqz v0, :cond_0

    check-cast p1, LYB0;

    return-object p1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected JSON element, expected JsonLiteral, had "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    sget-object v2, LIF1;->a:LJF1;

    invoke-static {v2, v1, v0}, Lvk;->j(LJF1;Ljava/lang/Class;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v1, -0x1

    invoke-static {p1, v0, v1}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object p1

    throw p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, LZB0;->b:LVr1;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 2

    check-cast p2, LYB0;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p2, LYB0;->c:Ljava/lang/String;

    invoke-static {p1}, LQF0;->o(LI00;)LVB0;

    iget-boolean v1, p2, LYB0;->a:Z

    if-eqz v1, :cond_0

    invoke-interface {p1, v0}, LI00;->E(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object p2, p2, LYB0;->b:LAQ1;

    if-eqz p2, :cond_1

    invoke-interface {p1, p2}, LI00;->i(LAQ1;)LI00;

    move-result-object p1

    invoke-interface {p1, v0}, LI00;->E(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-static {v0}, LE12;->x0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-interface {p1, v0, v1}, LI00;->r(J)V

    return-void

    :cond_2
    invoke-static {v0}, LZI;->T(Ljava/lang/String;)Lki2;

    move-result-object p2

    if-eqz p2, :cond_3

    iget-wide v0, p2, Lki2;->a:J

    sget-object p2, Loi2;->b:Low0;

    invoke-interface {p1, p2}, LI00;->i(LAQ1;)LI00;

    move-result-object p1

    invoke-interface {p1, v0, v1}, LI00;->r(J)V

    return-void

    :cond_3
    invoke-static {v0}, LD12;->h0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object p2

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-interface {p1, v0, v1}, LI00;->f(D)V

    return-void

    :cond_4
    invoke-static {v0}, Lx12;->m1(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p2

    if-eqz p2, :cond_5

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-interface {p1, p2}, LI00;->x(Z)V

    return-void

    :cond_5
    invoke-interface {p1, v0}, LI00;->E(Ljava/lang/String;)V

    return-void
.end method
