.class public final Lge0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx32;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:LCK0;

.field public final d:Z

.field public final e:Z

.field public final f:Lv42;

.field public g:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LCK0;ZZ)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lge0;->a:Landroid/content/Context;

    iput-object p2, p0, Lge0;->b:Ljava/lang/String;

    iput-object p3, p0, Lge0;->c:LCK0;

    iput-boolean p4, p0, Lge0;->d:Z

    iput-boolean p5, p0, Lge0;->e:Z

    new-instance p1, Lma;

    const/16 p2, 0xa

    invoke-direct {p1, p0, p2}, Lma;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lge0;->f:Lv42;

    return-void
.end method


# virtual methods
.method public final U()Lv32;
    .locals 2

    iget-object v0, p0, Lge0;->f:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lfe0;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lfe0;->c(Z)Lv32;

    move-result-object v0

    return-object v0
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, Lge0;->f:Lv42;

    invoke-virtual {v0}, Lv42;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lfe0;

    invoke-virtual {v0}, Lfe0;->close()V

    :cond_0
    return-void
.end method

.method public final setWriteAheadLoggingEnabled(Z)V
    .locals 2

    iget-object v0, p0, Lge0;->f:Lv42;

    invoke-virtual {v0}, Lv42;->isInitialized()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lfe0;

    const-string v1, "sQLiteOpenHelper"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Landroid/database/sqlite/SQLiteOpenHelper;->setWriteAheadLoggingEnabled(Z)V

    :cond_0
    iput-boolean p1, p0, Lge0;->g:Z

    return-void
.end method
