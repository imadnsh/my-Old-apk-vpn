.class public final Lnr2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lor2;


# direct methods
.method public synthetic constructor <init>(Lor2;I)V
    .locals 0

    iput p2, p0, Lnr2;->a:I

    iput-object p1, p0, Lnr2;->b:Lor2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    iget v0, p0, Lnr2;->a:I

    packed-switch v0, :pswitch_data_0

    new-instance v0, LOw2;

    iget-object v1, p0, Lnr2;->b:Lor2;

    invoke-virtual {v1}, Ln11;->b()Lhg;

    move-result-object v2

    invoke-direct {v0, v2}, LOw2;-><init>(Ljava/lang/Object;)V

    iput-object v0, v1, Lor2;->c:LOw2;

    new-instance v0, LJI;

    invoke-virtual {v1}, Ln11;->b()Lhg;

    move-result-object v2

    invoke-virtual {v2}, Lhg;->b()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-direct {v0, v2}, LJI;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object v0, v1, Lor2;->d:LJI;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :cond_0
    new-instance v0, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;

    invoke-direct {v0}, Lexpo/modules/kotlin/exception/Exceptions$ReactContextLost;-><init>()V

    throw v0

    :pswitch_0
    iget-object v0, p0, Lnr2;->b:Lor2;

    invoke-virtual {v0}, Lor2;->e()LJI;

    move-result-object v0

    invoke-virtual {v0}, LJI;->a()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
