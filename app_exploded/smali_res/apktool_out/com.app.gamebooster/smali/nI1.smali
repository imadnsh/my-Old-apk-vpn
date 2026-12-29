.class public final synthetic LnI1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LoI1;


# direct methods
.method public synthetic constructor <init>(LoI1;I)V
    .locals 0

    iput p2, p0, LnI1;->a:I

    iput-object p1, p0, LnI1;->b:LoI1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LnI1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LnI1;->b:LoI1;

    invoke-virtual {v0}, LoI1;->N0()V

    return-void

    :pswitch_0
    iget-object v0, p0, LnI1;->b:LoI1;

    invoke-virtual {v0}, LoI1;->L0()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
