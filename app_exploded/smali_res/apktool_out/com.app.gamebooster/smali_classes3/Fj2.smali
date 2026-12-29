.class public final LFj2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/io/File;

.field public final synthetic c:Lc70;

.field public final synthetic d:LHj2;


# direct methods
.method public constructor <init>(LHj2;ZLjava/io/File;Lc70;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LFj2;->d:LHj2;

    iput-boolean p2, p0, LFj2;->a:Z

    iput-object p3, p0, LFj2;->b:Ljava/io/File;

    iput-object p4, p0, LFj2;->c:Lc70;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, LFj2;->d:LHj2;

    iget-object v0, v0, LcU;->a:Ljava/io/File;

    const-string v1, "starting syncer worker"

    const-string v2, "fb-UnpackingSoSource"

    invoke-static {v2, v1}, LpY0;->N(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, LFj2;->c:Lc70;

    const-string v3, " (from syncer thread)"

    iget-boolean v4, p0, LFj2;->a:Z

    const-string v5, "releasing dso store lock for "

    if-eqz v4, :cond_0

    :try_start_0
    invoke-static {v0}, Lz42;->c(Ljava/io/File;)V

    goto :goto_0

    :catchall_0
    move-exception v4

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v6, p0, LFj2;->b:Ljava/io/File;

    const/4 v7, 0x1

    invoke-static {v6, v7, v4}, LHj2;->i(Ljava/io/File;BZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, LpY0;->N(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lc70;->close()V

    return-void

    :catch_0
    move-exception v0

    goto :goto_2

    :goto_1
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, LpY0;->N(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, Lc70;->close()V

    throw v4
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_2
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method
