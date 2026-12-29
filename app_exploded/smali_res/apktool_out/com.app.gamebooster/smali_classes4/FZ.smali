.class public final LFZ;
.super LIZ;
.source "SourceFile"


# instance fields
.field public c:J

.field public d:LxV1;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-direct {p0, v0, v1}, LIZ;-><init>(II)V

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    iput-wide v0, p0, LFZ;->c:J

    sget-object v0, LwV1;->a:LwV1;

    iput-object v0, p0, LFZ;->d:LxV1;

    return-void
.end method


# virtual methods
.method public final a(Lfh0;)V
    .locals 1

    new-instance p1, Ljava/lang/IllegalAccessError;

    const-string v0, "You cannot set the modifier of an EmittableSizeBox"

    invoke-direct {p1, v0}, Ljava/lang/IllegalAccessError;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final b()Lfh0;
    .locals 1

    iget-object v0, p0, LIZ;->b:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->l1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LzZ;

    if-eqz v0, :cond_1

    invoke-interface {v0}, LzZ;->b()Lfh0;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    sget-object v0, Ldh0;->a:Ldh0;

    invoke-static {v0}, LsC2;->u(Lfh0;)Lfh0;

    move-result-object v0

    return-object v0
.end method

.method public final copy()LzZ;
    .locals 4

    new-instance v0, LFZ;

    invoke-direct {v0}, LFZ;-><init>()V

    iget-wide v1, p0, LFZ;->c:J

    iput-wide v1, v0, LFZ;->c:J

    iget-object v1, p0, LFZ;->d:LxV1;

    iput-object v1, v0, LFZ;->d:LxV1;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    iget-object v3, p0, LIZ;->b:Ljava/util/ArrayList;

    invoke-static {v3, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LzZ;

    invoke-interface {v3}, LzZ;->copy()LzZ;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget-object v2, v0, LIZ;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "EmittableSizeBox(size="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, LFZ;->c:J

    invoke-static {v1, v2}, LJV;->c(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sizeMode="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LFZ;->d:LxV1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", children=[\n"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LIZ;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\n])"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
