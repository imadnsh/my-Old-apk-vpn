.class public final LOD0;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LQD0;Ljava/lang/String;)V
    .locals 0

    iput-object p2, p0, LOD0;->i:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    if-nez p1, :cond_1

    const-string p1, "listener"

    const/4 v0, 0x0

    invoke-static {v0, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LOD0;->i:Ljava/lang/String;

    :try_start_0
    new-instance v1, LMk2;

    invoke-direct {v1, p1}, LMk2;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "JwtTokenStore: IUserJwtInvalidatedListener threw for externalId="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1
.end method
