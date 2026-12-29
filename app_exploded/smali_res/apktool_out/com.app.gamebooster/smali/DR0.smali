.class public final LDR0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJH1;
.implements LF50;


# static fields
.field public static final e:LjU;


# instance fields
.field public final a:Ls02;

.field public b:LJH1;

.field public c:Z

.field public d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZ81;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, LZ81;-><init>(I)V

    const/16 v1, 0x14

    invoke-static {v1, v0}, La61;->D0(ILE50;)LjU;

    move-result-object v0

    sput-object v0, LDR0;->e:LjU;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ls02;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LDR0;->a:Ls02;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 1

    iget-object v0, p0, LDR0;->b:LJH1;

    invoke-interface {v0}, LJH1;->a()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method

.method public final b()Ls02;
    .locals 1

    iget-object v0, p0, LDR0;->a:Ls02;

    return-object v0
.end method

.method public final declared-synchronized c()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LDR0;->a:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    iget-boolean v0, p0, LDR0;->c:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, LDR0;->c:Z

    iget-boolean v0, p0, LDR0;->d:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LDR0;->recycle()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Already unlocked"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final get()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LDR0;->b:LJH1;

    invoke-interface {v0}, LJH1;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final getSize()I
    .locals 1

    iget-object v0, p0, LDR0;->b:LJH1;

    invoke-interface {v0}, LJH1;->getSize()I

    move-result v0

    return v0
.end method

.method public final declared-synchronized recycle()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LDR0;->a:Ls02;

    invoke-virtual {v0}, Ls02;->a()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LDR0;->d:Z

    iget-boolean v0, p0, LDR0;->c:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LDR0;->b:LJH1;

    invoke-interface {v0}, LJH1;->recycle()V

    const/4 v0, 0x0

    iput-object v0, p0, LDR0;->b:LJH1;

    sget-object v0, LDR0;->e:LjU;

    invoke-virtual {v0, p0}, LjU;->a(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
