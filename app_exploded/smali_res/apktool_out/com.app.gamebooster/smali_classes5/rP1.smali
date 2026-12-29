.class public final synthetic LrP1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;II)V
    .locals 0

    iput p3, p0, LrP1;->a:I

    iput-object p1, p0, LrP1;->c:Ljava/lang/Object;

    iput p2, p0, LrP1;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LrP1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrP1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/uimanager/ViewManager;

    iget v2, p0, LrP1;->b:I

    invoke-virtual {v1, v2}, Lcom/facebook/react/uimanager/ViewManager;->onSurfaceStopped(I)V

    goto :goto_0

    :cond_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LrP1;->c:Ljava/lang/Object;

    check-cast v0, LOw;

    iget-object v0, v0, LOw;->e:Ljava/lang/Object;

    check-cast v0, Le92;

    iget-object v0, v0, Le92;->b:LS21;

    iget v1, p0, LrP1;->b:I

    invoke-virtual {v0, v1}, LS21;->d(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
