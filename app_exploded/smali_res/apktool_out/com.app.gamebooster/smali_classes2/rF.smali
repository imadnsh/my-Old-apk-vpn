.class public final synthetic LrF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/Object;I)V
    .locals 0

    iput p3, p0, LrF;->a:I

    iput-boolean p1, p0, LrF;->b:Z

    iput-object p2, p0, LrF;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LrF;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LrF;->c:Ljava/lang/Object;

    check-cast v0, LQ9;

    iget-boolean v1, p0, LrF;->b:Z

    sget-object v2, LTi2;->a:LTi2;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LQ9;->i()LS31;

    move-result-object v0

    if-eqz v0, :cond_0

    check-cast v0, LpT1;

    invoke-virtual {v0, v2}, LpT1;->b(Ljava/lang/Object;)Z

    :cond_0
    return-object v2

    :pswitch_0
    iget-object v0, p0, LrF;->c:Ljava/lang/Object;

    check-cast v0, Lte0;

    iget-boolean v1, p0, LrF;->b:Z

    if-eqz v1, :cond_1

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    :cond_1
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
