.class public final synthetic LvB2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LwB2;


# direct methods
.method public synthetic constructor <init>(LwB2;I)V
    .locals 0

    iput p2, p0, LvB2;->a:I

    iput-object p1, p0, LvB2;->b:LwB2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LvB2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LvB2;->b:LwB2;

    iget-object v0, v0, LwB2;->g:LGL1;

    invoke-virtual {v0}, LGL1;->d()V

    return-void

    :pswitch_0
    iget-object v0, p0, LvB2;->b:LwB2;

    iget-object v0, v0, LwB2;->g:LGL1;

    invoke-virtual {v0}, LGL1;->d()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
