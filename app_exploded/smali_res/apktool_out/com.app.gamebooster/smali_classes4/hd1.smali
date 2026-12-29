.class public final Lhd1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Ldd1;

.field public final synthetic j:Lcd1;

.field public final synthetic k:LiS0;


# direct methods
.method public constructor <init>(Ldd1;Lcd1;LiS0;)V
    .locals 0

    iput-object p1, p0, Lhd1;->i:Ldd1;

    iput-object p2, p0, Lhd1;->j:Lcd1;

    iput-object p3, p0, Lhd1;->k:LiS0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    iget-object v0, p0, Lhd1;->i:Ldd1;

    iget-object v1, v0, Ldd1;->g:Lhn0;

    iget-object v2, v0, Ldd1;->h:Ljava/util/ArrayList;

    iget v3, v0, Ldd1;->i:I

    iget v4, v0, Ldd1;->d:I

    const-string v5, "dropped "

    iget-object v6, p0, Lhd1;->j:Lcd1;

    if-lt v3, v4, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Lcd1;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", per-process cap of "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " reached"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    iget-object v4, p0, Lhd1;->k:LiS0;

    if-eqz v1, :cond_1

    add-int/lit8 v3, v3, 0x1

    iput v3, v0, Ldd1;->i:I

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    iget-object v3, v0, Ldd1;->e:LSG;

    new-instance v4, Lgd1;

    const/4 v5, 0x0

    invoke-direct {v4, v2, v1, v0, v5}, Lgd1;-><init>(Ljava/util/List;Lhn0;Ldd1;LyF;)V

    const/4 v0, 0x3

    invoke-static {v3, v5, v5, v4, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-object v5

    :cond_1
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v1

    iget v3, v0, Ldd1;->c:I

    if-ge v1, v3, :cond_2

    iget v1, v0, Ldd1;->i:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Ldd1;->i:I

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "queued "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Lcd1;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " until remote telemetry is attached"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Lcd1;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", pre-attach queue is full"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
