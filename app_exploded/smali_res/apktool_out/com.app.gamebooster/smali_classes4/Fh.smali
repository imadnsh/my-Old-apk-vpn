.class public final LFh;
.super Lth0;
.source "SourceFile"


# static fields
.field public static volatile q:LFh;

.field public static final r:LEh;


# instance fields
.field public final p:LTP;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LEh;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LEh;-><init>(I)V

    sput-object v0, LFh;->r:LEh;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LTP;

    invoke-direct {v0}, LTP;-><init>()V

    iput-object v0, p0, LFh;->p:LTP;

    return-void
.end method

.method public static e0()LFh;
    .locals 2

    sget-object v0, LFh;->q:LFh;

    if-eqz v0, :cond_0

    sget-object v0, LFh;->q:LFh;

    return-object v0

    :cond_0
    const-class v0, LFh;

    monitor-enter v0

    :try_start_0
    sget-object v1, LFh;->q:LFh;

    if-nez v1, :cond_1

    new-instance v1, LFh;

    invoke-direct {v1}, LFh;-><init>()V

    sput-object v1, LFh;->q:LFh;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v0, LFh;->q:LFh;

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method
