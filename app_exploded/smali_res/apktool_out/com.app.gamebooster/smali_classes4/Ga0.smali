.class public final LGa0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LIa0;


# instance fields
.field public a:Lkotlin/jvm/functions/Function1;

.field public b:Leb0;


# virtual methods
.method public final q(Leb0;)V
    .locals 1

    iget-object v0, p0, LGa0;->b:Leb0;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, LGa0;->b:Leb0;

    iget-object v0, p0, LGa0;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
