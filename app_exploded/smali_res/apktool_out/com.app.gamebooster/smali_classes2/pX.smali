.class public final synthetic LpX;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LrX;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LrX;LsX;I)V
    .locals 0

    iput p3, p0, LpX;->a:I

    iput-object p1, p0, LpX;->b:LrX;

    iput-object p2, p0, LpX;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LpX;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LpX;->b:LrX;

    iget v1, v0, LrX;->a:I

    iget-object v0, v0, LrX;->b:LrY0;

    iget-object v2, p0, LpX;->c:Ljava/lang/Object;

    invoke-interface {v2, v1, v0}, LsX;->l(ILrY0;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LpX;->b:LrX;

    iget v1, v0, LrX;->a:I

    iget-object v0, v0, LrX;->b:LrY0;

    iget-object v2, p0, LpX;->c:Ljava/lang/Object;

    invoke-interface {v2, v1, v0}, LsX;->j(ILrY0;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LpX;->b:LrX;

    iget v1, v0, LrX;->a:I

    iget-object v0, v0, LrX;->b:LrY0;

    iget-object v2, p0, LpX;->c:Ljava/lang/Object;

    invoke-interface {v2, v1, v0}, LsX;->H(ILrY0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
