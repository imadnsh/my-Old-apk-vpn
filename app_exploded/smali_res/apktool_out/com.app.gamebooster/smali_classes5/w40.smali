.class public final Lw40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lexpo/modules/fetch/NativeResponse;

.field public final synthetic c:Lkt1;


# direct methods
.method public synthetic constructor <init>(Lexpo/modules/fetch/NativeResponse;Lkt1;I)V
    .locals 0

    iput p3, p0, Lw40;->a:I

    iput-object p1, p0, Lw40;->b:Lexpo/modules/fetch/NativeResponse;

    iput-object p2, p0, Lw40;->c:Lkt1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lw40;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LfI1;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lw40;->b:Lexpo/modules/fetch/NativeResponse;

    iget-object p1, p1, Lexpo/modules/fetch/NativeResponse;->d:LOp;

    invoke-virtual {p1}, LOp;->e()[B

    move-result-object p1

    new-instance v0, Ljava/lang/String;

    sget-object v1, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-direct {v0, p1, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    iget-object p1, p0, Lw40;->c:Lkt1;

    invoke-interface {p1, v0}, Lkt1;->resolve(Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, LfI1;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lw40;->b:Lexpo/modules/fetch/NativeResponse;

    iget-object p1, p1, Lexpo/modules/fetch/NativeResponse;->d:LOp;

    invoke-virtual {p1}, LOp;->e()[B

    move-result-object p1

    iget-object v0, p0, Lw40;->c:Lkt1;

    invoke-interface {v0, p1}, Lkt1;->resolve(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
