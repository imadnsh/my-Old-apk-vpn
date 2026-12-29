.class public final LKG1;
.super LIZ;
.source "SourceFile"


# instance fields
.field public final c:I

.field public d:Lfh0;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, p1, v0}, LIZ;-><init>(II)V

    iput p1, p0, LKG1;->c:I

    sget-object p1, Ldh0;->a:Ldh0;

    iput-object p1, p0, LKG1;->d:Lfh0;

    return-void
.end method


# virtual methods
.method public final a(Lfh0;)V
    .locals 0

    iput-object p1, p0, LKG1;->d:Lfh0;

    return-void
.end method

.method public final b()Lfh0;
    .locals 1

    iget-object v0, p0, LKG1;->d:Lfh0;

    return-object v0
.end method

.method public final copy()LzZ;
    .locals 4

    new-instance v0, LKG1;

    iget v1, p0, LKG1;->c:I

    invoke-direct {v0, v1}, LKG1;-><init>(I)V

    iget-object v1, p0, LKG1;->d:Lfh0;

    iput-object v1, v0, LKG1;->d:Lfh0;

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
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RemoteViewsRoot(modifier="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LKG1;->d:Lfh0;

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
