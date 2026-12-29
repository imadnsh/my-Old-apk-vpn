.class public final synthetic LKv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LbO0;
.implements LPe0;


# instance fields
.field public final synthetic a:LFC;


# direct methods
.method public constructor <init>(LFC;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKv2;->a:LFC;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LbO0;

    if-eqz v0, :cond_0

    instance-of v0, p1, LPe0;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LKv2;->getFunctionDelegate()LGe0;

    move-result-object v0

    check-cast p1, LPe0;

    invoke-interface {p1}, LPe0;->getFunctionDelegate()LGe0;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final getFunctionDelegate()LGe0;
    .locals 7

    new-instance v0, Lbf0;

    const-string v6, "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;"

    const/4 v2, 0x0

    const/4 v1, 0x1

    const-class v3, LFC;

    iget-object v4, p0, LKv2;->a:LFC;

    const-string v5, "scheduleFrameEndCallback"

    invoke-direct/range {v0 .. v6}, Laf0;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    invoke-virtual {p0}, LKv2;->getFunctionDelegate()LGe0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
