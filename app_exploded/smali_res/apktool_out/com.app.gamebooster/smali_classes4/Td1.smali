.class public final LTd1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lku;


# instance fields
.field public final a:LMd1;

.field public final synthetic b:LUd1;


# direct methods
.method public constructor <init>(LUd1;LMd1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "onBackPressedCallback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LTd1;->b:LUd1;

    iput-object p2, p0, LTd1;->a:LMd1;

    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 4

    iget-object v0, p0, LTd1;->b:LUd1;

    iget-object v1, v0, LUd1;->b:LRh;

    iget-object v2, p0, LTd1;->a:LMd1;

    invoke-virtual {v1, v2}, LRh;->remove(Ljava/lang/Object;)Z

    iget-object v1, v0, LUd1;->c:LMd1;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v2}, LMd1;->handleOnBackCancelled()V

    iput-object v3, v0, LUd1;->c:LMd1;

    :cond_0
    invoke-virtual {v2, p0}, LMd1;->removeCancellable(Lku;)V

    invoke-virtual {v2}, LMd1;->getEnabledChangedCallback$activity_release()Lte0;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    :cond_1
    invoke-virtual {v2, v3}, LMd1;->setEnabledChangedCallback$activity_release(Lte0;)V

    return-void
.end method
