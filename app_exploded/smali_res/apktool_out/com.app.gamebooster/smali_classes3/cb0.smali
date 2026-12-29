.class public final Lcb0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements Lbb0;


# instance fields
.field public a:LZa0;


# virtual methods
.method public final onAttach()V
    .locals 1

    invoke-super {p0}, Lg11;->onAttach()V

    iget-object v0, p0, Lcb0;->a:LZa0;

    iget-object v0, v0, LZa0;->a:LX31;

    invoke-virtual {v0, p0}, LX31;->b(Ljava/lang/Object;)V

    return-void
.end method

.method public final onDetach()V
    .locals 1

    iget-object v0, p0, Lcb0;->a:LZa0;

    iget-object v0, v0, LZa0;->a:LX31;

    invoke-virtual {v0, p0}, LX31;->k(Ljava/lang/Object;)Z

    invoke-super {p0}, Lg11;->onDetach()V

    return-void
.end method
