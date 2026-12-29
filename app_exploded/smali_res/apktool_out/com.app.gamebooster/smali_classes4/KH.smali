.class public final LKH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lexpo/modules/crypto/b;


# direct methods
.method public synthetic constructor <init>(Lexpo/modules/crypto/b;I)V
    .locals 0

    iput p2, p0, LKH;->a:I

    iput-object p1, p0, LKH;->b:Lexpo/modules/crypto/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LKH;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object p1, p1, v0

    check-cast p1, LYg2;

    invoke-interface {p1}, LYg2;->d()I

    move-result v0

    new-array v0, v0, [B

    iget-object v1, p0, LKH;->b:Lexpo/modules/crypto/b;

    iget-object v1, v1, Lexpo/modules/crypto/b;->c:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/security/SecureRandom;

    invoke-virtual {v1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    invoke-interface {p1}, LYg2;->a()I

    move-result v1

    invoke-interface {p1}, LYg2;->d()I

    move-result v2

    invoke-interface {p1, v0, v1, v2}, LYg2;->write([BII)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :pswitch_0
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object p1, p1, v0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iget-object v0, p0, LKH;->b:Lexpo/modules/crypto/b;

    invoke-static {v0, p1}, Lexpo/modules/crypto/b;->e(Lexpo/modules/crypto/b;I)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_1
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object v0, p1, v0

    const/4 v1, 0x1

    aget-object v1, p1, v1

    const/4 v2, 0x2

    aget-object p1, p1, v2

    check-cast p1, Lexpo/modules/crypto/DigestOptions;

    check-cast v1, Ljava/lang/String;

    check-cast v0, Lexpo/modules/crypto/DigestAlgorithm;

    iget-object v2, p0, LKH;->b:Lexpo/modules/crypto/b;

    invoke-static {v2, v0, v1, p1}, Lexpo/modules/crypto/b;->d(Lexpo/modules/crypto/b;Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_2
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object p1, p1, v0

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iget-object v0, p0, LKH;->b:Lexpo/modules/crypto/b;

    invoke-static {v0, p1}, Lexpo/modules/crypto/b;->e(Lexpo/modules/crypto/b;I)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_3
    check-cast p1, [Ljava/lang/Object;

    const-string v0, "<destruct>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-object v0, p1, v0

    const/4 v1, 0x1

    aget-object v1, p1, v1

    const/4 v2, 0x2

    aget-object p1, p1, v2

    check-cast p1, Lexpo/modules/crypto/DigestOptions;

    check-cast v1, Ljava/lang/String;

    check-cast v0, Lexpo/modules/crypto/DigestAlgorithm;

    iget-object v2, p0, LKH;->b:Lexpo/modules/crypto/b;

    invoke-static {v2, v0, v1, p1}, Lexpo/modules/crypto/b;->d(Lexpo/modules/crypto/b;Lexpo/modules/crypto/DigestAlgorithm;Ljava/lang/String;Lexpo/modules/crypto/DigestOptions;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
