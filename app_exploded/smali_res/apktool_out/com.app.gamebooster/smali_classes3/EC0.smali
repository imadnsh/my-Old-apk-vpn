.class public final LEC0;
.super LHC0;
.source "SourceFile"


# static fields
.field public static final r:LDC0;

.field public static final s:LlC0;


# instance fields
.field public final o:Ljava/util/ArrayList;

.field public p:Ljava/lang/String;

.field public q:LPB0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDC0;

    invoke-direct {v0}, LDC0;-><init>()V

    sput-object v0, LEC0;->r:LDC0;

    new-instance v0, LlC0;

    const-string v1, "closed"

    invoke-direct {v0, v1}, LlC0;-><init>(Ljava/lang/String;)V

    sput-object v0, LEC0;->s:LlC0;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    sget-object v0, LEC0;->r:LDC0;

    invoke-direct {p0, v0}, LHC0;-><init>(Ljava/io/Writer;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    sget-object v0, LcC0;->a:LcC0;

    iput-object v0, p0, LEC0;->q:LPB0;

    return-void
.end method


# virtual methods
.method public final G(D)V
    .locals 3

    iget-object v0, p0, LHC0;->h:Lp12;

    sget-object v1, Lp12;->a:Lp12;

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    new-instance v0, LlC0;

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-direct {v0, p1}, LlC0;-><init>(Ljava/lang/Number;)V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "JSON forbids NaN and infinities: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final H(J)V
    .locals 1

    new-instance v0, LlC0;

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-direct {v0, p1}, LlC0;-><init>(Ljava/lang/Number;)V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    return-void
.end method

.method public final I(Ljava/lang/Boolean;)V
    .locals 1

    if-nez p1, :cond_0

    sget-object p1, LcC0;->a:LcC0;

    invoke-virtual {p0, p1}, LEC0;->k0(LPB0;)V

    return-void

    :cond_0
    new-instance v0, LlC0;

    invoke-direct {v0, p1}, LlC0;-><init>(Ljava/lang/Boolean;)V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    return-void
.end method

.method public final M(Ljava/lang/Number;)V
    .locals 3

    if-nez p1, :cond_0

    sget-object p1, LcC0;->a:LcC0;

    invoke-virtual {p0, p1}, LEC0;->k0(LPB0;)V

    return-void

    :cond_0
    iget-object v0, p0, LHC0;->h:Lp12;

    sget-object v1, Lp12;->a:Lp12;

    if-ne v0, v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-static {v0, v1}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v0

    if-nez v0, :cond_2

    :goto_0
    new-instance v0, LlC0;

    invoke-direct {v0, p1}, LlC0;-><init>(Ljava/lang/Number;)V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "JSON forbids NaN and infinities: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final Q(Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    sget-object p1, LcC0;->a:LcC0;

    invoke-virtual {p0, p1}, LEC0;->k0(LPB0;)V

    return-void

    :cond_0
    new-instance v0, LlC0;

    invoke-direct {v0, p1}, LlC0;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    return-void
.end method

.method public final beginArray()V
    .locals 2

    new-instance v0, LzB0;

    invoke-direct {v0}, LzB0;-><init>()V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    iget-object v1, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final beginObject()V
    .locals 2

    new-instance v0, LgC0;

    invoke-direct {v0}, LgC0;-><init>()V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    iget-object v1, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, LEC0;->s:LlC0;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Incomplete document"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final endArray()V
    .locals 2

    iget-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, LEC0;->p:Ljava/lang/String;

    if-nez v1, :cond_1

    invoke-virtual {p0}, LEC0;->j0()LPB0;

    move-result-object v1

    instance-of v1, v1, LzB0;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method

.method public final endObject()V
    .locals 2

    iget-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, LEC0;->p:Ljava/lang/String;

    if-nez v1, :cond_1

    invoke-virtual {p0}, LEC0;->j0()LPB0;

    move-result-object v1

    instance-of v1, v1, LgC0;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0
.end method

.method public final flush()V
    .locals 0

    return-void
.end method

.method public final g(Ljava/lang/String;)V
    .locals 1

    const-string v0, "name == null"

    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iget-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LEC0;->p:Ljava/lang/String;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LEC0;->j0()LPB0;

    move-result-object v0

    instance-of v0, v0, LgC0;

    if-eqz v0, :cond_0

    iput-object p1, p0, LEC0;->p:Ljava/lang/String;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Please begin an object before writing a name."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Did not expect a name"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final g0(Z)V
    .locals 1

    new-instance v0, LlC0;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-direct {v0, p1}, LlC0;-><init>(Ljava/lang/Boolean;)V

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    return-void
.end method

.method public final i()LHC0;
    .locals 1

    sget-object v0, LcC0;->a:LcC0;

    invoke-virtual {p0, v0}, LEC0;->k0(LPB0;)V

    return-object p0
.end method

.method public final i0()LPB0;
    .locals 4

    iget-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, LEC0;->q:LPB0;

    return-object v0

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Expected one JSON element but was "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final j0()LPB0;
    .locals 2

    iget-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LPB0;

    return-object v0
.end method

.method public final k0(LPB0;)V
    .locals 2

    iget-object v0, p0, LEC0;->p:Ljava/lang/String;

    if-eqz v0, :cond_2

    instance-of v0, p1, LcC0;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LHC0;->k:Z

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p0}, LEC0;->j0()LPB0;

    move-result-object v0

    check-cast v0, LgC0;

    iget-object v1, p0, LEC0;->p:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, LgC0;->o(Ljava/lang/String;LPB0;)V

    :cond_1
    const/4 p1, 0x0

    iput-object p1, p0, LEC0;->p:Ljava/lang/String;

    return-void

    :cond_2
    iget-object v0, p0, LEC0;->o:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    iput-object p1, p0, LEC0;->q:LPB0;

    return-void

    :cond_3
    invoke-virtual {p0}, LEC0;->j0()LPB0;

    move-result-object v0

    instance-of v1, v0, LzB0;

    if-eqz v1, :cond_4

    check-cast v0, LzB0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LzB0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method
