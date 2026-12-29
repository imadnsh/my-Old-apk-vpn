.class public final LPW1;
.super LHP;
.source "SourceFile"


# instance fields
.field public final A:LT31;


# direct methods
.method public constructor <init>(LT31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPW1;->A:LT31;

    return-void
.end method


# virtual methods
.method public final k()V
    .locals 1

    iget-object v0, p0, LPW1;->A:LT31;

    invoke-virtual {v0}, LT31;->c()V

    new-instance v0, Landroidx/compose/runtime/snapshots/SnapshotApplyConflictException;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    throw v0
.end method
