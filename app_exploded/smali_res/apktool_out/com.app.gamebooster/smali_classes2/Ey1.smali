.class public final LEy1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LjA1;


# instance fields
.field public final synthetic a:LPy1;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroid/content/Intent;


# direct methods
.method public constructor <init>(LPy1;IILandroid/content/Intent;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEy1;->a:LPy1;

    iput p2, p0, LEy1;->b:I

    iput p3, p0, LEy1;->c:I

    iput-object p4, p0, LEy1;->d:Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 3

    iget-object p1, p0, LEy1;->a:LPy1;

    iget-object v0, p1, LPy1;->g:Lzy1;

    invoke-virtual {v0}, Lzy1;->getReactInstanceManager()LnA1;

    move-result-object v0

    iget-object v0, v0, LnA1;->r:Ljava/util/List;

    invoke-interface {v0, p0}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    iget-object p1, p1, LPy1;->g:Lzy1;

    iget v0, p0, LEy1;->c:I

    iget-object v1, p0, LEy1;->d:Landroid/content/Intent;

    iget v2, p0, LEy1;->b:I

    invoke-virtual {p1, v2, v0, v1}, Lzy1;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method
