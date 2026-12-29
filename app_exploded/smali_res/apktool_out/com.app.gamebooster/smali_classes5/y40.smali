.class public final Ly40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz40;


# direct methods
.method public synthetic constructor <init>(Lz40;I)V
    .locals 0

    iput p2, p0, Ly40;->a:I

    iput-object p1, p0, Ly40;->b:Lz40;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Ly40;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object p1, p1, v0

    check-cast p1, Lexpo/modules/fetch/NativeResponse;

    new-instance v0, Lexpo/modules/fetch/NativeRequest;

    iget-object v1, p0, Ly40;->b:Lz40;

    invoke-virtual {v1}, Ln11;->b()Lhg;

    move-result-object v1

    invoke-direct {v0, v1, p1}, Lexpo/modules/fetch/NativeRequest;-><init>(Lhg;Lexpo/modules/fetch/NativeResponse;)V

    return-object v0

    :pswitch_0
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lexpo/modules/fetch/NativeResponse;

    iget-object v0, p0, Ly40;->b:Lz40;

    invoke-virtual {v0}, Ln11;->b()Lhg;

    move-result-object v1

    iget-object v0, v0, Lz40;->f:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    invoke-direct {p1, v1, v0}, Lexpo/modules/fetch/NativeResponse;-><init>(Lhg;LSG;)V

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
