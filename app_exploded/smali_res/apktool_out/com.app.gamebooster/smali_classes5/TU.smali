.class public final LTU;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Z

.field public final synthetic j:LEL1;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLEL1;Ljava/lang/String;)V
    .locals 0

    iput-boolean p1, p0, LTU;->i:Z

    iput-object p2, p0, LTU;->j:LEL1;

    iput-object p3, p0, LTU;->k:Ljava/lang/String;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget-boolean v0, p0, LTU;->i:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LTU;->j:LEL1;

    iget-object v1, p0, LTU;->k:Ljava/lang/String;

    iget-object v0, v0, LEL1;->a:LGL1;

    iget-object v2, v0, LGL1;->f:Ljava/lang/Object;

    check-cast v2, Le91;

    monitor-enter v2

    :try_start_0
    iget-object v0, v0, LGL1;->g:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LDL1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0

    :cond_0
    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
