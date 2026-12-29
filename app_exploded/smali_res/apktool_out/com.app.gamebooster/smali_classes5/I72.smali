.class public final synthetic LI72;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHz;
.implements LPe0;


# instance fields
.field public final synthetic a:LqK0;


# direct methods
.method public constructor <init>(LqK0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI72;->a:LqK0;

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    iget-object v0, p0, LI72;->a:LqK0;

    invoke-virtual {v0}, LqK0;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lzz;

    iget-wide v0, v0, Lzz;->a:J

    return-wide v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LHz;

    if-eqz v0, :cond_0

    instance-of v0, p1, LPe0;

    if-eqz v0, :cond_0

    check-cast p1, LPe0;

    invoke-interface {p1}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object p1

    iget-object v0, p0, LI72;->a:LqK0;

    invoke-virtual {v0, p1}, LHt1;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getFunctionDelegate()LGe0;
    .locals 1

    iget-object v0, p0, LI72;->a:LqK0;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LI72;->a:LqK0;

    invoke-virtual {v0}, LHt1;->hashCode()I

    move-result v0

    return v0
.end method
