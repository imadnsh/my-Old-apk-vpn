.class public final synthetic LDU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHU0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LIU0;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LIU0;II)V
    .locals 0

    iput p3, p0, LDU0;->a:I

    iput-object p1, p0, LDU0;->b:LIU0;

    iput p2, p0, LDU0;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LDU0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LDU0;->b:LIU0;

    iget v1, p0, LDU0;->c:I

    invoke-virtual {v0, v1}, LIU0;->p(I)V

    return-void

    :pswitch_0
    iget-object v0, p0, LDU0;->b:LIU0;

    iget v1, p0, LDU0;->c:I

    invoke-virtual {v0, v1}, LIU0;->u(I)V

    return-void

    :pswitch_1
    iget-object v0, p0, LDU0;->b:LIU0;

    iget v1, p0, LDU0;->c:I

    invoke-virtual {v0, v1}, LIU0;->q(I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
