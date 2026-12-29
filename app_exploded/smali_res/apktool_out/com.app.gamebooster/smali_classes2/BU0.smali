.class public final synthetic LBU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHU0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LIU0;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LIU0;Ljava/lang/String;I)V
    .locals 0

    iput p3, p0, LBU0;->a:I

    iput-object p1, p0, LBU0;->b:LIU0;

    iput-object p2, p0, LBU0;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LBU0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LBU0;->b:LIU0;

    iget-object v1, p0, LBU0;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, LIU0;->v(Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LBU0;->b:LIU0;

    iget-object v1, p0, LBU0;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, LIU0;->r(Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LBU0;->b:LIU0;

    iget-object v1, p0, LBU0;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, LIU0;->t(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
