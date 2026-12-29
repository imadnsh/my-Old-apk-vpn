.class public final LaO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LVN0;


# instance fields
.field public final synthetic a:LHN0;

.field public final synthetic b:LHw0;


# direct methods
.method public constructor <init>(LHw0;LHN0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LaO0;->b:LHw0;

    iput-object p2, p0, LaO0;->a:LHN0;

    return-void
.end method


# virtual methods
.method public final onDestroy()V
    .locals 2

    iget-object v0, p0, LaO0;->b:LHw0;

    iget-object v0, v0, LHw0;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    iget-object v1, p0, LaO0;->a:LHN0;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final onStart()V
    .locals 0

    return-void
.end method

.method public final onStop()V
    .locals 0

    return-void
.end method
