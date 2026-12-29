.class public final Ldd1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldd1$a;
    }
.end annotation


# static fields
.field public static final synthetic j:I


# instance fields
.field public final a:Lpm0;

.field public final b:Lkn0;

.field public final c:I

.field public final d:I

.field public final e:LSG;

.field public final f:Lvo1;

.field public g:Lhn0;

.field public final h:Ljava/util/ArrayList;

.field public i:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ldd1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ldd1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lpm0;Lkn0;IILSG;)V
    .locals 1

    const-string v0, "flags"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "logger"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ldd1;->a:Lpm0;

    .line 3
    iput-object p2, p0, Ldd1;->b:Lkn0;

    .line 4
    iput p3, p0, Ldd1;->c:I

    .line 5
    iput p4, p0, Ldd1;->d:I

    .line 6
    iput-object p5, p0, Ldd1;->e:LSG;

    .line 7
    new-instance p1, Lvo1;

    invoke-direct {p1}, Lvo1;-><init>()V

    iput-object p1, p0, Ldd1;->f:Lvo1;

    .line 8
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Ldd1;->h:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Lpm0;Lkn0;IILSG;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p7, p6, 0x4

    const/16 v0, 0x14

    if-eqz p7, :cond_0

    move p3, v0

    :cond_0
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_1

    move p4, v0

    :cond_1
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_2

    .line 9
    invoke-static {}, LYI;->b()Lk32;

    move-result-object p5

    .line 10
    sget-object p6, LJU;->a:LAP;

    .line 11
    invoke-static {p5, p6}, LsC2;->L(LFG;LHG;)LHG;

    move-result-object p5

    .line 12
    invoke-static {p5}, LZI;->b(LHG;)LuF;

    move-result-object p5

    :cond_2
    move-object p6, p5

    move p5, p4

    move p4, p3

    move-object p3, p2

    move-object p2, p1

    move-object p1, p0

    .line 13
    invoke-direct/range {p1 .. p6}, Ldd1;-><init>(Lpm0;Lkn0;IILSG;)V

    return-void
.end method


# virtual methods
.method public final a(Lhn0;)V
    .locals 4

    const-string v0, "remote telemetry attached, flushing "

    const-string v1, "telemetry"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v1, p0, Ldd1;->f:Lvo1;

    new-instance v2, Led1;

    invoke-direct {v2, p0, p1}, Led1;-><init>(Ldd1;Lhn0;)V

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v2}, Led1;->invoke()Ljava/lang/Object;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v1

    check-cast v2, Ljava/util/List;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " queued event(s)"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ldd1;->b(Ljava/lang/String;)V

    move-object v0, v2

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ldd1;->e:LSG;

    new-instance v1, Lgd1;

    const/4 v3, 0x0

    invoke-direct {v1, v2, p1, p0, v3}, Lgd1;-><init>(Ljava/util/List;Lhn0;Ldd1;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v3, v3, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_0
    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :catchall_1
    move-exception p1

    monitor-exit v1

    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "failed to attach remote telemetry: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ldd1;->d(Ljava/lang/String;)V

    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 3

    const-string v0, "ObservabilityEventRecorder: "

    :try_start_0
    iget-object v1, p0, Ldd1;->b:Lkn0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    check-cast v1, LU9;

    invoke-virtual {v1, p1}, LU9;->a(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method public final c(Lhn0;)V
    .locals 1

    const-string v0, "telemetry"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lfd1;

    invoke-direct {v0, p0, p1}, Lfd1;-><init>(Ldd1;Lhn0;)V

    iget-object p1, p0, Ldd1;->f:Lvo1;

    invoke-virtual {p1, v0}, Lvo1;->a(Lte0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "remote telemetry detached"

    goto :goto_0

    :cond_0
    const-string p1, "ignored a detach of telemetry that is not attached"

    :goto_0
    invoke-virtual {p0, p1}, Ldd1;->b(Ljava/lang/String;)V

    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 3

    const-string v0, "ObservabilityEventRecorder: "

    :try_start_0
    iget-object v1, p0, Ldd1;->b:Lkn0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    check-cast v1, LU9;

    invoke-virtual {v1, p1}, LU9;->d(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method
