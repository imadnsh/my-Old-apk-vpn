.class public final synthetic LVz1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LxF;
.implements LPe0;


# instance fields
.field public final synthetic a:LjV0;


# direct methods
.method public constructor <init>(LjV0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVz1;->a:LjV0;

    return-void
.end method


# virtual methods
.method public final synthetic a(Lr62;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LVz1;->a:LjV0;

    invoke-virtual {v0, p1}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LxF;

    if-eqz v0, :cond_0

    instance-of v0, p1, LPe0;

    if-eqz v0, :cond_0

    check-cast p1, LPe0;

    invoke-interface {p1}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object p1

    iget-object v0, p0, LVz1;->a:LjV0;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getFunctionDelegate()LGe0;
    .locals 1

    iget-object v0, p0, LVz1;->a:LjV0;

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LVz1;->a:LjV0;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
