.class public final LbZ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF;
.implements LUG;


# instance fields
.field public final a:LyF;

.field public final b:LHG;


# direct methods
.method public constructor <init>(LyF;LHG;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbZ1;->a:LyF;

    iput-object p2, p0, LbZ1;->b:LHG;

    return-void
.end method


# virtual methods
.method public final getCallerFrame()LUG;
    .locals 2

    iget-object v0, p0, LbZ1;->a:LyF;

    instance-of v1, v0, LUG;

    if-eqz v1, :cond_0

    check-cast v0, LUG;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getContext()LHG;
    .locals 1

    iget-object v0, p0, LbZ1;->b:LHG;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LbZ1;->a:LyF;

    invoke-interface {v0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
