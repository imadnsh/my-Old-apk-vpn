.class public final LdF0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LfF0;


# direct methods
.method public synthetic constructor <init>(LfF0;I)V
    .locals 0

    iput p2, p0, LdF0;->a:I

    iput-object p1, p0, LdF0;->b:LfF0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, LdF0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LdF0;->b:LfF0;

    invoke-virtual {v0}, LxF0;->t()Ljava/lang/reflect/Member;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, LxF0;->u(Ljava/lang/reflect/Member;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, LeF0;

    iget-object v1, p0, LdF0;->b:LfF0;

    invoke-direct {v0, v1}, LeF0;-><init>(LfF0;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
