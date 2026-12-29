.class public final synthetic Landroidx/fragment/app/D;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/h;

.field public final synthetic b:Landroidx/fragment/app/E;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/h;Landroidx/fragment/app/E;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/fragment/app/D;->a:Landroidx/fragment/app/h;

    iput-object p2, p0, Landroidx/fragment/app/D;->b:Landroidx/fragment/app/E;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Landroidx/fragment/app/D;->a:Landroidx/fragment/app/h;

    iget-object v1, v0, Landroidx/fragment/app/h;->b:Ljava/util/ArrayList;

    iget-object v2, p0, Landroidx/fragment/app/D;->b:Landroidx/fragment/app/E;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget v1, v2, Landroidx/fragment/app/E;->a:I

    iget-object v2, v2, Landroidx/fragment/app/E;->c:Landroidx/fragment/app/o;

    iget-object v2, v2, Landroidx/fragment/app/o;->mView:Landroid/view/View;

    const-string v3, "operation.fragment.mView"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Landroidx/fragment/app/h;->a:Landroid/view/ViewGroup;

    invoke-static {v1, v2, v0}, LMm1;->a(ILandroid/view/View;Landroid/view/ViewGroup;)V

    :cond_0
    return-void
.end method
